package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865420yXB implements State {
    public final String a;
    public boolean b;
    public boolean c;

    public final Object[] LIZ() {
        return new Object[]{this.a, Boolean.valueOf(this.b), Boolean.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1865420yXB) {
            return CheckNpe.checkEqual(((C1865420yXB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SessionTitleState:%s,%s,%s", LIZ());
    }

    public C1865420yXB(String title, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.a = title;
        this.b = z;
        this.c = z2;
    }
}
