package X;

import com.bytedance.android.annie.service.appruntime.DegradeStatus;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415770mpw implements InterfaceC282230Av4 {
    public static int a;

    @Override // X.InterfaceC282200Av1
    public final void onPropertyChange(Map<String, ? extends Object> property) {
        Intrinsics.checkNotNullParameter(property, "property");
    }

    @Override // X.InterfaceC282230Av4
    public final boolean onLevelChange(int i) {
        if (i < 0) {
            a = 1;
            C1415780mpx.LIZ(DegradeStatus.liveDegrade, 1, 4);
            return true;
        }
        a = 0;
        C1415780mpx.LIZIZ(DegradeStatus.liveDegrade);
        return true;
    }
}
