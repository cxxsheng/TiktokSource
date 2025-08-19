package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;

/* renamed from: X.0NZB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NZB {
    public static void LIZ(String str) {
        ViewGroup storeRootView;
        if (str == null) {
            return;
        }
        Map<String, Stack<WeakReference<C0NZ9>>> map = C0NZ9.h;
        Stack stack = (Stack) ((LinkedHashMap) map).get(str);
        if (stack == null || stack.empty()) {
            return;
        }
        C0NZ9 c0nz9 = (C0NZ9) ((Reference) stack.pop()).get();
        if (c0nz9 != null && (storeRootView = c0nz9.getStoreRootView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(storeRootView, c0nz9);
        }
        if (stack.empty()) {
            map.remove(str);
        }
    }
}
