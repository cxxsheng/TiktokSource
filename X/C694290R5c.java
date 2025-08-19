package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694290R5c {
    public final InterfaceC692890Qzs LIZ;
    public final CameraComponentModel LIZIZ;
    public final InterfaceC694300R5d LIZJ;

    public final void onEvent() {
        BackgroundVideo backgroundVideo;
        BackgroundVideo backgroundVideo2 = this.LIZIZ.u;
        if (backgroundVideo2 != null) {
            long maxDuration = backgroundVideo2.getMaxDuration();
            if (maxDuration > 0 && (backgroundVideo = this.LIZIZ.u) != null && !backgroundVideo.isMultiBgVideo()) {
                long jMin = this.LIZIZ.i + Math.min(this.LIZJ.LIZ(this.LIZIZ), maxDuration);
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeShootDuration maxDuration=");
                sb.append(jMin);
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                this.LIZIZ.b = jMin;
                this.LIZ.uv0(new C692560QzL(jMin));
            }
        }
    }

    public C694290R5c(RecordControlCoreComponent recordControlApi, CameraComponentModel cameraComponentModel, InterfaceC694300R5d calculator) {
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
        Intrinsics.checkNotNullParameter(calculator, "calculator");
        this.LIZ = recordControlApi;
        this.LIZIZ = cameraComponentModel;
        this.LIZJ = calculator;
    }
}
