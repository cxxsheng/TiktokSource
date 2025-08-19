package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072950dv0 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public C1072950dv0() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1072950dv0) {
            return CheckNpe.checkEqual(((C1072950dv0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MentionFeedPageParam:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1072950dv0(int i) {
        this("", "", 2);
    }

    public C1072950dv0(String enterFrom, String mentionPlayMethod, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(mentionPlayMethod, "mentionPlayMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = mentionPlayMethod;
        this.LIZJ = i;
    }
}
