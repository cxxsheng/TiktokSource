package X;

import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1783510wP4 {
    public final ToolsLogBusiness LIZ;
    public final String LIZIZ;

    public final void LIZJ() {
        C1G59.LJFF(this.LIZ, this.LIZIZ);
    }

    public /* synthetic */ C1783510wP4(ToolsLogBusiness toolsLogBusiness) {
        this(toolsLogBusiness, "");
    }

    public final void LIZ(String str) {
        C1G59.LIZLLL(this.LIZ, this.LIZIZ, str);
    }

    public final void LJ(String str) {
        C1G59.LJII(this.LIZ, this.LIZIZ, str);
    }

    public final void LJII(Throwable th) {
        C1G59.LJIIIIZZ(this.LIZ, this.LIZIZ, th);
    }

    public final void LJIIJ(String str) {
        C1G59.LJIILJJIL(this.LIZ, this.LIZIZ, str);
    }

    public final void LIZLLL(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LJFF(this.LIZ, subTag);
    }

    public final void LJIIIIZZ(C0RLH traceMsg) {
        Intrinsics.checkNotNullParameter(traceMsg, "traceMsg");
        C1G59.LJIILIIL(this.LIZ, traceMsg.toString());
    }

    public final void LIZIZ(String subTag, String str) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LIZLLL(this.LIZ, subTag, str);
    }

    public final void LJFF(String subTag, String str) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LJII(this.LIZ, subTag, str);
    }

    public final void LJI(String subTag, Throwable th) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LJIIIIZZ(this.LIZ, subTag, th);
    }

    public final void LJIIJJI(String subTag, String str) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C1G59.LJIILJJIL(this.LIZ, subTag, str);
    }

    public C1783510wP4(ToolsLogBusiness logBusiness, String subTag) {
        Intrinsics.checkNotNullParameter(logBusiness, "logBusiness");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ = logBusiness;
        this.LIZIZ = subTag;
    }

    public final void LJIIIZ(C0RLH traceMsg, String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(traceMsg, "traceMsg");
        C1G59.LJIILJJIL(this.LIZ, subTag, traceMsg.toString());
    }
}
