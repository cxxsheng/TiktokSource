package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0kK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class CallableC1319100kK1<V> implements Callable {
    public final /* synthetic */ TimingCloseType a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public CallableC1319100kK1(long j, TimingCloseType timingCloseType, String str, String str2, boolean z) {
        this.a = timingCloseType;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String strValueOf;
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C937990aPK.LIZ());
        if (this.a == TimingCloseType.PLAY_OVER) {
            strValueOf = "after_play";
        } else {
            strValueOf = String.valueOf(this.b);
        }
        eventMapBuilderNewBuilder.appendParam("time_status", strValueOf);
        eventMapBuilderNewBuilder.appendParam("click_position", this.c);
        String str2 = this.d;
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, str2);
        if (this.e) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("timing_close_notice_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timingclose.util.TimingCloseMobHelper", "com.ss.android.ugc.aweme.compliance.protection.timingclose.util.TimingCloseMobHelper$mobTimingCloseClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }
}
