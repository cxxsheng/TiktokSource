package X;

import android.graphics.Rect;
import android.util.Range;
import android.view.View;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204221B8n implements OIDisplayListener {
    public final OIDisplayListener a;
    public final Rect b;
    public String c;
    public boolean d;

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
    public final View getDisplaySensitiveView() {
        return this.a.getDisplaySensitiveView();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return this.a.getInvisiblePercentThrottle();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return this.a.getVisiblePercentThrottle();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        this.a.onCardDisplayRange(contextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.onCardInvisiblePercent(contextState, f);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.onCardVisiblePercent(contextState, f);
    }

    public final boolean LIZIZ() {
        if (!Intrinsics.areEqual(this.c, this.a.getDisplayItemKey())) {
            this.c = this.a.getDisplayItemKey();
            this.d = false;
        }
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        if (!Intrinsics.areEqual(this.c, this.a.getDisplayItemKey())) {
            this.c = this.a.getDisplayItemKey();
            this.d = false;
        }
        return this.c;
    }

    public final Rect LIZ() {
        int[] iArr = C848670XAw.LIZ;
        C848670XAw.LIZIZ(this.a.getDisplaySensitiveView(), this.b, false);
        Rect rect = this.b;
        C848670XAw.LIZ(rect, displayOffsetPercentL(), displayOffsetPercentT(), displayOffsetPercentR(), displayOffsetPercentB());
        return rect;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.d = false;
        this.a.onCardGone(contextState);
    }

    public C2204221B8n(OIDisplayListener delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
        this.b = new Rect();
        this.c = "";
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        this.d = true;
        this.a.onCardDisplay(contextState, cardCallback);
    }
}
