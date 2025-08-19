package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.FileUtil;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.media.IUploadFileAbility;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KSC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KSC extends ECBaseBridgeMethod {
    public ECBaseBridgeMethod.IReturn a;
    public boolean p;
    public C0KSD q;
    public IUploadFileAbility r;
    public List<String> b = new ArrayList();
    public List<String> c = new ArrayList();
    public int d = CameraPositionSearchWaitTime.DEFAULT;
    public int e = 2048000;
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f1626m = "";
    public String n = "";
    public String o = "";
    public final String s = "ecUploadFile";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.s;
    }

    /* JADX WARN: Type inference failed for: r0v52, types: [X.0KSD] */
    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (this.q == null) {
            this.q = new IECSendJsEventCallBack() { // from class: X.0KSD
                @Override // com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack
                public final void sendJsEvent(String name, JSONObject params2) {
                    String strOptString2;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(params2, "params");
                    this.LIZ.sendEvent(name, params2);
                    C0KSC c0ksc = this.LIZ;
                    c0ksc.getClass();
                    try {
                        if (c0ksc.p && Intrinsics.areEqual(name, "ecUploadFileStatus") && params2.optInt("code") == 1 && (strOptString2 = params2.optJSONObject("data").optString("tempFilePath")) != null && !StringsKt__StringsKt.isBlank(strOptString2)) {
                            FileUtil.INSTANCE.delete(strOptString2);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.hy.bri.ecu2", "deltem1vifil3", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            };
        }
        C0KSD c0ksd = this.q;
        if (c0ksd != null) {
            this.r = ECBaseHostService.INSTANCE.getUploadFileAbility(c0ksd);
        }
        this.a = iReturn;
        this.b = new ArrayList();
        this.c = new ArrayList();
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("tempFiles");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    if (jSONObject != null) {
                        String strOptString2 = jSONObject.optString("mediaType", "");
                        if (Intrinsics.areEqual(strOptString2, "image")) {
                            String strOptString3 = jSONObject.optString("tempFilePath", "");
                            if (strOptString3 != null && strOptString3.length() != 0 && strOptString3 != null) {
                                ((ArrayList) this.b).add(strOptString3);
                            }
                        } else if (Intrinsics.areEqual(strOptString2, UGCMonitor.TYPE_VIDEO) && (strOptString = jSONObject.optString("tempFilePath", "")) != null && strOptString.length() != 0 && strOptString != null) {
                            ((ArrayList) this.c).add(strOptString);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.ecu2", "h", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        this.d = params.optInt("maxImageSize", CameraPositionSearchWaitTime.DEFAULT);
        this.e = params.optInt("bitrate", 2048000);
        String strOptString4 = params.optString("videoDomain", "");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        this.f = strOptString4;
        String strOptString5 = params.optString("videoAK", "");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        this.g = strOptString5;
        String strOptString6 = params.optString("videoSK", "");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        this.h = strOptString6;
        String strOptString7 = params.optString("videoToken", "");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        this.i = strOptString7;
        String strOptString8 = params.optString("spaceName", "");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        this.j = strOptString8;
        String strOptString9 = params.optString("imageDomain", "");
        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
        this.k = strOptString9;
        String strOptString10 = params.optString("imageAK", "");
        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
        this.l = strOptString10;
        String strOptString11 = params.optString("imageSK", "");
        Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
        this.f1626m = strOptString11;
        String strOptString12 = params.optString("imageToken", "");
        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
        this.n = strOptString12;
        String strOptString13 = params.optString("serviceID", "");
        Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
        this.o = strOptString13;
        this.p = params.optBoolean("deleteTempVideoFiles", false);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("code", 1);
            jSONObject3.put("data", jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.hy.bri.ecu2", "sensures", "org/json/JSONException", ProfileManager.VERSION);
        }
        ECBaseBridgeMethod.IReturn iReturn2 = this.a;
        if (iReturn2 != null) {
            iReturn2.onRawSuccess(jSONObject3);
        }
        IUploadFileAbility iUploadFileAbility = this.r;
        if (iUploadFileAbility != null) {
            iUploadFileAbility.uploadImage(this.l, this.f1626m, this.n, this.o, this.k, this.b, this.d);
        }
        IUploadFileAbility iUploadFileAbility2 = this.r;
        if (iUploadFileAbility2 != null) {
            iUploadFileAbility2.uploadVideo(this.g, this.h, this.i, this.j, this.f, this.c, this.e);
        }
    }
}
