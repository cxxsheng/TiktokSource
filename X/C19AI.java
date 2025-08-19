package X;

import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rewarded_ad.draw.ab.DrawV2EnableHighVolume;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19AI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19AI {
    public static String LIZ() {
        if (DrawV2EnableHighVolume.INSTANCE.getValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource"));
            sb.append("/toast_sound_high_volume.mp3");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource"));
        sb2.append("/toast_sound.mp3");
        return StringBuilderCache.release(sb2);
    }

    public static void LIZIZ() {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.19AJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19AI.LIZIZ();
                }
            });
        } else {
            if (!GeckoUtils.checkIsExists("aweme_lite_commerce_widget_resource")) {
                return;
            }
            try {
                C21398218ht.LIZJ(LIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.ut.rew4", "plrec1awaau", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
