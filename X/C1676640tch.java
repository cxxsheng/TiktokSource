package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676640tch {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1676640tch() {
        this(7, (Aweme) null, (String) (0 == true ? 1 : 0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1676640tch)) {
            return false;
        }
        C1676640tch c1676640tch = (C1676640tch) obj;
        return Intrinsics.areEqual(this.LIZ, c1676640tch.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1676640tch.LIZIZ) && this.LIZJ == c1676640tch.LIZJ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobInfo(aweme=");
        sb.append(this.LIZ);
        sb.append(", imprId=");
        sb.append(this.LIZIZ);
        sb.append(", frequencyControl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1676640tch(int i, Aweme aweme, String str) {
        this((i & 1) != 0 ? null : aweme, (i & 2) != 0 ? null : str, false);
    }

    public C1676640tch(Aweme aweme, String str, boolean z) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
