package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.commercialize.depend.LiveAdDependImpl;
import com.ss.android.ugc.aweme.live_ad.depend.ILiveAdDepend;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508560pFb implements IJavaMethod {
    public C1508560pFb(WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        if (jsMsg == null) {
            return;
        }
        String str = jsMsg.func;
        if (Intrinsics.areEqual(str, "openAdLiveLandingPage")) {
            JSONObject jSONObject2 = jsMsg.params;
            ILiveAdDepend iLiveAdDependLIZLLL = LiveAdDependImpl.LIZLLL();
            Intrinsics.checkNotNull(jSONObject2);
            iLiveAdDependLIZLLL.LIZ(jSONObject2, jSONObject);
            return;
        }
        if (!Intrinsics.areEqual(str, "liveDownloadCardShowWidget")) {
            return;
        }
        EventBusWrapper.post(new C405810Fou(TextUtils.equals(ProfileManager.VERSION, jsMsg.params.optString("need_show"))));
    }
}
