package X;

import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207639166w {
    public final Context LIZ;
    public final IDownloadService LIZIZ;
    public final AbsDownloadTask LIZJ;
    public final TokenCert LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207639166w)) {
            return false;
        }
        C207639166w c207639166w = (C207639166w) obj;
        return Intrinsics.areEqual(this.LIZ, c207639166w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c207639166w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207639166w.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c207639166w.LIZLLL) && this.LJ == c207639166w.LJ && Intrinsics.areEqual(this.LJFF, c207639166w.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        TokenCert tokenCert = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (tokenCert == null ? 0 : tokenCert.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListenerProviderParam(context=");
        sb.append(this.LIZ);
        sb.append(", downloadService=");
        sb.append(this.LIZIZ);
        sb.append(", task=");
        sb.append(this.LIZJ);
        sb.append(", cert=");
        sb.append(this.LIZLLL);
        sb.append(", isLive=");
        sb.append(this.LJ);
        sb.append(", imageUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C207639166w(Context context, IDownloadService downloadService, AbsDownloadTask task, TokenCert tokenCert, boolean z, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadService, "downloadService");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = context;
        this.LIZIZ = downloadService;
        this.LIZJ = task;
        this.LIZLLL = tokenCert;
        this.LJ = z;
        this.LJFF = str;
    }
}
