package X;

import com.bytedance.lighten.core.Lighten;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchCommodityGSImagePreload;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0ghQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179850ghQ {
    public final int LIZ = 6;
    public List<? extends InterfaceC502110Jfq<C2226908hE>> LIZIZ;

    public final void LIZ(int i) {
        List<? extends InterfaceC502110Jfq<C2226908hE>> list;
        int iCoerceAtMost;
        Lazy lazy = SearchCommodityGSImagePreload.LIZ;
        if (!((Boolean) SearchCommodityGSImagePreload.LIZ.getValue()).booleanValue() || (list = this.LIZIZ) == null || i > (iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.LIZ + i, list.size() - 1))) {
            return;
        }
        while (true) {
            InterfaceC502110Jfq<C2226908hE> imagePreloadModel = list.get(i);
            Intrinsics.checkNotNullParameter(imagePreloadModel, "imagePreloadModel");
            Iterator<T> it = imagePreloadModel.getPreloadImages().iterator();
            while (it.hasNext()) {
                Lighten.load(it.next()).loadBitmap();
            }
            if (i != iCoerceAtMost) {
                i++;
            } else {
                return;
            }
        }
    }
}
