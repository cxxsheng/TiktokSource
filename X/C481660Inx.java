package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.Event;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Inx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481660Inx {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZIZ(String str) {
        Object objCreateFailure;
        try {
            if (str == null) {
                str = "{}";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.mou.mou1", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public static void LIZ(BdpAppContext appContext, String str, final BdpShowModalCallback bdpShowModalCallback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity != null) {
            BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.setParams(null);
            builder.setTitle(ResUtils.getString(R.string.__res_0x7f115abe));
            String strOptString = LIZIZ(str).optString("unmount_reason");
            String str2 = "";
            if (strOptString == null) {
                strOptString = "";
            }
            builder.setContent(strOptString);
            builder.showCancel(false);
            builder.setCancelText(null);
            builder.setCancelColor(null);
            builder.setConfirmText(ResUtils.getString(R.string.bdpapp_m_micro_apk_confirm));
            builder.setConfirmColor("-65536");
            bdpHostBaseUIService.showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: X.0Iny
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final void onCancelClick() {
                    BdpShowModalCallback bdpShowModalCallback2 = bdpShowModalCallback;
                    if (bdpShowModalCallback2 != null) {
                        bdpShowModalCallback2.onCancelClick();
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final void onConfirmClick() {
                    BdpShowModalCallback bdpShowModalCallback2 = bdpShowModalCallback;
                    if (bdpShowModalCallback2 != null) {
                        bdpShowModalCallback2.onConfirmClick();
                    }
                }
            });
            SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
            String strOptString2 = LIZIZ(str).optString("tag_info");
            if (strOptString2 != null) {
                str2 = strOptString2;
            }
            String appId = appContext.getAppInfo().getAppId();
            Event.Builder builder2 = Event.builder("mp_bind_failure_push_show", appContext, schemeInfo, null);
            builder2.lazyParamsBuilder(new C481680Inz(appId, str2, "live"));
            builder2.flush();
        }
    }
}
