package X;

import com.bytedance.dux.popupNotice.DuxPopupNotice;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285191EPy {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public DuxPopupNotice LIZJ;
    public final C2285171EPw LIZLLL;
    public final C2285201EPz LJ;

    public C2285191EPy(Function1 sizeSetter, Function1 callback) {
        Intrinsics.checkNotNullParameter(sizeSetter, "sizeSetter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = null;
        this.LIZIZ = null;
        C2285171EPw c2285171EPw = new C2285171EPw();
        callback.invoke(c2285171EPw);
        this.LIZLLL = c2285171EPw;
        C2285201EPz c2285201EPz = new C2285201EPz();
        sizeSetter.invoke(c2285201EPz);
        this.LJ = c2285201EPz;
    }
}
