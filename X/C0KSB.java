package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KSB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KSB extends ECBaseBridgeMethod implements IECActivityResultListener {
    public Fragment a;
    public IUploadMultiFileAbility c;
    public ECBaseBridgeMethod.IReturn d;
    public boolean e;
    public final C0DXW b = new IECSendJsEventCallBack() { // from class: X.0DXW
        @Override // com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack
        public final void sendJsEvent(String name, JSONObject params) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(params, "params");
            this.LIZ.sendEvent(name, params);
        }
    };
    public final String f = "ecUploadMultiFile";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.f;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final void release() {
        this.a = null;
        IUploadMultiFileAbility iUploadMultiFileAbility = this.c;
        if (iUploadMultiFileAbility != null) {
            iUploadMultiFileAbility.release();
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    public final void setFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("code", 1);
            jSONObject2.put("data", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.ecu3", "sensures", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ECBaseBridgeMethod.IReturn iReturn = this.d;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject2);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.d = iReturn;
        this.e = params.optBoolean("getExif", false);
        IUploadMultiFileAbility iECUploadMultiFileAbility = ECBaseHostService.INSTANCE.getIECUploadMultiFileAbility(this.b);
        this.c = iECUploadMultiFileAbility;
        Fragment fragment = this.a;
        if (fragment != null) {
            if (iECUploadMultiFileAbility != null) {
                iECUploadMultiFileAbility.setFragment(fragment);
            }
            IUploadMultiFileAbility iUploadMultiFileAbility = this.c;
            if (iUploadMultiFileAbility != null) {
                iUploadMultiFileAbility.invoke(params, iReturn);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x017b A[Catch: Exception -> 0x01af, TryCatch #0 {Exception -> 0x01af, blocks: (B:16:0x0026, B:18:0x003d, B:20:0x0047, B:21:0x004b, B:23:0x0051, B:25:0x0063, B:27:0x0067, B:29:0x006d, B:40:0x00a6, B:75:0x0191, B:76:0x0194, B:41:0x00a9, B:44:0x00ae, B:48:0x00c3, B:50:0x00d1, B:51:0x00d8, B:53:0x00dc, B:56:0x00e4, B:58:0x00ed, B:59:0x00fe, B:60:0x0117, B:62:0x011d, B:63:0x013f, B:64:0x0154, B:66:0x015a, B:67:0x0175, B:70:0x0180, B:69:0x017b, B:54:0x00df, B:77:0x0195, B:80:0x01a5, B:82:0x01ab, B:32:0x0089, B:36:0x0099, B:37:0x009d), top: B:89:0x001f, inners: #1 }] */
    @Override // com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r15, int r16, android.content.Intent r17) throws java.lang.IllegalAccessException, org.json.JSONException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0KSB.onActivityResult(int, int, android.content.Intent):void");
    }
}
