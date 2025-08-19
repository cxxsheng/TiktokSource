package X;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchWebMovieSiteUseNAPlayer;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeUseNativePlayer;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayerScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684790tpq extends TTWebViewPlugin {
    public final FragmentActivity LIZIZ;
    public C2217731BkG LIZJ;
    public FrameLayout LIZLLL;
    public VideoTranscodePlayer LJ;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final Object get(String str) {
        VideoTranscodePlayer videoTranscodePlayer = this.LJ;
        if (videoTranscodePlayer != null) {
            return videoTranscodePlayer.LIZIZ(str);
        }
        return null;
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final boolean execute(String str, Bundle bundle) {
        String string;
        if (Intrinsics.areEqual(str, "setDataSource") && bundle != null && (string = bundle.getString("url")) != null) {
            C2217731BkG c2217731BkG = this.LIZJ;
            if (c2217731BkG != null) {
                c2217731BkG.LIZIZ = string;
            }
            C2217731BkG c2217731BkG2 = this.LIZJ;
            if (c2217731BkG2 != null) {
                c2217731BkG2.LIZ(1);
            }
        }
        VideoTranscodePlayer videoTranscodePlayer = this.LJ;
        if (videoTranscodePlayer != null) {
            return videoTranscodePlayer.LIZ(bundle, str, true);
        }
        return false;
    }

    public C1684790tpq(FragmentActivity fragmentActivity, Object obj) {
        super(obj);
        this.LIZIZ = fragmentActivity;
        if (fragmentActivity != null && VideoTranscodeUseNativePlayer.LIZ() && SearchWebMovieSiteUseNAPlayer.LIZ()) {
            FrameLayout frameLayout = new FrameLayout(fragmentActivity);
            frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            frameLayout.setVisibility(4);
            this.LIZLLL = frameLayout;
            FrameLayout frameLayout2 = this.LIZLLL;
            Intrinsics.checkNotNull(frameLayout2);
            this.LJ = new VideoTranscodePlayer(fragmentActivity, frameLayout2, new C1684750tpm(VideoTranscodePlayerScene.ORIGIN_PAGE, null, null, null, null, 60));
            FrameLayout frameLayout3 = this.LIZLLL;
            Intrinsics.checkNotNull(frameLayout3);
            C1148470fso.LIZ(fragmentActivity, frameLayout3, true);
            VideoTranscodePlayer videoTranscodePlayer = this.LJ;
            if (videoTranscodePlayer != null) {
                videoTranscodePlayer.LIZLLL();
            }
        }
    }
}
