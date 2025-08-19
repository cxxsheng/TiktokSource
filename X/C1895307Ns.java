package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1895307Ns extends PaidRoomInteractAbility {
    public int e;
    public final String f;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public final String LIZJ() {
        return this.f;
    }

    public final C2556109tE LJIILL() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        EpisodeExtraInfo episodeExtraInfo;
        Map<String, C2556109tE> privilegeInfo;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (episodeExtraInfo = value.episodeExtra) != null && (privilegeInfo = episodeExtraInfo.getPrivilegeInfo()) != null) {
            return privilegeInfo.get(String.valueOf(this.e));
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
    public final Map<String, String> r21() {
        String str;
        String strLIZ;
        Map<String, String> mapR21 = super.r21();
        int i = this.e;
        if (i != 4) {
            if (i != 6) {
                str = "";
            } else {
                str = "live_machine_tryend_card";
            }
        } else {
            str = "clarity_panel";
        }
        HashMap map = (HashMap) mapR21;
        map.put("paid_live_type", String.valueOf(i));
        map.put("from_content_type", "live");
        map.put("entrance_form", str);
        map.put("ticket_entrance", str);
        C2556109tE c2556109tELJIILL = LJIILL();
        if (c2556109tELJIILL != null) {
            strLIZ = c2556109tELJIILL.LIZ();
        } else {
            strLIZ = null;
        }
        map.put("vs_privilege_id", String.valueOf(strLIZ));
        return mapR21;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public final String LJFF(Map<String, String> extra) {
        C2452309cU c2452309cU;
        String str;
        Intrinsics.checkNotNullParameter(extra, "extra");
        C2556109tE c2556109tELJIILL = LJIILL();
        if (c2556109tELJIILL == null || (c2452309cU = c2556109tELJIILL.e) == null || (str = c2452309cU.a) == null) {
            return "sslocal://webcast_redirect?entry=pay_panel";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1895307Ns(IPaidSceneScope attachScene) {
        super(attachScene);
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivilegeInteractAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append("][");
        sb.append(attachScene.getPaidSceneViewEntry());
        sb.append(']');
        this.f = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
    public final Boolean hg(PaidInteractEntry entry) {
        InterfaceC1910407Tn interfaceC1910407TnPg;
        PaidSceneState paidSceneStatePn0;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (this.a.getSceneEnum() == PaidSceneEnum.PAID_PRIVILEGE_CLARITY && C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
            return null;
        }
        int i = C1895207Nr.LIZ[entry.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return super.hg(entry);
                    }
                    return Boolean.TRUE;
                }
                return Boolean.TRUE;
            }
            return Boolean.TRUE;
        }
        if (this.a.getSceneEnum() == PaidSceneEnum.PAID_PRIVILEGE_CAMERA && C1704906fE.LJI().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) {
            return LIZ(null, false, false, false, true, true);
        }
        if (C07NN.LIZIZ(this.a).ch() && (interfaceC1910407TnPg = C07NN.LIZIZ(this.a).Pg(PaidSceneEnum.PAID_ROOM)) != null && (paidSceneStatePn0 = interfaceC1910407TnPg.pn0()) != null && !paidSceneStatePn0.hasBuyTicket()) {
            return super.hg(entry);
        }
        return Boolean.TRUE;
    }
}
