package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IhX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477680IhX {
    public final ConcurrentHashMap<String, HashMap<String, C477710Iha>> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, HashMap<String, C477710Iha>> LIZIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C477710Iha rule, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(rule, "rule");
        for (Object obj : rule.LJFF) {
            this.LIZIZ.putIfAbsent(obj, new HashMap());
            HashMap<String, C477710Iha> map = this.LIZIZ.get(obj);
            if (map != null) {
                map.put(rule.LIZ, rule);
            }
        }
        if (z) {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("regulus_preview_rules", 1);
            String str = rule.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", rule.LIZ);
            jSONObject.put("name", rule.LIZIZ);
            jSONObject.put("version", rule.LIZJ);
            jSONObject.put("md5", rule.LJ);
            jSONObject.put("src", new JSONArray((Collection) rule.LIZLLL));
            jSONObject.put("load_time", new JSONArray((Collection) rule.LJFF));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
