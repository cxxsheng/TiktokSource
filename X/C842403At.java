package X;

import com.ss.android.ugc.aweme.im.sdk.chat.longclick.LongTouchEventType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03At, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C842403At {
    public final LongTouchEventType LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C842403At) {
            return CheckNpe.checkEqual(((C842403At) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongTouchEvent:%s,%s", LIZ());
    }

    public C842403At(LongTouchEventType eventType, int i) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = i;
    }
}
