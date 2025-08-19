package X;

import com.bytedance.locallife.pdp.headimage.vo.ItemInfoType;

/* renamed from: X.0cVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018620cVN {
    public static final int LIZ(C1018670cVS c1018670cVS, C1018590cVK c1018590cVK) {
        Integer numValueOf;
        C409000Fu3 c409000Fu3LIZIZ;
        C408910Ftu c408910FtuLIZ;
        if (c1018670cVS != null) {
            numValueOf = Integer.valueOf(c1018670cVS.LJFF());
        } else {
            numValueOf = null;
        }
        int type = ItemInfoType.RATE.getType();
        if (numValueOf != null && numValueOf.intValue() == type) {
            return C305480BrT.LIZJ();
        }
        int type2 = ItemInfoType.VIDEO.getType();
        if (numValueOf != null && numValueOf.intValue() == type2) {
            return C305480BrT.LIZJ();
        }
        if ((c1018670cVS != null && (c409000Fu3LIZIZ = c1018670cVS.LIZIZ()) != null && (c408910FtuLIZ = c409000Fu3LIZIZ.LIZ()) != null && c408910FtuLIZ.LIZ()) || c1018590cVK == null || c1018590cVK.LIZ <= 0) {
            return C305480BrT.LIZJ();
        }
        if (c1018590cVK != null) {
            return C1906080zal.LIZIZ(Integer.valueOf(c1018590cVK.LIZ));
        }
        return C305480BrT.LIZJ();
    }
}
