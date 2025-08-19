package X;

import O.O;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import org.json.JSONObject;

/* renamed from: X.1Bju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2217511Bju implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VideoTranscodeHelper a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public RunnableC2217511Bju(VideoTranscodeHelper videoTranscodeHelper, int i, String str, String str2) {
        this.a = videoTranscodeHelper;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        View viewRealView;
        WebView webView;
        IKitViewService kitView;
        Lazy lazy = TranscodeLog.LIZ;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = this.a.LIZJ;
        if (this.b == 1) {
            str = "服务端存储更新";
        } else {
            str = "实时转码更新";
        }
        TranscodeLog.LIZIZ(searchSynthesisBulletActivity, str, new DuxToastCenterLocation(0, 0));
        BulletContainerView bulletContainerView = this.a.LJIJJLI;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.evaluateJavascript(O.C("requestAnimationFrame(function() {window.__sj_receive_update_data(", this.c, ")})"), null);
        }
        JSONObject jSONObject = new JSONObject();
        int i = this.b;
        String str2 = this.d;
        VideoTranscodeHelper videoTranscodeHelper = this.a;
        jSONObject.put("data_type", i);
        jSONObject.put("page_type", str2);
        jSONObject.put("update_time", System.currentTimeMillis() - videoTranscodeHelper.LJIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_video_transcode_update_data", jSONObject, "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper", "com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper$openTranscodePageOrUpdateData$2", "run", "()V", "0");
    }
}
