package X;

import android.view.SurfaceView;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.previewview.TextureViewPreviewViewInjectForVEApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705190Rec {
    public static final InterfaceC705130ReW<InterfaceC704210Rd2> LIZ(int i, C0RAP context, SurfaceView surfaceView) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        if (surfaceView != null) {
            return new C705210Ree(surfaceView);
        }
        if (i == 0) {
            return new C705200Red(context);
        }
        if (i == 1) {
            return new TextureViewPreviewViewInjectForVEApi(context);
        }
        throw new Exception("viewType no exist.");
    }
}
