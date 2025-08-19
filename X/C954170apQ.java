package X;

import android.view.View;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0apQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954170apQ {
    public final long LIZ;
    public final InterfaceC954200apT LIZIZ;
    public final View LIZJ;
    public final ProfileTagContent LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C954170apQ) {
            return CheckNpe.checkEqual(((C954170apQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileStandardTagListComponent$TagCache:%s,%s,%s,%s", LIZ());
    }

    public C954170apQ(long j, InterfaceC954200apT item, View view, ProfileTagContent elementInfo) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        this.LIZ = j;
        this.LIZIZ = item;
        this.LIZJ = view;
        this.LIZLLL = elementInfo;
    }
}
