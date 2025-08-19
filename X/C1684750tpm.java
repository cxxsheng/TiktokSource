package X;

import android.webkit.WebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayerScene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684750tpm {
    public final VideoTranscodePlayerScene LIZ;
    public final boolean LIZIZ;
    public final WebView LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final C2218001Bkh LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1684750tpm)) {
            return false;
        }
        C1684750tpm c1684750tpm = (C1684750tpm) obj;
        return this.LIZ == c1684750tpm.LIZ && this.LIZIZ == c1684750tpm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1684750tpm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1684750tpm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1684750tpm.LJ) && Intrinsics.areEqual(this.LJFF, c1684750tpm.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        WebView webView = this.LIZJ;
        int iHashCode2 = (iHashCode + (webView == null ? 0 : webView.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        int iHashCode4 = (iHashCode3 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        C2218001Bkh c2218001Bkh = this.LJFF;
        return iHashCode4 + (c2218001Bkh != null ? c2218001Bkh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTranscodePlayerConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", useFullScreen=");
        sb.append(this.LIZIZ);
        sb.append(", webView=");
        sb.append(this.LIZJ);
        sb.append(", transcodeData=");
        sb.append(this.LIZLLL);
        sb.append(", mobParams=");
        sb.append(this.LJ);
        sb.append(", costParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1684750tpm(VideoTranscodePlayerScene scene, WebView webView, String str, JSONObject jSONObject, C2218001Bkh c2218001Bkh, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        webView = (i & 4) != 0 ? null : webView;
        str = (i & 8) != 0 ? null : str;
        jSONObject = (i & 16) != 0 ? null : jSONObject;
        c2218001Bkh = (i & 32) != 0 ? null : c2218001Bkh;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = z;
        this.LIZJ = webView;
        this.LIZLLL = str;
        this.LJ = jSONObject;
        this.LJFF = c2218001Bkh;
    }
}
