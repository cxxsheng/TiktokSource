package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.commercialize.utils.open.WechatOpenUtilsImpl;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12V7, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12V7 extends BaseCommonJavaMethod implements InterfaceC802730VUe {
    public String a;
    public String b;
    public BaseCommonJavaMethod.IReturn c;
    public int d;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C12V7(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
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
        LJIIIIZZ(i, i2, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        String strOptString;
        int iOptInt;
        this.c = iReturn;
        String strOptString2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("userName");
        } else {
            strOptString = null;
        }
        this.a = strOptString;
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        }
        this.b = strOptString2;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("miniprogramType");
        } else {
            iOptInt = 0;
        }
        this.d = iOptInt;
        Object[] objArr = {this.a, this.b, Integer.valueOf(iOptInt)};
        int i = 0;
        while (objArr[i] != null) {
            i++;
            if (i >= 3) {
                C802850VUq.LIZ = this;
                WechatOpenUtilsImpl.LJI().LIZ(getActContext(), this.d, this.a, this.b);
                return;
            }
        }
        LJIIIIZZ(0, -1, "", "");
    }

    public final void LJIIIIZZ(int i, int i2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        if (str != null) {
            jSONObject.put("data", str);
        }
        jSONObject.put("statusCode", i2);
        if (str2 != null) {
            jSONObject.put("statusString", str2);
        }
        BaseCommonJavaMethod.IReturn iReturn = this.c;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
        C802850VUq.LIZ = null;
    }
}
