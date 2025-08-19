package X;

import android.graphics.Rect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335051GLs {
    public final AnonymousClass0203<Integer> LIZ;
    public final AnonymousClass0203<Rect> LIZIZ;
    public final AnonymousClass0203<Rect> LIZJ;
    public final AnonymousClass0203<Boolean> LIZLLL;
    public final AnonymousClass0203<Boolean> LJ;

    public C2335051GLs() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2335051GLs) {
            return CheckNpe.checkEqual(((C2335051GLs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DragViewState:%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C2335051GLs(int i) {
        this(new AnonymousClass0203(1, 0), new AnonymousClass0203(1, 0), new AnonymousClass0203(1, 0), new AnonymousClass0203(1, 0), new AnonymousClass0203(1, 0));
    }

    public static C2335051GLs LIZ(C2335051GLs c2335051GLs) {
        AnonymousClass0203<Integer> visibility = c2335051GLs.LIZ;
        AnonymousClass0203<Rect> targetViewRect = c2335051GLs.LIZIZ;
        AnonymousClass0203<Rect> targetViewRectOnPreDraw = c2335051GLs.LIZJ;
        AnonymousClass0203<Boolean> isDragging = c2335051GLs.LIZLLL;
        AnonymousClass0203<Boolean> isLongPressing = c2335051GLs.LJ;
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(targetViewRect, "targetViewRect");
        Intrinsics.checkNotNullParameter(targetViewRectOnPreDraw, "targetViewRectOnPreDraw");
        Intrinsics.checkNotNullParameter(isDragging, "isDragging");
        Intrinsics.checkNotNullParameter(isLongPressing, "isLongPressing");
        return new C2335051GLs(visibility, targetViewRect, targetViewRectOnPreDraw, isDragging, isLongPressing);
    }

    public C2335051GLs(AnonymousClass0203<Integer> visibility, AnonymousClass0203<Rect> targetViewRect, AnonymousClass0203<Rect> targetViewRectOnPreDraw, AnonymousClass0203<Boolean> isDragging, AnonymousClass0203<Boolean> isLongPressing) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(targetViewRect, "targetViewRect");
        Intrinsics.checkNotNullParameter(targetViewRectOnPreDraw, "targetViewRectOnPreDraw");
        Intrinsics.checkNotNullParameter(isDragging, "isDragging");
        Intrinsics.checkNotNullParameter(isLongPressing, "isLongPressing");
        this.LIZ = visibility;
        this.LIZIZ = targetViewRect;
        this.LIZJ = targetViewRectOnPreDraw;
        this.LIZLLL = isDragging;
        this.LJ = isLongPressing;
    }
}
