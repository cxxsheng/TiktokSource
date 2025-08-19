package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13BD, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13BD extends C0ISC {
    public static final C13BH LIZIZ = new Object() { // from class: X.13BH
    };
    public static final ConcurrentHashMap<String, C13BD> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentLinkedDeque<String> LIZLLL = new ConcurrentLinkedDeque<>();

    public C13BD(String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
    }
}
