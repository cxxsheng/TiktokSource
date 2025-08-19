package com.alibaba.android.vlayout;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Array;

/* loaded from: classes49.dex */
public class SortedList<T> {
    public BatchedCallback mBatchedCallback;
    public Callback mCallback;
    public T[] mData;
    public int mSize;
    public final Class<T> mTClass;

    public static abstract class Callback<T2> {
        public abstract boolean areContentsTheSame(T2 t2, T2 t22);

        public abstract boolean areItemsTheSame(T2 t2, T2 t22);

        public abstract int compare(T2 t2, T2 t22);

        public abstract void onChanged(int i, int i2);

        public abstract void onInserted(int i, int i2);

        public abstract void onMoved(int i, int i2);

        public abstract void onRemoved(int i, int i2);
    }

    public int size() {
        return this.mSize;
    }

    public void beginBatchedUpdates() {
        Callback callback = this.mCallback;
        if (callback instanceof BatchedCallback) {
            return;
        }
        if (this.mBatchedCallback == null) {
            this.mBatchedCallback = new BatchedCallback(callback);
        }
        this.mCallback = this.mBatchedCallback;
    }

    public void endBatchedUpdates() {
        Callback callback = this.mCallback;
        if (callback instanceof BatchedCallback) {
            ((BatchedCallback) callback).dispatchLastEvent();
        }
        Callback callback2 = this.mCallback;
        BatchedCallback batchedCallback = this.mBatchedCallback;
        if (callback2 == batchedCallback) {
            this.mCallback = batchedCallback.mWrappedCallback;
        }
    }

    public static class BatchedCallback<T2> extends Callback<T2> {
        public int mLastEventType;
        public final Callback<T2> mWrappedCallback;
        public int mLastEventPosition = -1;
        public int mLastEventCount = -1;

