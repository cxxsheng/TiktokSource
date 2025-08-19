package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ByJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226441ByJ {
    public final BdpAppContext LIZ;
    public final C2226471ByM LIZIZ;
    public IBulletLifecycleListener LIZJ;

    public C2226441ByJ(BdpAppContext bdpAppContext, C2226471ByM bulletContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        this.LIZ = bdpAppContext;
        this.LIZIZ = bulletContext;
    }
}
