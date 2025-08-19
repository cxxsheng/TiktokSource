package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS80S0101000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkRecord;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210197177g extends AbstractC210214177x {
    public String LIZLLL;
    public int LJ;
    public final Lazy LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public Disposable LJIIIZ;
    public final InterfaceC20920216mz LJIIJ;
    public final C175Q LJIIJJI;

    @Override // X.AbstractC210214177x
    public final int LJI() {
        return this.LJI;
    }

    @Override // X.C309550By2
    public final void LIZIZ() {
        this.LIZ = null;
        InterfaceC20920216mz interfaceC20920216mz = this.LJIIJ;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(7, this.LJIIJJI);
        }
    }

    @Override // X.AbstractC210214177x
    public final void LJ() {
        LJIIIIZZ(this.LJ, this.LIZLLL, false);
    }

    @Override // X.AbstractC210214177x
    public final void LJIIIZ() {
        this.LJ = 0;
        this.LIZLLL = null;
        this.LJII = true;
        Disposable disposable = this.LJIIIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        ((ConcurrentHashMap) this.LJFF.getValue()).clear();
    }

    @Override // X.AbstractC210214177x
    public final C178V LJFF(String str) {
        return (C178V) ((ConcurrentHashMap) this.LJFF.getValue()).get(str);
    }

    @Override // X.AbstractC210214177x
    public final void LJIIJ(int i) {
        if (i != this.LJI) {
            this.LJI = i;
            LJIIIZ();
            LJIIIIZZ(0, null, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.16sy, X.175Q] */
    public C210197177g(C178Y view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(181));
        this.LJII = true;
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        this.LJIIJ = interfaceC20920216mzLIZ;
        ?? r1 = new C20934316pG() { // from class: X.175Q
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                C175R c175r = (C175R) this.a.LIZJ;
                if (c175r != null) {
                    c175r.EV(th);
                }
                this.a.LJIIIIZZ = false;
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                super.S4(params, j, inviteResult, abstractC20957716t2);
                C175R c175r = (C175R) this.a.LIZJ;
                if (c175r != null) {
                    c175r.FV(params.LJII, (ILinkInviteResult) inviteResult.castTo(ILinkInviteResult.class));
                }
                this.a.LJIIIIZZ = false;
            }
        };
        this.LJIIJJI = r1;
        if (interfaceC20920216mzLIZ != 0) {
            interfaceC20920216mzLIZ.gx0(7, r1);
        }
    }

    @Override // X.AbstractC210214177x
    public final void LJII(int i, ILinkRecord linkRecord) {
        InterfaceC20961816th interfaceC20961816thB9;
        long roomId;
        long liveRoomId;
        String idString;
        String secUid;
        String secUid2;
        IRoom room;
        Intrinsics.checkNotNullParameter(linkRecord, "linkRecord");
        if (this.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ = true;
        InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
        if (interfaceC20907116ksLJIJI != null && (interfaceC20961816thB9 = interfaceC20907116ksLJIJI.B9()) != null) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            long liveRoomId2 = 0;
            if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            IBaseUser user = linkRecord.getUser();
            if (user != null) {
                liveRoomId = user.getLiveRoomId();
            } else {
                liveRoomId = 0;
            }
            IBaseUser user2 = linkRecord.getUser();
            String idString2 = null;
            if (user2 != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            IBaseUser user3 = linkRecord.getUser();
            if (user3 != null) {
                secUid = user3.getSecUid();
            } else {
                secUid = null;
            }
            IRoom iRoom = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));
            IBaseUser user4 = linkRecord.getUser();
            if (user4 != null) {
                liveRoomId2 = user4.getLiveRoomId();
            }
            iRoom.setId(liveRoomId2);
            IBaseUser iBaseUser = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
            IBaseUser user5 = linkRecord.getUser();
            if (user5 != null) {
                idString2 = user5.getIdString();
            }
            String str = "";
            if (iBaseUser != null) {
                if (idString2 == null) {
                    idString2 = "";
                }
                iBaseUser.setIdString(idString2);
            }
            IBaseUser user6 = linkRecord.getUser();
            if (user6 != null && (secUid2 = user6.getSecUid()) != null) {
                str = secUid2;
            }
            iBaseUser.setSecUid(str);
            iRoom.setBaseOwner(iBaseUser);
            interfaceC20961816thB9.LJIIIIZZ(new C20986916xk(7, roomId, liveRoomId, i, 0, idString, secUid, iRoom, BizType.AnchorLink.ordinal(), null, 0, null, 0L, 0, null, 0, null, null, null, null, 0, 0, 0L, null, null, null, null, null, 536866304), null);
        }
    }

    @Override // X.AbstractC210214177x
    public final void LJIIIIZZ(int i, String str, boolean z) {
        Disposable disposableLIZJ;
        InterfaceC918970Zue interfaceC918970Zue;
        if (z) {
            LJIIIZ();
        }
        if (this.LJII) {
            Observable observableLJJJIL = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJJJIL(this.LJI, str);
            if (observableLJJJIL != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJJIL.as(LIZJ())) != null) {
                disposableLIZJ = interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS80S0101000_43(i, this, 3), 439), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 213), 440));
            } else {
                disposableLIZJ = null;
            }
            this.LJIIIZ = disposableLIZJ;
        }
    }
}
