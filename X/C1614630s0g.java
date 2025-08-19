package X;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614630s0g extends AccessibilityDelegateCompat {
    static {
        new C1614630s0g();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0s0h, X.1Egc] */
    @JvmStatic
    public static final void LIZ(View view) {
        final View rootView;
        if (view != null && (rootView = view.getRootView()) != null) {
            if (LiveAccessibilityHelper.LJIIIZ(rootView.getContext())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start to trace on ");
                sb.append(rootView);
                ALogger.i("A11yFocusTracer", StringBuilderCache.release(sb));
                LiveAccessibilityHelper.LIZLLL(rootView, new C1614650s0i(rootView));
            }
            final ?? r1 = new InterfaceC2291911Egc() { // from class: X.0s0h
                @Override // X.InterfaceC2291911Egc
                public final void onTouchExplorationStateChanged(boolean z) {
                    if (z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start to trace on ");
                        sb2.append(rootView);
                        ALogger.i("A11yFocusTracer", StringBuilderCache.release(sb2));
                        LiveAccessibilityHelper.LIZLLL(rootView, new C1614650s0i(rootView));
                        return;
                    }
                    ViewCompat.setAccessibilityDelegate(rootView, null);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("stop to trace on ");
                    sb3.append(rootView);
                    ALogger.i("A11yFocusTracer", StringBuilderCache.release(sb3));
                }
            };
            LiveAccessibilityHelper.LJ(rootView.getContext(), r1);
            rootView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0s0f
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    ViewCompat.setAccessibilityDelegate(rootView, null);
                    LiveAccessibilityHelper.LJIIL(rootView.getContext(), r1);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("stop to trace on ");
                    sb2.append(rootView);
                    ALogger.i("A11yFocusTracer", StringBuilderCache.release(sb2));
                }
            });
        }
    }
}
