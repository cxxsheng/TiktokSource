package X;

import com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jLA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1281370jLA implements InterfaceC1301270jrG {
    public final LoadStrategy LIZ;
    public long LIZIZ;

    @Override // X.InterfaceC1301270jrG
    public final void LIZJ() {
        this.LIZ.LIZIZ(-3, null, null, null);
    }

    public C1281370jLA(LoadStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = strategy;
        this.LIZIZ = -1L;
    }
}
