package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BW0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BW0 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity, View view) {
        InputMethodManager inputMethodManager;
        if (view != null) {
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            boolean zHideSoftInputFromWindow = false;
            if (!((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0)) {
                Object systemService2 = null;
                if (fragmentActivity != null) {
                    systemService2 = fragmentActivity.getSystemService("input_method");
                }
                if ((systemService2 instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService2) != null) {
                    zHideSoftInputFromWindow = inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Application BaseKeyboardPanel#hide fail retry by fragment context ");
                sb.append(zHideSoftInputFromWindow);
                C1053000dOp.LJI(StringBuilderCache.release(sb));
            }
        }
    }
}
