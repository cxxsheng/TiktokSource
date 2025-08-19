package X;

import android.content.Context;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05U6, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05U6 {
    public static void LIZ(final View view) {
        if (view != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final int iDip2Px = (int) UIUtils.dip2Px(context, 48.0f);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final int iDip2Px2 = (int) UIUtils.dip2Px(context2, 48.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hxy
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
                /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r7v3, types: [android.view.View, android.view.ViewGroup, java.lang.Object] */
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                    ?? r7 = view;
                    int i = iDip2Px;
                    int i2 = iDip2Px2;
                    while (true) {
                        ViewParent parent = r7.getParent();
                        if (parent instanceof ViewGroup) {
                            r7 = (ViewGroup) parent;
                            if (r7.getWidth() >= i && r7.getHeight() >= i2) {
                                if (r7 != 0) {
                                    View view2 = view;
                                    int i3 = iDip2Px;
                                    int i4 = iDip2Px2;
                                    InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                                    ?? r1 = StringBuilderCache.get();
                                    r1.append("expandViewTouchArea: ");
                                    r1.append(view2);
                                    r1.append(", ");
                                    r1.append(r7);
                                    interfaceC699930RQuLJFF.d(StringBuilderCache.release(r1));
                                    TouchDelegate touchDelegate = r7.getTouchDelegate();
                                    if (touchDelegate instanceof C1228560hxz) {
                                        C1228560hxz c1228560hxz = (C1228560hxz) touchDelegate;
                                        C1228650hy8 c1228650hy8 = new C1228650hy8(i3, i4, null, view2, r7);
                                        c1228560hxz.getClass();
                                        ((ArrayList) c1228560hxz.LIZ).add(c1228650hy8);
                                        return;
                                    }
                                    C1228560hxz c1228560hxz2 = new C1228560hxz(view2);
                                    r7.setTouchDelegate(c1228560hxz2);
                                    ((ArrayList) c1228560hxz2.LIZ).add(new C1228650hy8(i3, i4, null, view2, r7));
                                    return;
                                }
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
