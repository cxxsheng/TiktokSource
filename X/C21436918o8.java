package X;

import android.content.Context;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.VideoAd;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18o8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21436918o8 {
    @JvmStatic
    public static final void onStateChangeEvent(Context context, int i, VideoAd videoAd) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoAd, "videoAd");
        if (i != 16) {
            if (i == 17) {
                AdLog.Log log = AdLog.get(videoAd);
                log.tag("detail_ad");
                log.label("otherclick");
                log.refer("loading");
                log.sendV1(context, true);
                return;
            }
            return;
        }
        AdLog.Log log2 = AdLog.get(videoAd);
        log2.tag("detail_ad");
        log2.label("othershow");
        log2.refer("loading");
        log2.sendV1(context, true);
    }
}
