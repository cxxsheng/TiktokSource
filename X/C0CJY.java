package X;

import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJY, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJY {
    @JvmStatic
    public static final C0CJW LIZ(List createConfigs) {
        Intrinsics.checkNotNullParameter(createConfigs, "createConfigs");
        Iterator it = createConfigs.iterator();
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJbLIZ = null;
        while (it.hasNext()) {
            interfaceC315720CJbLIZ = ((InterfaceC315730CJc) it.next()).LIZ(interfaceC315720CJbLIZ);
        }
        return new C0CJW(interfaceC315720CJbLIZ);
    }
}
