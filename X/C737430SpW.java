package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737430SpW {
    public static InterfaceC699930RQu LIZ = new InterfaceC699930RQu() { // from class: X.0SpX
        @Override // X.InterfaceC699930RQu
        public final void d(String str) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Sticker");
            sb.append("->");
            sb.append(str);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC699930RQu
        public final void e(String str) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Sticker");
            sb.append("->");
            sb.append(str);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC699930RQu
        public final void i(String str) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Sticker");
            sb.append("->");
            sb.append(str);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC699930RQu
        public final void w(String str) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Sticker");
            sb.append("->");
            sb.append(str);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC699930RQu
        public final void LIZ(Throwable th) {
            String message;
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Sticker");
            sb.append("->");
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }
    };
    public static boolean LIZIZ;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!LIZIZ) {
            return;
        }
        LIZ.d(msg);
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.e(msg);
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ.i(msg);
    }
}
