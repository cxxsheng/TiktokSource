package X;

import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.135C, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135C {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public Map<String, Integer> LIZ = new LinkedHashMap();
    public Map<Integer, Integer> LIZIZ = new LinkedHashMap();
    public Map<String, Integer> LIZJ = new LinkedHashMap();
    public Map<Integer, Integer> LIZLLL = new LinkedHashMap();
    public String LJ = GeckoXAdapter.INVALID_BUCKET_ID;
    public final List<Object> LJFF = new ArrayList();
    public final List<Object> LJI = new ArrayList();
    public String LJII = GeckoXAdapter.INVALID_BUCKET_ID;
    public String LJIIIIZZ = GeckoXAdapter.INVALID_BUCKET_ID;
    public Map<Integer, Integer> LJIIIZ = new LinkedHashMap();
    public final Map<Integer, Float> LJIIJ = new LinkedHashMap();
    public final Map<Integer, Float> LJIIJJI = new LinkedHashMap();
    public final Map<Integer, Float> LJIIL = new LinkedHashMap();
    public final ArrayList<String> LJIILIIL = CollectionsKt__CollectionsKt.arrayListOf("3", "4", "6");

    public final Map<String, Integer> LIZ() {
        String str;
        if (!Intrinsics.areEqual(this.LJII, GeckoXAdapter.INVALID_BUCKET_ID)) {
            str = this.LJII;
        } else if (!Intrinsics.areEqual(this.LJ, GeckoXAdapter.INVALID_BUCKET_ID)) {
            str = this.LJ;
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (!Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!Intrinsics.areEqual(this.LJ, "3") && Intrinsics.areEqual(this.LJ, "6")) {
                linkedHashMap.put("newMessage", 3);
                linkedHashMap.put("frequentBrowse", 6);
                linkedHashMap.put("videoRecommend", 4);
            }
            boolean z = C20011013Bh.LIZ;
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    public final String LIZIZ() throws JSONException {
        if (!((ArrayList) this.LJFF).isEmpty() && !((ArrayList) this.LJI).isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click", GsonProtectorUtils.toJson(new Gson(), this.LJFF));
            jSONObject.put("conversionRate", GsonProtectorUtils.toJson(new Gson(), this.LJI));
            ((ArrayList) this.LJFF).clear();
            ((ArrayList) this.LJI).clear();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return "";
    }

    public static int LIZJ(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.get(11);
    }
}
