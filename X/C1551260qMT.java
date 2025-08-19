package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0qMT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551260qMT {
    public boolean LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public final Set<String> LJFF;

    public C1551260qMT() {
        this.LIZ = true;
        this.LIZJ = 450;
        this.LJFF = new HashSet();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SccSettings{mEnableScc=");
        sb.append(this.LIZ);
        sb.append(", mEnablePrefetch=");
        sb.append(this.LIZIZ);
        sb.append(", mCsMaxWaitMs=");
        sb.append(this.LIZJ);
        sb.append(", mSeclinkScene='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mIsDebug=");
        sb.append(this.LJ);
        sb.append(", mDomainAllowSet=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1551260qMT(C1551260qMT c1551260qMT) {
        this.LIZ = c1551260qMT.LIZ;
        this.LIZIZ = c1551260qMT.LIZIZ;
        this.LIZJ = c1551260qMT.LIZJ;
        this.LIZLLL = c1551260qMT.LIZLLL;
        this.LJ = c1551260qMT.LJ;
        this.LJFF = new HashSet(c1551260qMT.LJFF);
    }

    public final C962110b2E LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = ((HashSet) this.LJFF).iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!str.equals(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(".");
                sb.append(str2);
                if (str.endsWith(StringBuilderCache.release(sb))) {
                }
            }
            return new C962110b2E(str2);
        }
        return null;
    }

    public static void LIZ(JsonObject jsonObject, C1551260qMT c1551260qMT) {
        boolean z;
        JsonArray asJsonArray;
        if (C1551150qMI.LIZLLL.LIZ && jsonObject != null && C02JL.LIZ(jsonObject, "scc_cs_enable", false)) {
            z = true;
        } else {
            z = false;
        }
        c1551260qMT.LIZ = z;
        if (!z) {
            return;
        }
        c1551260qMT.LJ = C02JL.LIZ(jsonObject, "scc_cs_is_debug", c1551260qMT.LJ);
        c1551260qMT.LIZIZ = C02JL.LIZ(jsonObject, "scc_cs_enable_prefetch", c1551260qMT.LIZIZ);
        int asInt = c1551260qMT.LIZJ;
        if (jsonObject != null && jsonObject.has("scc_cs_max_wait_time")) {
            JsonElement jsonElement = jsonObject.get("scc_cs_max_wait_time");
            if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
                asInt = jsonElement.getAsInt();
            }
        }
        if (asInt <= 0) {
            asInt = 450;
        }
        c1551260qMT.LIZJ = asInt;
        String asString = c1551260qMT.LIZLLL;
        if (jsonObject != null && jsonObject.has("scc_seclink_scene")) {
            JsonElement jsonElement2 = jsonObject.get("scc_seclink_scene");
            if (jsonElement2.isJsonPrimitive() && jsonElement2.getAsJsonPrimitive().isString()) {
                asString = jsonElement2.getAsString();
            }
        }
        c1551260qMT.LIZLLL = asString;
        if (jsonObject != null && jsonObject.has("scc_cs_allow_list")) {
            JsonElement jsonElement3 = jsonObject.get("scc_cs_allow_list");
            if (jsonElement3.isJsonArray() && jsonElement3.getAsJsonArray().isJsonArray() && (asJsonArray = jsonElement3.getAsJsonArray()) != null && asJsonArray.size() > 0) {
                HashSet hashSet = new HashSet();
                for (int i = 0; i < asJsonArray.size(); i++) {
                    JsonElement jsonElement4 = asJsonArray.get(i);
                    if (jsonElement4.isJsonPrimitive() && jsonElement4.getAsJsonPrimitive().isString()) {
                        hashSet.add(jsonElement4.getAsString());
                    }
                }
                c1551260qMT.LJFF.addAll(hashSet);
            }
        }
    }
}
