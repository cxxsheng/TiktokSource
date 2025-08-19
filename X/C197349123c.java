package X;

import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.123c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197349123c {
    public static final C124W LIZ(String gameId) {
        C19758012Bz c19758012Bz;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(gameId);
        if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null) {
            return LIZIZ(c19758012Bz);
        }
        return null;
    }

    public static final C124W LIZIZ(C19758012Bz c19758012Bz) {
        Intrinsics.checkNotNullParameter(c19758012Bz, "<this>");
        return (C124W) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(C124W.class));
    }

    public static final C124W LIZJ(InterfaceC197421125w interfaceC197421125w) {
        Intrinsics.checkNotNullParameter(interfaceC197421125w, "<this>");
        C19758012Bz c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI();
        if (c19758012BzLJJJJLI != null) {
            return (C124W) c19758012BzLJJJJLI.LIZ(Reflection.getOrCreateKotlinClass(C124W.class));
        }
        return null;
    }
}
