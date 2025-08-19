package X;

import android.webkit.WebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.search.model.TranscodeExtra;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217561Bjz {
    public final WebView LIZ;

    public C2217561Bjz(WebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }

    public final void LIZIZ(boolean z) {
        C2218071Bko.LIZ(this.LIZ, "window.__use_novel_transcoding_signal__=1");
        if (z) {
            C2218071Bko.LIZ(this.LIZ, "window.isNovelTranscoding=1");
        } else {
            C2218071Bko.LIZ(this.LIZ, "window.isNovelTranscoding=0");
        }
        C2218071Bko.LIZ(this.LIZ, "window.__is_pre_transcoding__=0");
    }

    public final void LIZ(C2217191BjO c2217191BjO) {
        WebView webView = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.douyinNovelCurrentContent=");
        sb.append(c2217191BjO);
        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
        Lazy lazy = TranscodeLog.LIZ;
        if (TranscodeLog.LIZ()) {
            C2218071Bko.LIZ(this.LIZ, "console.log('currentContent:');console.log(window.douyinNovelCurrentContent)");
        }
    }

    public final void LIZJ(TranscodeExtra transcodeExtra) {
        WebView webView = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.transcodingExtra=");
        sb.append(transcodeExtra);
        C2218071Bko.LIZ(webView, StringBuilderCache.release(sb));
        Lazy lazy = TranscodeLog.LIZ;
        if (TranscodeLog.LIZ()) {
            C2218071Bko.LIZ(this.LIZ, "console.log('transcodingExtra:');console.log(window.transcodingExtra)");
        }
    }
}
