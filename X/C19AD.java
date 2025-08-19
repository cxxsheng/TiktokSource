package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.SensorHub;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.rewarded_ad.ab.FeedAdRewardConfigAb;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.19AD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19AD {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(final Context context) {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new Runnable() { // from class: X.19AH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19AD.LIZIZ(context);
                }
            });
            return;
        }
        if (!C19AK.LIZ()) {
            return;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            String anywhereChannelPath = GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource");
            Intrinsics.checkNotNullExpressionValue(anywhereChannelPath, "getAnywhereChannelPath(...)");
            sb.append(anywhereChannelPath);
            sb.append("/toast_sound.mp3");
            C21398218ht.LIZJ(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.f.com.FeedPendantUtils", "plcoiauandvib", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        if (((C0UTM) FeedAdRewardConfigAb.LIZIZ.getValue()).LIZIZ()) {
            SensorHub.playTransientWithIntensity(context, 100);
        }
    }

    public static void LIZ(FeedAdRewardLynxPendant feedAdRewardLynxPendant) {
        int currentX;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        if (feedAdRewardLynxPendant == null) {
            return;
        }
        IPendantConfig iPendantConfigLIZ = PendantConfigImpl.LIZ();
        int currentY = 0;
        if (iPendantConfigLIZ != null) {
            currentX = (int) iPendantConfigLIZ.getCurrentX();
        } else {
            currentX = 0;
        }
        IPendantConfig iPendantConfigLIZ2 = PendantConfigImpl.LIZ();
        if (iPendantConfigLIZ2 != null) {
            currentY = (int) iPendantConfigLIZ2.getCurrentY();
        }
        Rect rect = new Rect(currentX, currentY, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + currentX, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + currentY);
        ViewGroup.LayoutParams layoutParams3 = feedAdRewardLynxPendant.getLayoutParams();
        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
            layoutParams2.leftMargin = FeedAdRewardLynxPendant.l;
        }
        ViewGroup.LayoutParams layoutParams4 = feedAdRewardLynxPendant.getLayoutParams();
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.topMargin = FeedAdRewardLynxPendant.f11974m;
        }
        ViewGroup.LayoutParams layoutParams5 = feedAdRewardLynxPendant.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
        int i = layoutParams6.leftMargin;
        if (rect.intersects(i, layoutParams6.topMargin, feedAdRewardLynxPendant.getLayoutParams().width + i, layoutParams6.topMargin + feedAdRewardLynxPendant.getLayoutParams().height)) {
            layoutParams6.topMargin = rect.bottom + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }
}
