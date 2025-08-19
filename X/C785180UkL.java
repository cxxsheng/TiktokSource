package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785180UkL {
    public final Message LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DspUpdateMusicStateEvent:%s", this.LIZ);
    }

    public C785180UkL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785180UkL)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C785180UkL) obj).LIZ}, new Object[]{this.LIZ});
    }
}
