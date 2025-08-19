package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commercialize.log.AdDebugLogException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19818112Zc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Map<String, Object> LJI;
    public final Map<String, Object> LJII;
    public JSONObject LJIIIIZZ;
    public boolean LJIIIZ;
    public List<String> LJIIJ;
    public JSONObject LJIIJJI;
    public String LJIIL;

    public final JSONObject LJI() {
        try {
            JSONObject jSONObject = this.LJIIJJI;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            Object objLJFF = LJFF("refer");
            if (objLJFF == null) {
                objLJFF = "";
            }
            jSONObject.put("track_refer", objLJFF);
            jSONObject.put("track_tag", this.LIZ);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.adb", "gtraext1d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return new JSONObject();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0146  */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19818112Zc.LJIIIZ():void");
    }

    public final void LJII(String str) {
        if (str.length() == 0) {
            return;
        }
        LIZLLL(str, "refer");
    }

    public final Object LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LJI).get(key);
        if (obj == null) {
            JSONObject jSONObject = this.LJIIIIZZ;
            if (jSONObject != null) {
                return jSONObject.opt(key);
            }
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Map map) {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                this.LJII.put(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Map map) {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                if (!this.LJII.containsKey(entry.getKey())) {
                    this.LJII.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(Map map) {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                this.LJI.put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Deprecated(message = "此方法用于旧业务逻辑适配，不要在新加埋点中使用")
    public final void LJIIJ(JSONObject jSONObject) throws JSONException {
        this.LJIIIIZZ = new JSONObject();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = this.LJIIIIZZ;
                    if (jSONObject2 != null) {
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                }
                Object objOpt = jSONObject.opt("ad_extra_data");
                if (objOpt instanceof JSONObject) {
                    Iterator<String> itKeys2 = ((JSONObject) objOpt).keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        LIZJ(((JSONObject) objOpt).opt(next2), next2);
                    }
                    return;
                }
                if (objOpt instanceof String) {
                    JSONObject jSONObject3 = new JSONObject((String) objOpt);
                    Iterator<String> itKeys3 = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                    while (itKeys3.hasNext()) {
                        String next3 = itKeys3.next();
                        LIZJ(jSONObject3.opt(next3), next3);
                    }
                    return;
                }
                if (objOpt instanceof Map) {
                    for (Map.Entry entry : ((Map) objOpt).entrySet()) {
                        LIZJ(entry.getValue(), String.valueOf(entry.getKey()));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adb", "seext1j", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(new AdDebugLogException(O.C("label = ", this.LIZIZ, ", tag = ", this.LIZ, ", err-msg is ", e.getMessage())));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(org.json.JSONObject r14) {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19818112Zc.LJIIIIZZ(org.json.JSONObject):void");
    }

    public final void LIZJ(Object obj, String str) {
        if (str != null && str.length() != 0 && obj != null) {
            if ((obj instanceof String) && ((CharSequence) obj).length() == 0) {
                return;
            }
            this.LJII.put(str, obj);
        }
    }

    public final void LIZLLL(Object obj, String str) {
        if (str != null && str.length() != 0 && obj != null) {
            if ((obj instanceof String) && ((CharSequence) obj).length() == 0) {
                return;
            }
            this.LJI.put(str, obj);
        }
    }

    public C19818112Zc(String tag, String label, String creativeId, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        this.LIZ = tag;
        this.LIZIZ = label;
        this.LIZJ = creativeId;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = z;
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
    }
}
