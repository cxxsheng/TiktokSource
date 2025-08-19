package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730490SeK {
    public final C730480SeJ LIZ;
    public final UIEvent<Boolean> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C730490SeK) {
            return CheckNpe.checkEqual(((C730490SeK) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterRootState:%s,%s", LIZIZ());
    }

    public C730490SeK(C730480SeJ enterState, UIEvent<Boolean> cancel) {
        Intrinsics.checkNotNullParameter(enterState, "enterState");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        this.LIZ = enterState;
        this.LIZIZ = cancel;
    }

    public static C730490SeK LIZ(C730490SeK c730490SeK, C730480SeJ enterState, UIEvent cancel, int i) {
        if ((i & 1) != 0) {
            enterState = c730490SeK.LIZ;
        }
        if ((i & 2) != 0) {
            cancel = c730490SeK.LIZIZ;
        }
        c730490SeK.getClass();
        Intrinsics.checkNotNullParameter(enterState, "enterState");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        return new C730490SeK(enterState, cancel);
    }
}
