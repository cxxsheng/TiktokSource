package X;

import android.content.Context;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0OFL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OFL {
    public final ExplainPlaybackViewModel LIZ;
    public final ExplainPlaybackVideoViewModel LIZIZ;

    public final void LIZ() {
        C620210OEe.LIZIZ("ExplainPlaybackSearchActions", "onPageSelected");
        ECSPService eCSPService = ECSPService.INSTANCE;
        if (!eCSPService.getBoolean("sp_first_enter_playback", false)) {
            Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
            if (applicationContext != null) {
                ECToast.INSTANCE.showToast(applicationContext, PluginResourcesKt.string(applicationContext, R.string.__res_0x7f1127b7), null);
            }
            eCSPService.setBoolean("sp_first_enter_playback", true);
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.LIZIZ;
        if (explainPlaybackVideoViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackVideoViewModel, C0OFA.LIZ);
        }
        ExplainPlaybackViewModel explainPlaybackViewModel = this.LIZ;
        if (explainPlaybackViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel, C620490OFg.LIZ);
        }
    }

    public C0OFL(ExplainPlaybackViewModel explainPlaybackViewModel, ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel) {
        this.LIZ = explainPlaybackViewModel;
        this.LIZIZ = explainPlaybackVideoViewModel;
    }
}
