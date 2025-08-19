package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R80, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R80 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R80)) {
            return false;
        }
        C0R80 c0r80 = (C0R80) obj;
        return Intrinsics.areEqual(this.LIZ, c0r80.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0r80.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0r80.LIZJ) && this.LIZLLL == c0r80.LIZLLL;
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConcatFinishedEvent{videoPath='");
        sb.append(this.LIZ);
        sb.append("', audioPath='");
        sb.append(this.LIZIZ);
        sb.append("', statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", metadata= ");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0R80(String videoPath, String audioPath, String metadata, int i) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.LIZ = videoPath;
        this.LIZIZ = audioPath;
        this.LIZJ = metadata;
        this.LIZLLL = i;
    }
}
