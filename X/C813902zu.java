package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C813902zu {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C813902zu)) {
            return false;
        }
        C813902zu c813902zu = (C813902zu) obj;
        return Intrinsics.areEqual(this.LIZ, c813902zu.LIZ) && this.LIZIZ == c813902zu.LIZIZ && Intrinsics.areEqual(this.LIZJ, c813902zu.LIZJ) && this.LIZLLL == c813902zu.LIZLLL;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryPlayCompletedParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", wrappedAwemeId=");
        sb.append(this.LIZJ);
        sb.append(", playNext=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C813902zu(int i, Aweme aweme, String str, boolean z) {
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = z;
    }
}
