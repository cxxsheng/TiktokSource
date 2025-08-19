package X;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Dam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346090Dam<T> implements InterfaceC322680Ce7<T> {
    public final ConcurrentHashMap<String, WeakReference<T>> LIZ = new ConcurrentHashMap<>();
    public final ReferenceQueue<T> LIZIZ = new ReferenceQueue<>();
}
