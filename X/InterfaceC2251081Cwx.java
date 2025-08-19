package X;

import Y.AObjectS331S0100000_42;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.invite.calling.DirectInviteNotificationWidget;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteShareConfig;
import com.ss.android.ugc.aweme.invite.model.InviteFriendResp;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.invite.multiselect.FamiliarInvitePanelV2;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Cwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2251081Cwx {
    boolean LIZ(AbstractC2246591Cpi abstractC2246591Cpi);

    void LIZIZ(String str, List list);

    void LIZJ();

    void LIZLLL(Context context, C2251161Cx5 c2251161Cx5);

    void LJ(Context context, FamiliarInviteShareConfig familiarInviteShareConfig);

    DirectInviteNotificationWidget LJFF(Context context, NoticePushMessage noticePushMessage);

    void LJI(Context context, Bundle bundle, Object obj, C20520215Bd c20520215Bd);

    void LJII(List<C2250901Cwf> list, Room room);

    void LJIIIIZZ(Context context, String str, Boolean bool, InvitePanelConfig invitePanelConfig);

    void LJIIIZ(Context context, List list, Bundle bundle, SharePackage sharePackage, AObjectS331S0100000_42 aObjectS331S0100000_42);

    void LJIIJ(InvitePanelConfig invitePanelConfig, Context context);

    void LJIIJJI(C2250901Cwf c2250901Cwf, Room room);

    View LJIIL(Context context, ViewGroup viewGroup);

    void LJIILIIL();

    void LJIILJJIL(Context context, List<C2250901Cwf> list, InvitePanelConfig invitePanelConfig);

    void LJIILL(InvitePanelConfig invitePanelConfig, Context context);

    FamiliarInvitePanelV2 LJIILLIIL(InvitePanelConfig invitePanelConfig, Context context);

    void LJIIZILJ(Context context, C2250901Cwf c2250901Cwf, InvitePanelConfig invitePanelConfig);

    void dismissInvitePanel();

    Observable<InviteFriendResp> inviteFriend(Map<String, Object> map);
}
