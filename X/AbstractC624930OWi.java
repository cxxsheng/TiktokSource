package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC624930OWi<T> implements InterfaceC624960OWl {
    public abstract void LIZ(Context context, T t2, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo);

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(InterfaceC2346711Gmo interfaceC2346711Gmo, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onFail(0, msg);
        }
        ((InterfaceC624950OWk) this).logE(msg);
    }
}
