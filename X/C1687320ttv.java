package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardShowDanmaku;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardSectionLocationExp;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687320ttv {
    public final C1687330ttw LIZ;
    public final C1687360ttz LIZIZ;

    public C1687320ttv() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1687320ttv) {
            return CheckNpe.checkEqual(((C1687320ttv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NormalContainerConfig:%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1687320ttv(int i) {
        boolean z;
        float fIntValue;
        Float fValueOf;
        C2335201GMh c2335201GMhLJII;
        Integer numLIZ;
        C2335201GMh c2335201GMhLJII2;
        Integer numLIZIZ;
        if (CardSectionLocationExp.LIZ().LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        C2335241GMl c2335241GMlLIZIZ = JXHomePageC2UIExp.LIZIZ();
        if (c2335241GMlLIZIZ != null && (c2335201GMhLJII2 = c2335241GMlLIZIZ.LJII()) != null && (numLIZIZ = c2335201GMhLJII2.LIZIZ()) != null) {
            fIntValue = numLIZIZ.intValue();
        } else {
            fIntValue = 13.0f;
        }
        C2335241GMl c2335241GMlLIZIZ2 = JXHomePageC2UIExp.LIZIZ();
        if (c2335241GMlLIZIZ2 != null && (c2335201GMhLJII = c2335241GMlLIZIZ2.LJII()) != null && (numLIZ = c2335201GMhLJII.LIZ()) != null) {
            fValueOf = Float.valueOf(numLIZ.intValue());
        } else {
            fValueOf = null;
        }
        this(new C1687330ttw(z, false, true, new C1687370tu0(fIntValue, R.drawable.__res_0x7f0848d2, fValueOf)), new C1687360ttz(MLChannelCardShowDanmaku.LIZ(), 2));
    }

    public C1687320ttv(C1687330ttw diggConfig, C1687360ttz danmakuConfig) {
        Intrinsics.checkNotNullParameter(diggConfig, "diggConfig");
        Intrinsics.checkNotNullParameter(danmakuConfig, "danmakuConfig");
        this.LIZ = diggConfig;
        this.LIZIZ = danmakuConfig;
    }
}
