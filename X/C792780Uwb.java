package X;

import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Comparator;

/* renamed from: X.0Uwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792780Uwb<T> implements Comparator {
    public static final C792780Uwb<T> a = new C792780Uwb<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3 = (QUIModule) obj;
        Object obj4 = (QUIModule) obj2;
        if (obj3 instanceof InterfaceC792730UwW) {
            if (obj4 instanceof InterfaceC792730UwW) {
                return ((InterfaceC792730UwW) obj4).priority() - ((InterfaceC792730UwW) obj3).priority();
            }
            return -1;
        }
        if (obj4 instanceof InterfaceC792730UwW) {
            return 1;
        }
        return 0;
    }
}
