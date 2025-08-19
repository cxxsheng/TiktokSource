package X;

import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0iKJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242400iKJ {
    public static final C1242410iKK LIZ;
    public static final C1242410iKK LIZIZ;
    public static final C1242430iKM LIZJ;
    public static final C1244010iMu LIZLLL;
    public static final C1244010iMu LJ;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0iKL, X.0iKM] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0iKK] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0iKK, X.0iKL] */
    static {
        ?? r4 = new AbstractC1242420iKL() { // from class: X.0iKK
            @Override // X.AbstractC1242420iKL
            public final String LIZLLL(Cert cert) {
                return cert.certToken();
            }
        };
        LIZ = r4;
        ?? r3 = new AbstractC1242420iKL() { // from class: X.0iKK
            @Override // X.AbstractC1242420iKL
            public final String LIZLLL(Cert cert) {
                return cert.certToken();
            }
        };
        LIZIZ = r3;
        ?? r2 = new AbstractC1242420iKL() { // from class: X.0iKM
            @Override // X.AbstractC1242420iKL
            public final String LIZLLL(Cert cert) {
                return cert.authKey();
            }
        };
        LIZJ = r2;
        Map<String, Class<? extends AbstractC1244110iN4>> map = C1244080iN1.LIZ;
        LIZLLL = new C1244010iMu(r3, r2);
        LJ = new C1244010iMu(r3, r4);
    }

    public static void LIZ(JSONObject jSONObject) {
        Object objCreateFailure;
        try {
            jSONObject.optString("limitVersion");
            jSONObject.optString("maxAppVersion");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("certToLimit");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("limitToCondition");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("conditions");
            C1242410iKK c1242410iKK = LIZIZ;
            c1242410iKK.LIZ = jSONObjectOptJSONObject;
            c1242410iKK.LIZIZ = jSONObjectOptJSONObject2;
            c1242410iKK.LIZJ = jSONObjectOptJSONObject3;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.che.condition.con1.aut.CertAuthConfigCenter", "sedylimcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
    }

    public static void LIZIZ(JSONObject jSONObject) {
        Object objCreateFailure;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Iterator<String> itKeys;
        String strOptString;
        try {
            jSONObject.optString("version");
            jSONObject.optString("maxAppVersion");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limit");
            if (jSONObjectOptJSONObject3 != null) {
                jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("limitToCondition");
            } else {
                jSONObjectOptJSONObject = null;
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("limit");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("conditions");
            } else {
                jSONObjectOptJSONObject2 = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("authMap");
            if (jSONObjectOptJSONObject5 != null && (itKeys = jSONObjectOptJSONObject5.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(next);
                    if (jSONObjectOptJSONObject6 != null) {
                        strOptString = jSONObjectOptJSONObject6.optString("limitId");
                    } else {
                        strOptString = null;
                    }
                    jSONObject2.put(next, strOptString);
                }
            }
            C1242430iKM c1242430iKM = LIZJ;
            c1242430iKM.LIZ = jSONObject2;
            c1242430iKM.LIZIZ = jSONObjectOptJSONObject;
            c1242430iKM.LIZJ = jSONObjectOptJSONObject2;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.che.condition.con1.aut.CertAuthConfigCenter", "setLocalAuthConfig", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
    }
}
