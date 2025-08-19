package X;

import com.bytedance.ies.android.base.runtime.depend.IALogDepend;
import com.bytedance.ies.android.base.runtime.depend.IAdThirdTrackerDepend;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.android.base.runtime.depend.INetworkDepend;
import com.bytedance.ies.android.base.runtime.depend.IPermissionDepend;
import com.bytedance.ies.android.base.runtime.depend.IPointDepend;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.ies.android.base.runtime.depend.IUserDepend;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.init.BDASdkRuntimeInitializer", imports = {}))
/* renamed from: X.0qdH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561680qdH {
    public IHostContextDepend LIZ;
    public IAppLogDepend LIZIZ;
    public IMonitorDepend LIZJ;
    public IThreadPoolExecutorDepend LIZLLL;
    public INetworkDepend LJ;
    public IHostStyleUIDepend LJFF;
    public IAdThirdTrackerDepend LJI;
    public IHostRouterDepend LJII;
    public IPermissionDepend LJIIIIZZ;
    public IPointDepend LJIIIZ;
    public IUserDepend LJIIJ;
    public IALogDepend LJIIJJI;
    public InterfaceC603002Gr LJIIL;

    public final void LIZ() {
        synchronized (C1544500qBZ.LIZ) {
            Intrinsics.checkNotNullParameter(this, "initializer");
            if (C1544500qBZ.LJIIL) {
                return;
            }
            C1544500qBZ.LIZIZ = this.LIZIZ;
            C1544500qBZ.LIZJ = this.LIZJ;
            C1544500qBZ.LIZLLL = this.LIZ;
            C1544500qBZ.LJ = this.LJFF;
            C1544500qBZ.LJFF = this.LIZLLL;
            C1544500qBZ.LJI = this.LJI;
            C1544500qBZ.LJII = this.LJII;
            C1544500qBZ.LJIIIIZZ = this.LJIIIIZZ;
            C1544500qBZ.LJIIIZ = this.LJIIIZ;
            C1544500qBZ.LJIIJ = this.LJIIJ;
            C1544500qBZ.LJIIJJI = this.LJIIJJI;
            C1561650qdE.LJIIIIZZ = this.LJ;
            C1544500qBZ.LJIIL = true;
        }
    }
}
