package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.window.shop.home.tab.WindowTabFragmentBase;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609950NpO {
    public static final CopyOnWriteArrayList<WindowTabFragmentBase> LIZ = new CopyOnWriteArrayList<>();

    public static WindowTabFragmentBase LIZ(long j, final String categoryId, final String categoryName) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        CopyOnWriteArrayList<WindowTabFragmentBase> copyOnWriteArrayList = LIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            ECLogService.INSTANCE.tag("window_first_frame_opt").i("window_tab_fragment_pre_create");
            WindowTabFragmentBase windowTabFragmentBaseRemove = copyOnWriteArrayList.remove(0);
            WindowTabFragmentBase windowTabFragmentBase = windowTabFragmentBaseRemove;
            windowTabFragmentBase.getClass();
            windowTabFragmentBase.e.observe(windowTabFragmentBase, new Observer() { // from class: X.0Nlg
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    InterfaceC607640Nlf interfaceC607640Nlf = (InterfaceC607640Nlf) obj;
                    if (interfaceC607640Nlf != null) {
                        interfaceC607640Nlf.LIZ(categoryId, categoryName);
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(windowTabFragmentBaseRemove, "apply(...)");
            return windowTabFragmentBase;
        }
        return C609940NpN.LIZ(100, categoryId, categoryName, j, false);
    }
}
