package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676690QZk {
    public final UIEvent<Boolean> LIZ;

    public C676690QZk() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DuetSwitchMainSceneStates:%s", this.LIZ);
    }

    public C676690QZk(Object obj) {
        this.LIZ = new UIEvent<>(Boolean.TRUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C676690QZk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C676690QZk) obj).LIZ}, new Object[]{this.LIZ});
    }
}
