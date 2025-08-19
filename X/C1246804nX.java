package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04nX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1246804nX {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniSlideEntranceAction:%s", this.LIZ);
    }

    public C1246804nX(Function0<Unit> onClickImageTemplateEntrance) {
        Intrinsics.checkNotNullParameter(onClickImageTemplateEntrance, "onClickImageTemplateEntrance");
        this.LIZ = onClickImageTemplateEntrance;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1246804nX)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1246804nX) obj).LIZ}, new Object[]{this.LIZ});
    }
}
