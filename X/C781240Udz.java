package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent.UIComponentHideResource;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent.UIComponentShowResult;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781240Udz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String type, String id, UIComponentHideResource result) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        C1002310c54.LIZJ("atomic_ui_component_action", MapsKt__MapsKt.mapOf(TuplesKt.to("component_type", type), TuplesKt.to("component_id", id), TuplesKt.to("action", "hide"), TuplesKt.to("result", String.valueOf(result.getCode()))));
    }

    public static void LIZ(String type, String str, Boolean bool, UIComponentShowResult result, String str2, String str3) {
        String str4;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(result, "result");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("component_type", type);
        pairArr[1] = TuplesKt.to("component_id", str);
        pairArr[2] = TuplesKt.to("action", "can_show");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        pairArr[3] = TuplesKt.to("check_request_show", str4);
        pairArr[4] = TuplesKt.to("result", String.valueOf(result.getCode()));
        pairArr[5] = TuplesKt.to("avoid_type", str2);
        pairArr[6] = TuplesKt.to("avoid_id_list", str3);
        C1002310c54.LIZJ("atomic_ui_component_action", MapsKt__MapsKt.mapOf(pairArr));
    }
}
