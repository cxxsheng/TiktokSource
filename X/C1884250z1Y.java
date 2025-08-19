package X;

import android.graphics.drawable.Animatable;
import android.view.View;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import t.TimonTransmit;

/* renamed from: X.0z1Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884250z1Y implements ControllerListener<ImageInfo> {
    public long LIZ;
    public final /* synthetic */ InterfaceC1884280z1b LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ View LJ;

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.onRelease(str);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.onIntermediateImageFailed(str, th);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageSet(String str, ImageInfo imageInfo) {
        ImageInfo imageInfo2 = imageInfo;
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.LIZLLL(str, imageInfo2);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        this.LIZ = System.currentTimeMillis();
        boolean z = this.LIZJ;
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.LIZ(obj, str, z, this.LIZLLL);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        String message;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        boolean z = this.LIZJ;
        boolean z2 = C1884240z1X.LIZ;
        String str2 = this.LIZLLL;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        C1884240z1X.LJ(str2, false, jCurrentTimeMillis, z, message, null, 32);
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.LIZIZ(jCurrentTimeMillis, str, th, this.LIZJ);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        Boolean boolValueOf;
        final ImageInfo imageInfo2 = imageInfo;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        boolean z = C1884240z1X.LIZ;
        final String str2 = this.LIZLLL;
        View view = this.LJ;
        if (imageInfo2 != null) {
            try {
                final View view2 = (View) new WeakReference(view).get();
                if (view2 != null) {
                    boolValueOf = Boolean.valueOf(TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0z1a
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (view2.getWidth() * 4 < imageInfo2.getWidth() || view2.getHeight() * 4 < imageInfo2.getHeight()) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("image_url", str2);
                                linkedHashMap.put("target_width", String.valueOf(view2.getWidth()));
                                linkedHashMap.put("target_height", String.valueOf(view2.getHeight()));
                                linkedHashMap.put("image_real_width", String.valueOf(imageInfo2.getWidth()));
                                linkedHashMap.put("image_real_height", String.valueOf(imageInfo2.getHeight()));
                                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                                GamecpTracker.LJJIFFI(null, "dygame_tech_cloud_image_size_error", linkedHashMap);
                            }
                        }
                    }));
                } else {
                    boolValueOf = null;
                }
                Result.m1866constructorimpl(boolValueOf);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.ima8.gam30", "chsiandr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        boolean z2 = C1884240z1X.LIZ;
        C1884240z1X.LJ(this.LIZLLL, true, jCurrentTimeMillis, this.LIZJ, null, imageInfo2, 16);
        InterfaceC1884280z1b interfaceC1884280z1b = this.LIZIZ;
        if (interfaceC1884280z1b != null) {
            interfaceC1884280z1b.LIZJ(str, imageInfo2, animatable, jCurrentTimeMillis, this.LIZJ);
        }
    }

    public C1884250z1Y(View view, C1884260z1Z c1884260z1Z, String str, boolean z) {
        this.LIZIZ = c1884260z1Z;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = view;
    }
}
