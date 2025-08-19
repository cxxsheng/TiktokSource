package X;

import com.bytedance.scene.Scene;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0cH9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009800cH9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, String str3, String str4, String str5, String str6) {
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "goods_detail");
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("detail_enter_page", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to("detail_enter_method", str2);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[3] = TuplesKt.to("enter_from", str3);
        if (str4 == null) {
            str4 = "";
        }
        pairArr[4] = TuplesKt.to("enter_method", str4);
        pairArr[5] = TuplesKt.to("status", str5);
        if (str6 == null) {
            str6 = "";
        }
        pairArr[6] = TuplesKt.to("biz_code", str6);
        C1015280cPz.LIZJ("life_biz_code_missing", MapsKt__MapsKt.mapOf(pairArr));
    }
}
