package com.bytedance.android.live.revenue.common.player.vendor.link;

import X.C20956516sq;
import X.C21042017Fv;
import com.bytedance.android.live.revlink.impl.multianchor.model.WindowType;
import com.bytedance.android.livesdk.model.RevSeiRegion;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$anchorGridsCount$2 extends FunctionReferenceImpl implements Function0<Integer> {
    public RevSeiFrame$anchorGridsCount$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseAnchorGridsCount", "parseAnchorGridsCount()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        List<RevSeiRegion> listLIZLLL;
        List<RevSeiRegion> listLJI;
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        int size = 0;
        if (revSeiFrame.LJI() && C20956516sq.LIZ.LIZIZ()) {
            C21042017Fv c21042017FvLIZ = revSeiFrame.LIZ();
            if (c21042017FvLIZ != null && (listLJI = c21042017FvLIZ.LJI()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJI) {
                    if (((RevSeiRegion) obj).getWindowType() == WindowType.Anchor.ordinal()) {
                        arrayList.add(obj);
                    }
                }
                size = arrayList.size();
            }
        } else {
            Integer numLJIIL = revSeiFrame.LJIIL();
            if (numLJIIL != null && numLJIIL.intValue() == 2) {
                size = 2;
            } else {
                C21042017Fv c21042017FvLIZ2 = revSeiFrame.LIZ();
                if (c21042017FvLIZ2 != null && (listLIZLLL = c21042017FvLIZ2.LIZLLL()) != null) {
                    size = listLIZLLL.size();
                }
            }
        }
        return Integer.valueOf(size);
    }
}
