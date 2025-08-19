package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500980Je1 {
    public final String LIZ;
    public final Function1<List<? extends Aweme>, Unit> LIZIZ;

    public C500980Je1() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C500980Je1)) {
            return false;
        }
        C500980Je1 c500980Je1 = (C500980Je1) obj;
        return Intrinsics.areEqual(this.LIZ, c500980Je1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c500980Je1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentCacheParam(insertAwemeId=");
        sb.append(this.LIZ);
        sb.append(", callback=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C500980Je1(String str, int i) {
        str = (i & 1) != 0 ? null : str;
        AFLambdaS365S0000000_12 callback = (i & 2) != 0 ? AFLambdaS365S0000000_12.get$arr$(193) : null;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = str;
        this.LIZIZ = callback;
    }
}
