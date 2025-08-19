package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12uV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19947612uV {
    public static final Aweme LIZ(C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(c19948512ue, "<this>");
        Object objLIZIZ = c19948512ue.LIZIZ("aweme");
        if (objLIZIZ instanceof Aweme) {
            return (Aweme) objLIZIZ;
        }
        return null;
    }

    public static final C19948512ue LIZJ(String str) {
        Intrinsics.checkNotNullParameter(C19948512ue.LIZJ, "<this>");
        C19948512ue c19948512ue = new C19948512ue();
        c19948512ue.LJIIJJI(str, "awemeId");
        return c19948512ue;
    }

    public static final C19948512ue LIZIZ(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(C19948512ue.LIZJ, "<this>");
        C19948512ue c19948512ue = new C19948512ue();
        c19948512ue.LJIIJJI(aweme, "aweme");
        c19948512ue.LJIIJJI(str, "enterType");
        return c19948512ue;
    }
}
