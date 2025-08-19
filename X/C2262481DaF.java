package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262481DaF extends C411430Fxy {
    public final Map<String, String> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2262481DaF(String source) {
        String strRelease;
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("publish_video_strategy_type", String.valueOf(C815490Vs8.LIZ()));
        linkedHashMap.put("source", "0");
        if (C3122012v.LIZ) {
            int[] iArrLIZ = C10K4.LIZ(101);
            int[] iArrLIZ2 = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
            String strRelease2 = "";
            if (iArrLIZ == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iArrLIZ[0]);
                sb.append('_');
                sb.append(iArrLIZ[1]);
                strRelease = StringBuilderCache.release(sb);
            }
            linkedHashMap.put("user_avatar_shrink", strRelease);
            if (iArrLIZ2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iArrLIZ2[0]);
                sb2.append('_');
                sb2.append(iArrLIZ2[1]);
                strRelease2 = StringBuilderCache.release(sb2);
            }
            linkedHashMap.put("video_cover_shrink", strRelease2);
        }
        linkedHashMap.put("show_live_replay_strategy", String.valueOf(C1233740i6L.LIZ()));
        linkedHashMap.put("is_order_flow", String.valueOf(FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL()));
        linkedHashMap.put("page_from", "2");
        linkedHashMap.put("location_permission", String.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
        linkedHashMap.put("familiar_collects", "0");
        linkedHashMap.put("page_scene", ProfileManager.VERSION);
        linkedHashMap.put("post_serial_strategy", "0");
        linkedHashMap.put("need_article", ProfileManager.VERSION);
        IRelatedVideoService.Companion.get().LJJIJIL();
        if (C21571819Np.LIZ.LJII()) {
            linkedHashMap.put("need_lvideo", ProfileManager.VERSION);
        }
        linkedHashMap.put("exp_optimize", ProfileManager.VERSION);
        this.LIZIZ = linkedHashMap;
    }
}
