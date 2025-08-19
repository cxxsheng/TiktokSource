package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253971D3w implements InterfaceC2253951D3u {
    public static final C2253971D3w a = new C2253971D3w();
    public static final C1D40 b = new InterfaceC2210711BXm() { // from class: X.1D40
        @Override // X.InterfaceC2210711BXm
        public final void LIZ(Integer num, String tabId, int i, String componentId, String type, int i2) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.areEqual(C2208711BPu.LIZIZ("FAMILIAR"), tabId) && num != null && 2 == num.intValue()) {
                C1D4G c1d4g = new C1D4G();
                c1d4g.LIZ = "hide";
                c1d4g.LJI = "hide";
                C2254131D4m.LIZ.getClass();
                C2254131D4m.LJII(c1d4g);
            }
        }
    };

    @Override // X.InterfaceC2253951D3u
    public final boolean ZU() {
        return C2209831BUc.LJIIJJI("FAMILIAR");
    }

    @Override // X.InterfaceC2253951D3u
    public final boolean eE0() {
        return C2209831BUc.LJIILJJIL("FAMILIAR");
    }

    @Override // X.InterfaceC2253951D3u
    public final int vB() {
        C13EV c13evLJI = C2209831BUc.LJI();
        if (c13evLJI != null) {
            return c13evLJI.km();
        }
        return 0;
    }

    @Override // X.InterfaceC2253951D3u
    public final boolean AF0() {
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C13EV c13evLJI = C2209831BUc.LJI();
        if (c13evLJI != null) {
            return c13evLJI.bT("FAMILIAR");
        }
        return false;
    }

    @Override // X.InterfaceC2253951D3u
    public final boolean QU() {
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            return bottomTabAbility.isAvatarShowing(C2250271Cve.LIZIZ.LJIJI("FAMILIAR"));
        }
        return false;
    }

    @Override // X.InterfaceC2253951D3u
    public final void Uy0() {
        IHomeBottomTabAbility bottomTabAbility;
        String strLIZIZ = C2208711BPu.LIZIZ("FAMILIAR");
        if (strLIZIZ != null && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
            bottomTabAbility.removeBadgeStateListener(strLIZIZ, b);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final void i4() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            String strLIZIZ = C2208711BPu.LIZIZ("FAMILIAR");
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            bottomTabAbility.hideRedPointOrBadge(strLIZIZ, 0, false);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final void k51() {
        IHomeBottomTabAbility bottomTabAbility;
        String strLIZIZ = C2208711BPu.LIZIZ("FAMILIAR");
        if (strLIZIZ != null && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
            bottomTabAbility.observeBadgeStateChange(strLIZIZ, b);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final void f4(String componentID, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(componentID, "componentID");
        C2209831BUc.LIZLLL("FAMILIAR", componentID, z, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.1D3y] */
    @Override // X.InterfaceC2253951D3u
    public final void sO(final boolean z, final FTDSimpleUser fTDSimpleUser, String componentID, final Function1 function1, boolean z2) {
        String uid;
        boolean z3;
        Intrinsics.checkNotNullParameter(componentID, "componentID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAvatar: uid = ");
        if (fTDSimpleUser != null) {
            uid = fTDSimpleUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", isShow = ");
        sb.append(z);
        sb.append(", start");
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
        if (!z && function1 != null) {
            function1.invoke("hide");
        }
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        if (fTDSimpleUser != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        ?? r6 = new InterfaceC2308021FFt() { // from class: X.1D3y
            @Override // X.InterfaceC2308021FFt
            public final void onComplete() {
                String uid2;
                String uid3;
                C2254131D4m c2254131D4m = C2254131D4m.LIZ;
                SimpleUser simpleUser = fTDSimpleUser;
                if (simpleUser == null || (uid2 = simpleUser.getUid()) == null) {
                    uid2 = "";
                }
                c2254131D4m.getClass();
                C2254131D4m.LJIIIIZZ(uid2, "show");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeAvatar: uid = ");
                SimpleUser simpleUser2 = fTDSimpleUser;
                if (simpleUser2 != null) {
                    uid3 = simpleUser2.getUid();
                } else {
                    uid3 = null;
                }
                sb2.append(uid3);
                sb2.append(", isShow = ");
                sb2.append(z);
                sb2.append(", onComplete");
                C1D4H.LIZLLL(this, StringBuilderCache.release(sb2));
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("show");
                }
            }

            @Override // X.InterfaceC2308021FFt
            public final void onFailed(Integer num) {
                String uid2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeAvatar: uid = ");
                SimpleUser simpleUser = fTDSimpleUser;
                if (simpleUser != null) {
                    uid2 = simpleUser.getUid();
                } else {
                    uid2 = null;
                }
                sb2.append(uid2);
                sb2.append(", isShow = ");
                sb2.append(z);
                sb2.append(", onFailed");
                C1D4H.LIZLLL(this, StringBuilderCache.release(sb2));
            }
        };
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != 0) {
            bottomTabAbility.C20(z3, fTDSimpleUser, C2250271Cve.LIZIZ.LJIJI("FAMILIAR"), r6, componentID, "", null, z2);
        }
    }

    @Override // X.InterfaceC2253951D3u
    public final void xM(int i, int i2, boolean z, String componentID, boolean z2, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(componentID, "componentID");
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C13EV c13evLJI = C2209831BUc.LJI();
        if (c13evLJI != null) {
            c13evLJI.nH0(componentID, i, i2, z, z2, function1);
        }
    }
}
