package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.growth.UGDataINetwork;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0Hn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455600Hn1 {
    public static final AtomicBoolean LIZ = new AtomicBoolean();

    public static void LIZ() {
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        C455610Hn2.LIZIZ(InterfaceC455410Hmi.class, new InterfaceC455410Hmi() { // from class: X.0Hn7
            @Override // X.InterfaceC455410Hmi
            public final boolean isAppForeground() {
                return !AppMonitor.INSTANCE.isAppBackground();
            }
        });
        C455610Hn2.LIZIZ(InterfaceC455100HmD.class, new InterfaceC455100HmD() { // from class: X.0Hn4
            @Override // X.InterfaceC455100HmD
            public final void LIZJ() {
            }

            @Override // X.InterfaceC455100HmD
            public void onEvent(String str, JSONObject jSONObject) {
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.growth.UGDataILogPrinter", "com.ss.android.ugc.aweme.growth.UGDataILogPrinter", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        });
        C455610Hn2.LIZIZ(InterfaceC455200HmN.class, new UGDataINetwork());
        C455610Hn2.LIZIZ(InterfaceC455670Hn8.class, new InterfaceC455670Hn8() { // from class: X.0HnA
        });
    }
}
