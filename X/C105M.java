package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105M, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C105M implements C100K {
    public int b;
    public int c;
    public int d;
    public final String a = "contact";
    public String e = "";
    public String f = "";
    public final String g = "";

    @Override // X.C100K
    public final String id() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rec_user_");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C100K
    public final boolean areItemTheSame(C100K other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return areContentsTheSame(other);
    }

    @Override // X.C100K
    public final boolean areContentsTheSame(C100K other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof C105M) && Intrinsics.areEqual(this.a, ((C105M) other).a)) {
            return true;
        }
        return false;
    }
}
