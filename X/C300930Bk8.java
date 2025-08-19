package X;

import java.util.Comparator;

/* renamed from: X.0Bk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300930Bk8<T> implements Comparator {
    public static final C300930Bk8<T> a = new C300930Bk8<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return (int) (((InterfaceC300900Bk5) obj2).LIZ().getPriority() - ((InterfaceC300900Bk5) obj).LIZ().getPriority());
    }
}
