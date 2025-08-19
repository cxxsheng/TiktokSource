package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19664211pt implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C19663511pm LIZ;

    public static C19664211pt LIZJ(C19663511pm pageAppearance) {
        Intrinsics.checkNotNullParameter(pageAppearance, "pageAppearance");
        return new C19664211pt(pageAppearance);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C19664211pt() {
        int i = 0;
        this(new C19663511pm(null, i, i, i, 255));
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudienceGameDetailCommonState:%s", this.LIZ);
    }

    public C19664211pt(C19663511pm pageAppearance) {
        Intrinsics.checkNotNullParameter(pageAppearance, "pageAppearance");
        this.LIZ = pageAppearance;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19664211pt)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19664211pt) obj).LIZ}, new Object[]{this.LIZ});
    }
}
