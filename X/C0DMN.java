package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DMN, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DMN {
    public static final C0DMN LIZ = new C0DMN();
    public static String LIZIZ = "product_comment";
    public static String LIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
    public static String LIZLLL = "product_comment";

    public static HashMap LIZ() {
        Boolean bool = Boolean.FALSE;
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("same_comment", bool), TuplesKt.to("product_comment", bool), TuplesKt.to("shop_comment", bool), TuplesKt.to("selected_comment", bool));
    }

    public static boolean LIZIZ() {
        if (!Intrinsics.areEqual(LIZIZ, "mix_comment") && !Intrinsics.areEqual(LIZIZ, "product_comment") && !Intrinsics.areEqual(LIZIZ, "same_comment") && !Intrinsics.areEqual(LIZIZ, "selected_comment")) {
            return false;
        }
        return true;
    }

    public static void LIZJ(int i, int i2) {
        String str;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    str = "selected_comment";
                } else {
                    str = "mix_comment";
                }
            } else {
                str = "same_comment";
            }
        } else if (i != 0) {
            str = "shop_comment";
        } else {
            str = "product_comment";
        }
        LIZIZ = str;
        if (Intrinsics.areEqual(str, "product_comment")) {
            if (i2 == 2) {
                LIZJ = ProfileManager.VERSION;
            } else {
                LIZJ = "0";
            }
        } else {
            LIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (i == 0) {
            LIZLLL = "product_comment";
        } else {
            LIZLLL = "shop_comment";
        }
    }
}
