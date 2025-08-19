package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TF3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TF3 {
    public final String LIZ;

    public C0TF3(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ = subTag;
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0TF4.LIZJ.LJFF(this.LIZ, msg);
    }

    public final void LIZIZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0TF4.LIZJ.LJI(this.LIZ, e);
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0TF4.LIZJ.LJIIJJI(this.LIZ, msg);
    }
}