        public void dispatchLastEvent() {
            int i = this.mLastEventType;
            if (i == 0) {
                return;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.mWrappedCallback.onChanged(this.mLastEventPosition, this.mLastEventCount);
                    }
                } else {
                    this.mWrappedCallback.onRemoved(this.mLastEventPosition, this.mLastEventCount);
                }
            } else {
                this.mWrappedCallback.onInserted(this.mLastEventPosition, this.mLastEventCount);
            }
            this.mLastEventType = 0;
        }

        public BatchedCallback(Callback<T2> callback) {
            this.mWrappedCallback = callback;
        }

        @Override // com.alibaba.android.vlayout.SortedList.Callback
        public boolean areContentsTheSame(T2 t2, T2 t22) {
            return this.mWrappedCallback.areContentsTheSame(t2, t22);
        }

        @Override // com.alibaba.android.vlayout.SortedList.Callback
        public boolean areItemsTheSame(T2 t2, T2 t22) {
            return this.mWrappedCallback.areItemsTheSame(t2, t22);
        }

        @Override // com.alibaba.android.vlayout.SortedList.Callback
        public int compare(T2 t2, T2 t22) {
            return this.mWrappedCallback.compare(t2, t22);
        }

        @Override // com.alibaba.android.vlayout.SortedList.Callback
        public void onMoved(int i, int i2) {
            dispatchLastEvent();
            this.mWrappedCallback.onMoved(i, i2);
        }

        @Override // com.alibaba.android.vlayout.SortedList.Callback
        public void onRemoved(int i, int i2) {
            if (this.mLastEventType == 2 && this.mLastEventPosition == i) {
                this.mLastEventCount += i2;
                return;
            }
            dispatchLastEvent();
            this.mLastEventPosition = i;
            this.mLastEventCount = i2;
            this.mLastEventType = 2;
        }

        @Override // com.alibaba.android.vlayout.SortedList.Callback
        public void onChanged(int i, int i2) {
            int i3;
            if (this.mLastEventType == 3) {
                int i4 = this.mLastEventPosition;
                int i5 = this.mLastEventCount;
                if (i <= i4 + i5 && (i3 = i + i2) >= i4) {
                    this.mLastEventPosition = Math.min(i, i4);
                    this.mLastEventCount = Math.max(i5 + i4, i3) - this.mLastEventPosition;
                    return;
                }
            }
            dispatchLastEvent();
            this.mLastEventPosition = i;
            this.mLastEventCount = i2;
            this.mLastEventType = 3;
        }

        @Override // com.alibaba.android.vlayout.SortedList.Callback
        public void onInserted(int i, int i2) {
            int i3;
            if (this.mLastEventType == 1 && i >= (i3 = this.mLastEventPosition)) {
                int i4 = this.mLastEventCount;
                if (i <= i3 + i4) {
                    this.mLastEventCount = i4 + i2;
                    this.mLastEventPosition = Math.min(i, i3);
                    return;
                }
            }
            dispatchLastEvent();
            this.mLastEventPosition = i;
            this.mLastEventCount = i2;
            this.mLastEventType = 1;
        }
    }

    public int add(T t2) {
        return add(t2, true);
    }

    public int indexOf(T t2) {
        return findIndexOf(t2, 4);
    }

    public boolean remove(T t2) {
        return remove(t2, true);
    }

    public T removeItemAt(int i) {
        T t2 = get(i);
        removeItemAtIndex(i, true);
        return t2;
    }

    public void recalculatePositionOfItemAt(int i) {
        T t2 = get(i);
        removeItemAtIndex(i, false);
        int iAdd = add(t2, false);
        if (i != iAdd) {
            this.mCallback.onMoved(i, iAdd);
        }
    }

    public T get(int i) {
        if (i < this.mSize && i >= 0) {
            return this.mData[i];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Asked to get item at ");
        sb.append(i);
        sb.append(" but size is ");
        sb.append(this.mSize);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public SortedList(Class<T> cls, Callback<T> callback) {
        this(cls, callback, 10);
    }

    private boolean remove(T t2, boolean z) {
        int iFindIndexOf = findIndexOf(t2, 2);
        if (iFindIndexOf == -1) {
            return false;
        }
        removeItemAtIndex(iFindIndexOf, z);
        return true;
    }

    private void removeItemAtIndex(int i, boolean z) {
        T[] tArr = this.mData;
        System.arraycopy(tArr, i + 1, tArr, i, (this.mSize - i) - 1);
        int i2 = this.mSize - 1;
        this.mSize = i2;
        this.mData[i2] = null;
        if (z) {
            this.mCallback.onRemoved(i, 1);
        }
    }

    private int add(T t2, boolean z) {
        int iFindIndexOf = findIndexOf(t2, 1);
        if (iFindIndexOf == -1) {
            iFindIndexOf = 0;
        } else if (iFindIndexOf < this.mSize) {
            T t3 = this.mData[iFindIndexOf];
            if (this.mCallback.areItemsTheSame(t3, t2)) {
                if (this.mCallback.areContentsTheSame(t3, t2)) {
                    this.mData[iFindIndexOf] = t2;
                    return iFindIndexOf;
                }
                this.mData[iFindIndexOf] = t2;
                this.mCallback.onChanged(iFindIndexOf, 1);
                return iFindIndexOf;
            }
        }
        addToData(iFindIndexOf, t2);
        if (z) {
            this.mCallback.onInserted(iFindIndexOf, 1);
        }
        return iFindIndexOf;
    }

    private int findIndexOf(T t2, int i) {
        int i2 = this.mSize;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = (i3 + i2) / 2;
            T t3 = this.mData[i4];
            int iCompare = this.mCallback.compare(t3, t2);
            if (iCompare < 0) {
                i3 = i4 + 1;
            } else {
                if (iCompare == 0) {
                    if (this.mCallback.areItemsTheSame(t3, t2)) {
                        return i4;
                    }
                    int iLinearEqualitySearch = linearEqualitySearch(t2, i4, i3, i2);
                    if (i != 1 || iLinearEqualitySearch != -1) {
                        return iLinearEqualitySearch;
                    }
                    return i4;
                }
                i2 = i4;
            }
        }
        if (i != 1) {
            return -1;
        }
        return i3;
    }

    public void updateItemAt(int i, T t2) {
        boolean z;
        T t3 = get(i);
        if (t3 != t2 && this.mCallback.areContentsTheSame(t3, t2)) {
            z = false;
        } else {
            z = true;
        }
        if (t3 != t2 && this.mCallback.compare(t3, t2) == 0) {
            this.mData[i] = t2;
            if (z) {
                this.mCallback.onChanged(i, 1);
                return;
            }
            return;
        }
        if (z) {
            this.mCallback.onChanged(i, 1);
        }
        removeItemAtIndex(i, false);
        int iAdd = add(t2, false);
        if (i != iAdd) {
            this.mCallback.onMoved(i, iAdd);
        }
    }

    private void addToData(int i, T t2) {
        int i2 = this.mSize;
        if (i <= i2) {
            T[] tArr = this.mData;
            if (i2 == tArr.length) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.mTClass, tArr.length + 10));
                System.arraycopy(this.mData, 0, tArr2, 0, i);
                tArr2[i] = t2;
                System.arraycopy(this.mData, i, tArr2, i + 1, this.mSize - i);
                this.mData = tArr2;
            } else {
                System.arraycopy(tArr, i, tArr, i + 1, i2 - i);
                this.mData[i] = t2;
            }
            this.mSize++;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cannot add item to ");
        sb.append(i);
        sb.append(" because size is ");
        sb.append(this.mSize);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public SortedList(Class<T> cls, Callback<T> callback, int i) {
        this.mTClass = cls;
        this.mData = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        this.mCallback = callback;
        this.mSize = 0;
    }

    private int linearEqualitySearch(T t2, int i, int i2, int i3) {
        T t3;
        for (int i4 = i - 1; i4 >= i2; i4--) {
            T t4 = this.mData[i4];
            if (this.mCallback.compare(t4, t2) != 0) {
                break;
            }
            if (this.mCallback.areItemsTheSame(t4, t2)) {
                return i4;
            }
        }
        do {
            i++;
            if (i < i3) {
                t3 = this.mData[i];
                if (this.mCallback.compare(t3, t2) != 0) {
                    return -1;
                }
            } else {
                return -1;
            }
        } while (!this.mCallback.areItemsTheSame(t3, t2));
        return i;
    }
}
