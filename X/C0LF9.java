package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LF9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LF9 {
    public final Uri LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public C0LFC LJ;
    public C0LFD LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("{uri=");
        sb.append(this.LIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZIZ);
        sb.append("， finalPath=");
        sb.append(this.LIZJ);
        sb.append(" originIndex=");
        sb.append(this.LIZLLL);
        sb.append(";videoInfo=");
        sb.append(this.LJ);
        sb.append(", photoInfo=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0LF9(int i, Uri uri, String mediaType, String finalPath) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(finalPath, "finalPath");
        this.LIZ = uri;
        this.LIZIZ = mediaType;
        this.LIZJ = finalPath;
        this.LIZLLL = i;
    }
}
