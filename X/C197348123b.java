package X;

import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.123b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197348123b {
    public static final C197407125i LIZ(InterfaceC197421125w interfaceC197421125w) {
        Intrinsics.checkNotNullParameter(interfaceC197421125w, "<this>");
        C19758012Bz c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI();
        if (c19758012BzLJJJJLI != null) {
            return (C197407125i) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class));
        }
        return null;
    }

    public static final C124M LIZIZ(C19758012Bz c19758012Bz) {
        Intrinsics.checkNotNullParameter(c19758012Bz, "<this>");
        return (C124M) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(C197407125i.class));
    }

    public static final C124M LIZJ(String gameId) {
        C19758012Bz c19758012Bz;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(gameId);
        if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null) {
            return LIZIZ(c19758012Bz);
        }
        return null;
    }
}
