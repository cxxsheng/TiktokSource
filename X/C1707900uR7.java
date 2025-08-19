package X;

import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707900uR7 {
    public final FormatChatMode LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SwitchInteractiveModeEvent:%s", this.LIZ);
    }

    public C1707900uR7(FormatChatMode toMode) {
        Intrinsics.checkNotNullParameter(toMode, "toMode");
        this.LIZ = toMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1707900uR7)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1707900uR7) obj).LIZ}, new Object[]{this.LIZ});
    }
}
