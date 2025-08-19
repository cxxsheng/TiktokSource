package X;

import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708070uRO implements State {
    public final FormatChatMode a;

    public C1708070uRO() {
        this(FormatChatMode.INVALID);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatTitleModeSwitchState:%s", this.a);
    }

    public C1708070uRO(FormatChatMode chatMode) {
        Intrinsics.checkNotNullParameter(chatMode, "chatMode");
        this.a = chatMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1708070uRO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1708070uRO) obj).a}, new Object[]{this.a});
    }
}
