package X;

import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20796516Jk implements C162U, C0XH9<PoiStruct> {
    public final C20797116Jq a;
    public final C20796616Jl b;
    public InterfaceC20797516Ju c;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<PoiStruct> list, boolean z) {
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
        InterfaceC20797516Ju interfaceC20797516Ju = this.c;
        if (interfaceC20797516Ju != null) {
            interfaceC20797516Ju.LIZJ();
        }
    }

    public C20796516Jk() {
        C20796616Jl c20796616Jl = new C20796616Jl();
        this.b = c20796616Jl;
        C20797116Jq c20797116Jq = new C20797116Jq();
        c20797116Jq.LJJ(this);
        c20797116Jq.bindModel(c20796616Jl);
        this.a = c20797116Jq;
    }

    @Override // X.C162U
    public final void loadMore() {
        C20797116Jq c20797116Jq = this.a;
        if (c20797116Jq != null) {
            c20797116Jq.sendRequest(4);
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        InterfaceC20797516Ju interfaceC20797516Ju = this.c;
        if (interfaceC20797516Ju != null) {
            interfaceC20797516Ju.loadError();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        InterfaceC20797516Ju interfaceC20797516Ju = this.c;
        if (interfaceC20797516Ju != null) {
            interfaceC20797516Ju.LIZIZ();
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<PoiStruct> list, boolean z) {
        InterfaceC20797516Ju interfaceC20797516Ju = this.c;
        if (interfaceC20797516Ju != null) {
            interfaceC20797516Ju.LIZLLL(list, z);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<? extends PoiStruct> list, boolean z) {
        InterfaceC20797516Ju interfaceC20797516Ju = this.c;
        if (interfaceC20797516Ju != null) {
            interfaceC20797516Ju.LIZ(list, z);
        }
    }

    @Override // X.C162U
    public final void LIZ(AnonymousClass1623 query, InterfaceC20797516Ju callback) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
        C20796816Jn c20796816Jn = new C20796816Jn();
        c20796816Jn.LIZ = query.LIZJ;
        c20796816Jn.LIZIZ = query.LIZ;
        c20796816Jn.LIZJ = query.LIZIZ;
        c20796816Jn.LIZLLL = 5;
        c20796816Jn.LJ = query.LIZLLL;
        C20797116Jq c20797116Jq = this.a;
        if (c20797116Jq != null) {
            c20797116Jq.sendRequest(1, c20796816Jn.LIZ());
        }
    }
}
