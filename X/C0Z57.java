package X;

import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;

/* renamed from: X.0Z57, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z57 extends C0Z54<AbstractC897200Z1n> implements C0Z3I {
    @Override // X.C0Z54, X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        return false;
    }

    @Override // X.C0Z54, X.C2244551CmQ
    public final void unBindModel() {
        T t2 = this.mModel;
        if (t2 instanceof C0Z5R) {
            ((C0Z3G) t2).LJIILL(null);
        }
        super.unBindModel();
    }

    @Override // X.C0Z54, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        AbstractC897200Z1n abstractC897200Z1n;
        super.onSuccess();
        T t2 = this.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).getListQueryType() == 1) {
            K k = this.mView;
            if (k instanceof SearchFragment) {
                SearchFragment searchFragment = (SearchFragment) k;
                if (searchFragment.isViewValid() && (abstractC897200Z1n = (AbstractC897200Z1n) this.mModel) != null) {
                    GlobalDoodleConfig globalDoodleConfigLJJIIJ = abstractC897200Z1n.LJJIIJ();
                    if (globalDoodleConfigLJJIIJ != null && globalDoodleConfigLJJIIJ.getHiddenFilterAndGs()) {
                        ((ISearchBusinessModel) abstractC897200Z1n.mData).LJJJJIZL();
                        ((C1176080gbL) searchFragment.D.getValue()).Yk1(1, searchFragment.getCurrentTabName(), true);
                    } else {
                        ((C1176080gbL) searchFragment.D.getValue()).Yk1(0, searchFragment.getCurrentTabName(), false);
                    }
                }
            }
        }
    }

    @Override // X.C0Z3I
    public final void LLILZIL(String str) {
        C0Z56 c0z56 = this.a;
        if (c0z56 != null) {
            c0z56.LLILZIL(str);
        }
    }

    @Override // X.C0Z54, X.C2244551CmQ
    public final /* bridge */ /* synthetic */ void bindModel(C0G80 c0g80) {
        bindModel((AbstractC897200Z1n) c0g80);
    }

    @Override // X.C0Z54
    /* renamed from: LJJJJZI */
    public final void bindModel(AbstractC897200Z1n abstractC897200Z1n) {
        super.bindModel(abstractC897200Z1n);
        T t2 = this.mModel;
        if (t2 instanceof C0Z5R) {
            ((C0Z3G) t2).LJIILL(this);
        }
    }

    public final void LJJLIIIJJI(C0Z5N c0z5n) {
        super.sendRequest(Integer.valueOf(c0z5n.LIZ), c0z5n);
    }
}
