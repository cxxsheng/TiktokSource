package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.ProductCardStruct;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15hH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20630015hH {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM r3, java.lang.Integer r4) {
        /*
            java.lang.String r0 = "vm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.15hK r2 = new X.15hK
            r2.<init>()
            java.lang.String r0 = r3.d
            r2.LJI = r0
            java.lang.String r0 = r3.g
            r2.LJFF = r0
            java.lang.String r0 = "ecom_tag"
            r2.LJ = r0
            if (r4 == 0) goto L30
            int r0 = r4.intValue()
            if (r0 != 0) goto L26
            java.lang.String r0 = "top"
        L20:
            r2.LJII = r0
            r2.LJI()
            return
        L26:
            int r1 = r4.intValue()
            r0 = 1
            if (r1 != r0) goto L30
            java.lang.String r0 = "bottom"
            goto L20
        L30:
            java.lang.String r0 = ""
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20630015hH.LIZ(com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM, java.lang.Integer):void");
    }

    public static void LJ(TagDetailVM tagDetailVM, C20628315h0 productCardVO, int i) {
        String productId;
        Intrinsics.checkNotNullParameter(tagDetailVM, "tagDetailVM");
        Intrinsics.checkNotNullParameter(productCardVO, "productCardVO");
        C20629815hF c20629815hF = new C20629815hF();
        c20629815hF.LJ = "ecom_tag";
        c20629815hF.LJI = String.valueOf(i);
        c20629815hF.LJFF = "ecom_tag";
        ProductCardStruct productCardStructLIZIZ = productCardVO.LIZIZ();
        if (productCardStructLIZIZ != null) {
            productId = productCardStructLIZIZ.getProductId();
        } else {
            productId = null;
        }
        c20629815hF.LJII = productId;
        c20629815hF.LJIIIZ = TagDetailVM.Yk1(tagDetailVM.e);
        Integer numLIZJ = productCardVO.LIZJ();
        if (numLIZJ != null) {
            if (numLIZJ.intValue() == 1) {
                c20629815hF.LJIIIIZZ = "product";
            } else if (numLIZJ.intValue() == 6) {
                c20629815hF.LJIIIIZZ = "live";
            } else if (numLIZJ.intValue() == 2) {
                c20629815hF.LJIIIIZZ = UGCMonitor.TYPE_VIDEO;
            }
        }
        c20629815hF.LJI();
    }

    public static void LIZIZ(Integer num, String eventName, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C20630215hJ c20630215hJ = new C20630215hJ(eventName);
        c20630215hJ.LJ = str;
        c20630215hJ.LJFF = str2;
        c20630215hJ.LJI = str3;
        c20630215hJ.LJII = str4;
        c20630215hJ.LJIIIIZZ = num;
        c20630215hJ.LJIIIZ = str5;
        c20630215hJ.LJI();
    }

    public static void LIZJ(String eventName, Integer num, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C20630115hI c20630115hI = new C20630115hI(eventName);
        c20630115hI.LJ = str;
        c20630115hI.LJFF = str2;
        c20630115hI.LJI = str3;
        c20630115hI.LJII = str4;
        c20630115hI.LJIIIIZZ = str5;
        c20630115hI.LJIIIZ = num;
        c20630115hI.LJIIJ = str6;
        c20630115hI.LJI();
    }
}
