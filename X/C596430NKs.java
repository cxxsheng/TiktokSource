package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.factory.WindowDiscoveryHolderFactory;
import com.bytedance.android.window.shop.holder.factory.WindowDynamicHolderFactory;
import com.bytedance.android.window.shop.holder.factory.WindowHeaderHolderFactory;
import com.bytedance.android.window.shop.holder.factory.WindowHotsaleHolderFactory;
import com.bytedance.android.window.shop.holder.factory.WindowProductHolderFactory;
import com.bytedance.android.window.shop.holder.factory.WindowVideoHolderFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596430NKs extends C0NJ3 {
    public static final C596430NKs LIZ = new C596430NKs();
    public static final List<C0NJ3> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C0NJ3[]{WindowProductHolderFactory.LIZ, WindowDiscoveryHolderFactory.LIZ, WindowVideoHolderFactory.LIZ, WindowHotsaleHolderFactory.LIZ, WindowDynamicHolderFactory.LIZ, WindowHeaderHolderFactory.LIZ});

    @Override // X.C0NJ3
    public final Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> LIZIZ() {
        List<C0NJ3> list = LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0NJ3) it.next()).LIZIZ());
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = MapsKt__MapsKt.plus((Map) next, (Map) it2.next());
            }
            return (Map) next;
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }

    @Override // X.C0NJ3
    public final C0NL6<? extends C0NPE> LIZ(int i, Fragment fragment, C606080Nj9 config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Iterator<T> it = LIZIZ.iterator();
        while (it.hasNext()) {
            C0NL6<? extends C0NPE> c0nl6LIZ = ((C0NJ3) it.next()).LIZ(i, fragment, config);
            if (c0nl6LIZ != null) {
                return c0nl6LIZ;
            }
        }
        final View view = new View(fragment.requireContext());
        return new C0NL6<C0NPE>(view) { // from class: X.0NKt
            @Override // X.C0NL6
            public final void l2(C0NPE vo) {
                Intrinsics.checkNotNullParameter(vo, "vo");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
            }
        };
    }
}
