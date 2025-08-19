package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21223317um {
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((InterfaceC21223717uq) C1486800ogV.LIZ(InterfaceC21223717uq.class)).LJIIJJI(tag, msg);
    }

    public static final void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((InterfaceC21223717uq) C1486800ogV.LIZ(InterfaceC21223717uq.class)).LJII(tag, msg);
    }

    public static final void LIZIZ(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            ((InterfaceC21223717uq) C1486800ogV.LIZ(InterfaceC21223717uq.class)).LLI(tag, msg, th);
        } else {
            ((InterfaceC21223717uq) C1486800ogV.LIZ(InterfaceC21223717uq.class)).LLI(tag, msg, null);
        }
    }

    public static final void LJ(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            ((InterfaceC21223717uq) C1486800ogV.LIZ(InterfaceC21223717uq.class)).LLILLL(tag, msg, th);
        } else {
            ((InterfaceC21223717uq) C1486800ogV.LIZ(InterfaceC21223717uq.class)).LLILLL(tag, msg, null);
        }
    }

    public static /* synthetic */ void LIZJ(int i, String str, String str2, Throwable th) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            th = null;
        }
        LIZIZ(str, str2, th);
    }
}
