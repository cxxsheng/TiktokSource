package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.ad.sdk.api.IAdImageDepend;
import com.bytedance.android.ad.sdk.api.image.IAdImageView;
import com.bytedance.android.ad.sdk.api.monitor.IAdHostMonitorDepend;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21348218Zp {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Context LIZ;
    public IAdImageView LIZIZ;
    public ImageView.ScaleType LIZJ;

    public C21348218Zp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final ImageView LIZ(ImageView.ScaleType scaleType) {
        IAdImageView iAdImageViewCreateAdImageView;
        this.LIZJ = scaleType;
        IAdImageDepend iAdImageDepend = (IAdImageDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdImageDepend.class, null, 2, null);
        if (iAdImageDepend != null && (iAdImageViewCreateAdImageView = iAdImageDepend.createAdImageView(this.LIZ)) != null) {
            this.LIZIZ = iAdImageViewCreateAdImageView;
            if (scaleType != null) {
                iAdImageViewCreateAdImageView.setScaleType(scaleType);
            }
            View view = iAdImageViewCreateAdImageView.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
            return (ImageView) view;
        }
        ImageView imageView = new ImageView(this.LIZ);
        if (scaleType == null) {
            return imageView;
        }
        imageView.setScaleType(scaleType);
        return imageView;
    }

    public final void LIZIZ(InterfaceC21372118dg interfaceC21372118dg, AdImageParams params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            IAdImageView iAdImageView = this.LIZIZ;
            if (iAdImageView != null) {
                iAdImageView.LIZJ(interfaceC21372118dg, params);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.dep.BDASplashImageLoader", "displayGif", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IAdHostMonitorDepend iAdHostMonitorDepend = (IAdHostMonitorDepend) ExtensionsKt.LIZ(IAdHostMonitorDepend.class);
            if (iAdHostMonitorDepend != null) {
                iAdHostMonitorDepend.ensureNotReachHere(thM1869exceptionOrNullimpl, "splash fresco error", null);
            }
            SplashAdLogger.aLogE$default(SplashAdLogger.SHOW, "BDASplashImageLoader", "displayGif failed", thM1869exceptionOrNullimpl, 0L, 8, null);
            if (interfaceC21372118dg != null) {
                interfaceC21372118dg.onFailed(thM1869exceptionOrNullimpl.getMessage(), null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e7  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap LIZJ(com.bytedance.android.ad.sdk.model.AdImageParams r14, com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21348218Zp.LIZJ(com.bytedance.android.ad.sdk.model.AdImageParams, com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener):android.graphics.Bitmap");
    }
}
