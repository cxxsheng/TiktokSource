package X;

import com.ss.android.ugc.aweme.socialrelation.pack.PackScene;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Epz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381000Epz {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final boolean LIZJ;
    public C381080Eq7 LIZLLL;

    public C381000Epz(PackScene scene, String enterFrom, List ids, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.LIZ = enterFrom;
        this.LIZIZ = ids;
        this.LIZJ = z;
        this.LIZLLL = new C381080Eq7();
    }
}
