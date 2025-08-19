package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0cdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1023460cdB<T, K> extends C0G80<K> {
    public int mCount;
    public boolean mIsNewDataEmpty;
    public InterfaceC1023470cdC mListAdapter;
    public int mListQueryType = 1;
    public String mSecUid;
    public String mUid;

    public abstract List<T> getItems();

    public abstract boolean isHasMore();

    public boolean isPreHasMore() {
        return true;
    }

    public void loadLatestList(Object... objArr) {
    }

    public abstract void loadMoreList(Object... objArr);

    public boolean needCheckEmptyForQueryType() {
        return true;
    }

    public abstract void refreshList(Object... objArr);

    public void setItems(List<T> list) {
    }

    public int getListQueryType() {
        return this.mListQueryType;
    }

    public String getmSecUid() {
        return this.mSecUid;
    }

    public String getmUid() {
        return this.mUid;
    }

    public boolean isNewDataEmpty() {
        return this.mIsNewDataEmpty;
    }

    public int getCurrentIndex() {
        InterfaceC1023470cdC interfaceC1023470cdC = this.mListAdapter;
        if (interfaceC1023470cdC != null) {
            return interfaceC1023470cdC.getCurrentIndex();
        }
        return -1;
    }

    public int getListCount() {
        InterfaceC1023470cdC interfaceC1023470cdC = this.mListAdapter;
        if (interfaceC1023470cdC != null) {
            return interfaceC1023470cdC.getListCount();
        }
        return -1;
    }

    public boolean isDataEmpty() {
        return CollectionUtils.isEmpty(getItems());
    }

    public void setCount(int i) {
        this.mCount = i;
    }

    public void setListAdapter(InterfaceC1023470cdC interfaceC1023470cdC) {
        this.mListAdapter = interfaceC1023470cdC;
    }

    public void setSecUid(String str) {
        this.mSecUid = str;
    }

    public void setUid(String str) {
        this.mUid = str;
    }

    public int generateListQueryType(Object[] objArr) {
        if (needCheckEmptyForQueryType() && isDataEmpty()) {
            return 1;
        }
        return ((Integer) objArr[0]).intValue();
    }

    public boolean insertItem(T t2) {
        int size;
        List<T> items = getItems();
        if (items == null) {
            size = 0;
        } else {
            size = items.size();
        }
        return insertItem(t2, size);
    }

    public boolean deleteItem(T t2) {
        List<T> items = getItems();
        if (CollectionUtils.isEmpty(items)) {
            return false;
        }
        int iIndexOf = items.indexOf(t2);
        boolean zRemove = items.remove(t2);
        if (iIndexOf >= 0) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                    ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemDeleted(iIndexOf);
                }
            }
        }
        return zRemove;
    }

    @Override // X.C0G80
    public boolean sendRequest(Object... objArr) {
        if (super.sendRequest(objArr)) {
            int iGenerateListQueryType = generateListQueryType(objArr);
            this.mListQueryType = iGenerateListQueryType;
            if (iGenerateListQueryType != 1) {
                if (iGenerateListQueryType != 2) {
                    if (iGenerateListQueryType != 4) {
                        if (iGenerateListQueryType == 6) {
                            refreshList(objArr);
                        }
                        return true;
                    }
                    loadMoreList(objArr);
                    return true;
                }
                loadLatestList(objArr);
                return true;
            }
            refreshList(objArr);
            return true;
        }
        return false;
    }

    public boolean insertItem(T t2, int i) {
        List<T> items = getItems();
        if (CollectionUtils.isEmpty(items)) {
            items = new ArrayList<>();
        }
        if (i >= 0 && i <= items.size()) {
            items.add(i, t2);
            if (items.size() == 1) {
                setItems(items);
            }
            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                    ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemInserted(items, i);
                }
            }
            return true;
        }
        return false;
    }

    public boolean insertItemList(List<T> list, int i) {
        List<T> items = getItems();
        if (CollectionUtils.isEmpty(items)) {
            items = new ArrayList<>();
        }
        if (i >= 0 && i <= items.size()) {
            items.addAll(i, list);
            if (items.size() == 1) {
                setItems(items);
            }
            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                    ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemInserted(items, i);
                }
            }
            return true;
        }
        return false;
    }
}
