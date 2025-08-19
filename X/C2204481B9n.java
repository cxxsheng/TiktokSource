package X;

import android.util.Range;
import android.view.View;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204481B9n implements OIDisplayListener {
    public final InterfaceC2204491B9o a;

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return this.a.displayOffsetPercentB();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return this.a.displayOffsetPercentL();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return this.a.displayOffsetPercentR();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return this.a.displayOffsetPercentT();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return this.a.getInvisiblePercentThrottle();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return this.a.getVisiblePercentThrottle();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        String displayItemKey = this.a.getDisplayItemKey();
        Intrinsics.checkNotNullExpressionValue(displayItemKey, "getDisplayItemKey(...)");
        return displayItemKey;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        View displaySensitiveView = this.a.getDisplaySensitiveView();
        Intrinsics.checkNotNullExpressionValue(displaySensitiveView, "getDisplaySensitiveView(...)");
        return displaySensitiveView;
    }

    public C2204481B9n(InterfaceC2204491B9o javaAdaptee) {
        Intrinsics.checkNotNullParameter(javaAdaptee, "javaAdaptee");
        this.a = javaAdaptee;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.LIZLLL();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C2204481B9n) && Intrinsics.areEqual(this.a, ((C2204481B9n) obj).a)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        this.a.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        this.a.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.LJ();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.LIZIZ();
    }
}
