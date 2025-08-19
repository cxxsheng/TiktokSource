package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.external.AuthConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KSE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KSE extends AbstractC1506330pC0 {
    public InterfaceC537170KvI a;
    public List<String> b;
    public List<String> c;
    public int d;
    public int e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f1627m;
    public String n;
    public String o;
    public String p;
    public String q;
    public final String r;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.r;
    }

    public static void LIZIZ(JSONObject jSONObject) {
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("eventName", "ecUploadFileStatus");
        jSONObject2.put("data", jSONObject);
        iMainServiceCreateIMainServicebyMonsterPlugin.notifyRnAndH5(jSONObject2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0KSE(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = CameraPositionSearchWaitTime.DEFAULT;
        this.e = 2048000;
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f1627m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "ecUploadFile";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        this.a = iReturn;
        this.b = new ArrayList();
        this.c = new ArrayList();
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("tempFiles");
        ArrayList arrayList = null;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    if (jSONObject != null) {
                        String strOptString2 = jSONObject.optString("mediaType", "");
                        if (Intrinsics.areEqual(strOptString2, "image")) {
                            String strOptString3 = jSONObject.optString("tempFilePath", "");
                            if (strOptString3 != null && strOptString3.length() != 0) {
                                this.b.add(strOptString3);
                            }
                        } else if (Intrinsics.areEqual(strOptString2, UGCMonitor.TYPE_VIDEO) && (strOptString = jSONObject.optString("tempFilePath", "")) != null && strOptString.length() != 0) {
                            this.c.add(strOptString);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.js.ecu2", "h", "org/json/JSONException", ProfileManager.VERSION);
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
        this.f1627m = strOptString11;
        String strOptString12 = params.optString("imageToken", "");
        Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
        this.n = strOptString12;
        String strOptString13 = params.optString("serviceID", "");
        Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
        this.o = strOptString13;
        String strOptString14 = params.optString(Scene.SCENE_SERVICE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
        this.p = strOptString14;
        String strOptString15 = params.optString("task_id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
        this.q = strOptString15;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("code", 1);
            jSONObject3.put("data", jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hy.js.ecu2", "sensures", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        InterfaceC537170KvI interfaceC537170KvI = this.a;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject3);
        }
        AuthConfig authConfig = new AuthConfig(this.g, this.h, this.i, this.j, this.f);
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS94S1200000_12((String) it.next(), this, authConfig, 6));
        }
        AuthConfig authConfig2 = new AuthConfig(this.l, this.f1627m, this.n, this.o, this.k);
        if ((Intrinsics.areEqual(this.p, "voc") && this.q.length() > 0) || Intrinsics.areEqual(this.p, "voc_start")) {
            arrayList = new ArrayList();
        }
        AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS235S0300000_12(this, (C0KSE) authConfig2, (AuthConfig) arrayList, (List<Pair<String, String>>) 18));
    }
}
