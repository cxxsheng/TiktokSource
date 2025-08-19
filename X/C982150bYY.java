package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.0bYY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982150bYY {
    public static final C982150bYY LIZ = new C982150bYY();
    public static final CopyOnWriteArrayList<InterfaceC982160bYZ> LIZIZ = new CopyOnWriteArrayList<>();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveJsEvent(C895903Vi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String strOptString = event.LIZIZ.optString("eventName");
            if (event.LIZIZ.optJSONObject("data") == null) {
                new JSONObject();
            }
            if (Intrinsics.areEqual(strOptString, "MARKETING_DRAW_COUPON_SUCCESS")) {
                for (int size = LIZIZ.size() - 1; -1 < size; size--) {
                    LIZIZ.get(size).LIZIZ();
                }
                C979530bUK c979530bUK = new C979530bUK(0);
                c979530bUK.LIZIZ("type", "draw_coupon_success", NearbyMonitorParameterType.METRIC);
                c979530bUK.report();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.gro3.cou16", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
