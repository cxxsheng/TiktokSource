package X;

import androidx.core.view.ViewCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.09Ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2369609Ad {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(C2369509Ac params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", params.LIZ);
        eventMapBuilderNewBuilder.appendParam("if_choose", params.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("ui_type", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("alpha", params.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_tab_choose_color_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "mobTabSelectedStatusColor", "(Lcom/ss/android/ugc/aweme/homepage/tab/mob/TabColorParams;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(C2369709Ae params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("color_int", params.LIZ);
        Integer num = params.LIZ;
        String str2 = null;
        if (num != null) {
            str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(num.intValue() & ViewCompat.MEASURED_SIZE_MASK)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("color", str);
        eventMapBuilderNewBuilder.appendParam("color_real_int", params.LIZIZ);
        Integer num2 = params.LIZIZ;
        if (num2 != null) {
            str2 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(num2.intValue() & ViewCompat.MEASURED_SIZE_MASK)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        }
        eventMapBuilderNewBuilder.appendParam("color_real", str2);
        eventMapBuilderNewBuilder.appendParam("change_way", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("change_source", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("tab_id", params.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_bottom_tab_back_color_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "mobBackColorChange", "(Lcom/ss/android/ugc/aweme/homepage/tab/mob/BackgroundChangeParams;)V", ProfileManager.VERSION);
    }

    public static boolean LIZ(int i, String changeSource, Map colorConfig) {
        Intrinsics.checkNotNullParameter(colorConfig, "colorConfig");
        Intrinsics.checkNotNullParameter(changeSource, "changeSource");
        boolean z = false;
        if (StringsKt__StringsKt.contains$default((CharSequence) changeSource, (CharSequence) "com.ss.android.ugc.aweme", false, 2, (Object) null) || colorConfig.containsValue(Integer.valueOf(i))) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isManufacturerChange: ");
        boolean z2 = !z;
        sb.append(z2);
        sb.append(", paramColor: ");
        sb.append(i);
        sb.append(", colorConfig: ");
        sb.append(colorConfig);
        sb.append(", changeSource: ");
        sb.append(changeSource);
        ALog.i("HomeTabColorMobHelper", StringBuilderCache.release(sb));
        return z2;
    }
}
