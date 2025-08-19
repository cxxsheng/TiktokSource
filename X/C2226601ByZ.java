package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ByZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226601ByZ {
    public final BdpAppContext LIZ;
    public final C2226501ByP LIZIZ;
    public IBulletLifecycleListener LIZJ;

    public C2226601ByZ(BdpAppContext bdpAppContext, C2226501ByP bdpBulletContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(bdpBulletContext, "bdpBulletContext");
        this.LIZ = bdpAppContext;
        this.LIZIZ = bdpBulletContext;
    }
}
