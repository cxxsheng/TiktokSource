package X;

import android.content.Context;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901060ZGj {
    public static void LIZ(final View view) {
        if (view != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final int iDip2Px = (int) UIUtils.dip2Px(context, 48.0f);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final int iDip2Px2 = (int) UIUtils.dip2Px(context2, 48.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hyB
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, android.view.ViewGroup] */
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                    ?? r6 = view;
                    int i = iDip2Px;
                    int i2 = iDip2Px2;
                    while (true) {
                        ViewParent parent = r6.getParent();
                        if (parent instanceof ViewGroup) {
                            r6 = (ViewGroup) parent;
                            if (r6.getWidth() >= i && r6.getHeight() >= i2) {
                                View view2 = view;
                                int i3 = iDip2Px;
                                int i4 = iDip2Px2;
                                TouchDelegate touchDelegate = r6.getTouchDelegate();
                                if (touchDelegate instanceof C1228690hyC) {
                                    C1228690hyC c1228690hyC = (C1228690hyC) touchDelegate;
                                    C1228670hyA c1228670hyA = new C1228670hyA(i3, i4, view2, r6);
                                    c1228690hyC.getClass();
                                    ((ArrayList) c1228690hyC.LIZ).add(c1228670hyA);
                                    return;
                                }
                                C1228690hyC c1228690hyC2 = new C1228690hyC(view2);
                                r6.setTouchDelegate(c1228690hyC2);
                                ((ArrayList) c1228690hyC2.LIZ).add(new C1228670hyA(i3, i4, view2, r6));
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            });
        }
    }
}
