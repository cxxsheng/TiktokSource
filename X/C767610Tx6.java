package X;

import android.graphics.RectF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tx6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767610Tx6 {
    public final String LIZ;
    public final RectF LIZIZ;
    public final float LIZJ;
    public Pair<Integer, Integer> LIZLLL;
    public final Pair<Boolean, Boolean> LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C767610Tx6) {
            return CheckNpe.checkEqual(((C767610Tx6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorCropPreviewScene$CropAreaState:%s,%s,%s,%s,%s", LIZIZ());
    }

    public C767610Tx6(String clipId, RectF selectCropArea, float f, Pair<Integer, Integer> ratioItem, Pair<Boolean, Boolean> mirrorPairState) {
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        Intrinsics.checkNotNullParameter(selectCropArea, "selectCropArea");
        Intrinsics.checkNotNullParameter(ratioItem, "ratioItem");
        Intrinsics.checkNotNullParameter(mirrorPairState, "mirrorPairState");
        this.LIZ = clipId;
        this.LIZIZ = selectCropArea;
        this.LIZJ = f;
        this.LIZLLL = ratioItem;
        this.LJ = mirrorPairState;
    }

    public static C767610Tx6 LIZ(C767610Tx6 c767610Tx6, RectF rectF, float f, Pair pair, int i) {
        String clipId;
        Pair ratioItem = pair;
        float f2 = f;
        RectF selectCropArea = rectF;
        Pair<Boolean, Boolean> mirrorPairState = null;
        if ((i & 1) != 0) {
            clipId = c767610Tx6.LIZ;
        } else {
            clipId = null;
        }
        if ((i & 2) != 0) {
            selectCropArea = c767610Tx6.LIZIZ;
        }
        if ((i & 4) != 0) {
            f2 = c767610Tx6.LIZJ;
        }
        if ((i & 8) != 0) {
            ratioItem = c767610Tx6.LIZLLL;
        }
        if ((i & 16) != 0) {
            mirrorPairState = c767610Tx6.LJ;
        }
        c767610Tx6.getClass();
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        Intrinsics.checkNotNullParameter(selectCropArea, "selectCropArea");
        Intrinsics.checkNotNullParameter(ratioItem, "ratioItem");
        Intrinsics.checkNotNullParameter(mirrorPairState, "mirrorPairState");
        return new C767610Tx6(clipId, selectCropArea, f2, ratioItem, mirrorPairState);
    }
}
