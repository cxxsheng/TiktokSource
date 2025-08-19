package X;

import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.WebViewManager;
import java.io.IOException;
import org.json.JSONException;

/* renamed from: X.0JPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495820JPt implements C0JQ0 {
    public final /* synthetic */ C495790JPq LIZ;

    public C495820JPt(C495790JPq c495790JPq) {
        this.LIZ = c495790JPq;
    }

    public final void LIZ(String str, String str2) throws JSONException, IOException {
        if (this.LIZ.d == null) {
            return;
        }
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("embedId", Integer.valueOf(this.LIZ.getWebViewId()));
        ((ArrayMap) c477550IhK.LIZIZ).put("src", str);
        ((WebViewManager) this.LIZ.k.getService(WebViewManager.class)).publish(this.LIZ.d.getWebViewId(), str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c477550IhK.LIZ()));
    }
}
