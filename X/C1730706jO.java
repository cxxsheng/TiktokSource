package X;

import java.util.Comparator;

/* renamed from: X.06jO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1730706jO<T> implements Comparator {
    public static final C1730706jO<T> a = new C1730706jO<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        AbstractC1730806jP abstractC1730806jP = (AbstractC1730806jP) obj;
        AbstractC1730806jP abstractC1730806jP2 = (AbstractC1730806jP) obj2;
        if (abstractC1730806jP.LIZ() > abstractC1730806jP2.LIZ()) {
            return -1;
        }
        if (abstractC1730806jP.LIZ() < abstractC1730806jP2.LIZ()) {
            return 1;
        }
        return 0;
    }
}
