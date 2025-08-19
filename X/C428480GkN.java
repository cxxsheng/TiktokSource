package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0GkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428480GkN {
    public final List<C428460GkL> LIZ;

    public C428480GkN() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PresetSDKRequestAigcParamList:%s", this.LIZ);
    }

    public C428480GkN(Object obj) {
        this.LIZ = new CopyOnWriteArrayList();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C428480GkN)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C428480GkN) obj).LIZ}, new Object[]{this.LIZ});
    }
}
