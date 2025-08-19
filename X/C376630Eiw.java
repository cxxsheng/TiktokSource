package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376630Eiw {
    public final String LIZ;
    public final ConcurrentHashMap<String, InterfaceC376920EjP<?>> LIZIZ;
    public final ConcurrentHashMap<String, InterfaceC376920EjP<?>> LIZJ;

    public C376630Eiw(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = userId;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new ConcurrentHashMap<>();
    }
}
