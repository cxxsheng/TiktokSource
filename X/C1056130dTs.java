package X;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056130dTs extends AbstractC1055390dSg {
    public final BravoConfig<?> LIZ;
    public final BravoInputConfig LIZIZ;

    @Override // X.AbstractC1055390dSg
    public final InterfaceC1052840dOZ LIZ() {
        return this.LIZ.LJFF;
    }

    @Override // X.AbstractC1055390dSg
    public final String LJ() {
        return this.LIZ.LIZJ;
    }

    @Override // X.AbstractC1055390dSg
    public final Integer LIZJ() {
        return Integer.valueOf(this.LIZIZ.getCompatConfig().getViewType());
    }

    @Override // X.AbstractC1055390dSg
    public final CommentRoot<?> LIZLLL() {
        return C1056200dTz.LIZ(this.LIZ, 0L);
    }

    public C1056130dTs(BravoConfig<?> bravoConfig, BravoInputConfig bravoInputConfig) {
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(bravoInputConfig, "bravoInputConfig");
        this.LIZ = bravoConfig;
        this.LIZIZ = bravoInputConfig;
    }
}
