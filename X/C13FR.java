package X;

import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.13FR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str, String str2, Integer num, String str3, Integer num2, String str4, String str5, String str6, C20022813Fv<?> c20022813Fv) {
        String str7;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("status", str);
        pairArr[1] = TuplesKt.to("message", str2);
        if (c20022813Fv != null) {
            str7 = c20022813Fv.LJII;
        } else {
            str7 = null;
        }
        pairArr[2] = TuplesKt.to(Constants.APP_ID, str7);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (num != null) {
            mapHashMapOf.put("item_count", String.valueOf(num.intValue()));
        }
        if (str3 != null) {
            mapHashMapOf.put("cur_item_list", str3);
        }
        if (num2 != null) {
            mapHashMapOf.put("cur_index", String.valueOf(num2.intValue()));
        }
        if (str4 != null) {
            mapHashMapOf.put("err_code", str4);
        }
        if (str5 != null) {
            mapHashMapOf.put("err_msg", str5);
        }
        if (str6 != null) {
            mapHashMapOf.put(Scene.SCENE_SERVICE, str6);
        }
        if (c20022813Fv != null) {
            C13G9.LIZIZ.reportRankResult(c20022813Fv, mapHashMapOf);
        }
    }
}
