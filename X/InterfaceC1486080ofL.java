package X;

import com.bytedance.android.livehostapi.IMiddleHostService;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IHostUser;

/* renamed from: X.0ofL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1486080ofL extends InterfaceC1486140ofR, IMiddleHostService {
    @Override // X.InterfaceC1486140ofR
    IHostPerformanceHelper LIZ();

    @Override // X.InterfaceC1486140ofR
    C1EP5 LIZIZ();

    /* renamed from: LIZLLL */
    IHostPerformanceMonitor LIZJ();

    /* renamed from: LJFF */
    InterfaceC1604770rkm LJJII();

    /* renamed from: LJI */
    IHostLog log();

    /* renamed from: LJIIIZ */
    InterfaceC940870aTy config();

    /* renamed from: LJIIJ */
    InterfaceC936960aNf monitor();

    /* renamed from: LJIILJJIL */
    IHostContext appContext();

    /* renamed from: LJIIZILJ */
    IHostShare share();

    /* renamed from: LJIJI */
    IHostBusiness LJIIL();

    /* renamed from: LJIJJLI */
    InterfaceC1429040nBL LJIILLIIL();

    /* renamed from: LJIL */
    IHostUser user();

    /* renamed from: LJJ */
    IHostLiveAd LJIILIIL();

    /* renamed from: LJJI */
    IHostVerify LJIIIIZZ();

    /* renamed from: LJJIFFI */
    IHostAction action();

    /* renamed from: LJJIII */
    IHostNetwork network();

    /* renamed from: LJJIIJ */
    IHostApp LJ();
}
