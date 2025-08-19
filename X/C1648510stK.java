package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;

/* renamed from: X.0stK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648510stK extends GiftStateMachineConfig.Event {
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
    public final String LIZ() {
        return "ChangeTab";
    }

    public /* synthetic */ C1648510stK(boolean z, int i, int i2) {
        this((i2 & 2) != 0 ? false : z, i, false, (i2 & 8) != 0, false);
    }

    public C1648510stK(boolean z, int i, boolean z2, boolean z3, boolean z4) {
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z3;
        this.LJ = z4;
    }
}
