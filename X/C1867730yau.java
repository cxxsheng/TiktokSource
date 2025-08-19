package X;

import com.bytedance.creationkit.domainservice.model.ILAAfterEffect;
import com.bytedance.creationkit.domainservice.model.ILAC3300;
import com.ss.android.ugc.aweme.aicreation.dynamic.algorithm.CreativeAfterEffect;
import com.ss.android.ugc.aweme.aicreation.dynamic.algorithm.CreativeC330Ext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867730yau {
    public static final CreativeC330Ext LIZIZ(ILAC3300 ilac3300) {
        Intrinsics.checkNotNullParameter(ilac3300, "<this>");
        return new CreativeC330Ext(ilac3300.getId(), ilac3300.getName(), ilac3300.getType(), ilac3300.getProb());
    }

    public static final CreativeAfterEffect LIZ(ILAAfterEffect iLAAfterEffect) {
        Intrinsics.checkNotNullParameter(iLAAfterEffect, "<this>");
        return new CreativeAfterEffect(iLAAfterEffect.getScore(), iLAAfterEffect.getFaceScore(), iLAAfterEffect.getQualityScore(), iLAAfterEffect.getSharpnessScore(), iLAAfterEffect.getMeaningLessScore(), iLAAfterEffect.getPortraitScore());
    }
}
