package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069440dpL extends BaseCommonJavaMethod {
    public static AnchorInfo a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1069440dpL(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        Object objCreateFailure;
        String strOptString;
        AnchorInfo anchorInfo = a;
        if (anchorInfo == null) {
            if (iReturn != null) {
                iReturn.onFailed(-1, "anchor info is null");
                return;
            }
            return;
        }
        try {
            objCreateFailure = new JSONObject(anchorInfo.getExtra());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.anc2.br.get33", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strOptString2 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString("compliance_data");
            strOptString2 = jSONObject2.optString("download_url");
        } else {
            strOptString = null;
        }
        if (iReturn != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("bundle_non_ad_download_url", strOptString2);
            jSONObject3.put("compliance_data", strOptString);
            jSONObject3.put("bundle_biz_id", anchorInfo.getId());
            iReturn.onSuccess(jSONObject3);
        }
    }
}
