package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777180UTx implements State {
    public final boolean a;

    public C777180UTx() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C777180UTx) {
            return CheckNpe.checkEqual(((C777180UTx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EmojiState:%s", LIZ());
    }

    public C777180UTx(int i) {
        this.a = false;
    }
}
