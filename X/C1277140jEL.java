package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0jEL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277140jEL implements InterfaceC1277130jEK {
    public static final C1277140jEL LIZ = new C1277140jEL();
    public static boolean LIZIZ = true;

    public static void LIZ(Activity activity) {
        boolean zLIZIZ = C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("voiceover", zLIZIZ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("activity", activity.getClass().getSimpleName());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sys_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.splash.MobClickReporter", "com.ss.android.ugc.aweme.splash.MobClickReporter", "mobSysStatus", "(Landroid/app/Activity;)V", "0");
    }
}
