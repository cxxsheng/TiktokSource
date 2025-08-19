package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.163P, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163P {
    public static final void LIZ(String fromScene, String from, Integer num, String str, Double d, boolean z, String str2, int i, String str3, Boolean bool, String resolution) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(fromScene, "fromScene");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (i == 2) {
            return;
        }
        String str4 = "get_local_video_cache_detail_a_" + (DataTransferHelperKt.LJFF(TeaAgent.getServerDeviceId()) % 10);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("from_scene", fromScene);
        linkedHashMap.put("from", from);
        linkedHashMap.put("real_w_h", resolution);
        String str5 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video", obj);
        linkedHashMap.put("source_id", str);
        if (d != null) {
            linkedHashMap.put("duration", d.toString());
        }
        if (num != null) {
            linkedHashMap.put("content_type", num.toString());
            if (num.intValue() != 68) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_image_album", obj2);
        }
        if (bool != null) {
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                str5 = "0";
            }
            linkedHashMap.put("hit_cache", str5);
        }
        linkedHashMap.put("uri", str2);
        linkedHashMap.put("error_code", String.valueOf(i));
        if (str3 != null) {
            linkedHashMap.put("error_reason", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, linkedHashMap, "com.ss.android.ugc.aweme.video.local.LocalVideoCacheMobKt", "com.ss.android.ugc.aweme.video.local.LocalVideoCacheMobKt", "mobGetLocalVideoCacheDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;ZLjava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
