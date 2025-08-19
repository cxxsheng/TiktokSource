package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.pushsettings.UpdateLivePushOpenEvent;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0W6O, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W6O implements C0W5X, C0W6B {
    public static final C0W6O a;
    public static boolean b;
    public static final C0W6I c;

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    static {
        C0W6O c0w6o = new C0W6O();
        a = c0w6o;
        C0W6I c0w6i = new C0W6I();
        c = c0w6i;
        c0w6i.LJJ(c0w6o);
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
        b = true;
        EventBus.getDefault().post(new UpdateLivePushOpenEvent(b));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("label", "live_push");
        eventMapBuilderNewBuilder.appendParam("to_status", "on");
        eventMapBuilderNewBuilder.appendParam("request_page", "live_detail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.serverpush.pushsettings.PushSettingServiceManager", "com.ss.android.ugc.aweme.setting.serverpush.pushsettings.PushSettingServiceManager", "pushEvent", "()V", "0");
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        boolean z = true;
        if (settings.LLLLIL() != 1) {
            z = false;
        }
        b = z;
    }
}
