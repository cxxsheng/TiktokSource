package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462040o2Z {
    public final ToolbarButton LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1462040o2Z) {
            return CheckNpe.checkEqual(((C1462040o2Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayToolbarService$ToolbarButtonConfig:%s,%s,%s", LIZ());
    }

    public C1462040o2Z(ToolbarButton button, boolean z) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.LIZ = button;
        this.LIZIZ = z;
        this.LIZJ = true;
    }
}
