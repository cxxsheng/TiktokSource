package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429120GlP {
    public final String LIZ;
    public Integer LIZIZ;
    public Long LIZJ;
    public Integer LIZLLL;
    public Long LJ;
    public Integer LJFF;
    public String LJI;
    public String LJII;
    public final List<String> LJIIIIZZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftRestoreHandlerDetail:%s", this.LIZ);
    }

    public C429120GlP(String handlerName) {
        Intrinsics.checkNotNullParameter(handlerName, "handlerName");
        this.LIZ = handlerName;
        this.LJIIIIZZ = new ArrayList();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C429120GlP)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C429120GlP) obj).LIZ}, new Object[]{this.LIZ});
    }
}
