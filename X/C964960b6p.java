package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964960b6p {
    public final String LIZ;
    public final Function1<String, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964960b6p) {
            return CheckNpe.checkEqual(((C964960b6p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IActionModeProvider$CustomSelectMenuItem:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C964960b6p(String title, Function1<? super String, Unit> clickListener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.LIZ = title;
        this.LIZIZ = clickListener;
    }
}
