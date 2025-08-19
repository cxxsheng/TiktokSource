package X;

import com.bytedance.android.ec.live.api.commerce.ICommerceEntranceData;

/* renamed from: X.1J1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2406121J1b implements ICommerceEntranceData {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    @Override // com.bytedance.android.ec.live.api.commerce.ICommerceEntranceData
    public final boolean firstEnterWithAnim() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.ICommerceEntranceData
    public final boolean isCallOnEnterRoom() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.ICommerceEntranceData
    public final boolean isShowEntrance() {
        return this.LIZIZ;
    }

    public C2406121J1b(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
