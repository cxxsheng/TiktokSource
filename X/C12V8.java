package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.aweme.commercialize.utils.open.WechatOpenUtilsImpl;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12V8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12V8 extends AbstractC1506330pC0 implements InterfaceC802730VUe {
    public String a;
    public String b;
    public int c;
    public InterfaceC537170KvI d;
    public final String e;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12V8(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.e = "launchWXMiniPro";
    }

    @Override // X.InterfaceC802730VUe
    public final void LJFF(Object resp) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(resp, "resp");
        WXLaunchMiniProgram.Resp resp2 = (WXLaunchMiniProgram.Resp) resp;
        String str = resp2.extMsg;
        int i2 = resp2.errCode;
        String str2 = resp2.errStr;
        if (i2 == 0) {
            i = 1;
        } else {
            i = 0;
        }
        LIZIZ(i, i2, str, str2);
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        C1548480qHz c1548480qHz;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.d = iReturn;
        this.a = params.optString("userName");
        this.b = params.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        int iOptInt = params.optInt("miniprogramType");
        this.c = iOptInt;
        Object[] objArr = {this.a, this.b, Integer.valueOf(iOptInt)};
        int i = 0;
        while (objArr[i] != null) {
            i++;
            if (i >= 3) {
                C802850VUq.LIZ = this;
                if (AdRouteOutCertExp.LIZ()) {
                    IBulletContainer kitContainerApi = getKitContainerApi();
                    C1548490qI0 c1548490qI0 = null;
                    if (kitContainerApi != null) {
                        c1548480qHz = (C1548480qHz) kitContainerApi.extraSchemaModelOfType(C1548480qHz.class);
                    } else {
                        c1548480qHz = null;
                    }
                    IBulletContainer kitContainerApi2 = getKitContainerApi();
                    if (kitContainerApi2 != null) {
                        c1548490qI0 = (C1548490qI0) kitContainerApi2.extraSchemaModelOfType(C1548490qI0.class);
                    }
                    WechatOpenUtilsImpl.LJI().LIZLLL(getContext(), this.a, this.b, this.c, c1548480qHz, c1548490qI0);
                    return;
                }
                WechatOpenUtilsImpl.LJI().LIZ(getContext(), this.c, this.a, this.b);
                return;
            }
        }
        LIZIZ(0, -1, "", "");
    }

    public final void LIZIZ(int i, int i2, String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            if (str != null) {
                jSONObject.put("data", str);
            }
            jSONObject.put("statusCode", i2);
            if (str2 != null) {
                jSONObject.put("statusString", str2);
            }
            InterfaceC537170KvI interfaceC537170KvI = this.d;
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onRawSuccess(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com2.wx", "senres", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C802850VUq.LIZ = null;
    }
}
