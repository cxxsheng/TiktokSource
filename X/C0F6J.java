package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F6J, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6J {
    public final String LIZ;
    public String LIZIZ;

    public C0F6J() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0F6J) {
            return CheckNpe.checkEqual(((C0F6J) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OperationPageCommonUIState:%s,%s", LIZIZ());
    }

    public /* synthetic */ C0F6J(int i) {
        this("", "");
    }

    public C0F6J(String bgUrl, String finishToast) {
        Intrinsics.checkNotNullParameter(bgUrl, "bgUrl");
        Intrinsics.checkNotNullParameter(finishToast, "finishToast");
        this.LIZ = bgUrl;
        this.LIZIZ = finishToast;
    }

    public static C0F6J LIZ(C0F6J c0f6j, String bgUrl, String finishToast, int i) {
        if ((i & 1) != 0) {
            bgUrl = c0f6j.LIZ;
        }
        if ((i & 2) != 0) {
            finishToast = c0f6j.LIZIZ;
        }
        c0f6j.getClass();
        Intrinsics.checkNotNullParameter(bgUrl, "bgUrl");
        Intrinsics.checkNotNullParameter(finishToast, "finishToast");
        return new C0F6J(bgUrl, finishToast);
    }
}
