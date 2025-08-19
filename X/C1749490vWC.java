package X;

import com.bd.im.model.group.tag.DisplayTagSetting;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749490vWC {
    public final String LIZ;
    public final DisplayTagSetting LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1749490vWC) {
            return CheckNpe.checkEqual(((C1749490vWC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConversationDisplayTagUpdateEvent:%s,%s", LIZ());
    }

    public C1749490vWC(String conversationId, DisplayTagSetting updateDisplayTagSetting) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(updateDisplayTagSetting, "updateDisplayTagSetting");
        this.LIZ = conversationId;
        this.LIZIZ = updateDisplayTagSetting;
    }
}
