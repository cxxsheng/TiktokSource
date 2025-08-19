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
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Vhm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809070Vhm extends AbstractC1506330pC0 {
    public IBridgeMethod.Access a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "copy";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.a = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C809070Vhm(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = IBridgeMethod.Access.PRIVATE;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (params.has("args")) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(params, "args");
        } else {
            jSONObject = null;
        }
        if (jSONObject != null && jSONObject.has(MiPushMessage.KEY_CONTENT)) {
            String string = JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_CONTENT);
            Context context = getContext();
            if (!TextUtils.isEmpty(string) && context != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                    ClipData clipDataNewPlainText = ClipData.newPlainText(string, string);
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-jsb_write_clipboard");
                    if (clipboardManager != null && ClipboardEntry.Companion.hasPrimaryClip(clipboardManager, tokenCertWith)) {
                        TMClipboardSuiteAbWrapper.setPrimaryClip(clipboardManager, tokenCertWith, clipDataNewPlainText);
                        iReturn.onSuccess(O.C("copy content=", string));
                        return;
                    } else {
                        iReturn.onFailed(0, "clip board manager not found");
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.cop7", "h", "java/lang/Exception", ProfileManager.VERSION);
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
