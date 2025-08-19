package X;

import com.bytedance.gamecp.cloudgame_impl.api.AnnouncementPopup;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.api.CloudGameLoginInfo;
import com.bytedance.gamecp.cloudgame_impl.api.GameGiftInfo;
import com.bytedance.gamecp.cloudgame_impl.api.GetGameMapByItemIdsResponse;
import com.bytedance.gamecp.cloudgame_impl.api.GetVideoAnchorInfoResponse;
import com.bytedance.gamecp.cloudgame_impl.api.GiftPackage;
import com.bytedance.gamecp.cloudgame_impl.api.LoadingPageResponse;
import com.bytedance.gamecp.cloudgame_impl.api.LoginInfoResponse;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09rU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2545309rU extends AbstractC21246917ya {
    public static final C2545409rV LJ;
    public static final C2545309rU LJFF = new C2545309rU();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C2431009Xt.class, LoadingPageResponse.class, BootConfigResponse.class, C2459009dZ.class, C2448209bp.class, C2537209qB.class, C2535309ps.class, C2504109kq.class, C2545709rY.class, GetGameMapByItemIdsResponse.class, GetVideoAnchorInfoResponse.class, AnnouncementPopup.class, C2481309hA.class, C2510309lq.class, LoginInfoResponse.class, CloudGameLoginInfo.class, C2546409rf.class, C2546209rd.class, GiftPackage.class, C2477609gZ.class, GameGiftInfo.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.gameplay.cloudgaming.CloudgamingPayOrderResponse.Data", "webcast.gameplay.cloudgaming.GetLoadingPageResponse.Data", "webcast.gameplay.cloudgaming.CloudgamingBootConfigResponse.Data", "webcast.gameplay.cloudgaming.MapPlayConfig", "webcast.gameplay.cloudgaming.CloudgamingGetUnifiedGameIdResponse.Data", "webcast.gameplay.cloudgaming.GetEnjoyCardInfoResponse.Data", "webcast.gameplay.chronos.ModifyUserFreeTimeResponse.Data", "webcast.gameplay.cloudgaming.CloudgamingSwitchSceneResponse.Data", "webcast.gameplay.cloudgaming.GetGameMapByItemIDResponse.GameMap", "webcast.gameplay.cloudgaming.GetGameMapByItemIDResponse.Data", "webcast.game.video_component.GetVideoAnchorInfoResponse.Data", "webcast.gameplay.cloudgaming.AnnouncementPopup", "webcast.gameplay.cloudgaming.Highlight", "webcast.gameplay.feed.GetSubscriptionModalStatusResponse.Data", "webcast.gamecp.api.GetCGLoginInfoResponse.Data", "webcast.gamecp.api.CGLoginInfo", "webcast.gamecp.api.JumpTxInfo", "webcast.gamecp.api.CGAuthInfo", "webcast.gamecp.api.GiftPackage", "webcast.gamecp.api.GamePlayInfo", "webcast.gamecp.api.GameGiftInfo"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09rV] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09rV
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C2545309rU.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C2431009Xt.class, C2431009Xt.d), TuplesKt.to(LoadingPageResponse.class, LoadingPageResponse.e), TuplesKt.to(BootConfigResponse.class, BootConfigResponse.B), TuplesKt.to(C2459009dZ.class, C2459009dZ.c), TuplesKt.to(C2448209bp.class, C2448209bp.c), TuplesKt.to(C2537209qB.class, C2537209qB.e), TuplesKt.to(C2535309ps.class, C2535309ps.d), TuplesKt.to(C2504109kq.class, C2504109kq.b), TuplesKt.to(C2545709rY.class, C2545709rY.d), TuplesKt.to(GetGameMapByItemIdsResponse.class, GetGameMapByItemIdsResponse.c), TuplesKt.to(GetVideoAnchorInfoResponse.class, GetVideoAnchorInfoResponse.h), TuplesKt.to(AnnouncementPopup.class, AnnouncementPopup.o), TuplesKt.to(C2481309hA.class, C2481309hA.d), TuplesKt.to(C2510309lq.class, C2510309lq.d), TuplesKt.to(LoginInfoResponse.class, LoginInfoResponse.h), TuplesKt.to(CloudGameLoginInfo.class, CloudGameLoginInfo.d), TuplesKt.to(C2546409rf.class, C2546409rf.g), TuplesKt.to(C2546209rd.class, C2546209rd.e), TuplesKt.to(GiftPackage.class, GiftPackage.h), TuplesKt.to(C2477609gZ.class, C2477609gZ.h), TuplesKt.to(GameGiftInfo.class, GameGiftInfo.v));
    }
}
