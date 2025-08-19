package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13G7, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13G7<ORIGIN_MODEL> {
    public final C13GU LIZ;

    public abstract void LIZIZ(C13GA<ORIGIN_MODEL> c13ga, C13GI<ORIGIN_MODEL> c13gi);

    public C13G7() {
        C13GU c13gu = new C13GU();
        c13gu.LIZ = "request_failed";
        c13gu.LIZIZ = "请求失败";
        this.LIZ = c13gu;
    }

    public final void LIZ(C13GA<ORIGIN_MODEL> chain, C13GI<ORIGIN_MODEL> c13gi) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (chain.LJ.LJFF) {
            if (c13gi != null) {
                Exception exc = new Exception("This task was canceled.");
                C13GU c13gu = this.LIZ;
                c13gu.LIZJ = "This task was canceled.";
                c13gi.LIZIZ(exc, chain, c13gu);
                return;
            }
            return;
        }
        LIZIZ(chain, c13gi);
    }
}
