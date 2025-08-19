package X;

import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyJumpType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LIK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LIK {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final OpenShareDailyJumpType LJ;
    public final String LJFF;

    public final void LIZ() {
        String str;
        if (!this.LIZ) {
            return;
        }
        HashMap map = new HashMap();
        map.put("client_key", this.LIZIZ);
        int i = C0LIJ.LIZ[this.LJ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "micro_app";
            } else {
                str = "";
            }
        } else {
            str = "h5";
        }
        map.put("landing_page_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dysdk_share_sdk_tip_bubble_click", map, "com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyInfo", "com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyInfo", "mobBubbleClick", "()V", "0");
        if (this.LJ == OpenShareDailyJumpType.JUMP_MICRO_APP) {
            HashMap map2 = new HashMap();
            map2.put("_param_for_special", "micro_app");
            map2.put("mp_id", this.LJFF);
            map2.put("entrance_form", UGCMonitor.TYPE_VIDEO);
            map2.put("enter_from_merge", "others_share");
            map2.put("enter_position", "sharesdk_tip_bubble");
            map2.put(Scene.SCENE_SERVICE, "023036");
            map2.put("launch_from", "others_share");
            map2.put("location", "sharesdk_tip_bubble");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", map2, "com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyInfo", "com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyInfo", "mobBubbleClick", "()V", "0");
        }
    }

    public final void LIZIZ() {
        String str;
        if (!this.LIZ) {
            return;
        }
        HashMap map = new HashMap();
        map.put("client_key", this.LIZIZ);
        int i = C0LIJ.LIZ[this.LJ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "micro_app";
            } else {
                str = "";
            }
        } else {
            str = "h5";
        }
        map.put("landing_page_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dysdk_share_sdk_tip_bubble_show", map, "com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyInfo", "com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyInfo", "mobBubbleShow", "()V", "0");
        if (this.LJ == OpenShareDailyJumpType.JUMP_MICRO_APP) {
            HashMap map2 = new HashMap();
            map2.put("_param_for_special", "micro_app");
            map2.put("mp_id", this.LJFF);
            map2.put("entrance_form", UGCMonitor.TYPE_VIDEO);
            map2.put("enter_from_merge", "others_share");
            map2.put("enter_position", "sharesdk_tip_bubble");
            map2.put(Scene.SCENE_SERVICE, "023036");
            map2.put("launch_from", "others_share");
            map2.put("location", "sharesdk_tip_bubble");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", map2, "com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyInfo", "com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyInfo", "mobBubbleShow", "()V", "0");
        }
    }

    public /* synthetic */ C0LIK(boolean z, String str, String str2, String str3, OpenShareDailyJumpType openShareDailyJumpType, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? OpenShareDailyJumpType.JUMP_NONE : openShareDailyJumpType, (i & 32) == 0 ? null : "");
    }

    public C0LIK(boolean z, String clientKey, String jumpTitle, String jumpUrl, OpenShareDailyJumpType jumpType, String microAppId) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(jumpTitle, "jumpTitle");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Intrinsics.checkNotNullParameter(jumpType, "jumpType");
        Intrinsics.checkNotNullParameter(microAppId, "microAppId");
        this.LIZ = z;
        this.LIZIZ = clientKey;
        this.LIZJ = jumpTitle;
        this.LIZLLL = jumpUrl;
        this.LJ = jumpType;
        this.LJFF = microAppId;
    }
}
