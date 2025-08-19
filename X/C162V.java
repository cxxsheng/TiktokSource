package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMPoiStruct;
import java.util.List;

/* renamed from: X.162V, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C162V implements C0XH9<IMPoiStruct> {
    public final C20778016Ch a;
    public final C19274910Me b;
    public C162W c;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<IMPoiStruct> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        C162W c162w = this.c;
        if (c162w != null) {
            c162w.LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.16Ch, X.1CmQ] */
    public C162V() {
        C19274910Me c19274910Me = new C19274910Me();
        this.b = c19274910Me;
        ?? r0 = new BaseListPresenter<C19274910Me>() { // from class: X.16Ch
        };
        r0.LJJ(this);
        r0.bindModel(c19274910Me);
        this.a = r0;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        C162W c162w = this.c;
        if (c162w != null) {
            c162w.loadError();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        C162W c162w = this.c;
        if (c162w != null) {
            c162w.LIZIZ();
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<IMPoiStruct> list, boolean z) {
        C162W c162w = this.c;
        if (c162w != null) {
            c162w.LIZ(list, z);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<IMPoiStruct> list, boolean z) {
        C162W c162w = this.c;
        if (c162w != null) {
            c162w.LIZ(list, z);
        }
    }
}
