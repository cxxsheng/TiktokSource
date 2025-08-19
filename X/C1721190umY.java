package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721190umY implements InterfaceC1709380uTV {
    public final String a;
    public final boolean b;
    public final InterfaceC1728110uxi c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721190umY)) {
            return false;
        }
        C1721190umY c1721190umY = (C1721190umY) obj;
        return Intrinsics.areEqual(this.a, c1721190umY.a) && this.b == c1721190umY.b && Intrinsics.areEqual(this.c, c1721190umY.c);
    }

    public final int hashCode() {
        String str = this.a;
        return ((((str == null ? 0 : str.hashCode()) * 31) + (this.b ? 1231 : 1237)) * 31) + this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleUI2Config(eventType=");
        sb.append(this.a);
        sb.append(", inComposer=");
        sb.append(this.b);
        sb.append(", ripsContext=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.c.LJI();
    }

    public C1721190umY(String str, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.a = str;
        this.b = true;
        this.c = ripsContext;
    }
}
