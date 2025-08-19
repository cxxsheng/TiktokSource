package X;

import com.bytedance.codecx.video.SurfaceTextureHelper;

/* renamed from: X.1HVF, reason: invalid class name */
/* loaded from: classes48.dex */
public final /* synthetic */ class C1HVF implements Runnable {
    public final /* synthetic */ SurfaceTextureHelper a;

    public /* synthetic */ C1HVF(SurfaceTextureHelper surfaceTextureHelper) {
        this.a = surfaceTextureHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.returnTextureFrame();
    }
}
