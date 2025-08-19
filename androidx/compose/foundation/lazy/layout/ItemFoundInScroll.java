package androidx.compose.foundation.lazy.layout;

import X.C373210EdQ;
import X.C386420Eyj;
import java.util.concurrent.CancellationException;

/* loaded from: classes54.dex */
public final class ItemFoundInScroll extends CancellationException {
    public final int itemOffset;
    public final C386420Eyj<Float, C373210EdQ> previousAnimation;

    public final int getItemOffset() {
        return this.itemOffset;
    }

    public final C386420Eyj<Float, C373210EdQ> getPreviousAnimation() {
        return this.previousAnimation;
    }

    public ItemFoundInScroll(int i, C386420Eyj<Float, C373210EdQ> c386420Eyj) {
        this.itemOffset = i;
        this.previousAnimation = c386420Eyj;
    }
}
