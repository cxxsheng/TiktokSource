package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695030R7y {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C695030R7y)) {
            return false;
        }
        C695030R7y c695030R7y = (C695030R7y) obj;
        return Intrinsics.areEqual(this.LIZ, c695030R7y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c695030R7y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c695030R7y.LIZJ) && this.LIZLLL == c695030R7y.LIZLLL;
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

    public C695030R7y(String videoPath, String audioPath, String metadata, int i) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.LIZ = videoPath;
        this.LIZIZ = audioPath;
        this.LIZJ = metadata;
        this.LIZLLL = i;
    }
}
