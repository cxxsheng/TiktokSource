package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardShowDanmaku;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687360ttz {
    public final boolean LIZ;
    public final C1687370tu0 LIZIZ;

    public C1687360ttz() {
        this(false, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1687360ttz) {
            return CheckNpe.checkEqual(((C1687360ttz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmakuCountConfig:%s,%s", LIZ());
    }

    public C1687360ttz(boolean z, int i) {
        C1687370tu0 uiConfig;
        z = (i & 1) != 0 ? MLChannelCardShowDanmaku.LIZ() : z;
        if ((i & 2) != 0) {
            uiConfig = new C1687370tu0(R.drawable.__res_0x7f0848cf);
        } else {
            uiConfig = null;
        }
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = z;
        this.LIZIZ = uiConfig;
    }
}
