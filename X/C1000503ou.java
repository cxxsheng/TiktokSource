package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1000503ou<T> implements Observer {
    public static final C1000503ou<T> a = new C1000503ou<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String currentPagerName;
        AbstractC21647719h2 abstractC21647719h2 = C1252480iaZ.n;
        if (abstractC21647719h2 != null) {
            currentPagerName = abstractC21647719h2.getCurrentPagerName();
        } else {
            currentPagerName = null;
        }
        if (Intrinsics.areEqual(currentPagerName, "page_feed")) {
            Iterator<InterfaceC1000603ov> it = C1252480iaZ.k.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        } else {
            Iterator<InterfaceC1000603ov> it2 = C1252480iaZ.k.iterator();
            while (it2.hasNext()) {
                it2.next().LIZIZ();
            }
        }
    }
}
