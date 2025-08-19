package X;

import android.view.ViewTreeObserver;
import com.ss.android.ugc.aweme.teen.search.util.KeyboardHeightProvider;

/* renamed from: X.0k7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1311220k7J implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ KeyboardHeightProvider a;

    public ViewTreeObserverOnGlobalLayoutListenerC1311220k7J(KeyboardHeightProvider keyboardHeightProvider) {
        this.a = keyboardHeightProvider;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.LIZ();
    }
}
