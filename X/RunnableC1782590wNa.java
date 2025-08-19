package X;

import android.media.ImageReader;
import com.minigame.merge.miniapp.component.nativeview.camera.Camera;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1782590wNa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Camera a;

    @Override // java.lang.Runnable
    public final void run() {
        Camera camera = this.a;
        ImageReader imageReader = camera.o;
        if (imageReader != null) {
            imageReader.close();
            camera.o = null;
        }
    }

    public RunnableC1782590wNa(Camera camera) {
        this.a = camera;
    }
}
