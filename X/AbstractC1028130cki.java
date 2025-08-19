package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1028130cki {
    public final String LIZ;
    public final HashMap<String, Object> LIZIZ;
    public final HashMap<String, String> LIZJ;

    public abstract void LIZIZ();

    static {
        C0NFX.LIZ();
    }

    public final void LIZJ() {
        InterfaceC1028030ckY.LIZ.getClass();
        LIZ("data_type", "commerce_data");
        LIZ("EVENT_ORIGIN_FEATURE", "TEMAI");
        LIZIZ();
        this.LIZIZ.putAll(this.LIZJ);
        Task.callInBackground(new Callable() { // from class: X.01bV
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    AbstractC1028130cki abstractC1028130cki = this.a;
                    String str = abstractC1028130cki.LIZ;
                    HashMap<String, Object> map = abstractC1028130cki.LIZIZ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            linkedHashMap.put(key, value);
                        }
                    }
                    TrackerAttributionWrapper.LIZJ(str, "com.ss.android.ugc.aweme.commerce.sdk.events.AnyBaseMetricsEvent", "com.ss.android.ugc.aweme.commerce.sdk.events.AnyBaseMetricsEvent$post$1", "call", "()Ljava/lang/Object;", "0", linkedHashMap);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.eve1.AnyBaseMetricsEvent$post$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    return 0;
                }
            }
        });
    }

    public AbstractC1028130cki(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
    }

    public final void LIZ(String key, String str) {
        C1028140ckj rule = C1028120ckh.LIZIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (str != null) {
            this.LIZIZ.put(key, rule.LIZ(str));
        }
    }
}
