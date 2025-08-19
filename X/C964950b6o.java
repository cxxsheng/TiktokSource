package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964950b6o {
    public final String LIZ;
    public final Function1<View, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964950b6o) {
            return CheckNpe.checkEqual(((C964950b6o) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TTSDebugDialog$ButtonData:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C964950b6o(String text, Function1<? super View, Unit> clickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.LIZ = text;
        this.LIZIZ = clickListener;
    }
}
