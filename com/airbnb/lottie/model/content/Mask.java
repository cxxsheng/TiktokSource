package com.airbnb.lottie.model.content;

import X.C2366891HeG;
import X.C2366921HeJ;

/* loaded from: classes49.dex */
public final class Mask {
    public final MaskMode LIZ;
    public final C2366891HeG LIZIZ;
    public final C2366921HeJ LIZJ;

    public enum MaskMode {
        MaskModeAdd,
        MaskModeSubtract,
        MaskModeIntersect
    }

    public Mask(MaskMode maskMode, C2366891HeG c2366891HeG, C2366921HeJ c2366921HeJ) {
        this.LIZ = maskMode;
        this.LIZIZ = c2366891HeG;
        this.LIZJ = c2366921HeJ;
    }
}
