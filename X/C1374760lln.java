package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.widget.ImageView;
import com.bytedance.als.ui.state.UIEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374760lln {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final UIEvent<List<String>> LIZJ;
    public final UIEvent<Integer> LIZLLL;
    public final UIEvent<Unit> LJ;
    public final Rect LJFF;
    public final UIEvent<Boolean> LJI;
    public final boolean LJII;
    public final ImageView.ScaleType LJIIIIZZ;
    public final Bitmap LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1374760lln)) {
            return false;
        }
        C1374760lln c1374760lln = (C1374760lln) obj;
        return this.LIZ == c1374760lln.LIZ && this.LIZIZ == c1374760lln.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1374760lln.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1374760lln.LIZLLL) && Intrinsics.areEqual(this.LJ, c1374760lln.LJ) && Intrinsics.areEqual(this.LJFF, c1374760lln.LJFF) && Intrinsics.areEqual(this.LJI, c1374760lln.LJI) && this.LJII == c1374760lln.LJII && this.LJIIIIZZ == c1374760lln.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1374760lln.LJIIIZ) && this.LJIIJ == c1374760lln.LJIIJ;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        UIEvent<List<String>> uIEvent = this.LIZJ;
        int iHashCode = (i + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Integer> uIEvent2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Unit> uIEvent3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        Rect rect = this.LJFF;
        int iHashCode4 = (iHashCode3 + (rect == null ? 0 : rect.hashCode())) * 31;
        UIEvent<Boolean> uIEvent4 = this.LJI;
        int iHashCode5 = (((((iHashCode4 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        Bitmap bitmap = this.LJIIIZ;
        return ((iHashCode5 + (bitmap != null ? bitmap.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "AiEnhanceAnimationStates(showLoading=" + this.LIZ + ", isAnimating=" + this.LIZIZ + ", featureTags=" + this.LIZJ + ", requestProgress=" + this.LIZLLL + ", startSwipeAnimation=" + this.LJ + ", surfaceRect=" + this.LJFF + ", showOrHideSwipeAnimationImageView=" + this.LJI + ", isNoteMode=" + this.LJII + ", swipeAnimationViewScaleType=" + this.LJIIIIZZ + ", fakePreviewBitmap=" + this.LJIIIZ + ", isQuickSwitchAB=" + this.LJIIJ + ')';
    }

    public C1374760lln(boolean z, boolean z2, UIEvent<List<String>> uIEvent, UIEvent<Integer> uIEvent2, UIEvent<Unit> uIEvent3, Rect rect, UIEvent<Boolean> uIEvent4, boolean z3, ImageView.ScaleType swipeAnimationViewScaleType, Bitmap bitmap, boolean z4) {
        Intrinsics.checkNotNullParameter(swipeAnimationViewScaleType, "swipeAnimationViewScaleType");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = uIEvent;
        this.LIZLLL = uIEvent2;
        this.LJ = uIEvent3;
        this.LJFF = rect;
        this.LJI = uIEvent4;
        this.LJII = z3;
        this.LJIIIIZZ = swipeAnimationViewScaleType;
        this.LJIIIZ = bitmap;
        this.LJIIJ = z4;
    }

    public static C1374760lln LIZ(C1374760lln c1374760lln, boolean z, boolean z2, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, Rect rect, UIEvent uIEvent4, ImageView.ScaleType scaleType, Bitmap bitmap, int i) {
        boolean z3;
        boolean z4;
        Bitmap bitmap2 = bitmap;
        ImageView.ScaleType swipeAnimationViewScaleType = scaleType;
        UIEvent uIEvent5 = uIEvent4;
        Rect rect2 = rect;
        UIEvent uIEvent6 = uIEvent3;
        UIEvent uIEvent7 = uIEvent2;
        UIEvent uIEvent8 = uIEvent;
        boolean z5 = z2;
        boolean z6 = z;
        if ((i & 1) != 0) {
            z6 = c1374760lln.LIZ;
        }
        if ((i & 2) != 0) {
            z5 = c1374760lln.LIZIZ;
        }
        if ((i & 4) != 0) {
            uIEvent8 = c1374760lln.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent7 = c1374760lln.LIZLLL;
        }
        if ((i & 16) != 0) {
            uIEvent6 = c1374760lln.LJ;
        }
        if ((i & 32) != 0) {
            rect2 = c1374760lln.LJFF;
        }
        if ((i & 64) != 0) {
            uIEvent5 = c1374760lln.LJI;
        }
        if ((i & 128) != 0) {
            z3 = c1374760lln.LJII;
        } else {
            z3 = false;
        }
        if ((i & 256) != 0) {
            swipeAnimationViewScaleType = c1374760lln.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            bitmap2 = c1374760lln.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            z4 = c1374760lln.LJIIJ;
        } else {
            z4 = false;
        }
        c1374760lln.getClass();
        Intrinsics.checkNotNullParameter(swipeAnimationViewScaleType, "swipeAnimationViewScaleType");
        return new C1374760lln(z6, z5, uIEvent8, uIEvent7, uIEvent6, rect2, uIEvent5, z3, swipeAnimationViewScaleType, bitmap2, z4);
    }
}
