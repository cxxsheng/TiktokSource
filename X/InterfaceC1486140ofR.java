package X;

import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.IHostMiniAppCard;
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

/* renamed from: X.0ofR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1486140ofR extends InterfaceC1486110ofO {
    IHostPerformanceHelper LIZ();

    InterfaceC1486120ofP LIZIZ();

    IHostPerformanceMonitor LIZJ();

    IHostApp LJ();

    IHostMiniAppCard LJII();

    IHostVerify LJIIIIZZ();

    IHostCheckLive LJIIJJI();

    IHostBusiness LJIIL();

    IHostLiveAd LJIILIIL();

    InterfaceC1429040nBL LJIILLIIL();

    IHostFeed LJIJ();

    IHostLiveOpenPlatform LJIJJ();

    InterfaceC1604770rkm LJJII();

    IHostAction action();

    IHostContext appContext();

    InterfaceC940870aTy config();

    IHostLog log();

    InterfaceC936960aNf monitor();

    IHostNetwork network();

    IHostShare share();

    IHostUser user();
}
