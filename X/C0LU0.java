package X;

import com.ss.android.ad.lynx.api.model.TemplateDataInfo;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LU0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LU0 {
    public final VideoAd LIZ;
    public TemplateDataInfo LIZIZ;
    public int LIZJ;

    public C0LU0(VideoAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.LIZ = ad;
        if (ad instanceof LiveAd) {
            ExtensionsKt.checkLiveEnvAvailable();
        }
    }
}
