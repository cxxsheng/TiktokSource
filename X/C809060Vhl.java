package X;

import O.O;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.0Vhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809060Vhl extends BaseCommonJavaMethod {
    public final WeakReference<Context> a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C809060Vhl(WeakReference weakReference, IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = weakReference;
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        JSONObject jSONObject2;
        if (jSONObject.has("args")) {
            jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "args");
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null && jSONObject2.has(MiPushMessage.KEY_CONTENT)) {
            String string = JSONObjectProtectorUtils.getString(jSONObject2, MiPushMessage.KEY_CONTENT);
            Context context = this.a.get();
            if (!TextUtils.isEmpty(string) && context != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                    ClipData clipDataNewPlainText = ClipData.newPlainText(string, string);
                    TokenCert tokenCertWith = TokenCert.with("bpea-crossplatform_jsb_write_clipboard");
                    if (clipboardManager != null) {
                        ClipboardEntry.setPrimaryClip(clipboardManager, clipDataNewPlainText, tokenCertWith);
                        iReturn.onSuccess(O.C("copy content=", string));
                        return;
                    } else {
                        iReturn.onFailed(0, "clip board manager not found");
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.cop5", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    iReturn.onFailed(0, e.getMessage());
                    return;
                }
            }
            iReturn.onFailed(0, "illegal args");
            return;
        }
        iReturn.onFailed(0, "illegal args");
    }
}
