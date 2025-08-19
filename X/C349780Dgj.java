package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.sku.SkuParams;
import java.util.Map;

/* renamed from: X.0Dgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349780Dgj {
    public final SkuParams LIZ;
    public final PageFinder LIZIZ;
    public final Map<String, Object> LIZJ;
    public final C349800Dgl LIZLLL;
    public final String LJ;
    public final int LJFF;

    public final int LJ() {
        return this.LIZ.getSceneType();
    }

    public final Map<String, Object> LJI() {
        return this.LIZLLL.LJIILIIL();
    }

    public final String LIZ() {
        C339000DAp c339000DApLJIIJ = this.LIZLLL.LJIIJ();
        if (c339000DApLJIIJ != null) {
            return c339000DApLJIIJ.LJII();
        }
        return null;
    }

    public final C349920Dgx LIZIZ() {
        return C349900Dgv.LIZIZ(this.LIZ.getMonitorId());
    }

    public final String LIZJ() {
        C349910Dgw c349910Dgw;
        C349920Dgx c349920DgxLIZIZ = LIZIZ();
        if (c349920DgxLIZIZ != null) {
            c349910Dgw = c349920DgxLIZIZ.LIZLLL;
        } else {
            c349910Dgw = null;
        }
        return (String) C348050Ddw.LIZIZ(c349910Dgw, "加购 product_id", this.LIZLLL.LJII(), this.LIZ.getProductId());
    }

    public final String LJFF() {
        C349910Dgw c349910Dgw;
        C349920Dgx c349920DgxLIZIZ = LIZIZ();
        if (c349920DgxLIZIZ != null) {
            c349910Dgw = c349920DgxLIZIZ.LIZLLL;
        } else {
            c349910Dgw = null;
        }
        return (String) C348050Ddw.LIZIZ(c349910Dgw, "加购 sku_session_id", this.LIZLLL.LJIIJJI(), this.LIZ.getSkuSessionId());
    }

    public final String LIZLLL() {
        C349910Dgw c349910Dgw;
        C349920Dgx c349920DgxLIZIZ = LIZIZ();
        if (c349920DgxLIZIZ != null) {
            c349910Dgw = c349920DgxLIZIZ.LIZLLL;
        } else {
            c349910Dgw = null;
        }
        String str = (String) C348050Ddw.LIZIZ(c349910Dgw, "加购 promotion_id", this.LIZLLL.LJIIIIZZ(), this.LIZ.getPromotionId());
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C349780Dgj(com.bytedance.android.ec.model.sku.SkuParams r29, com.bytedance.android.btm.api.model.PageFinder r30, java.util.Map<java.lang.String, ? extends java.lang.Object> r31) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C349780Dgj.<init>(com.bytedance.android.ec.model.sku.SkuParams, com.bytedance.android.btm.api.model.PageFinder, java.util.Map):void");
    }
}
