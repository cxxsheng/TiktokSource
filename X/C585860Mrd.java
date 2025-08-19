package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Mrd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585860Mrd implements InterfaceC585870Mre {
    public static Long LIZJ;
    public static final C585860Mrd LIZ = new C585860Mrd();
    public static final JSONObject LIZIZ = new JSONObject();
    public static String LIZLLL = "";

    public static Pair LIZ() {
        try {
            return TuplesKt.to(new JSONObject(LIZIZ.optString("user_behavior")), LIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.pit4", "piusbeh", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public final void LIZIZ(String behavior) throws JSONException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        String str = "";
        if (behavior.length() > 0) {
            JSONObject jSONObject = LIZIZ;
            jSONObject.put("user_behavior", behavior);
            try {
                if (jSONObject.length() <= 0) {
                    objCreateFailure = "";
                } else {
                    objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.pit4", "ubeh", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str2 = (String) objCreateFailure;
            if (str2 != null) {
                str = str2;
            }
            LIZLLL = str;
            LIZJ = Long.valueOf(System.currentTimeMillis());
        }
    }
}
