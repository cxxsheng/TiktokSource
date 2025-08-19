package X;

import android.app.Activity;
import android.content.res.Configuration;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kOE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321710kOE implements InterfaceC1303110juE {
    public static final C1321710kOE LIZ = new C1321710kOE();
    public static boolean LIZIZ;
    public static long LIZJ;
    public static int LIZLLL;

    public final void LIZ() {
        Lazy lazy = PadUiUtil.LIZ;
        if (PadUiUtil.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
            LIZJ = System.currentTimeMillis();
        }
    }

    public final boolean LIZLLL(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        int i = newConfig.orientation;
        if (i == LIZLLL) {
            return false;
        }
        LIZLLL = i;
        return true;
    }

    @Override // X.InterfaceC1303110juE
    public final void onConfigChange(Configuration configuration) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && configuration != null && !Intrinsics.areEqual("com.ss.android.ugc.aweme.main.MainActivity", currentActivity.getClass().getName())) {
            LIZLLL = configuration.orientation;
        }
    }

    public final void LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZJ == 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_landscape_mode_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.mob.PadMobClickEvent", "com.ss.android.ugc.aweme.pad_impl.mob.PadMobClickEvent", "reportLandScapeTime", "(Ljava/lang/String;)V", "0");
        LIZJ = 0L;
    }

    public final void LIZIZ(Configuration config, String enterFrom, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (config.orientation == 2) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            eventMapBuilderNewBuilder.appendParam("author_id", str2);
            eventMapBuilderNewBuilder.appendParam("impr_id", str3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_enter_landscape_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.mob.PadMobClickEvent", "com.ss.android.ugc.aweme.pad_impl.mob.PadMobClickEvent", "reportEnterLandScape", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            LIZJ = System.currentTimeMillis();
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder2.appendParam("group_id", str);
        eventMapBuilderNewBuilder2.appendParam("author_id", str2);
        eventMapBuilderNewBuilder2.appendParam("impr_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_quit_landscape_mode", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.pad_impl.mob.PadMobClickEvent", "com.ss.android.ugc.aweme.pad_impl.mob.PadMobClickEvent", "reportQuitLandScape", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        LIZJ(enterFrom);
    }
}
