package X;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.060F, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060F {
    public final DialogInterface LIZ;
    public final int LIZIZ;
    public final KeyEvent LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C060F) {
            return CheckNpe.checkEqual(((C060F) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProcessKeyEvent:%s,%s,%s", LIZ());
    }

    public C060F(DialogInterface dialog, int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = dialog;
        this.LIZIZ = i;
        this.LIZJ = event;
    }
}
