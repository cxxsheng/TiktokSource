package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ml.feature.portrait.user_profile.SmartUserProfileConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19945812uD extends C19968312xq {
    public static final /* synthetic */ int n = 0;
    public JSONObject l;

    /* renamed from: m, reason: collision with root package name */
    public SmartUserProfileConfig f4011m;

    public C19945812uD() {
        super("smart_user_profile");
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!C19945912uE.LIZIZ) {
            C19945912uE.LIZ = (SmartUserProfileConfig) ABManager.getInstance().getValueSafely(true, "smart_user_profile", 31744, SmartUserProfileConfig.class, null);
            C19945912uE.LIZIZ = true;
        }
        SmartUserProfileConfig smartUserProfileConfig = C19945912uE.LIZ;
        this.f4011m = smartUserProfileConfig;
        return smartUserProfileConfig;
    }

    @Override // X.C19968312xq
    public final void LJIILL(SmartInputData extInputs) {
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        JSONObject jSONObject = this.l;
        if (jSONObject != null) {
            extInputs.putFeature("extra_config", jSONObject);
        }
    }

    @Override // X.C19968312xq
    public final boolean LJIJ(SmartInputData extInputs) {
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        return super.LJIJ(extInputs);
    }

    @Override // X.C19968312xq
    public final void LJIIZILJ(SmartSceneConfig sceneConfig, String serviceName) {
        final JsonObject extraConfig;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        SmartUserProfileConfig smartUserProfileConfig = this.f4011m;
        if (smartUserProfileConfig != null && (extraConfig = smartUserProfileConfig.getExtraConfig()) != null) {
            C19946012uF.LIZ(new Runnable() { // from class: X.02Q3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    C19945812uD c19945812uD = this.a;
                    JsonObject jsonObject = extraConfig;
                    Intrinsics.checkNotNullParameter(jsonObject, "<this>");
                    try {
                        objCreateFailure = new JSONObject(new Gson().toJson((JsonElement) jsonObject));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.mannor_data.ut.NormalUtilsKt", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    c19945812uD.l = (JSONObject) objCreateFailure;
                }
            });
        }
    }

    @Override // X.C19968312xq
    public final void LJIILJJIL(SmartInputData extInputs, SmartOutputData smartOutputData) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        super.LJIILJJIL(extInputs, smartOutputData);
        if (smartOutputData != null && smartOutputData.success()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object extData = smartOutputData.getExtData("result");
            if ((extData instanceof JSONObject) && (jSONObject = (JSONObject) extData) != null) {
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Object objOpt = jSONObject.opt(key);
                    if (objOpt != null) {
                        C19908612oD c19908612oD = C19908712oE.LIZ;
                        Intrinsics.checkNotNull(key);
                        c19908612oD.getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                        c19908612oD.LJII(jCurrentTimeMillis, objOpt, key, true);
                    }
                }
            }
        }
    }
}
