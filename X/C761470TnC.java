package X;

import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761470TnC {
    public final PublishPageParams LIZ;
    public final C761500TnF LIZIZ;
    public final FloatManager LIZJ;
    public final C759820TkX LIZLLL;
    public final C758940Tj7 LJ;
    public final LoginManager LJFF;
    public final C0SRB LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C761470TnC) {
            return CheckNpe.checkEqual(((C761470TnC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RootSceneParams:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C761470TnC(PublishPageParams pageParams, C761500TnF saveStateManager, FloatManager floatManager, C759820TkX navigatorManager, C758940Tj7 keyboardWatcher, LoginManager loginManager, C0SRB componentLoadConditions) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        Intrinsics.checkNotNullParameter(saveStateManager, "saveStateManager");
        Intrinsics.checkNotNullParameter(floatManager, "floatManager");
        Intrinsics.checkNotNullParameter(navigatorManager, "navigatorManager");
        Intrinsics.checkNotNullParameter(keyboardWatcher, "keyboardWatcher");
        Intrinsics.checkNotNullParameter(loginManager, "loginManager");
        Intrinsics.checkNotNullParameter(componentLoadConditions, "componentLoadConditions");
        this.LIZ = pageParams;
        this.LIZIZ = saveStateManager;
        this.LIZJ = floatManager;
        this.LIZLLL = navigatorManager;
        this.LJ = keyboardWatcher;
        this.LJFF = loginManager;
        this.LJI = componentLoadConditions;
    }
}
