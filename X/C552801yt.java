package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C552801yt {
    @JvmStatic
    public static final void LIZ(int i, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("status", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_lottie_cache_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieCheckHelper", "com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieCheckHelper", "checkLottieCache", "(Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(int i, String tabId) {
        int i2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("code", i);
        if (i > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("status", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_lottie_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieCheckHelper", "com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieCheckHelper", "checkLottieLoad", "(Ljava/lang/String;I)V", ProfileManager.VERSION);
    }
}
