package X;

import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Comparator;

/* renamed from: X.0dsg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071510dsg<T> implements Comparator {
    public static final C1071510dsg<T> a = new C1071510dsg<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3 = (QUIModule) obj;
        Object obj4 = (QUIModule) obj2;
        if (obj3 instanceof InterfaceC1071520dsh) {
            if (obj4 instanceof InterfaceC1071520dsh) {
                return ((InterfaceC1071520dsh) obj3).getPriority() - ((InterfaceC1071520dsh) obj4).getPriority();
            }
            return -1;
        }
        if (obj4 instanceof InterfaceC1071520dsh) {
            return 1;
        }
        return 0;
    }
}
