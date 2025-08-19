package X;

import Y.ACListenerS532S0100000_3;
import Y.ACListenerS99S0300000_3;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07RQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07RQ extends C1904207Rd {
    public final Room r;
    public final InterfaceC1950507dk s;

    /* JADX WARN: Illegal instructions before constructor call */
    public C07RQ(Room room, InterfaceC1950507dk ability) {
        boolean zIsEnableUserCard;
        RoomAuthStatus roomAuthStatus;
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11af22);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null) {
            zIsEnableUserCard = roomAuthStatus.isEnableUserCard();
        } else {
            zIsEnableUserCard = true;
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1193ac);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        super(zIsEnableUserCard, false, false, strLJJIII, null, strLJJIII2, 74);
        this.r = room;
        this.s = ability;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        LiveSwitchButton liveSwitchButton = holder.e;
        Room room = this.r;
        if (room == null) {
            return;
        }
        if (z) {
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            LJIIIIZZ(room.getId(), ownerUserIdString, true);
        } else {
            LiveDialog.Builder builder = new LiveDialog.Builder(holder.itemView.getContext(), 0);
            builder.LJFF(R.string.__res_0x7f1193ae);
            builder.LIZIZ(0, R.string.__res_0x7f119416, new ACListenerS99S0300000_3(liveSwitchButton, this, room, 3));
            builder.LIZIZ(1, R.string.__res_0x7f11941a, new ACListenerS532S0100000_3(liveSwitchButton, 8));
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LJIIJJI = false;
            c297850BfA.LJIIJ = false;
            builder.LJII();
        }
        HashMap map = new HashMap();
        map.put("anchor_id", room.getOwnerUserIdString());
        map.put("room_id", room.getIdStr());
        if (!z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("action", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_profile_permission_switch", map, new Object[0]);
    }

    public final void LJIIIIZZ(long j, String anchorId, boolean z) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<Object>> observableUpdateBanUserCardStatus = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).updateBanUserCardStatus(anchorId, j, z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.o = observableUpdateBanUserCardStatus.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(374), 335), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 537), 335));
    }
}
