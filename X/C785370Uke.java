package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785370Uke {
    public final Map<String, List<C1522310pbm>> LIZ;
    public final Map<String, C1522300pbl> LIZIZ;
    public C0UT2 LIZJ;
    public int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785370Uke) {
            return CheckNpe.checkEqual(((C785370Uke) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConfigWithSwitch:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C785370Uke(Map<String, ? extends List<C1522310pbm>> content, Map<String, C1522300pbl> contentV2, C0UT2 settings) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentV2, "contentV2");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LIZ = content;
        this.LIZIZ = contentV2;
        this.LIZJ = settings;
        this.LIZLLL = -1;
    }
}
