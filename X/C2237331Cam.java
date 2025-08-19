package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237331Cam {
    public static final AtomicLong LIZ = new AtomicLong();

    public static final JSONObject LIZ(List<C2237181CaX> events) {
        String string;
        String string2;
        String channel;
        Intrinsics.checkNotNullParameter(events, "events");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(events, 10));
        for (C2237181CaX event : events) {
            Intrinsics.checkNotNullParameter(event, "event");
            C2237351Cao traceMeta = event.LIZ;
            JSONObject jSONObject = event.LIZIZ;
            JSONObject jSONObject2 = event.LIZJ;
            JSONObject jSONObject3 = event.LIZLLL;
            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
            JSONObject jSONObject4 = new JSONObject();
            C460901k4.LIZ(jSONObject4, "event_type", traceMeta.LIZ);
            C460901k4.LIZ(jSONObject4, "business_type", traceMeta.LIZIZ);
            C460901k4.LIZ(jSONObject4, "trace_id", traceMeta.LIZJ);
            C460901k4.LIZ(jSONObject4, "log_id", traceMeta.LIZLLL);
            C460901k4.LIZ(jSONObject4, "product_id", traceMeta.LJ);
            C460901k4.LIZ(jSONObject4, "step", traceMeta.LJFF);
            C460901k4.LIZ(jSONObject4, "room_id", traceMeta.LJI);
            C460901k4.LIZ(jSONObject4, "anchor_id", traceMeta.LJII);
            C460901k4.LIZ(jSONObject4, "user_id", traceMeta.LJIIIIZZ);
            Integer num = traceMeta.LJIIIZ;
            JSONObject jSONObject5 = null;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            C460901k4.LIZ(jSONObject4, "err_code", string);
            C460901k4.LIZ(jSONObject4, "err_msg", traceMeta.LJIIJ);
            C460901k4.LIZ(jSONObject4, "index", traceMeta.LJIIJJI);
            IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext != null && (channel = iMiddleWareHostContext.getChannel()) != null) {
                C460901k4.LIZ(jSONObject4, "channel", channel);
            }
            if (jSONObject3 != null && jSONObject3.opt("timestamp") != null) {
                C460901k4.LIZ(jSONObject4, "timestamp", Long.valueOf(jSONObject3.optLong("timestamp")));
            }
            C460901k4.LIZ(jSONObject4, "category", jSONObject);
            C460901k4.LIZ(jSONObject4, "metric", jSONObject2);
            if (jSONObject3 != null) {
                JSONObject jSONObject6 = new JSONObject();
                Iterator<String> itKeys = jSONObject3.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    Object objOpt = jSONObject3.opt(next);
                    if (objOpt != null) {
                        string2 = objOpt.toString();
                    } else {
                        string2 = null;
                    }
                    C460901k4.LIZ(jSONObject6, next, string2);
                }
                jSONObject5 = jSONObject6;
            }
            C460901k4.LIZ(jSONObject4, MiPushMessage.KEY_EXTRA, jSONObject5);
            arrayList.add(jSONObject4);
        }
        JSONObject jSONObject7 = new JSONObject();
        C460901k4.LIZ(jSONObject7, "timestamp", Long.valueOf(System.currentTimeMillis()));
        C460901k4.LIZ(jSONObject7, "seq_num", Long.valueOf(LIZ.getAndIncrement()));
        C460901k4.LIZ(jSONObject7, "data", arrayList);
        return jSONObject7;
    }
}
