package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722680uox implements State {
    public static final /* synthetic */ int c = 0;
    public final boolean a;
    public final String b;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a), this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1722680uox) {
            return CheckNpe.checkEqual(((C1722680uox) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighIntentionState:%s,%s", LIZ());
    }

    public C1722680uox(boolean z, String btcLabel) {
        Intrinsics.checkNotNullParameter(btcLabel, "btcLabel");
        this.a = z;
        this.b = btcLabel;
    }
}
