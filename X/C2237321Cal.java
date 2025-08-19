package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237321Cal {
    public static final AtomicLong LIZ = new AtomicLong();

    public static final JSONObject LIZ(List<C2237141CaT> events) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(events, "events");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(events, 10));
        for (C2237141CaT event : events) {
            Intrinsics.checkNotNullParameter(event, "event");
            C2237341Can traceMeta = event.LIZ;
            JSONObject jSONObject = event.LIZIZ;
            JSONObject jSONObject2 = event.LIZJ;
            JSONObject jSONObject3 = event.LIZLLL;
            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
            JSONObject jSONObject4 = new JSONObject();
            C403101ak.LIZ(jSONObject4, "event_type", traceMeta.LIZ);
            C403101ak.LIZ(jSONObject4, "business_type", traceMeta.LIZIZ);
            C403101ak.LIZ(jSONObject4, "trace_id", traceMeta.LIZJ);
            C403101ak.LIZ(jSONObject4, "log_id", traceMeta.LIZLLL);
            C403101ak.LIZ(jSONObject4, "product_id", traceMeta.LJ);
            C403101ak.LIZ(jSONObject4, "step", traceMeta.LJFF);
            C403101ak.LIZ(jSONObject4, "room_id", traceMeta.LJI);
            C403101ak.LIZ(jSONObject4, "anchor_id", traceMeta.LJII);
            C403101ak.LIZ(jSONObject4, "user_id", traceMeta.LJIIIIZZ);
            Integer num = traceMeta.LJIIIZ;
            JSONObject jSONObject5 = null;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            C403101ak.LIZ(jSONObject4, "err_code", string);
            C403101ak.LIZ(jSONObject4, "err_msg", traceMeta.LJIIJ);
            C403101ak.LIZ(jSONObject4, "index", traceMeta.LJIIJJI);
            C403101ak.LIZ(jSONObject4, "channel", AppContextManager.INSTANCE.getChannel());
            if (jSONObject3 != null && jSONObject3.opt("timestamp") != null) {
                C403101ak.LIZ(jSONObject4, "timestamp", Long.valueOf(jSONObject3.optLong("timestamp")));
            }
            C403101ak.LIZ(jSONObject4, "category", jSONObject);
            C403101ak.LIZ(jSONObject4, "metric", jSONObject2);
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
                    C403101ak.LIZ(jSONObject6, next, string2);
                }
                jSONObject5 = jSONObject6;
            }
            C403101ak.LIZ(jSONObject4, MiPushMessage.KEY_EXTRA, jSONObject5);
            arrayList.add(jSONObject4);
        }
        JSONObject jSONObject7 = new JSONObject();
        C403101ak.LIZ(jSONObject7, "timestamp", Long.valueOf(System.currentTimeMillis()));
        C403101ak.LIZ(jSONObject7, "seq_num", Long.valueOf(LIZ.getAndIncrement()));
        C403101ak.LIZ(jSONObject7, "data", arrayList);
        return jSONObject7;
    }
}
