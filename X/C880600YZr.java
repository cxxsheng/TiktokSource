package X;

import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.ss.android.common.applog.GlobalContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880600YZr implements InterfaceC880620YZt {
    @Override // X.InterfaceC880620YZt
    public final boolean LIZ(InterfaceC880610YZs observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        int i = observer.getLocation().top;
        int i2 = observer.getLocation().bottom;
        int i3 = i2 - i;
        int iLIZIZ = observer.LIZIZ();
        if (i >= iLIZIZ || i2 - (i3 / 2) < iLIZIZ) {
            if (i >= iLIZIZ && i < ScreenUtils.getScreenHeight(GlobalContext.getContext()) / 2 && i2 > ScreenUtils.getScreenHeight(GlobalContext.getContext()) / 2) {
                return true;
            }
            return false;
        }
        return true;
    }
}
