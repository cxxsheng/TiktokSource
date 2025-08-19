package X;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1727706iu implements InterfaceC1727606it, C07VH {
    public final /* synthetic */ InterfaceC1727606it a;

    @Override // X.InterfaceC1727606it
    public final int LIZ() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC1727606it
    public final int LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.InterfaceC1727606it
    public final int LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC1727606it
    public final int LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // X.InterfaceC1727606it
    public final int LJFF() {
        return this.a.LJFF();
    }

    @Override // X.InterfaceC1727606it
    public final <T> T getService(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) this.a.getService(cls);
    }

    @Override // X.InterfaceC1727606it
    public final Gson gson() {
        return this.a.gson();
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1727706iu(InterfaceC1727606it networkService) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        this.a = networkService;
    }
}
