package com.bytedance.android.live.platformplayer.layout;

import android.graphics.Matrix;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RevenuePlayerEvent extends LivePlayerEvent {
    public final RectF LIZ;
    public final boolean LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final Matrix LJ;
    public final String LJFF;

    public final RectF getContentInScreen() {
        return this.LIZ;
    }

    public final Matrix getGridMatrix() {
        return this.LJ;
    }

    public final boolean getNeedBackGround() {
        return this.LIZIZ;
    }

    public final Integer getVersion() {
        return this.LIZJ;
    }

    public final boolean isPortrait() {
        return this.LIZLLL;
    }

    public RevenuePlayerEvent(RectF rectF, boolean z, Integer num, boolean z2, Matrix gridMatrix, String seiRaw) {
        Intrinsics.checkNotNullParameter(gridMatrix, "gridMatrix");
        Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
        this.LIZ = rectF;
        this.LIZIZ = z;
        this.LIZJ = num;
        this.LIZLLL = z2;
        this.LJ = gridMatrix;
        this.LJFF = seiRaw;
    }
}
