package androidx.compose.ui.platform;

import X.C393380FNt;
import X.C393390FNu;
import X.InterfaceC393410FNw;
import X.ViewOnAttachStateChangeListenerC393360FNr;
import android.view.View;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.WrappedComposition;
import androidx.core.view.ViewKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public interface ViewCompositionStrategy {
    public static final C393390FNu LIZ = C393390FNu.LIZ;

    Function0<Unit> LIZ(AbstractComposeView abstractComposeView);

    public static final class DisposeOnDetachedFromWindowOrReleasedFromPool implements ViewCompositionStrategy {
        public static final DisposeOnDetachedFromWindowOrReleasedFromPool LIZIZ = new DisposeOnDetachedFromWindowOrReleasedFromPool();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [X.0FNr, android.view.View$OnAttachStateChangeListener] */
        @Override // androidx.compose.ui.platform.ViewCompositionStrategy
        public final Function0<Unit> LIZ(final AbstractComposeView abstractComposeView) {
            ?? r3 = new View.OnAttachStateChangeListener() { // from class: X.0FNr
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    Boolean bool;
                    AbstractComposeView abstractComposeView2 = abstractComposeView;
                    Intrinsics.checkNotNullParameter(abstractComposeView2, "<this>");
                    for (Object obj : ViewKt.LIZ(abstractComposeView2)) {
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            Intrinsics.checkNotNullParameter(view2, "<this>");
                            Object tag = view2.getTag(R.id.l8w);
                            if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null && bool.booleanValue()) {
                                return;
                            }
                        }
                    }
                    AbstractComposeView abstractComposeView3 = abstractComposeView;
                    WrappedComposition wrappedComposition = abstractComposeView3.c;
                    if (wrappedComposition != null) {
                        wrappedComposition.dispose();
                    }
                    abstractComposeView3.c = null;
                    abstractComposeView3.requestLayout();
                }
            };
            abstractComposeView.addOnAttachStateChangeListener(r3);
            InterfaceC393410FNw interfaceC393410FNw = new InterfaceC393410FNw() { // from class: X.0FNv
            };
            C393380FNt c393380FNt = (C393380FNt) abstractComposeView.getTag(R.id.uas);
            if (c393380FNt == null) {
                c393380FNt = new C393380FNt();
                abstractComposeView.setTag(R.id.uas, c393380FNt);
            }
            c393380FNt.LIZ.add(interfaceC393410FNw);
            return new ALambdaS282S0300000_8(abstractComposeView, (ViewOnAttachStateChangeListenerC393360FNr) r3, interfaceC393410FNw, 3);
        }
    }
}
