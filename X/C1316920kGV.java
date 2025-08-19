package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kGV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316920kGV {
    public final C1317600kHb LIZ;
    public final Map<String, Aweme> LIZIZ;

    public final boolean LIZ() {
        C1314450kCW c1314450kCWLIZJ;
        C1314450kCW c1314450kCWLIZIZ = this.LIZ.LIZIZ();
        if (((c1314450kCWLIZIZ == null || !c1314450kCWLIZIZ.LIZLLL()) && ((c1314450kCWLIZJ = this.LIZ.LIZJ()) == null || !c1314450kCWLIZJ.LIZLLL())) || !this.LIZIZ.isEmpty()) {
            return false;
        }
        return true;
    }

    public C1316920kGV(C1317600kHb persistence) {
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        this.LIZ = persistence;
        this.LIZIZ = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Map<String, ? extends Aweme> awemes) {
        String strLIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        ((LinkedHashMap) this.LIZIZ).clear();
        C1314450kCW c1314450kCWLIZJ = this.LIZ.LIZJ();
        if (c1314450kCWLIZJ != null && (strLIZ2 = c1314450kCWLIZJ.LIZ()) != null) {
            this.LIZIZ.put(strLIZ2, ((LinkedHashMap) awemes).get(strLIZ2));
        }
        C1314450kCW c1314450kCWLIZIZ = this.LIZ.LIZIZ();
        if (c1314450kCWLIZIZ != null && (strLIZ = c1314450kCWLIZIZ.LIZ()) != null) {
            this.LIZIZ.put(strLIZ, ((LinkedHashMap) awemes).get(strLIZ));
        }
    }
}
