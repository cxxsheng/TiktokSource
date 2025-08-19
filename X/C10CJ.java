package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CJ {
    public static final C10CJ LIZIZ = new C10CJ("theater_main_v2");
    public static final C10CJ LIZJ = new C10CJ("theater_movie_v2");
    public static final C10CJ LIZLLL = new C10CJ("theater_tv_v2");
    public static final C10CJ LJ = new C10CJ("theater_series_v2");
    public static final C10CJ LJFF = new C10CJ("theater_variety_v2");
    public static final C10CJ LJI = new C10CJ("theater_child");
    public static final C10CJ LJII = new C10CJ("theater_anime");
    public static final C10CJ LJIIIIZZ = new C10CJ("theater_documentary");
    public static final C10CJ LJIIIZ = new C10CJ("game_main");
    public static final C10CJ LJIIJ = new C10CJ("child_main");
    public static final C10CJ LJIIJJI = new C10CJ("child_anime_ip");
    public static final C10CJ LJIIL = new C10CJ("child_ggl");
    public static final C10CJ LJIILIIL = new C10CJ("child_anime");
    public static final C10CJ LJIILJJIL = new C10CJ("no_match");
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadChannelPageKey:%s", this.LIZ);
    }

    public C10CJ(String keyValue) {
        Intrinsics.checkNotNullParameter(keyValue, "keyValue");
        this.LIZ = keyValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10CJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C10CJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
