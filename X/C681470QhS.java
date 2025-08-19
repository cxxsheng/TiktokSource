package X;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681470QhS implements InterfaceC1826580xWX {
    public final C681460QhR a;
    public boolean b;

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        LIZ();
    }

    @Override // X.InterfaceC1826580xWX
    public final boolean isShow() {
        return this.b;
    }

    public final void LIZ() {
        this.b = false;
        View view = this.a.LJFF;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        this.b = true;
        View view = this.a.LJFF;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public C681470QhS(View rootView, AppCompatActivity activity, C1827240xXb configure, InterfaceC700130RRo stickerDataManager, InterfaceC681450QhQ mobHelper, C0RTP c0rtp, InterfaceC681430QhO interfaceC681430QhO, String panel, Function0 gsonSupplier) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(gsonSupplier, "gsonSupplier");
        this.a = new C681460QhR(rootView, activity, configure, stickerDataManager, mobHelper, c0rtp, interfaceC681430QhO, panel, gsonSupplier);
    }
}
