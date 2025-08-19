package X;

import com.bytedance.android.shopping.anchorv3.repository.dto.DetailCombinePropertiesComponent;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailCombinePropertiesSkusStruct;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0CeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322850CeO {
    public static final C322850CeO LIZ = new C322850CeO();

    public static String LIZIZ(DetailCombinePropertiesComponent detailCombinePropertiesComponent) {
        DetailCombinePropertiesSkusStruct detailCombinePropertiesSkusStruct;
        if (detailCombinePropertiesComponent != null) {
            List<DetailCombinePropertiesSkusStruct> skus = detailCombinePropertiesComponent.getSkus();
            if (skus != null && (detailCombinePropertiesSkusStruct = skus.get(0)) != null && detailCombinePropertiesSkusStruct.getPic() != null) {
                return "picture";
            }
            return "word";
        }
        return "";
    }

    public static void LIZ(AnchorV4VM anchorV4VM, int i, boolean z, String str) {
        String str2;
        C326810Ckm.LIZ.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("params_cnt", Integer.valueOf(i));
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            pairArr[1] = TuplesKt.to("is_fold", str2);
            pairArr[2] = TuplesKt.to("params_list", String.valueOf(str));
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ.LIZ("click_product_feature_unfold", true, "", false, null);
        }
    }
}
