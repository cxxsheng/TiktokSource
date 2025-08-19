package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AtA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197771AtA {
    public final String LIZ;
    public final InterfaceC2197941AtR LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2197771AtA) {
            return CheckNpe.checkEqual(((C2197771AtA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideUseLunaDialogButtonConfig:%s,%s", LIZ());
    }

    public C2197771AtA(String text, InterfaceC2197941AtR diversionBtnClick) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(diversionBtnClick, "diversionBtnClick");
        this.LIZ = text;
        this.LIZIZ = diversionBtnClick;
    }
}
