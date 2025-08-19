package X;

import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174860gZN extends AbstractC621880OKp<C1174860gZN> {
    public C1174860gZN() {
        super("ec_search_dynamic_tab_monitor");
    }

    public final void LJ(String errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        LIZJ(PushMessageHelper.ERROR_TYPE, errorType);
    }

    public final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZJ(PushMessageHelper.ERROR_MESSAGE, msg);
    }
}
