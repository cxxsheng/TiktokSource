package com.alibaba.gaiax.template.utils;

import X.C14PH;
import X.C14PI;
import X.C14PJ;
import X.C2283341EIv;
import X.C2296551Eo6;
import com.alibaba.gaiax.template.GXSize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXTemplateUtils {
    public static final GXTemplateUtils INSTANCE = new GXTemplateUtils();

    /* JADX WARN: Type inference failed for: r1v0, types: [T] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T] */
    public final void updateSize(C2296551Eo6<C14PH> src, C2296551Eo6<C14PH> target) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(target, "target");
        ?? r1 = src.LIZ;
        if (!(r1 instanceof C14PJ)) {
            target.LIZ = r1;
        }
        ?? r12 = src.LIZIZ;
        if (!(r12 instanceof C14PJ)) {
            target.LIZIZ = r12;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T] */
    public final void updateDimension(C2283341EIv<C14PH> it, C2283341EIv<C14PH> targetDimension) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(targetDimension, "targetDimension");
        ?? r1 = it.LIZ;
        if (!(r1 instanceof C14PJ)) {
            targetDimension.LIZ = r1;
        }
        ?? r12 = it.LIZIZ;
        if (!(r12 instanceof C14PJ)) {
            targetDimension.LIZIZ = r12;
        }
        ?? r13 = it.LIZJ;
        if (!(r13 instanceof C14PJ)) {
            targetDimension.LIZJ = r13;
        }
        ?? r14 = it.LIZLLL;
        if (!(r14 instanceof C14PJ)) {
            targetDimension.LIZLLL = r14;
        }
    }

    public final C2296551Eo6<C14PH> createSizeDimensionByPriority(C2296551Eo6<C14PH> c2296551Eo6, C2296551Eo6<C14PH> c2296551Eo62) {
        C14PH c14phCopy;
        C14PH c14phCopy2;
        if (c2296551Eo62 != null) {
            if (c2296551Eo6 != null) {
                C14PH c14ph = c2296551Eo6.LIZ;
                if (!(c14ph instanceof C14PJ) && !(c14ph instanceof C14PI)) {
                    c14phCopy = GXTemplateUtilsKt.copy(c14ph);
                } else {
                    c14phCopy = GXTemplateUtilsKt.copy(c2296551Eo62.LIZ);
                }
                C14PH c14ph2 = c2296551Eo6.LIZIZ;
                if (!(c14ph2 instanceof C14PJ) && !(c14ph2 instanceof C14PI)) {
                    c14phCopy2 = GXTemplateUtilsKt.copy(c14ph2);
                } else {
                    c14phCopy2 = GXTemplateUtilsKt.copy(c2296551Eo62.LIZIZ);
                }
                return new C2296551Eo6<>(c14phCopy, c14phCopy2);
            }
        } else if (c2296551Eo6 == null) {
            if (c2296551Eo62 == null) {
                return null;
            }
        } else {
            if (c2296551Eo62 == null && c2296551Eo6 != null) {
                return new C2296551Eo6<>(GXTemplateUtilsKt.copy(c2296551Eo6.LIZ), GXTemplateUtilsKt.copy(c2296551Eo6.LIZIZ));
            }
            return null;
        }
        return new C2296551Eo6<>(GXTemplateUtilsKt.copy(c2296551Eo62.LIZ), GXTemplateUtilsKt.copy(c2296551Eo62.LIZIZ));
    }

    public final C2283341EIv<C14PH> createRectDimensionByPriority(C2283341EIv<C14PH> c2283341EIv, C2283341EIv<C14PH> c2283341EIv2) {
        C14PH c14phCopy;
        C14PH c14phCopy2;
        C14PH c14phCopy3;
        C14PH c14phCopy4;
        if (c2283341EIv2 != null) {
            if (c2283341EIv != null) {
                C14PH c14ph = c2283341EIv.LIZ;
                if (!(c14ph instanceof C14PJ) && !(c14ph instanceof C14PI)) {
                    c14phCopy = GXTemplateUtilsKt.copy(c14ph);
                } else {
                    c14phCopy = GXTemplateUtilsKt.copy(c2283341EIv2.LIZ);
                }
                C14PH c14ph2 = c2283341EIv.LIZIZ;
                if (!(c14ph2 instanceof C14PJ) && !(c14ph2 instanceof C14PI)) {
                    c14phCopy2 = GXTemplateUtilsKt.copy(c14ph2);
                } else {
                    c14phCopy2 = GXTemplateUtilsKt.copy(c2283341EIv2.LIZIZ);
                }
                C14PH c14ph3 = c2283341EIv.LIZJ;
                if (!(c14ph3 instanceof C14PJ) && !(c14ph3 instanceof C14PI)) {
                    c14phCopy3 = GXTemplateUtilsKt.copy(c14ph3);
                } else {
                    c14phCopy3 = GXTemplateUtilsKt.copy(c2283341EIv2.LIZJ);
                }
                C14PH c14ph4 = c2283341EIv.LIZLLL;
                if (!(c14ph4 instanceof C14PJ) && !(c14ph4 instanceof C14PI)) {
                    c14phCopy4 = GXTemplateUtilsKt.copy(c14ph4);
                } else {
                    c14phCopy4 = GXTemplateUtilsKt.copy(c2283341EIv2.LIZLLL);
                }
                return new C2283341EIv<>(c14phCopy, c14phCopy2, c14phCopy3, c14phCopy4);
            }
        } else if (c2283341EIv == null) {
            if (c2283341EIv2 == null) {
                return null;
            }
        } else {
            if (c2283341EIv2 == null && c2283341EIv != null) {
                return new C2283341EIv<>(GXTemplateUtilsKt.copy(c2283341EIv.LIZ), GXTemplateUtilsKt.copy(c2283341EIv.LIZIZ), GXTemplateUtilsKt.copy(c2283341EIv.LIZJ), GXTemplateUtilsKt.copy(c2283341EIv.LIZLLL));
            }
            return null;
        }
        return new C2283341EIv<>(GXTemplateUtilsKt.copy(c2283341EIv2.LIZ), GXTemplateUtilsKt.copy(c2283341EIv2.LIZIZ), GXTemplateUtilsKt.copy(c2283341EIv2.LIZJ), GXTemplateUtilsKt.copy(c2283341EIv2.LIZLLL));
    }

    public final C2283341EIv<GXSize> createRectGXSizeByPriority(C2283341EIv<GXSize> c2283341EIv, C2283341EIv<GXSize> c2283341EIv2) {
        GXSize gXSizeCopy;
        GXSize gXSizeCopy2;
        GXSize gXSizeCopy3;
        GXSize gXSizeCopy4;
        if (c2283341EIv2 != null) {
            if (c2283341EIv != null) {
                GXSize gXSize = c2283341EIv.LIZ;
                if (!(gXSize instanceof GXSize.Undefined) && !(gXSize instanceof GXSize.Auto)) {
                    gXSizeCopy = GXTemplateUtilsKt.copy(gXSize);
                } else {
                    gXSizeCopy = GXTemplateUtilsKt.copy(c2283341EIv2.LIZ);
                }
                GXSize gXSize2 = c2283341EIv.LIZIZ;
                if (!(gXSize2 instanceof GXSize.Undefined) && !(gXSize2 instanceof GXSize.Auto)) {
                    gXSizeCopy2 = GXTemplateUtilsKt.copy(gXSize2);
                } else {
                    gXSizeCopy2 = GXTemplateUtilsKt.copy(c2283341EIv2.LIZIZ);
                }
                GXSize gXSize3 = c2283341EIv.LIZJ;
                if (!(gXSize3 instanceof GXSize.Undefined) && !(gXSize3 instanceof GXSize.Auto)) {
                    gXSizeCopy3 = GXTemplateUtilsKt.copy(gXSize3);
                } else {
                    gXSizeCopy3 = GXTemplateUtilsKt.copy(c2283341EIv2.LIZJ);
                }
                GXSize gXSize4 = c2283341EIv.LIZLLL;
                if (!(gXSize4 instanceof GXSize.Undefined) && !(gXSize4 instanceof GXSize.Auto)) {
                    gXSizeCopy4 = GXTemplateUtilsKt.copy(gXSize4);
                } else {
                    gXSizeCopy4 = GXTemplateUtilsKt.copy(c2283341EIv2.LIZLLL);
                }
                return new C2283341EIv<>(gXSizeCopy, gXSizeCopy2, gXSizeCopy3, gXSizeCopy4);
            }
        } else if (c2283341EIv == null) {
            if (c2283341EIv2 == null) {
                return null;
            }
        } else {
            if (c2283341EIv2 == null && c2283341EIv != null) {
                return new C2283341EIv<>(GXTemplateUtilsKt.copy(c2283341EIv.LIZ), GXTemplateUtilsKt.copy(c2283341EIv.LIZIZ), GXTemplateUtilsKt.copy(c2283341EIv.LIZJ), GXTemplateUtilsKt.copy(c2283341EIv.LIZLLL));
            }
            return null;
        }
        return new C2283341EIv<>(GXTemplateUtilsKt.copy(c2283341EIv2.LIZ), GXTemplateUtilsKt.copy(c2283341EIv2.LIZIZ), GXTemplateUtilsKt.copy(c2283341EIv2.LIZJ), GXTemplateUtilsKt.copy(c2283341EIv2.LIZLLL));
    }
}
