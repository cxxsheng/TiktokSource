package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jHW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279110jHW extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1279110jHW() {
        super(null);
    }

    public final String LJIIIIZZ() {
        ClipboardManager clipboardManager;
        ClipData.Item itemAt;
        try {
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-shopping_fetch_tao_command");
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("clipboard");
            CharSequence text = null;
            if (systemService instanceof ClipboardManager) {
                clipboardManager = (ClipboardManager) systemService;
            } else {
                clipboardManager = null;
            }
            ClipData primaryClip = TMClipboardSuiteAbWrapper.getPrimaryClip(clipboardManager, tokenCertWith);
            if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null) {
                text = itemAt.getText();
            }
            if (text != null) {
                String string = text.toString();
                if (string != null) {
                    return string;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.com2.TaoCommandMethod", "getClipBoardAsString", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public C1279110jHW(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(MiPushCommandMessage.KEY_COMMAND, LJIIIIZZ());
        if (iReturn != null) {
            iReturn.onSuccess(jSONObject2);
        }
    }
}
