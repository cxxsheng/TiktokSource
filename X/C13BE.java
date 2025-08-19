package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13BE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13BE extends C0ISC {
    public static final C13BI LIZIZ = new Object() { // from class: X.13BI
    };
    public static final ConcurrentHashMap<String, C13BE> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentLinkedDeque<String> LIZLLL = new ConcurrentLinkedDeque<>();

    public C13BE(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
    }
}
