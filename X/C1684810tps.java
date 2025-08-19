package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.lynx.webview.glue.TTWebViewPluginFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchWebMovieSiteUseNAPlayer;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684810tps implements TTWebViewPluginFactory {
    public final FragmentActivity LIZ;
    public C1684790tpq LIZIZ;
    public C2217731BkG LIZJ;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final String name() {
        return "ttmp";
    }

    public final void LIZ() {
        FragmentActivity fragmentActivity;
        FrameLayout frameLayout;
        C1684790tpq c1684790tpq = this.LIZIZ;
        if (c1684790tpq != null && SearchWebMovieSiteUseNAPlayer.LIZ() && (fragmentActivity = c1684790tpq.LIZIZ) != null && (frameLayout = c1684790tpq.LIZLLL) != null) {
            Intrinsics.checkNotNull(frameLayout);
            ViewGroup viewGroup = (ViewGroup) fragmentActivity.findViewById(R.id.cse);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, frameLayout);
            }
            VideoTranscodePlayer videoTranscodePlayer = c1684790tpq.LJ;
            if (videoTranscodePlayer != null) {
                videoTranscodePlayer.LJ();
            }
        }
        this.LIZIZ = null;
    }

    public C1684810tps(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final TTWebViewPlugin create(Object obj) {
        LIZ();
        C1684790tpq c1684790tpq = new C1684790tpq(this.LIZ, obj);
        c1684790tpq.LIZJ = this.LIZJ;
        this.LIZIZ = c1684790tpq;
        return c1684790tpq;
    }
}
