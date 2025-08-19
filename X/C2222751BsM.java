package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222751BsM {
    public static final ConcurrentHashMap<String, C2222501Brx> LIZ = new ConcurrentHashMap<>();

    public static C2222501Brx LIZ(String chapterId) {
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        return LIZ.get(chapterId);
    }
}
