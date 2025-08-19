package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354061Gyf {
    public static final Map<String, String> LIZ(C2354161Gyp baseProcessResult, C2353951GyU processContext) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(baseProcessResult, "baseProcessResult");
        Intrinsics.checkNotNullParameter(processContext, "processContext");
        C2354151Gyo c2354151Gyo = processContext.LIZIZ;
        Pair[] pairArr = new Pair[14];
        String str = processContext.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        String str3 = processContext.LJFF;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("file_type", str3);
        String str4 = baseProcessResult.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("last_handle_process_name", str4);
        pairArr[3] = TuplesKt.to("all_cost", String.valueOf(System.currentTimeMillis() - c2354151Gyo.LJI));
        pairArr[4] = TuplesKt.to("download_cost", String.valueOf(c2354151Gyo.LIZJ));
        pairArr[5] = TuplesKt.to("decrypt_cost", String.valueOf(c2354151Gyo.LIZIZ));
        pairArr[6] = TuplesKt.to("get_url_cost", String.valueOf(c2354151Gyo.LIZLLL));
        pairArr[7] = TuplesKt.to("decode_livephoto_ost", String.valueOf(c2354151Gyo.LJ));
        pairArr[8] = TuplesKt.to("heif_transcode_cost", String.valueOf(c2354151Gyo.LJFF));
        boolean z = processContext.LJI;
        String str5 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[9] = TuplesKt.to("is_cancel", obj);
        if (!c2354151Gyo.LIZ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[10] = TuplesKt.to("is_file_cache", obj2);
        String str6 = baseProcessResult.LIZLLL;
        if (str6 != null) {
            str2 = str6;
        }
        pairArr[11] = TuplesKt.to("error_msg", str2);
        pairArr[12] = TuplesKt.to("error_code", String.valueOf(baseProcessResult.LIZJ));
        if (!baseProcessResult.LIZ) {
            str5 = "0";
        }
        pairArr[13] = TuplesKt.to("is_success", str5);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }
}
