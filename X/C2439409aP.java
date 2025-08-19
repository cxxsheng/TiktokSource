package X;

import com.bytedance.android.gamecp.live_impl.card.GetUserMetaDataResponse;
import com.bytedance.android.gamecp.live_impl.message.GameIntroduceMessage;
import com.bytedance.android.gamecp.live_impl.message.GameOnLivePromoteMessage;
import com.bytedance.android.gamecp.live_impl.message.GamePromoteMessage__ProtoDecoder;
import com.bytedance.android.gamecp.live_impl.message.GamePromoteUserMetaMessage;
import com.bytedance.android.gamecp.live_impl.message.InteractionPlayBanMessage;
import com.bytedance.android.gamecp.live_impl.message.InteractionPlayOpenCloudGameMessage;
import com.bytedance.android.gamecp.live_impl.message.InteractionPlayRealNameAuthMessage;
import com.bytedance.android.gamecp.live_impl.message.InteractionPlayToastMessage;
import com.bytedance.android.gamecp.live_impl.message.PlayDebugEntranceGame;
import com.bytedance.android.gamecp.live_impl.message.PlayDebugEntranceMessage;
import com.bytedance.android.gamecp.live_impl.message.TeamPlayApplyListChangeMessage;
import com.bytedance.android.gamecp.live_impl.message.TeamPlayApplyPermitMessage;
import com.bytedance.android.gamecp.live_impl.message.TeamPlayInteractiveBarMessage;
import com.bytedance.android.gamecp.live_impl.message.TeamPlayTeamInfoMessage;
import com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage;
import com.bytedance.kmp.gamecp.base.message.model.ITeamPlayInfoMessage;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2439409aP extends AbstractC21246917ya {
    public static final C2421109Ty LJ;
    public static final C2439409aP LJFF = new C2439409aP();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C2475009g9.class, GetUserMetaDataResponse.class, C09WB.class, GameIntroduceMessage.class, GameOnLivePromoteMessage.class, C2441509ak.class, GamePromoteUserMetaMessage.class, C09WA.class, C09YR.class, InteractionPlayBanMessage.class, InteractionPlayOpenCloudGameMessage.class, InteractionPlayRealNameAuthMessage.class, C2440809ad.class, C2440909ae.class, InteractionPlayToastMessage.class, C2439509aQ.class, PlayDebugEntranceGame.class, PlayDebugEntranceMessage.class, ITeamPlayApplyListChangeMessage.class, TeamPlayApplyListChangeMessage.class, TeamPlayApplyPermitMessage.class, TeamPlayInteractiveBarMessage.class, ITeamPlayInfoMessage.class, TeamPlayTeamInfoMessage.class, C2440309aY.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.im.GameCPBaseMessage", "webcast.gamecp.api.GetUserRoomMetaResponse.Data", "webcast.gamecp.api.UserIntroduceCardStatus", "webcast.im.GameIntroduceMessage", "webcast.im.GameOnLivePromoteMessage", "webcast.im.OnLivePromoteMessage", "webcast.im.GameCPUserRoomMetaMessage", "webcast.im.UserIntroduceCardStatus", "webcast.im.UserGiftStatus", "webcast.im.InteractionPlayBanMessage", "webcast.im.InteractionPlayOpenCloudGameMessage", "webcast.im.InteractionPlayRealNameAuthMessage", "webcast.im.InteractionPlayAuthEventParam", "webcast.im.TwoElementAgreement", "webcast.im.InteractionPlayToastMessage", "webcast.im.PlayPanelUrl", "webcast.im.PlayDebugEntranceGame", "webcast.im.PlayDebugEntranceMessage", "webcast.im.TeamPlayApplyListChangeMessage", "webcast.im.TeamPlayApplyPermitMessage", "webcast.im.TeamPlayInteractiveBarMessage", "webcast.im.TeamPlayTeamInfoMessage", "webcast.gamecp.api.GetTransferPageSchemaResponse.Data"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Ty] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Ty
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2439409aP.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        GamePromoteMessage__ProtoDecoder.Companion.getClass();
        TeamPlayApplyListChangeMessage.Companion.getClass();
        InterfaceC21248117ym<TeamPlayApplyListChangeMessage> interfaceC21248117ym = TeamPlayApplyListChangeMessage.META;
        TeamPlayTeamInfoMessage.Companion.getClass();
        InterfaceC21248117ym<TeamPlayTeamInfoMessage> interfaceC21248117ym2 = TeamPlayTeamInfoMessage.META;
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C2475009g9.class, GamePromoteMessage__ProtoDecoder.META), TuplesKt.to(GetUserMetaDataResponse.class, GetUserMetaDataResponse.d), TuplesKt.to(C09WB.class, C09WB.g), TuplesKt.to(GameIntroduceMessage.class, GameIntroduceMessage.c), TuplesKt.to(GameOnLivePromoteMessage.class, GameOnLivePromoteMessage.c), TuplesKt.to(C2441509ak.class, C2441509ak.h), TuplesKt.to(GamePromoteUserMetaMessage.class, GamePromoteUserMetaMessage.e), TuplesKt.to(C09WA.class, C09WA.f), TuplesKt.to(C09YR.class, C09YR.i), TuplesKt.to(InteractionPlayBanMessage.class, InteractionPlayBanMessage.e), TuplesKt.to(InteractionPlayOpenCloudGameMessage.class, InteractionPlayOpenCloudGameMessage.e), TuplesKt.to(InteractionPlayRealNameAuthMessage.class, InteractionPlayRealNameAuthMessage.f), TuplesKt.to(C2440809ad.class, C2440809ad.d), TuplesKt.to(C2440909ae.class, C2440909ae.d), TuplesKt.to(InteractionPlayToastMessage.class, InteractionPlayToastMessage.d), TuplesKt.to(C2439509aQ.class, C2439509aQ.d), TuplesKt.to(PlayDebugEntranceGame.class, PlayDebugEntranceGame.e), TuplesKt.to(PlayDebugEntranceMessage.class, PlayDebugEntranceMessage.c), TuplesKt.to(ITeamPlayApplyListChangeMessage.class, interfaceC21248117ym), TuplesKt.to(TeamPlayApplyListChangeMessage.class, interfaceC21248117ym), TuplesKt.to(TeamPlayApplyPermitMessage.class, TeamPlayApplyPermitMessage.c), TuplesKt.to(TeamPlayInteractiveBarMessage.class, TeamPlayInteractiveBarMessage.b), TuplesKt.to(ITeamPlayInfoMessage.class, interfaceC21248117ym2), TuplesKt.to(TeamPlayTeamInfoMessage.class, interfaceC21248117ym2), TuplesKt.to(C2440309aY.class, C2440309aY.d));
    }
}
