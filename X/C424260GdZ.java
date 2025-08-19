package X;

import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardOperationalConfig;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424260GdZ {
    public final List<Integer> LIZ = AigcUgcFusionInspireCardOperationalConfig.getOpreationalConfig().getWhiteCategoryIdList();
    public final String LIZIZ = AigcUgcFusionInspireCardOperationalConfig.getOpreationalConfig().getId();

    public final List<MaterialDetail> LIZ(int i, List<MaterialDetail> materials) {
        String str;
        Intrinsics.checkNotNullParameter(materials, "materials");
        if (!this.LIZ.contains(Integer.valueOf(i))) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : materials) {
                NewFaceStickerBean effect = ((MaterialDetail) obj).getEffect();
                if (effect != null) {
                    str = effect.id;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, this.LIZIZ)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return materials;
    }
}
