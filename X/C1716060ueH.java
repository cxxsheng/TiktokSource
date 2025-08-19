package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ueH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716060ueH {
    public final List<Message> LIZ;
    public final int LIZIZ;
    public final List<Message> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1716060ueH) {
            return CheckNpe.checkEqual(((C1716060ueH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateEvent:%s,%s,%s", LIZ());
    }

    public C1716060ueH(List<Message> chatList, int i, List<Message> changeList) {
        Intrinsics.checkNotNullParameter(chatList, "chatList");
        Intrinsics.checkNotNullParameter(changeList, "changeList");
        this.LIZ = chatList;
        this.LIZIZ = i;
        this.LIZJ = changeList;
    }
}
