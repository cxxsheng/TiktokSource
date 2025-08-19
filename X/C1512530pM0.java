package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pM0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512530pM0 extends BaseBridgeMethod {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getAnchorInfo";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1512530pM0(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
    }

    @Override // com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod
    public final void handle(JSONObject params, BaseBridgeMethod.IReturn iReturn) throws JSONException {
        JSONObject jSONObject;
        String strOptString;
        String id;
        String logExtra;
        Object objCreateFailure;
        String extra;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Aweme aweme = (Aweme) getContextProviderFactory().provideInstance(Aweme.class);
        if (aweme != null && aweme.getAnchorInfo() != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("call_scene", 4);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                jSONObject2.put("ad_id", awemeRawAdLIZIZ.getAdId());
                jSONObject2.put("aweme_creative_id", awemeRawAdLIZIZ.getCreativeId());
                jSONObject2.put("is_ad", true);
                jSONObject2.put("isAds", true);
            }
            String groupIdForMob = aweme.getGroupIdForMob();
            if (groupIdForMob != null) {
                jSONObject2.put("group_id", groupIdForMob);
            }
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            String strOptString2 = null;
            if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
                try {
                    objCreateFailure2 = new JSONObject(extra);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.anc2.br.get25", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                jSONObject = (JSONObject) objCreateFailure2;
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                strOptString = jSONObject.optString("compliance_data");
                strOptString2 = jSONObject.optString("download_url");
            } else {
                strOptString = null;
            }
            Object obj = "";
            if (anchorInfo != null && (logExtra = anchorInfo.getLogExtra()) != null) {
                try {
                    objCreateFailure = JSONObjectProtectorUtils.getString(new JSONObject(logExtra), "anchor_type");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.anc2.br.get25", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = "";
                } else if (objCreateFailure != null) {
                }
                obj = objCreateFailure;
            }
            jSONObject2.put("anchor_type", obj);
            jSONObject2.put("bundle_non_ad_download_url", strOptString2);
            jSONObject2.put("compliance_data", strOptString);
            if (anchorInfo != null && (id = anchorInfo.getId()) != null) {
                jSONObject2.put("bundle_biz_id", id);
            }
            iReturn.onSuccess(jSONObject2);
            return;
        }
        iReturn.onFailed(-1, "anchor info is null");
    }
}
