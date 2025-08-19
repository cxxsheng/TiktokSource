package X;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0LI6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LI6 {
    public static final ArrayList<C0LI8> LIZ = CollectionsKt__CollectionsKt.arrayListOf(new C0LI8("total_duration", "sdk_develop_call_api", "sdk_ability_complete"), new C0LI8("sdk_duration", "sdk_develop_call_api", "sdk_call_host_app"), new C0LI8("call_douyin_duration", "sdk_call_host_app", "douyin_ability_launch"), new C0LI8("ability_duration", "douyin_ability_launch", "douyin_ability_end"), new C0LI8("call_other_duration", "douyin_call_other", "douyin_call_other_back"), new C0LI8("call_sdk_duration", "douyin_call_sdk", "sdk_ability_complete"), new C0LI8("ability_open_duration", "douyin_ability_launch", "douyin_call_other"));
    public static List<String> LIZIZ;

    public static void LIZ(C0LI7 c0li7, int i, String str) {
        if (c0li7 == null) {
            return;
        }
        c0li7.LJFF(i);
        c0li7.LJI("error_msg", str);
        c0li7.LIZIZ(new C0LIA("douyin_ability_end", System.currentTimeMillis()), null);
    }

    public static void LIZIZ(C0LI7 c0li7, long j, String str, String apiName, String openFrom, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(openFrom, "openFrom");
        if (c0li7 == null) {
            return;
        }
        if (!c0li7.LIZJ("action_id")) {
            if (str2 == null) {
                str2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
            }
            c0li7.LJI("action_id", str2);
        }
        if (!c0li7.LIZJ("client_key")) {
            c0li7.LJI("client_key", str);
        }
        c0li7.LJI("api_name", apiName);
        c0li7.LJI("open_from", openFrom);
        c0li7.LIZIZ(new C0LIA("douyin_ability_launch", j), null);
    }
}
