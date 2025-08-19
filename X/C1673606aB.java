package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06aB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1673606aB extends ExtendedToolbarButton {
    public final ToolbarButton i;

    public final int hashCode() {
        return Objects.hash(this.i);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtendedToolbarButton$LocalIcon:%s", this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1673606aB(ToolbarButton icon) {
        super(true);
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.i = icon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1673606aB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1673606aB) obj).i}, new Object[]{this.i});
    }
}
