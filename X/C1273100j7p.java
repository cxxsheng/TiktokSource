package X;

import com.bytedance.libcore.context.SAppContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273100j7p implements InterfaceC1273120j7r {
    public static final C1273100j7p LIZ = new C1273100j7p();
    public static InterfaceC1273120j7r LIZIZ;

    public static void LIZIZ(String msg, String tag) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public static void LIZ(String msg, String tag) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tag, "tag");
        SAppContext.LIZ.isDebug();
    }

    @Override // X.InterfaceC1273120j7r
    public final void log(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1273120j7r interfaceC1273120j7r = LIZIZ;
        if (interfaceC1273120j7r != null) {
            interfaceC1273120j7r.log(tag, msg);
        }
    }

    @Override // X.InterfaceC1273120j7r
    public final void log(String tag, Throwable error) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC1273120j7r interfaceC1273120j7r = LIZIZ;
        if (interfaceC1273120j7r != null) {
            interfaceC1273120j7r.log(tag, error);
        }
    }
}
