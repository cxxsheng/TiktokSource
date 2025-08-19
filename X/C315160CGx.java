package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0CGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315160CGx {
    public static final Map<String, C315170CGy> LIZ;

    public static C315170CGy LIZIZ() {
        return (C315170CGy) ((LinkedHashMap) LIZ).get("order_song_panel");
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("order_song_panel", new C315170CGy());
        LIZ = linkedHashMap;
    }

    public static boolean LIZ() {
        C315170CGy c315170CGy = (C315170CGy) ((LinkedHashMap) LIZ).get("order_song_panel");
        if (c315170CGy != null && !c315170CGy.LIZIZ && c315170CGy.LJII != 0 && c315170CGy.LIZ) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        C315170CGy c315170CGyLIZIZ = LIZIZ();
        if (c315170CGyLIZIZ != null) {
            C0PRG c0prg = C0PRG.LIZIZ;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("panel_type", "order_song_panel"), TuplesKt.to("panel_status", "create_panel"));
            c0prg.getClass();
            C0PRG.LJJJI(mapMapOf);
            C0PQD.LJIIIZ("create_panel", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_type", "order_song_panel")), null, 28);
            c315170CGyLIZIZ.LIZIZ = false;
            c315170CGyLIZIZ.LIZJ = System.currentTimeMillis();
        }
    }

    public static void LIZJ() {
        C315170CGy c315170CGy;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (!LIZ() && (c315170CGy = (C315170CGy) ((LinkedHashMap) LIZ).get("order_song_panel")) != null) {
            c315170CGy.LIZIZ = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = c315170CGy.LIZLLL;
            c315170CGy.LJFF = jCurrentTimeMillis - j;
            c315170CGy.LJIIIIZZ = j - c315170CGy.LJ;
            c315170CGy.LJIIIZ = System.currentTimeMillis() - c315170CGy.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("order_song_panel");
            sb.append(" first frame monitor ;; createDialogDuration == ");
            sb.append(c315170CGy.LJI);
            sb.append(" ;; fetchListDuration == ");
            sb.append(c315170CGy.LJII);
            sb.append(" ;; handleListDuration == ");
            sb.append(c315170CGy.LJIIIIZZ);
            sb.append(" ;; renderDialogDuration == ");
            sb.append(c315170CGy.LJFF);
            sb.append(" ;; totalDuration == ");
            sb.append(c315170CGy.LJIIIZ);
            ALogger.i("panel_first_frame_opt_tag", StringBuilderCache.release(sb));
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("create_panel_duration", String.valueOf(c315170CGy.LJI)), TuplesKt.to("fetch_list_duration", String.valueOf(c315170CGy.LJII)), TuplesKt.to("handle_list_duration", String.valueOf(c315170CGy.LJIIIIZZ)), TuplesKt.to("render_panel_duration", String.valueOf(c315170CGy.LJFF)), TuplesKt.to("duration", String.valueOf(c315170CGy.LJIIIZ)), TuplesKt.to("panel_type", "order_song_panel"));
            C295180Bar.LJIILLIIL(mapMapOf);
            C0PRG.LIZIZ.LIZJ(c315170CGy.LJIIIZ, "order_music", mapMapOf);
            C0PRG.LJJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("panel_type", "order_song_panel"), TuplesKt.to("panel_status", "show_panel")));
            C0PQD.LJIIIZ("show_panel", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_type", "order_song_panel")), null, 28);
            String duration = String.valueOf(c315170CGy.LJIIIZ);
            Intrinsics.checkNotNullParameter(duration, "duration");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("duration", duration);
            KtvLoggerHelper.LJJII(linkedHashMap);
            linkedHashMap.put("user_type", KtvLoggerHelper.LJJIJIIJIL());
            linkedHashMap.put("live_type", KtvLoggerHelper.LJJIIZI());
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                currentUserIdStr = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            linkedHashMap.put("user_id", currentUserIdStr);
            MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_music_list_first_frame_duration", linkedHashMap, IRoom.class, C274780Aj3.class);
            c315170CGy.LJII = 0L;
        }
    }

    public static void LIZLLL(Throwable th) throws JSONException {
        C315170CGy c315170CGyLIZIZ = LIZIZ();
        if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
            C0PQD.LJIIIZ("loading_panel", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_type", "order_song_panel")), th, 24);
        }
    }
}
