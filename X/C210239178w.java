package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS33S0000000_25;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IBattleBanUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210239178w extends AnonymousClass1790 {
    public final int LIZLLL;
    public String LJ;
    public long LJFF;
    public boolean LJI;
    public Disposable LJII;
    public boolean LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.AnonymousClass1790
    public final void LJ() {
        LJFF(this.LJ, false);
    }

    @Override // X.AnonymousClass1790
    public final void LJII() {
        this.LJ = "";
        this.LJFF = 20L;
        this.LJI = true;
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210239178w(C210218178b view, int i) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZLLL = i;
        this.LJ = "";
        this.LJFF = 20L;
        this.LJI = true;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS33S0000000_25(3));
    }

    @Override // X.AnonymousClass1790
    public final void LJFF(String cursor, boolean z) {
        String secUid;
        String strLIZ;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (z) {
            LJII();
        }
        IRoom iRoom = (IRoom) this.LJIIIZ.getValue();
        if (iRoom != null && this.LJI) {
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id = iRoom.getId();
            IBaseUser owner = iRoom.getOwner();
            Disposable disposableLIZJ = null;
            if (owner != null) {
                secUid = owner.getSecUid();
            } else {
                secUid = null;
            }
            IBaseUser owner2 = iRoom.getOwner();
            if (owner2 != null) {
                strLIZ = C1639270seQ.LIZ(owner2);
            } else {
                strLIZ = null;
            }
            Observable observableLJJJ = interfaceC20981816wvLIZ.LJJJ(this.LIZLLL, secUid, id, this.LJFF, strLIZ, cursor);
            if (observableLJJJ != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJJ.as(LIZJ())) != null) {
                disposableLIZJ = interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 224), 457), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 225), 458));
            }
            this.LJII = disposableLIZJ;
        }
    }

    @Override // X.AnonymousClass1790
    public final void LJI(IBattleBanUserInfo data, AnonymousClass1773 onSuccess) {
        IRoom iRoom;
        int i;
        String str;
        String secUid;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (!this.LJIIIIZZ && (iRoom = (IRoom) this.LJIIIZ.getValue()) != null) {
            this.LJIIIIZZ = true;
            HashMap map = new HashMap();
            if (this.LIZLLL == 1) {
                i = 12;
                str = "invite_reject_permanent";
            } else {
                i = 11;
                str = "invite_reject_temporary";
            }
            map.put(str, Boolean.FALSE);
            String userId = data.getUserId();
            if (userId == null) {
                userId = "";
            }
            map.put("rival_anchor_id", userId);
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id = iRoom.getId();
            IBaseUser owner = iRoom.getOwner();
            if (owner != null) {
                secUid = owner.getSecUid();
            } else {
                secUid = null;
            }
            Observable observableLJJIJLIJ = interfaceC20981816wvLIZ.LJJIJLIJ(i, secUid, id, map);
            if (observableLJJIJLIJ != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJIJLIJ.as(LIZJ())) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, onSuccess, 29), 436), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 212), 438));
            }
        }
    }
}
