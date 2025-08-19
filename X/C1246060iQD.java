package X;

import android.os.Parcel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.pipeline.TimonEntity;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* renamed from: X.0iQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246060iQD {
    public static final C1246060iQD LIZJ = new C1246060iQD();
    public static final C1245820iPp LIZ = C1245820iPp.LIZ;
    public static final C1245840iPr LIZIZ = C1245840iPr.LIZ;

    public static boolean LIZ(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C833190Wfa.class);
        if (c0itfLIZLLL != null) {
            C833190Wfa c833190Wfa = (C833190Wfa) c0itfLIZLLL;
            ConcurrentHashMap<String, Integer> concurrentHashMap = C1246070iQE.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c833190Wfa.a);
            sb.append("");
            sb.append(c833190Wfa.b.getName());
            Integer num = concurrentHashMap.get(StringBuilderCache.release(sb));
            if (num != null) {
                timonEntity.LIZ(C1246130iQK.class, new C1246130iQK(num.intValue(), StringsKt__StringsJVMKt.replace$default(c833190Wfa.a, '.', '/', false, 4, (Object) null), c833190Wfa.b.getName(), null, null));
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.timon_monitor_api.pipeline.BinderCallInfo");
    }

    public static Parcel LIZIZ(String str, Method method, Parcel parcel) throws JSONException {
        TimonEntity timonEntityLIZ = C1246210iQS.LIZ(null);
        timonEntityLIZ.LIZ(C833190Wfa.class, new C833190Wfa(str, method, parcel));
        if (!LIZ(timonEntityLIZ)) {
            return null;
        }
        C1245840iPr c1245840iPr = LIZIZ;
        c1245840iPr.preInvoke(timonEntityLIZ);
        C0ITF c0itfLIZIZ = timonEntityLIZ.LIZIZ(C1246290iQa.class);
        if (!(c0itfLIZIZ instanceof C1246290iQa)) {
            c0itfLIZIZ = null;
        }
        TimonEntity timonEntityLIZ2 = C1246210iQS.LIZ(null);
        timonEntityLIZ2.LIZ(C833190Wfa.class, new C833190Wfa(str, method, parcel));
        if (!LIZ(timonEntityLIZ2)) {
            return null;
        }
        if (c0itfLIZIZ != null) {
            timonEntityLIZ2.LIZ(C1246290iQa.class, c0itfLIZIZ);
        }
        c1245840iPr.postInvoke(timonEntityLIZ2);
        return null;
    }

    public static void LIZJ(String str, Method method, Parcel parcel) throws JSONException {
        TimonEntity timonEntityLIZ = C1246210iQS.LIZ(null);
        timonEntityLIZ.LIZ(C833190Wfa.class, new C833190Wfa(str, method, parcel));
        if (!LIZ(timonEntityLIZ)) {
            return;
        }
        C1245820iPp c1245820iPp = LIZ;
        c1245820iPp.preInvoke(timonEntityLIZ);
        C0ITF c0itfLIZIZ = timonEntityLIZ.LIZIZ(C1246280iQZ.class);
        if (!(c0itfLIZIZ instanceof C1246280iQZ)) {
            c0itfLIZIZ = null;
        }
        TimonEntity timonEntityLIZ2 = C1246210iQS.LIZ(null);
        timonEntityLIZ2.LIZ(C833190Wfa.class, new C833190Wfa(str, method, parcel));
        if (!LIZ(timonEntityLIZ2)) {
            return;
        }
        if (c0itfLIZIZ != null) {
            timonEntityLIZ2.LIZ(C1246280iQZ.class, c0itfLIZIZ);
        }
        c1245820iPp.postInvoke(timonEntityLIZ);
    }
}
