package X;

import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xVY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825970xVY extends SearchPropMobEvent {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPropMobEvent$ClickPropSearchButton:%s", this.LIZ);
    }

    public C1825970xVY(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterMethod;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825970xVY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1825970xVY) obj).LIZ}, new Object[]{this.LIZ});
    }
}
