package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sA8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620490sA8 extends AbstractC1439930nSu<Boolean> {
    public final String b;
    public final NFA c;
    public boolean d;

    @Override // X.AbstractC1439930nSu, X.AbstractC1620380s9x
    public final void LIZLLL() {
    }

    @Override // X.AbstractC1439930nSu, X.AbstractC1620380s9x
    public final void LJ() {
    }

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return this.b;
    }

    @Override // X.AbstractC1620380s9x
    public final Object LIZ() {
        return Boolean.valueOf(this.d);
    }

    public C1620490sA8(String name, NFA nfaInfo) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nfaInfo, "nfaInfo");
        this.b = name;
        this.c = nfaInfo;
    }
}
