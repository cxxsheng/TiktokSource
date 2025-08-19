package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262471DaE {
    public final C2262601DaR LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Map<String, String> LIZ() {
        String strRelease;
        int i;
        HashMap map = new HashMap();
        map.put("cursor", String.valueOf(this.LIZ.LIZLLL));
        if (!C220800mR.LIZ) {
            map.put("sec_user_id", this.LIZ.LIZJ);
        }
        if (TextUtils.isEmpty(this.LIZ.LIZJ)) {
            map.put("user_id", this.LIZ.LIZIZ);
        } else {
            map.put("sec_user_id", this.LIZ.LIZJ);
        }
        map.put("count", String.valueOf(this.LIZ.LJ));
        map.put("publish_video_strategy_type", String.valueOf(C815490Vs8.LIZ()));
        map.put("source", "0");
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
        map.put("user_avatar_shrink", strRelease);
        if (iArrLIZ2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iArrLIZ2[0]);
            sb2.append('_');
            sb2.append(iArrLIZ2[1]);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        map.put("video_cover_shrink", strRelease2);
        int i2 = this.LIZ.LJIILJJIL;
        if (i2 != 0) {
            map.put("filter_type", String.valueOf(i2));
        }
        map.put("show_live_replay_strategy", String.valueOf(C1233740i6L.LIZ()));
        map.put("is_order_flow", String.valueOf(FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL()));
        if (Intrinsics.areEqual("general_search", this.LIZ.LJIIIZ)) {
            i = 3;
        } else if (Intrinsics.areEqual("following", this.LIZ.LJIIIZ)) {
            i = 6;
        } else {
            i = 2;
        }
        map.put("page_from", String.valueOf(i));
        map.put("location_permission", String.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
        String str = this.LIZ.LJIIL;
        if (str != null && str.length() != 0) {
            map.put("collects_id", this.LIZ.LJIIL);
        }
        map.put("familiar_collects", String.valueOf(this.LIZ.LJIILIIL));
        String str2 = this.LIZ.LJI;
        if (str2 != null) {
            map.put("locate_item_id", str2);
            if (this.LIZ.LJIIIIZZ) {
                map.put("locate_query", "true");
            }
        }
        long j = this.LIZ.LJIIJ;
        if (j >= 0) {
            map.put("forward_anchor_cursor", String.valueOf(j));
        }
        long j2 = this.LIZ.LJIIJJI;
        if (j2 >= 0) {
            map.put("forward_end_cursor", String.valueOf(j2));
        }
        long j3 = this.LIZ.LJII;
        if (j3 >= 0) {
            map.put("locate_item_cursor", String.valueOf(j3));
        }
        if (this.LIZ.LIZ == 0) {
            map.put("post_serial_strategy", "0");
        }
        if (this.LIZ.LJIILJJIL == 0) {
            map.put("need_unread_notice_info", ProfileManager.VERSION);
        }
        map.put("weak_item_list", this.LIZIZ);
        String str3 = this.LIZJ;
        if (str3 != null) {
            map.put("page_scene", str3);
        }
        return map;
    }

    public C2262471DaE(C2262601DaR requestParam, String weakItemList, String str) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(weakItemList, "weakItemList");
        this.LIZ = requestParam;
        this.LIZIZ = weakItemList;
        this.LIZJ = str;
    }
}
