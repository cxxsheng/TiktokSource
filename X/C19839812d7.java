package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.12d7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19839812d7 {
    public static int LIZ;
    public static final List<InterfaceC19840012d9> LIZIZ = new ArrayList();

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
    }

    public static void LIZLLL(View view, InterfaceC19840012d9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (view != null && Build.VERSION.SDK_INT >= 30) {
            ViewCompat.setWindowInsetsAnimationCallback(view, null);
        } else {
            ((ArrayList) LIZIZ).remove(listener);
        }
    }

    public static int LIZ(Context context, Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
        int iAbs = Math.abs(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getBottom() - rect.bottom);
        int iLIZIZ = LIZIZ(context);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (iAbs <= iLIZIZ + resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android"))) {
            LIZ = iAbs;
            return 0;
        }
        return iAbs - LIZ;
    }

    public static void LIZJ(final Window window, final InterfaceC19840012d9 listener, final View view) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (window != null) {
            if (view != null && Build.VERSION.SDK_INT >= 30) {
                ViewCompat.setWindowInsetsAnimationCallback(view, new WindowInsetsAnimationCompat.Callback() { // from class: X.1INN
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                    public final WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
                        Intrinsics.checkNotNullParameter(insets, "insets");
                        Intrinsics.checkNotNullParameter(runningAnimations, "runningAnimations");
                        View view2 = view;
                        if (view2.hasWindowFocus() && view2.hasFocus()) {
                            Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
                            Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
                            Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                            Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
                            Insets insetsLIZ = Insets.LIZ(Insets.LIZIZ(insets2.left - insets3.left, insets2.top - insets3.top, insets2.right - insets3.right, insets2.bottom - insets3.bottom), Insets.LIZ);
                            Intrinsics.checkNotNullExpressionValue(insetsLIZ, "let(...)");
                            listener.LIZ(Math.abs(insetsLIZ.bottom - insetsLIZ.top));
                            return insets;
                        }
                        listener.LIZ(0);
                        return insets;
                    }
                });
                return;
            }
            if ((window.getAttributes().flags & 512) != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 512);
            }
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById == null) {
                return;
            }
            C20224513y4.LIZ(listener, LIZIZ);
            Object tag = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getTag(-8);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(tag, bool)) {
                return;
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            Context context = window.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            intRef.element = LIZ(context, window);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.12d8
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Window window2 = window;
                    Context context2 = window2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    int iLIZ = C19839812d7.LIZ(context2, window2);
                    if (intRef.element != iLIZ) {
                        listener.LIZ(iLIZ);
                        Iterator it = ((ArrayList) C19839812d7.LIZIZ).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC19840012d9) it.next()).LIZ(iLIZ);
                        }
                        intRef.element = iLIZ;
                    }
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setTag(-8, bool);
        }
    }
}
