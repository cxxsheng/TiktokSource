package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.floatlayout.StoreFloatLayout;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;

/* renamed from: X.0NXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599700NXh {
    public static void LIZ(String str) {
        ViewGroup storeRootView;
        if (str == null) {
            return;
        }
        Map<String, Stack<WeakReference<StoreFloatLayout>>> map = StoreFloatLayout.h;
        Stack stack = (Stack) ((LinkedHashMap) map).get(str);
        if (stack == null || stack.empty()) {
            return;
        }
        StoreFloatLayout storeFloatLayout = (StoreFloatLayout) ((Reference) stack.pop()).get();
        if (storeFloatLayout != null && (storeRootView = storeFloatLayout.getStoreRootView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(storeRootView, storeFloatLayout);
        }
        if (stack.empty()) {
            map.remove(str);
        }
    }
}
