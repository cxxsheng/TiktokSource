package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0oG6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470430oG6 {
    public static final int LIZIZ() {
        C1558205wf c1558205wf = C1558205wf.LIZ;
        if (c1558205wf.getValue().LIZ() == 1) {
            if (c1558205wf.getValue().LIZJ() == 1) {
                return R.layout.__res_0x7f0d3f7b;
            }
            return R.layout.__res_0x7f0d3f7c;
        }
        return R.layout.__res_0x7f0d3f7a;
    }

    public static final C1470520oGF LIZ(ShelfInfo shelfInfo) {
        List<ShelfCardInfo> list;
        int iLJJIJ;
        Object next;
        ImageModel imageModel;
        String str;
        String str2;
        String strLJIILIIL = null;
        if (shelfInfo != null && (list = shelfInfo.b) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                iLJJIJ = 0;
                if (it.hasNext()) {
                    next = it.next();
                    if (((ShelfCardInfo) next).getStatus() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ShelfCardInfo shelfCardInfo = (ShelfCardInfo) next;
            if (shelfCardInfo != null) {
                Pair<Integer, String> pairLIZ = shelfCardInfo.LIZ(null);
                long cardId = shelfCardInfo.getCardId();
                int iIntValue = pairLIZ.getFirst().intValue();
                String second = pairLIZ.getSecond();
                String strLJIIIIZZ = shelfCardInfo.LJIIIIZZ(false);
                ShelfMicroAppInfo shelfMicroAppInfo = shelfInfo.a;
                if (shelfMicroAppInfo != null) {
                    imageModel = shelfMicroAppInfo.c;
                    str = shelfMicroAppInfo.b;
                } else {
                    imageModel = null;
                    str = null;
                }
                ProductInfo productInfo = shelfCardInfo.getProductInfo();
                if (productInfo != null) {
                    str2 = productInfo.g;
                } else {
                    str2 = null;
                }
                if (C1469960oFL.LIZJ(shelfInfo)) {
                    C1470440oG7 value = C1470590oGM.LIZ.getValue();
                    if (value != null) {
                        strLJIILIIL = value.LJIIL();
                    }
                } else {
                    C1470440oG7 value2 = C1470590oGM.LIZ.getValue();
                    if (value2 != null) {
                        strLJIILIIL = value2.LJIILIIL();
                    }
                }
                C1470440oG7 value3 = C1470590oGM.LIZ.getValue();
                if (value3 != null && value3.LJIIIIZZ()) {
                    iLJJIJ = shelfCardInfo.LJJIJ();
                }
                return new C1470520oGF(cardId, iIntValue, second, strLJIIIIZZ, imageModel, str, str2, strLJIILIIL, iLJJIJ);
            }
        }
        return null;
    }
}
