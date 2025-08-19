package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750500vXp extends C1708580uSD {
    public final boolean b;
    public final String c;

    public C1750500vXp() {
        this(3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1750500vXp)) {
            return false;
        }
        C1750500vXp c1750500vXp = (C1750500vXp) obj;
        return this.b == c1750500vXp.b && Intrinsics.areEqual(this.c, c1750500vXp.c);
    }

    public final int hashCode() {
        int i = (this.b ? 1231 : 1237) * 31;
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPunishState(show=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public /* synthetic */ C1750500vXp(int i) {
        this(false, null);
    }

    public C1750500vXp(boolean z, String str) {
        super(z);
        this.b = z;
        this.c = str;
    }

    public static C1750500vXp LIZIZ(C1750500vXp c1750500vXp, boolean z, String str, int i) {
        if ((i & 1) != 0) {
            z = c1750500vXp.b;
        }
        if ((i & 2) != 0) {
            str = c1750500vXp.c;
        }
        c1750500vXp.getClass();
        return new C1750500vXp(z, str);
    }
}
