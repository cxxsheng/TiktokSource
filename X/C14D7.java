package X;

import Y.AConsumerS127S0100000_40;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import io.reactivex.Observable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14D7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14D7 implements InterfaceC2359281HGx {
    public static final C14D7 a = new C14D7();
    public static final ConcurrentHashSet<Long> b = new ConcurrentHashSet<>();
    public static final String c = "WatchLaterBubbleShowController";
    public static boolean d;

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
        if (!d) {
            d = true;
            Observable.interval(3L, TimeUnit.HOURS).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(3), 1));
        }
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) throws NumberFormatException {
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (Intrinsics.areEqual(eventName, "livesdk_watch_seconds")) {
                String str = params.get("watch_time");
                if (str != null) {
                    j = Long.parseLong(str);
                } else {
                    j = 0;
                }
                String str2 = params.get("room_id");
                if (str2 != null) {
                    j2 = Long.parseLong(str2);
                } else {
                    j2 = 0;
                }
                if (j == 10 && j2 > 0) {
                    b.add(Long.valueOf(j2));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.wat1.WatchLaterBubbleShowController", "osenl", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e(c, String.valueOf(e));
        }
    }
}
