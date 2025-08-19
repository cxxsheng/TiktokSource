package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aA2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928510aA2 {
    public static final /* synthetic */ int LIZ = 0;

    public static Float LIZ(Aweme aweme) {
        Video video;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            Integer numValueOf = Integer.valueOf(video.getWidth());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                Video video2 = aweme.getVideo();
                if (video2 != null) {
                    if (Integer.valueOf(video2.getHeight()).intValue() > 0) {
                        return Float.valueOf(iIntValue / r1.intValue());
                    }
                }
            }
        }
        return null;
    }

    public static void LIZIZ(final int i, final boolean z, final Aweme aweme, final Aweme aweme2, final boolean z2, final String errorMsg, final String logId) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(logId, "logId");
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0a9Z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj;
                HashMap map = new HashMap();
                int i2 = i;
                boolean z3 = z;
                Aweme aweme3 = aweme;
                Aweme aweme4 = aweme2;
                boolean z4 = z2;
                String str = errorMsg;
                String str2 = logId;
                map.put("request_type", String.valueOf(i2));
                String str3 = ProfileManager.VERSION;
                if (!z3) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_horizontal", obj);
                Float fLIZ = C928510aA2.LIZ(aweme3);
                if (fLIZ != null) {
                    map.put("main_video_ratio", String.valueOf(fLIZ.floatValue()));
                }
                Float fLIZ2 = C928510aA2.LIZ(aweme4);
                if (fLIZ2 != null) {
                    map.put("ad_video_ratio", String.valueOf(fLIZ2.floatValue()));
                }
                if (!z4) {
                    str3 = "0";
                }
                map.put("status", str3);
                map.put("error_msg", str);
                map.put("log_id", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("interstitial_ad_request_status", map, "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MLVideoMidAdMonitor", "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MLVideoMidAdMonitor$mobMidAdRequestStatus$1", "run", "()V", "0");
            }
        });
    }
}
