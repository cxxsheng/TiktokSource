package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS460S0100000_27;
import Y.AObjectS332S0100000_43;
import Y.AObjectS3S0001000_27;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210097173k extends AbstractC210098173l {
    public final AbstractC210099173m LIZLLL;
    public final IBattleMatchInviteMessage LJ;
    public Disposable LJFF;

    @Override // X.AbstractC210098173l
    public final void LJFF() {
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC210098173l
    public final void LJII(int i) {
        this.LJFF = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(i + 1).map(new AFunctionS460S0100000_27((Object) new AObjectS3S0001000_27(i, 1), 4)).observeOn(AndroidSchedulers.mainThread()).as(this.LIZJ.uV())).LIZ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 218), 448));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210097173k(C210117174e view, IBattleMatchInviteMessage message) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZLLL = view;
        this.LJ = message;
    }

    @Override // X.AbstractC210098173l
    public final void LJI(int i, long j, long j2, IBaseUser iBaseUser) {
        String str;
        String secUid;
        InterfaceC20961816th interfaceC20961816thB9;
        IBattleLinkerInviteMessageExtra battleExtra;
        IBattleLinkerInviteMessageExtra battleExtra2;
        IRoom inviteRoom;
        IBaseUser owner;
        long fromRoomId = this.LJ.getFromRoomId();
        int inviteType = this.LJ.getInviteType();
        int matchType = this.LJ.getMatchType();
        IBattleMatchInviteMessage iBattleMatchInviteMessage = this.LJ;
        IRoom inviteRoom2 = null;
        if (iBattleMatchInviteMessage != null) {
            str = iBattleMatchInviteMessage.get_fromUid();
        } else {
            str = null;
        }
        IBattleMatchInviteMessage iBattleMatchInviteMessage2 = this.LJ;
        if (iBattleMatchInviteMessage2 != null && (battleExtra2 = iBattleMatchInviteMessage2.getBattleExtra()) != null && (inviteRoom = battleExtra2.getInviteRoom()) != null && (owner = inviteRoom.getOwner()) != null) {
            secUid = owner.getSecUid();
        } else {
            secUid = null;
        }
        IBattleMatchInviteMessage iBattleMatchInviteMessage3 = this.LJ;
        if (iBattleMatchInviteMessage3 != null && (battleExtra = iBattleMatchInviteMessage3.getBattleExtra()) != null) {
            inviteRoom2 = battleExtra.getInviteRoom();
        }
        int iOrdinal = BizType.PK.ordinal();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a296);
        int iLJII = AnonymousClass1768.LJII();
        String battleAttachedInfo = this.LJ.getBattleAttachedInfo();
        String clientInfo = this.LJ.getClientInfo();
        if (clientInfo == null) {
            clientInfo = "";
        }
        C20986916xk c20986916xk = new C20986916xk(1, j2, fromRoomId, inviteType, matchType, str, secUid, inviteRoom2, iOrdinal, strLJJIII, iLJII, null, 0L, 0, null, 0, null, null, null, battleAttachedInfo, 0, 0, 0L, null, clientInfo, null, null, null, 519567360);
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        if (interfaceC210069172iLJJIZ != null && (interfaceC20961816thB9 = interfaceC210069172iLJJIZ.B9()) != null) {
            interfaceC20961816thB9.LJIIIIZZ(c20986916xk, null);
        }
    }

    @Override // X.AbstractC210098173l
    public final void LJ(long j, long j2, long j3, String str, String str2, String str3) {
        InterfaceC918970Zue interfaceC918970Zue;
        String clientInfo;
        String str4 = str;
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        IBattleMatchInviteMessage iBattleMatchInviteMessage = this.LJ;
        if (iBattleMatchInviteMessage != null && (clientInfo = iBattleMatchInviteMessage.getClientInfo()) != null) {
            str5 = clientInfo;
        }
        Observable<ExtraResponse<Object, Extra>> observableLJJIIJZLJL = interfaceC20981816wvLIZ.LJJIIJZLJL(2L, j2, str4, str5);
        if (observableLJJIIJZLJL != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableLJJIIJZLJL.compose(new C945080aal());
            if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(this.LIZJ.uV())) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 215), 442), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 217), 444));
            }
        }
    }
}
