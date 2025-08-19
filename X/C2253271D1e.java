package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1D1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253271D1e {
    public static final C19382710la LIZ = new C19382710la();

    public static C19382710la LIZIZ() {
        C19382710la c19382710laLIZ = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZ();
        if (c19382710laLIZ == null) {
            return LIZ;
        }
        return c19382710laLIZ;
    }

    public static int LIZ() {
        return RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) / 2), 1);
    }

    @JvmStatic
    public static final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i("story_tab_log", msg);
    }

    public static void LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = C0WV9.LIZ(context);
        if (activityLIZ == null) {
            return;
        }
        C2252381Cz3.LIZIZ.LIZLLL().LJFF(activityLIZ, "homepage_story_button", "homepage_story_button", new SocialCameraConfig(SocialCameraCreationType.DEFAULT, SocialCameraFeatureType.DEFAULT, SocialCameraFlowType.DEFAULT));
    }

    @JvmStatic
    public static final void LJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        RelationLog.i("story_tab_log", StringBuilderCache.release(sb));
    }

    public static C2253301D1h LIZJ(int i, Context context) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (i >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1024, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            i2 = 5;
        } else if (i >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 650, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        int iRoundToInt = i - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2);
        int i3 = (i2 * 2) + 1;
        C2253301D1h c2253301D1h = new C2253301D1h(i);
        c2253301D1h.LIZIZ = i3;
        c2253301D1h.LIZLLL = 1;
        c2253301D1h.LIZJ = 2;
        c2253301D1h.LJFF = i2;
        c2253301D1h.LJ = (int) ((1 / i3) * iRoundToInt);
        c2253301D1h.LJI = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildUIConfig: ");
        sb.append(c2253301D1h);
        LIZLLL(StringBuilderCache.release(sb));
        return c2253301D1h;
    }
}
