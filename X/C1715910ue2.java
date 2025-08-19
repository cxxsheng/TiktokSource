package X;

import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ue2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715910ue2 {
    public final SuggestMsg LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartAssistantInputEvent:%s", this.LIZ);
    }

    public C1715910ue2(SuggestMsg suggestMsg) {
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        this.LIZ = suggestMsg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1715910ue2)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1715910ue2) obj).LIZ}, new Object[]{this.LIZ});
    }
}
