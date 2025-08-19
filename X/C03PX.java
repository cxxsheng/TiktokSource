package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.03PX, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PX extends C880503Pk {
    public static final C03PX LIZ = new C03PX();
    public static final Keva LIZIZ = Keva.getRepo("fanta_feed_ua_statistic");
    public static final JSONObject LIZJ = new JSONObject();
    public static JSONObject LIZLLL = new JSONObject();
    public static final Map<String, C03PY> LJ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    static {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        List<String> list = C03PZ.LIZ;
        Iterator<Map.Entry<String, String>> it = C03PZ.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            LJ.put(it.next().getKey(), new C03PY());
        }
        List<String> list2 = C03PZ.LIZ;
        Iterator<T> it2 = C03PZ.LIZ.iterator();
        while (it2.hasNext()) {
            LJ.put(it2.next(), new C03PY());
        }
        List<String> list3 = C03PZ.LIZ;
        for (Map.Entry<String, String> entry : C03PZ.LIZIZ.entrySet()) {
            int i = LIZIZ.getInt(entry.getValue(), -1);
            if (i > 0 && (jSONObject2 = LIZLLL) != null) {
                jSONObject2.put(entry.getValue(), i);
            }
        }
        List<String> list4 = C03PZ.LIZ;
        for (String str : C03PZ.LIZ) {
            int i2 = LIZIZ.getInt(str, -1);
            if (i2 > 0 && (jSONObject = LIZLLL) != null) {
                jSONObject.put(str, i2);
            }
        }
        LIZIZ.clear();
    }

    public static void LJFF(String eventName, String tab, String aid) {
        C03PY c03py;
        Integer num;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (Intrinsics.areEqual(tab, "homepage_hot") && (c03py = (C03PY) ((LinkedHashMap) LJ).get(eventName)) != null && (num = c03py.LIZIZ.get(aid)) != null) {
            c03py.LIZIZ.put(aid, Integer.valueOf(num.intValue() + 1));
            c03py.LIZ++;
        }
    }

    @Override // X.C03I9
    public final void LJ(String tab, Aweme aweme, String str) {
        String aid;
        int iIntValue;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!Intrinsics.areEqual(tab, "homepage_hot") || (aid = aweme.getAid()) == null || StringsKt__StringsKt.isBlank(aid)) {
            return;
        }
        Iterator it = ((LinkedHashMap) LJ).entrySet().iterator();
        while (it.hasNext()) {
            C03PY c03py = (C03PY) ((Map.Entry) it.next()).getValue();
            c03py.getClass();
            if (!c03py.LIZIZ.contains(aid)) {
                while (c03py.LIZJ.size() > C03PY.LIZLLL) {
                    String strPoll = c03py.LIZJ.poll();
                    if (strPoll != null) {
                        Integer numRemove = c03py.LIZIZ.remove(strPoll);
                        if (numRemove != null) {
                            iIntValue = numRemove.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        c03py.LIZ = Math.max(0, c03py.LIZ - iIntValue);
                    }
                }
                c03py.LIZJ.addLast(aid);
                c03py.LIZIZ.put(aid, 0);
            }
        }
    }
}
