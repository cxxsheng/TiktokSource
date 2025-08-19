package X;

import com.bytedance.android.livesdk.livecommerce.model.ECV2HotAtmosphere;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328150Cmw implements InterfaceC624400OUh {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ C328140Cmv LIZIZ;

    @Override // X.InterfaceC624400OUh
    public final String getTargetRoomId() {
        return this.LIZ;
    }

    public C328150Cmw(String str, C328140Cmv c328140Cmv) {
        this.LIZ = str;
        this.LIZIZ = c328140Cmv;
    }

    @Override // X.InterfaceC624400OUh
    public final void LIZ(ECV2HotAtmosphere eCV2HotAtmosphere, String promotionId) {
        String promotionId2;
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        CommonMeta commonMetaBl1 = this.LIZIZ.c.bl1();
        if (commonMetaBl1 != null) {
            promotionId2 = commonMetaBl1.getPromotionId();
        } else {
            promotionId2 = null;
        }
        if (Intrinsics.areEqual(promotionId, promotionId2) && eCV2HotAtmosphere != null) {
            this.LIZIZ.getClass();
            if (eCV2HotAtmosphere.type == 2 && eCV2HotAtmosphere.getNumInt() > 0) {
                C328140Cmv c328140Cmv = this.LIZIZ;
                c328140Cmv.p = eCV2HotAtmosphere;
                c328140Cmv.LJJIZ(c328140Cmv.l, c328140Cmv.n);
            }
        }
    }
}
