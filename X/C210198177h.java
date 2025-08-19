package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS65S1100000_43;
import Y.AObjectS80S0101000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210198177h extends AbstractC210237178u {
    public final String LIZLLL;
    public int LJ;
    public final Lazy LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public Disposable LJIIJJI;
    public final InterfaceC20920216mz LJIIL;
    public final C210101173o LJIILIIL;
    public boolean LJIILJJIL;
    public Disposable LJIILL;

    @Override // X.AbstractC210237178u
    public final int LJI() {
        return this.LJII;
    }

    @Override // X.AbstractC210237178u
    public final boolean LJII() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC210237178u
    public final int LJIIIIZZ() {
        return this.LJI;
    }

    @Override // X.AbstractC210237178u
    public final void LJ() {
        this.LJIILJJIL = true;
        LJIIJ(this.LJ, false);
    }

    @Override // X.C309550By2
    public final void LIZIZ() {
        this.LIZ = null;
        InterfaceC20920216mz interfaceC20920216mz = this.LJIIL;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(C20891516iM.LIZ(), this.LJIILIIL);
        }
    }

    @Override // X.AbstractC210237178u
    public final void LJIIL() {
        this.LJ = 0;
        Disposable disposable = this.LJIILL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIIZZ = true;
        this.LJIILJJIL = false;
        Disposable disposable2 = this.LJIIJJI;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ((ConcurrentHashMap) this.LJFF.getValue()).clear();
    }

    @Override // X.AbstractC210237178u
    public final C179U LJFF(String str) {
        return (C179U) ((ConcurrentHashMap) this.LJFF.getValue()).get(str);
    }

    @Override // X.AbstractC210237178u
    public final void LJIILIIL(int i) {
        if (i == -1) {
            this.LJII = i;
        } else if (i != this.LJII) {
            this.LJII = i;
            LJIIL();
            LJIIJ(0, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.16sy, X.173o] */
    public C210198177h(AbstractC210102173p view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZLLL = "";
        this.LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(182));
        this.LJIIIIZZ = true;
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        this.LJIIL = interfaceC20920216mzLIZ;
        ?? r1 = new C20934316pG() { // from class: X.173o
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                if (C20864816e3.LIZ() && !C20891516iM.LIZIZ(params.LJIIIIZZ)) {
                    return;
                }
                super.S4(params, j, inviteResult, abstractC20957716t2);
                AbstractC210102173p abstractC210102173p = (AbstractC210102173p) this.a.LIZJ;
                if (abstractC210102173p != null) {
                    abstractC210102173p.FV(params.LJII, (ILinkInviteResult) inviteResult.castTo(ILinkInviteResult.class), this.a.LJIIJ);
                }
                C210198177h c210198177h = this.a;
                c210198177h.LJIIIZ = false;
                c210198177h.LJIIJ = 0;
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (C20864816e3.LIZ() && !C20891516iM.LIZIZ(params.LJIIIIZZ)) {
                    return;
                }
                AbstractC210102173p abstractC210102173p = (AbstractC210102173p) this.a.LIZJ;
                if (abstractC210102173p != null) {
                    abstractC210102173p.EV(th);
                }
                C210198177h c210198177h = this.a;
                c210198177h.LJIIIZ = false;
                c210198177h.LJIIJ = 0;
            }
        };
        this.LJIILIIL = r1;
        if (interfaceC20920216mzLIZ != 0) {
            interfaceC20920216mzLIZ.gx0(C20891516iM.LIZ(), r1);
        }
    }

    @Override // X.AbstractC210237178u
    public final void LJIIJ(int i, boolean z) {
        Disposable disposableLIZJ;
        InterfaceC918970Zue interfaceC918970Zue;
        if (z) {
            LJIIL();
        }
        if (this.LJIIIIZZ) {
            Observable observableLJJIFFI = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJJIFFI(i, this.LJII, this.LIZLLL);
            if (observableLJJIFFI != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJIFFI.as(LIZJ())) != null) {
                disposableLIZJ = interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS80S0101000_43(i, this, 4), 447), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 220), 450));
            } else {
                disposableLIZJ = null;
            }
            this.LJIIJJI = disposableLIZJ;
        }
    }

    @Override // X.AbstractC210237178u
    public final void LJIIJJI(int i, String battleId, Function1 getPkIdInfo) {
        Disposable disposableLIZJ;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(getPkIdInfo, "getPkIdInfo");
        Intrinsics.checkNotNullParameter(battleId, "battleId");
        Disposable disposable = this.LJIILL;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableLJJIFFI = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJJIFFI(i, this.LJII, this.LIZLLL);
        if (observableLJJIFFI != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJIFFI.as(LIZJ())) != null) {
            disposableLIZJ = interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(getPkIdInfo, battleId, 5), 452), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(111), 454));
        } else {
            disposableLIZJ = null;
        }
        this.LJIILL = disposableLIZJ;
    }

    @Override // X.AbstractC210237178u
    public final void LJIIIZ(int i, IBattleRecord battleRecord, int i2, int i3) {
        IBattleConfigSetting iBattleConfigSetting;
        String userId;
        IBaseUserInfo userInfo;
        IBaseUserInfo userInfo2;
        String userId2;
        Intrinsics.checkNotNullParameter(battleRecord, "battleRecord");
        if (this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = true;
        this.LJIIJ = i2;
        IClientAttachedInfo iClientAttachedInfoLIZIZ = null;
        if (i3 == ILinkMicBattleSetting.BasePlayMode.BattlePlayMode_Season.getType()) {
            iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.SeasonRank.getType());
        } else {
            iBattleConfigSetting = null;
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            IRoom rivalLivingRoom = battleRecord.getRivalLivingRoom();
            if (rivalLivingRoom == null) {
                rivalLivingRoom = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));
                rivalLivingRoom.setId(battleRecord.getRivalLivingRoomId());
                IBaseUser iBaseUser = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
                String rivalSecUserId = battleRecord.getRivalSecUserId();
                String str = "";
                if (rivalSecUserId == null) {
                    rivalSecUserId = "";
                }
                iBaseUser.setSecUid(rivalSecUserId);
                IBattleUserInfo battleUserInfo = battleRecord.getBattleUserInfo();
                if (battleUserInfo != null && (userInfo2 = battleUserInfo.getUserInfo()) != null && (userId2 = userInfo2.getUserId()) != null) {
                    str = userId2;
                }
                iBaseUser.setIdString(str);
                rivalLivingRoom.setBaseOwner(iBaseUser);
            }
            long rivalLivingRoomId = battleRecord.getRivalLivingRoomId();
            IBattleUserInfo battleUserInfo2 = battleRecord.getBattleUserInfo();
            if (battleUserInfo2 != null && (userInfo = battleUserInfo2.getUserInfo()) != null) {
                userId = userInfo.getUserId();
            } else {
                userId = null;
            }
            String rivalSecUserId2 = battleRecord.getRivalSecUserId();
            String str2 = this.LIZLLL;
            String battleAttachedInfo = battleRecord.getBattleAttachedInfo();
            C20939916qA c20939916qALJII = C20901916k2.LJII();
            if (c20939916qALJII != null) {
                iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, new AnonymousClass1743() { // from class: X.174T
                }, null, null, String.valueOf(i2 + 1), null, null, 116);
            }
            iPKLinkBizDataServiceLJJJI.mK(rivalLivingRoom, rivalLivingRoomId, userId, rivalSecUserId2, 0, i, new C20940916qK(null, null, 0, str2, 0, iBattleConfigSetting, battleAttachedInfo, 0, 0L, iClientAttachedInfoLIZIZ, null, null, 6967));
        }
    }
}
