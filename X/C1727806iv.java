package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.network.LiveClient;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1727806iv implements InterfaceC1727606it, C07VH {
    @Override // X.InterfaceC1727606it
    public final int LIZ() {
        return 20047;
    }

    @Override // X.InterfaceC1727606it
    public final int LIZIZ() {
        return 50004;
    }

    @Override // X.InterfaceC1727606it
    public final int LIZJ() {
        return 20006;
    }

    @Override // X.InterfaceC1727606it
    public final int LIZLLL() {
        return 50001;
    }

    @Override // X.InterfaceC1727606it
    public final int LJFF() {
        return 50019;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1727606it
    public final Gson gson() {
        Gson gson = GsonHelper.get();
        Intrinsics.checkNotNullExpressionValue(gson, "get(...)");
        return gson;
    }

    @Override // X.InterfaceC1727606it
    public final <T> T getService(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) LiveClient.get().getService(cls);
    }
}
