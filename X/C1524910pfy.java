package X;

import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import com.lynx.tasm.LynxView;
import kotlin.Lazy;

/* renamed from: X.0pfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524910pfy {
    public static C1524880pfv LIZ(C1524930pg0 c1524930pg0, LynxView lynxView) {
        ArgusContainerDelegate argusContainerDelegateLIZIZ;
        C1524450pfE c1524450pfELIZ;
        BulletContext context;
        if (c1524930pg0 != null && (context = c1524930pg0.getContext()) != null) {
            argusContainerDelegateLIZIZ = context.getArgusContainerDelegate();
        } else {
            Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
            argusContainerDelegateLIZIZ = C1517240pTb.LIZ().LIZIZ();
        }
        if (argusContainerDelegateLIZIZ == null || (c1524450pfELIZ = C1523950peQ.LIZ(argusContainerDelegateLIZIZ, lynxView)) == null) {
            return null;
        }
        return new C1524880pfv(c1524450pfELIZ);
    }
}
