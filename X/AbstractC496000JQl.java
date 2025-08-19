package X;

import android.util.ArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.WebViewManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.option.ext.WebEventCallback;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC496000JQl implements WebEventCallback {
    public C484670Iso LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final InterfaceC495850JPw LIZLLL;

    public abstract String LIZ();

    public abstract String LJ();

    public final String LJII() {
        return C496020JQn.LIZLLL(LJ()).LIZ().a;
    }

    public final void LIZJ(String str) {
        invokeHandler(LJFF(str));
    }

    public final String LJFF(String str) {
        C496020JQn c496020JQn = new C496020JQn(LJ(), "fail");
        c496020JQn.LIZJ = str;
        return c496020JQn.LIZ().a;
    }

    public final String LJI(Throwable th) {
        C496020JQn c496020JQn = new C496020JQn(LJ(), "fail");
        c496020JQn.LIZJ = C0JON.LIZIZ(th);
        return c496020JQn.LIZ().a;
    }

    public final String LJIIIIZZ(JSONObject jSONObject) {
        C496020JQn c496020JQnLIZLLL = C496020JQn.LIZLLL(LJ());
        c496020JQnLIZLLL.LIZLLL = jSONObject;
        return c496020JQnLIZLLL.LIZ().a;
    }

    @Override // com.tt.option.ext.WebEventCallback
    public final JSONObject buildErrorMsg(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, LIZIZ(LJ(), str));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.opt1.ext2.web88", "buerms", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    @Override // com.tt.option.ext.WebEventCallback
    public final void invokeHandler(String str) {
        if (this.LIZLLL != null) {
            ((WebViewManager) this.LIZ.getService(WebViewManager.class)).invokeHandler(this.LIZLLL.getWebViewId(), this.LIZJ, str);
        }
    }

    public final void LIZLLL(String str) throws JSONException {
        C477550IhK c477550IhK = new C477550IhK();
        C477550IhK c477550IhK2 = new C477550IhK();
        ((ArrayMap) c477550IhK2.LIZIZ).put("errCode", 1003);
        ((ArrayMap) c477550IhK2.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        ((ArrayMap) c477550IhK.LIZIZ).put("data", c477550IhK2.LIZ());
        JSONObject jSONObjectLIZ = c477550IhK.LIZ();
        C496020JQn c496020JQn = new C496020JQn(LJ(), "fail");
        c496020JQn.LIZLLL = jSONObjectLIZ;
        invokeHandler(c496020JQn.LIZ().a);
    }

    public final String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public AbstractC496000JQl(InterfaceC495850JPw interfaceC495850JPw, String str, int i) {
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = interfaceC495850JPw;
    }
}
