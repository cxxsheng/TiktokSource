package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649510PSw {
    public final String LIZ;
    public final String LIZIZ;
    public final InterfaceC649520PSx LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C649510PSw)) {
            return false;
        }
        C649510PSw c649510PSw = (C649510PSw) obj;
        return Intrinsics.areEqual(this.LIZ, c649510PSw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c649510PSw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c649510PSw.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenEffectMusicSelect(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", requestInfo=");
        sb.append(this.LIZIZ);
        sb.append(", ktvMusicSelectedCallBack=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C649510PSw(String str, InterfaceC649520PSx ktvMusicSelectedCallBack) {
        Intrinsics.checkNotNullParameter(ktvMusicSelectedCallBack, "ktvMusicSelectedCallBack");
        this.LIZ = "music_effect";
        this.LIZIZ = str;
        this.LIZJ = ktvMusicSelectedCallBack;
    }
}
