package X;

import android.app.Application;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.routemonitor.RouteLazyConfigImpl;
import com.ss.android.ugc.route_monitor.api.IRouteLazyConfig;
import com.ss.android.ugc.route_monitor.impl.route_in.config.RouteInMonitorConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0icg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253790icg implements IRouteLazyConfig {
    public static final C1253790icg LIZIZ = new C1253790icg();
    public final /* synthetic */ IRouteLazyConfig LIZ;

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final AbstractC1252760ib1 LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1252730iay> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final <T> List<T> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final C1253450ic8 LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1253100ibZ> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1251290iYe> LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1254360idb> LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final C01UM LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<C1253730ica> LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final List<InterfaceC1252720iax> LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final RouteInMonitorConfig LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final Application getApplication() {
        return this.LIZ.getApplication();
    }

    @Override // com.ss.android.ugc.route_monitor.api.IRouteLazyConfig
    public final boolean isDebug() {
        return this.LIZ.isDebug();
    }

    public C1253790icg() {
        IRouteLazyConfig iRouteLazyConfigLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRouteLazyConfig.class, false);
        if (serviceFromMap != null) {
            iRouteLazyConfigLJIIL = (IRouteLazyConfig) serviceFromMap;
        } else {
            iRouteLazyConfigLJIIL = RouteLazyConfigImpl.LJIIL();
        }
        Intrinsics.checkExpressionValueIsNotNull(iRouteLazyConfigLJIIL, "ServiceManager.get().get…teLazyConfig::class.java)");
        this.LIZ = iRouteLazyConfigLJIIL;
    }
}
