package X;

import android.os.Bundle;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayerScene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684780tpp extends TTWebViewPlugin {
    public final FragmentActivity LIZIZ;
    public final FrameLayout LIZJ;
    public final VideoTranscodePlayer LIZLLL;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final Object get(String str) {
        return this.LIZLLL.LIZIZ(str);
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final boolean execute(String str, Bundle bundle) {
        return this.LIZLLL.LIZ(bundle, str, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1684780tpp(Object obj, FragmentActivity activity, WebView webView, String str, JSONObject jSONObject, C2218001Bkh costParams) {
        super(obj);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(costParams, "costParams");
        this.LIZIZ = activity;
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.LIZJ = frameLayout;
        VideoTranscodePlayer videoTranscodePlayer = new VideoTranscodePlayer(activity, frameLayout, new C1684750tpm(VideoTranscodePlayerScene.TRANSCODE_PAGE, webView, str, jSONObject, costParams, 2));
        this.LIZLLL = videoTranscodePlayer;
        C1148470fso.LIZ(activity, frameLayout, false);
        videoTranscodePlayer.LIZLLL();
    }
}
