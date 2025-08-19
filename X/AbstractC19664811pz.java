package X;

import android.app.Dialog;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.bytedance.android.gamecp.base.gamedetail.ShowType;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19664811pz implements InterfaceC19661511pS {
    public final ShowType LIZIZ;
    public C19661111pO LIZJ;

    @Override // X.InterfaceC19661511pS
    public void LJ(Dialog dialog) {
    }

    public final C19661111pO LJI() {
        if (this.LIZJ == null) {
            ShowType showType = this.LIZIZ;
            if (showType == ShowType.FLOAT) {
                int iLIZIZ = C826900WPd.LIZIZ(375.0f);
                int iLJII = C826900WPd.LJII() - (C826900WPd.LIZIZ(20.0f) * 2);
                int iLIZIZ2 = C826900WPd.LIZIZ(700.0f);
                if (iLIZIZ2 <= iLJII) {
                    iLJII = iLIZIZ2;
                }
                int iLIZIZ3 = C826900WPd.LIZIZ(12.0f);
                this.LIZJ = new C19661111pO(this.LIZIZ, iLIZIZ, iLJII, iLIZIZ3, iLIZIZ3, iLIZIZ3, iLIZIZ3, 0, 0, C826900WPd.LIZIZ(20.0f), C826900WPd.LIZIZ(20.0f), 8388693);
            } else {
                this.LIZJ = new C19661111pO(showType, 4094);
            }
        }
        C19661111pO c19661111pO = this.LIZJ;
        if (c19661111pO == null) {
            return new C19661111pO(this.LIZIZ, 4094);
        }
        return c19661111pO;
    }

    public AbstractC19664811pz(ShowType showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        this.LIZIZ = showType;
    }

    public static void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getFitsSystemWindows()) {
            ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: X.1CLF
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    if (windowInsetsCompat.getSystemWindowInsetTop() != 0) {
                        windowInsetsCompat = windowInsetsCompat.replaceSystemWindowInsets(windowInsetsCompat.getSystemWindowInsetLeft(), 0, windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                    }
                    return ViewCompat.onApplyWindowInsets(view2, windowInsetsCompat);
                }
            });
            ViewCompat.setFitsSystemWindows(view, true);
        }
        if (view instanceof ViewGroup) {
            Iterator<View> it = UtilityKotlinExtentionsKt.LIZ((ViewGroup) view).iterator();
            while (it.hasNext()) {
                LJFF(it.next());
            }
        }
    }

    @Override // X.InterfaceC19661511pS
    public void LIZIZ(Dialog dialog) {
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (Build.VERSION.SDK_INT >= 28) {
            Window window = dialog.getWindow();
            if (window != null) {
                attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.layoutInDisplayCutoutMode = 1;
                }
            } else {
                attributes = null;
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
    }
}
