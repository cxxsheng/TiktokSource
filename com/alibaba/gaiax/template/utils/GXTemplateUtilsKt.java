package com.alibaba.gaiax.template.utils;

import X.C14PH;
import X.C14PI;
import X.C14PJ;
import X.C20300114Om;
import X.C20300214On;
import com.alibaba.gaiax.template.GXSize;

/* loaded from: classes46.dex */
public final class GXTemplateUtilsKt {
    public static final C14PH copy(C14PH c14ph) {
        if (c14ph instanceof C20300214On) {
            return new C20300214On(((C20300214On) c14ph).LIZ);
        }
        if (c14ph instanceof C20300114Om) {
            return new C20300114Om(((C20300114Om) c14ph).LIZ);
        }
        if (c14ph instanceof C14PJ) {
            return C14PJ.LIZ;
        }
        if (c14ph instanceof C14PI) {
            return C14PI.LIZ;
        }
        return C14PJ.LIZ;
    }

    public static final GXSize copy(GXSize gXSize) {
        if (gXSize instanceof GXSize.PX) {
            GXSize.PX px = (GXSize.PX) gXSize;
            return new GXSize.PX(px.getTargetName(), px.getTargetValue());
        }
        if (gXSize instanceof GXSize.PT) {
            GXSize.PT pt = (GXSize.PT) gXSize;
            return new GXSize.PT(pt.getTargetName(), pt.getTargetValue());
        }
        if (gXSize instanceof GXSize.PE) {
            GXSize.PE pe = (GXSize.PE) gXSize;
            return new GXSize.PE(pe.getTargetName(), pe.getTargetValue());
        }
        if (gXSize instanceof GXSize.Auto) {
            return GXSize.Auto.INSTANCE;
        }
        if (gXSize instanceof GXSize.Undefined) {
            return GXSize.Undefined.INSTANCE;
        }
        return GXSize.Undefined.INSTANCE;
    }
}
