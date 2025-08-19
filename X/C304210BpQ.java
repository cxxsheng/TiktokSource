package X;

import java.util.Comparator;

/* renamed from: X.0BpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304210BpQ<T> implements Comparator {
    public static final C304210BpQ<T> a = new C304210BpQ<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return (int) (((InterfaceC304160BpL) obj2).LIZ().getPriority() - ((InterfaceC304160BpL) obj).LIZ().getPriority());
    }
}
