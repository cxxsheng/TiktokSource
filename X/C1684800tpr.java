package X;

import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.lynx.webview.glue.TTWebViewPluginFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684800tpr implements TTWebViewPluginFactory {
    public final FragmentActivity LIZ;
    public final WebView LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final C2218001Bkh LJ;
    public C1684780tpp LJFF;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final String name() {
        return "ttmp";
    }

    public final void LIZ() throws JSONException {
        C1684780tpp c1684780tpp = this.LJFF;
        if (c1684780tpp != null) {
            FragmentActivity activity = c1684780tpp.LIZIZ;
            FrameLayout videoContainer = c1684780tpp.LIZJ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.cse);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, videoContainer);
            }
            c1684780tpp.LIZLLL.LJ();
        }
        this.LJFF = null;
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final TTWebViewPlugin create(Object obj) throws JSONException {
        LIZ();
        C1684780tpp c1684780tpp = new C1684780tpp(obj, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
        this.LJFF = c1684780tpp;
        return c1684780tpp;
    }

    public C1684800tpr(SearchSynthesisBulletActivity activity, WebView webView, String transcodeData, JSONObject jSONObject, C2218001Bkh costParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(transcodeData, "transcodeData");
        Intrinsics.checkNotNullParameter(costParams, "costParams");
        this.LIZ = activity;
        this.LIZIZ = webView;
        this.LIZJ = transcodeData;
        this.LIZLLL = jSONObject;
        this.LJ = costParams;
    }
}
