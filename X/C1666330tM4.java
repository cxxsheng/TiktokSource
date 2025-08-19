package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionRootLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tM4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666330tM4 implements InterfaceC20176913qO {
    public final C1667130tNM a;
    public boolean b;

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        float f;
        if (this.b) {
            this.b = false;
            C1667130tNM c1667130tNM = this.a;
            QuestionRootLayout questionRootLayout = c1667130tNM.LJIIJ;
            if (c1667130tNM.LIZIZ()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            questionRootLayout.setAlpha(f);
            c1667130tNM.LJIIJ.setActive(c1667130tNM.LIZIZ());
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
        onSurfaceTextureUpdated(surfaceTexture);
    }

    public C1666330tM4(C1667130tNM panel, String key) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = panel;
    }
}
