package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.security.ISensitiveConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JOR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JOR implements ISensitiveConfig {
    public static final /* synthetic */ int LJIIJ = 0;
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public Long LJFF;
    public String LJI;
    public JSONObject LJII;
    public final ConcurrentHashMap<String, ArrayList<String>> LJIIIIZZ;
    public final CopyOnWriteArrayList<String> LJIIIZ;

    @Override // com.bytedance.bdp.app.miniapp.business.security.ISensitiveConfig
    public final String getConfigUserId() {
        return this.LIZIZ;
    }

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(toJSONObject());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "this.toJSONObject().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final String LIZIZ() {
        boolean z;
        String str;
        String str2;
        String str3 = this.LIZ;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = null;
        if (!z && (str2 = this.LJI) != null && !StringsKt__StringsKt.isBlank(str2)) {
            str = this.LJI;
        } else {
            str = null;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getValidEncryptedSalt: ");
        if (str != null) {
            boolValueOf = Boolean.valueOf(true ^ StringsKt__StringsKt.isBlank(str));
        }
        sb.append(boolValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("SensitiveManager", objArr);
        return str;
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.ISensitiveConfig
    public final JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("created_time_corpus", this.LJFF).put("salt_user", this.LIZ).put("corpus_user", this.LIZIZ).put("corpus_version", this.LIZLLL).put("corpus_md5", this.LJ).put("encrypted_salt", this.LJI).put("ad_txt_features", this.LJII);
        ConcurrentHashMap<String, ArrayList<String>> concurrentHashMap = this.LJIIIIZZ;
        Intrinsics.checkNotNull(concurrentHashMap, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        JSONObject jSONObjectPut2 = jSONObjectPut.put("corpus_map", new JSONObject(concurrentHashMap)).put("test_mp_list", new JSONArray((Collection) this.LJIIIZ));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "JSONObject()\n           …ONArray(testMiniAppList))");
        return jSONObjectPut2;
    }

    public final boolean LIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!this.LJIIIZ.contains("all") && !this.LJIIIZ.contains(appId)) {
            return false;
        }
        return true;
    }

    public final void LIZJ(String str, JSONObject jSONObject, C495390JOc c495390JOc, JSONObject jSONObject2, String str2, String str3) {
        C495380JOb c495380JOb;
        List<String> list;
        this.LIZIZ = str;
        if (jSONObject != null) {
            this.LJIIIIZZ.clear();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                ConcurrentHashMap<String, ArrayList<String>> concurrentHashMap = this.LJIIIIZZ;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                concurrentHashMap.put(key, JsonUtils.Companion.jsonArray2List(jSONObject.optJSONArray(key), true));
            }
        }
        if (c495390JOc != null && (c495380JOb = c495390JOc.LIZ) != null && (list = c495380JOb.LIZ) != null) {
            this.LJIIIZ.clear();
            this.LJIIIZ.addAll(list);
        }
        this.LJII = jSONObject2;
        if (str2 == null) {
            str2 = "";
        }
        this.LJ = str2;
        if (str3 == null) {
            str3 = "";
        }
        this.LIZLLL = str3;
        this.LJFF = Long.valueOf(System.currentTimeMillis());
    }

    public C0JOR(String str, String str2, String corpusVersion, String corpusMd5, Long l, String str3, JSONObject jSONObject, ConcurrentHashMap corpusMap, CopyOnWriteArrayList testMiniAppList, int i) {
        String currentCorpusVersion;
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            currentCorpusVersion = "";
        } else {
            currentCorpusVersion = null;
        }
        corpusVersion = (i & 8) != 0 ? "" : corpusVersion;
        corpusMd5 = (i & 16) != 0 ? "" : corpusMd5;
        l = (i & 32) != 0 ? null : l;
        str3 = (i & 64) != 0 ? null : str3;
        jSONObject = (i & 128) != 0 ? null : jSONObject;
        corpusMap = (i & 256) != 0 ? new ConcurrentHashMap() : corpusMap;
        testMiniAppList = (i & 512) != 0 ? new CopyOnWriteArrayList() : testMiniAppList;
        Intrinsics.checkNotNullParameter(currentCorpusVersion, "currentCorpusVersion");
        Intrinsics.checkNotNullParameter(corpusVersion, "corpusVersion");
        Intrinsics.checkNotNullParameter(corpusMd5, "corpusMd5");
        Intrinsics.checkNotNullParameter(corpusMap, "corpusMap");
        Intrinsics.checkNotNullParameter(testMiniAppList, "testMiniAppList");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = currentCorpusVersion;
        this.LIZLLL = corpusVersion;
        this.LJ = corpusMd5;
        this.LJFF = l;
        this.LJI = str3;
        this.LJII = jSONObject;
        this.LJIIIIZZ = corpusMap;
        this.LJIIIZ = testMiniAppList;
    }
}
