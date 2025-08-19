package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21571919Nq {
    public final C19U8 LIZ;
    public final boolean LIZIZ;
    public final TextExtraStruct LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21571919Nq)) {
            return false;
        }
        C21571919Nq c21571919Nq = (C21571919Nq) obj;
        return Intrinsics.areEqual(this.LIZ, c21571919Nq.LIZ) && this.LIZIZ == c21571919Nq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21571919Nq.LIZJ);
    }

    public final int hashCode() {
        C19U8 c19u8 = this.LIZ;
        return ((((c19u8 == null ? 0 : c19u8.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GifImageSpanData(gifImageSpan=");
        sb.append(this.LIZ);
        sb.append(", canEnterLive=");
        sb.append(this.LIZIZ);
        sb.append(", struct=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21571919Nq(C19U8 c19u8, TextExtraStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ = c19u8;
        this.LIZIZ = true;
        this.LIZJ = struct;
    }
}
