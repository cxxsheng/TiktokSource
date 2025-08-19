package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462050o2a {
    public final ToolbarButton LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1462050o2a) {
            return CheckNpe.checkEqual(((C1462050o2a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveMgToolbarContextService$ToolbarButtonConfig:%s,%s", LIZ());
    }

    public C1462050o2a(ToolbarButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.LIZ = button;
        this.LIZIZ = true;
    }
}
