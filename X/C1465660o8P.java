package X;

import android.content.Context;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayGlobalServiceKt;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465660o8P implements InterfaceC1465670o8Q {
    public static final C1465660o8P LIZIZ = new C1465660o8P();
    public final /* synthetic */ InterfaceC1465670o8Q LIZ = (InterfaceC1465670o8Q) XplayGlobalServiceKt.LIZ.getValue();

    @Override // X.InterfaceC1465670o8Q
    public final void LIZ(boolean z) {
        this.LIZ.LIZ(z);
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJ(String stopReason) {
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        this.LIZ.LJ(stopReason);
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJFF(C1464610o6i newEnv) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        this.LIZ.LJFF(newEnv);
    }

    @Override // X.InterfaceC1465670o8Q
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJII(C0PB3 extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        this.LIZ.LJII(extension);
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIIIZZ() {
        this.LIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIIZ(C0PB3 extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        this.LIZ.LJIIIZ(extension);
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIJ(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ.LJIIJ(context, appId);
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJIIJJI(context);
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIL(XplayScene newScene) {
        Intrinsics.checkNotNullParameter(newScene, "newScene");
        this.LIZ.LJIIL(newScene);
    }

    @Override // X.InterfaceC1465670o8Q
    public final boolean LJIILIIL(XplayScene scenes) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        return this.LIZ.LJIILIIL(scenes);
    }

    @Override // X.InterfaceC1465670o8Q
    public final InterfaceC651700PaX LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC1465670o8Q
    public final void updateEnableAudioFrame(boolean z) {
        this.LIZ.updateEnableAudioFrame(z);
    }
}
