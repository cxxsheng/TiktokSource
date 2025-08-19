package X;

import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648910sty {
    public final SubscribeGiftPackInfo LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1648910sty) {
            return CheckNpe.checkEqual(((C1648910sty) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubscribeGiftSendInfo:%s,%s", LIZ());
    }

    public C1648910sty(SubscribeGiftPackInfo info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
        this.LIZIZ = i;
    }
}
