package com.bytedance.android.ec.core.widget.flow;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class TagAdapter<T> {
    public HashSet<Integer> mCheckedPosList = new HashSet<>();
    public OnDataChangedListener mOnDataChangedListener;
    public List<T> mTagData;

    public interface OnDataChangedListener {
        void onChanged();
    }

    public abstract View getView(FlowLayout flowLayout, int i, T t2);

    public void onSelected(int i, View view) {
    }

    public boolean setSelected(int i, T t2) {
        return false;
    }

    public void unSelected(int i, View view) {
    }

    public HashSet<Integer> getPreCheckedList() {
        return this.mCheckedPosList;
    }

    private void notifyDataChanged() {
        OnDataChangedListener onDataChangedListener = this.mOnDataChangedListener;
        if (onDataChangedListener != null) {
            onDataChangedListener.onChanged();
        }
    }

    public int getCount() {
        List<T> list = this.mTagData;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setOnDataChangedListener(OnDataChangedListener onDataChangedListener) {
        this.mOnDataChangedListener = onDataChangedListener;
    }

    public T getItem(int i) {
        return this.mTagData.get(i);
    }

    public TagAdapter(List<T> list) {
        this.mTagData = list;
    }

    private void setSelectedList(Set<Integer> set) {
        this.mCheckedPosList.clear();
        if (set != null) {
            this.mCheckedPosList.addAll(set);
        }
        notifyDataChanged();
    }

    public TagAdapter(T[] tArr) {
        this.mTagData = new ArrayList(Arrays.asList(tArr));
    }

    public void setSelectedList(int... iArr) {
        HashSet hashSet = new HashSet();
        for (int i : iArr) {
            hashSet.add(Integer.valueOf(i));
        }
        setSelectedList(hashSet);
    }
}
