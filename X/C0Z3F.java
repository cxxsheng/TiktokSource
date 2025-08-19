package X;

import X.C0Z3G;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.0Z3F, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Z3F<T extends C0Z3G, DATA> extends BaseListPresenter<T> {
    public boolean mIsPreLoad;
    public InterfaceC1023630cdS mItemChangedView;
    public C0Z31 mPreLoadView;
    public boolean mRequesting;

    public abstract String LJJJLZIJ(DATA data);

    public void LJJLIIIJ(Boolean bool, Object obj) {
    }

    public void back() {
    }

    public abstract List<Aweme> getAwemeList();

    public abstract List<DATA> getItems();

    public final boolean LJJLIIIIJ() {
        return this.mIsPreLoad;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
    public final void unBindView() {
        super.unBindView();
        this.mItemChangedView = null;
    }

    public boolean LJJLI() {
        if (this.mRequesting && !this.mIsPreLoad) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        K k;
        C0Z31 c0z31 = this.mPreLoadView;
        if (c0z31 != null) {
            c0z31.Sn(LJJLI());
        }
        boolean z = false;
        this.mRequesting = false;
        this.mIsPreLoad = false;
        T t2 = this.mModel;
        if (t2 == 0) {
            return;
        }
        int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType != 2) {
                if (listQueryType == 4 && (k = this.mView) != 0) {
                    C0XH9 c0xh9 = (C0XH9) k;
                    List<Aweme> awemeList = getAwemeList();
                    if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                        z = true;
                    }
                    c0xh9.onLoadMoreResult(awemeList, z);
                    return;
                }
                return;
            }
            K k2 = this.mView;
            if (k2 == 0) {
                return;
            }
            ((C0XH9) k2).onLoadLatestResult(getAwemeList(), ((C0Z3G) this.mModel).LJIILIIL());
            return;
        }
        if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
            K k3 = this.mView;
            if (k3 == 0) {
                return;
            }
            ((C0XH9) k3).showLoadEmpty();
            return;
        }
        K k4 = this.mView;
        if (k4 == 0) {
            return;
        }
        ((C0XH9) k4).onRefreshResult(getAwemeList(), ((AbstractC1023460cdB) this.mModel).isHasMore());
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter
    public final void LJJJJL(InterfaceC1023630cdS interfaceC1023630cdS) {
        this.mItemChangedView = interfaceC1023630cdS;
    }

    public final void LJJJJZI(C0Z31 c0z31) {
        this.mPreLoadView = c0z31;
    }

    public final void LJJLIIIJILLIZJL(boolean z) {
        this.mIsPreLoad = z;
    }

    @Override // X.C2244551CmQ
    public boolean sendRequest(Object... objArr) {
        C0Z31 c0z31 = this.mPreLoadView;
        if (c0z31 != null) {
            c0z31.Sn(this.mIsPreLoad);
        }
        return super.sendRequest(objArr);
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        C0Z31 c0z31 = this.mPreLoadView;
        if (c0z31 != null) {
            c0z31.Sn(LJJLI());
        }
        this.mRequesting = false;
        this.mIsPreLoad = false;
        super.onFailed(exc);
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final void onItemDeleted(int i) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemChangedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemDeleted(i);
            if (getItems().size() == 0) {
                back();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter
    public final boolean LJJJJLL(Object obj) {
        if (obj instanceof Aweme) {
            List<Aweme> awemeList = getAwemeList();
            if (!CollectionUtils.isEmpty(awemeList)) {
                int size = awemeList.size();
                for (int i = 0; i < size; i++) {
                    Aweme aweme = (Aweme) obj;
                    if (TextUtils.equals(aweme.getAid(), C21629519e6.LJFF(awemeList.get(i)))) {
                        LJJJLL(Boolean.FALSE, aweme.getAid());
                        onItemDeleted(i);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void LJJJLIIL(Object obj) {
        if (!(obj instanceof Aweme)) {
            return;
        }
        Aweme aweme = (Aweme) obj;
        List<Aweme> awemeList = getAwemeList();
        int iIndexOf = awemeList.indexOf(aweme);
        if (iIndexOf != -1) {
            while (iIndexOf < awemeList.size()) {
                awemeList.get(iIndexOf).setSearchPosition(r1.getSearchPosition() - 1);
                iIndexOf++;
            }
        }
        List<Aweme> awemeList2 = getAwemeList();
        if (!CollectionUtils.isEmpty(awemeList2)) {
            int size = awemeList2.size();
            for (int i = 0; i < size; i++) {
                if (TextUtils.equals(aweme.getAid(), C21629519e6.LJFF(awemeList2.get(i)))) {
                    LJJJLL(Boolean.TRUE, aweme.getAid());
                    InterfaceC1023630cdS interfaceC1023630cdS = this.mItemChangedView;
                    if (interfaceC1023630cdS != null) {
                        interfaceC1023630cdS.onItemDeletedWithPosition(i);
                        if (getItems().size() == 0) {
                            back();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final void onItemInserted(List list, int i) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemChangedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemInserted(list, i);
        }
    }

    public final void LJJJLL(Boolean bool, String str) {
        if (this.mModel == 0) {
            return;
        }
        List<DATA> items = getItems();
        if (items != null) {
            int size = items.size();
            for (int i = 0; i < size; i++) {
                DATA data = items.get(i);
                String strLJJJLZIJ = LJJJLZIJ(data);
                if (!TextUtils.isEmpty(strLJJJLZIJ) && TextUtils.equals(str, strLJJJLZIJ)) {
                    C0Z3I c0z3iLJIIJJI = ((C0Z3G) this.mModel).LJIIJJI();
                    if (c0z3iLJIIJJI != null) {
                        c0z3iLJIIJJI.LLILZIL(strLJJJLZIJ);
                    }
                    items.remove(data);
                    LJJLIIIJ(bool, data);
                    return;
                }
            }
        }
    }
}
