package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.189d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212794189d {
    public final String LIZ;
    public final String LIZIZ;

    public C212794189d() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C212794189d) {
            return CheckNpe.checkEqual(((C212794189d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DateUi:%s,%s", LIZ());
    }

    public /* synthetic */ C212794189d(int i) {
        this("请选择", "不重复");
    }

    public C212794189d(String startLiveText, String repeatWeekText) {
        Intrinsics.checkNotNullParameter(startLiveText, "startLiveText");
        Intrinsics.checkNotNullParameter(repeatWeekText, "repeatWeekText");
        this.LIZ = startLiveText;
        this.LIZIZ = repeatWeekText;
    }
}
