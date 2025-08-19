package X;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fhe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318031Fhe {
    public static final C2318031Fhe LIZ = new C2318031Fhe();
    public static InterfaceC2318041Fhf LIZIZ = new InterfaceC2318041Fhf() { // from class: X.1Fhg
        @Override // X.InterfaceC2318041Fhf
        public final void d(String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // X.InterfaceC2318041Fhf
        public final void e(String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // X.InterfaceC2318041Fhf
        public final void e(String tag, String message, Throwable exception) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(exception, "exception");
        }

        @Override // X.InterfaceC2318041Fhf
        public final boolean getEnabled() {
            return false;
        }

        @Override // X.InterfaceC2318041Fhf
        public final void i(String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // X.InterfaceC2318041Fhf
        public final void w(String tag, String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
        }
    };

    public static void LIZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (LIZIZ.getEnabled()) {
            LIZIZ.d(Intrinsics.stringPlus("EPKN-", tag), message);
        }
    }

    public static void LIZJ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (LIZIZ.getEnabled()) {
            LIZIZ.i(Intrinsics.stringPlus("EPKN-", tag), message);
        }
    }

    public static void LIZLLL(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (LIZIZ.getEnabled()) {
            LIZIZ.w(Intrinsics.stringPlus("EPKN-", tag), message);
        }
    }

    public static void LIZIZ(String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (th != null) {
            InterfaceC2318041Fhf interfaceC2318041Fhf = LIZIZ;
            LIZ.getClass();
            interfaceC2318041Fhf.e(Intrinsics.stringPlus("EPKN-", tag), message, th);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LIZIZ.e(Intrinsics.stringPlus("EPKN-", tag), message);
    }
}
