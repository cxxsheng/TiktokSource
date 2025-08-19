package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C664580PvJ extends C664490PvA {
    @Override // X.AbstractC663290PtE
    public int LJIILIIL() {
        return R.layout.__res_0x7f0d3df4;
    }

    @Override // X.AbstractC663290PtE
    public String LJIILL() {
        return "MultiLinkCommonGuestStatusLayer";
    }

    @Override // X.C664490PvA, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ(i, (C664550PvG) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664580PvJ(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.C664490PvA
    /* renamed from: LJIJJLI */
    public final void LIZIZ(int i, C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(i, itemData);
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
        if (interfaceC308780BwnTeamFightService != null) {
            interfaceC308780BwnTeamFightService.LLIIIZ(this, SceneType.SCENE_VIDEO_TALKROOM);
        }
    }
}
