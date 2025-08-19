package X;

import X.C07RS;
import X.C1621630sBy;
import X.C1950407dj;
import X.C2569209vL;
import X.C289910BHu;
import X.C849740XEz;
import X.C941030aUE;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1950407dj extends C1904207Rd {
    public final Room r;
    public final InterfaceC1950507dk s;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1950407dj(Room room, InterfaceC1950507dk ability) {
        String strLIZJ;
        boolean z;
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11af21);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_ENABLED_ANCHOR_SWITCH;
        Long lLIZ = pluginProperty.LIZ();
        if (lLIZ != null && lLIZ.longValue() == 1) {
            strLIZJ = C1353005Bd.LIZ.getValue().LIZIZ();
            if (strLIZJ == null) {
                strLIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11af1d);
            }
        } else {
            strLIZJ = C1353005Bd.LIZ.getValue().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11af1e);
            }
        }
        Intrinsics.checkNotNull(strLIZJ);
        Long lLIZ2 = pluginProperty.LIZ();
        if (lLIZ2 != null && lLIZ2.longValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        super(z, false, false, strLJJIII, strLIZJ, null, 120);
        this.r = room;
        this.s = ability;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(final C07RT holder, final boolean z) {
        long j;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        Room room = this.r;
        if (room == null) {
            return;
        }
        final long roomId = room.getRoomId();
        final String ownerUserIdString = this.r.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        if (z) {
            j = 1;
        } else {
            j = 2;
        }
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<C2569209vL>> observableUpdateAudienceAuthSwitch = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).updateAudienceAuthSwitch(roomId, ownerUserIdString, j);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.o = observableUpdateAudienceAuthSwitch.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new Function1<C941030aUE<C2569209vL>, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.ui.setting.AllowAudienceReceiveGiftProfileSetting$updateAudienceReceiverSwitchStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<C2569209vL> c941030aUE) {
                long j2;
                if (c941030aUE != null) {
                    PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_GIFT_AUDIENCE_SEND_GIFT_ENABLED_ANCHOR_SWITCH;
                    C1950407dj c1950407dj = this.this$0;
                    boolean z2 = z;
                    c1950407dj.getClass();
                    if (z2) {
                        j2 = 1;
                    } else {
                        j2 = 2;
                    }
                    Long lValueOf = Long.valueOf(j2);
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, lValueOf);
                    if (z) {
                        holder.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11af1d));
                    } else {
                        holder.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11af1e));
                    }
                    this.this$0.s.refreshSettingItems();
                    C1950407dj c1950407dj2 = this.this$0;
                    long j3 = roomId;
                    String str = ownerUserIdString;
                    boolean z3 = z;
                    c1950407dj2.getClass();
                    C1950407dj.LJIIIIZZ(j3, str, z3, true);
                }
                return Unit.INSTANCE;
            }
        }, 334), new AConsumerS91S0100000_3((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.ui.setting.AllowAudienceReceiveGiftProfileSetting$updateAudienceReceiverSwitchStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                if (th2 instanceof ApiServerException) {
                    ToastUtil.centerToast(((ApiServerException) th2).getPrompt());
                }
                C849740XEz c849740XEzListAdapter = this.this$0.s.listAdapter();
                if (c849740XEzListAdapter != null) {
                    C07RS.LIZIZ(c849740XEzListAdapter, this.this$0, !z);
                    C1950407dj c1950407dj = this.this$0;
                    long j2 = roomId;
                    String str = ownerUserIdString;
                    boolean z2 = z;
                    c1950407dj.getClass();
                    C1950407dj.LJIIIIZZ(j2, str, z2, false);
                }
                return Unit.INSTANCE;
            }
        }, 334));
    }

    public static void LJIIIIZZ(long j, String str, boolean z, boolean z2) {
        String str2;
        String str3;
        HashMap map = new HashMap();
        str.toString();
        map.put("anchor_id", str);
        map.put("room_id", String.valueOf(j));
        if (z) {
            str2 = "turn_on";
        } else {
            str2 = "turn_off";
        }
        map.put("click_type", str2);
        if (z2) {
            str3 = "success";
        } else {
            str3 = "failure";
        }
        map.put("click_result", str3);
        C2359291HGy.LIZLLL().sendLog("audience_receive_click", map, new C274780Aj3(), Room.class);
    }
}
