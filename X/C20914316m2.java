package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16m2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20914316m2 extends C1627510sLS implements InterfaceC20914916m8 {
    public final /* synthetic */ PkDoubleAnchorDataContext b;

    @Override // X.InterfaceC20914916m8
    public void JB(C20914416m3 battleInviteParam) {
        Intrinsics.checkNotNullParameter(battleInviteParam, "battleInviteParam");
        this.b.JB(battleInviteParam);
    }

    @Override // X.InterfaceC20914916m8
    public void KS0(int i, IBattleShellConfig iBattleShellConfig, long j, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.b.KS0(i, iBattleShellConfig, j, pageSource);
    }

    @Override // X.InterfaceC20914916m8
    public IBattleAttachedInfo Tf0() {
        return this.b.Tf0();
    }

    public void Zk1() {
        this.b.ql1();
    }

    public void al1(PkDoubleAnchorDataContext.BattleOpenSource requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.b.vl1(requestSource);
    }

    public void bl1(PkDoubleAnchorDataContext.BattleOpenSource requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.b.wl1(requestSource);
    }

    public void cl1(boolean z, long j, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.b.xl1(z, j, pageSource);
    }

    public void dl1(ICustomConfig iCustomConfig, long j, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.b.yl1(iCustomConfig, j, pageSource);
    }

    @Override // X.InterfaceC20914916m8
    public void k80(boolean z, int i, boolean z2, boolean z3) {
        this.b.k80(z, i, z2, z3);
    }

    @Override // X.InterfaceC20914916m8
    public void s21(long j, IVoteSetting iVoteSetting, boolean z, long j2, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.b.s21(j, iVoteSetting, z, j2, pageSource);
    }

    public C20914316m2(PkDoubleAnchorDataContext anchorDoubleDataContext) {
        Intrinsics.checkNotNullParameter(anchorDoubleDataContext, "anchorDoubleDataContext");
        this.b = anchorDoubleDataContext;
    }
}
