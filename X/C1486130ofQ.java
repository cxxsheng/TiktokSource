package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.IBaseHostServiceForSaas$CC;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ofQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486130ofQ implements InterfaceC1486080ofL {
    public final InterfaceC1486140ofR LIZ;
    public Boolean LIZIZ;

    @Override // X.InterfaceC1486110ofO
    public final /* synthetic */ void LJIILL() {
        IBaseHostServiceForSaas$CC.$default$videoContext(this);
    }

    @Override // X.InterfaceC1486140ofR
    public final C1EP5 LIZIZ() {
        return (C1EP5) C687302fU.LIZ(C1EP5.class, this.LIZ.LIZIZ());
    }

    @Override // X.InterfaceC1486080ofL, X.InterfaceC1486140ofR
    public final IHostPerformanceHelper LIZ() {
        if (this.LIZ.LIZ() == null) {
            return null;
        }
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LIZ() instanceof IHostPerformanceHelper)) {
            return this.LIZ.LIZ();
        }
        return (IHostPerformanceHelper) C687302fU.LIZ(IHostPerformanceHelper.class, this.LIZ.LIZ());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final IHostPerformanceMonitor LIZJ() {
        if (this.LIZ.LIZJ() == null) {
            return null;
        }
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LIZJ() instanceof IHostPerformanceMonitor)) {
            return this.LIZ.LIZJ();
        }
        return (IHostPerformanceMonitor) C687302fU.LIZ(IHostPerformanceMonitor.class, this.LIZ.LIZJ());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1604770rkm LJJII() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJJII() instanceof InterfaceC1604770rkm)) {
            return this.LIZ.LJJII();
        }
        return (InterfaceC1604770rkm) C687302fU.LIZ(InterfaceC1604770rkm.class, this.LIZ.LJJII());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final IHostLog log() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.log() instanceof IHostLog)) {
            return this.LIZ.log();
        }
        return (IHostLog) C687302fU.LIZ(IHostLog.class, this.LIZ.log());
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostMiniAppCard LJII() {
        if (this.LIZ.LJII() == null) {
            return null;
        }
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJII() instanceof IHostMiniAppCard)) {
            return this.LIZ.LJII();
        }
        return (IHostMiniAppCard) C687302fU.LIZ(IHostMiniAppCard.class, this.LIZ.LJII());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC940870aTy config() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.config() instanceof InterfaceC940870aTy)) {
            return this.LIZ.config();
        }
        return (InterfaceC940870aTy) C687302fU.LIZ(InterfaceC940870aTy.class, this.LIZ.config());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC936960aNf monitor() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.monitor() instanceof InterfaceC936960aNf)) {
            return this.LIZ.monitor();
        }
        return (InterfaceC936960aNf) C687302fU.LIZ(InterfaceC936960aNf.class, this.LIZ.monitor());
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostCheckLive LJIIJJI() {
        if (this.LIZ.LJIIJJI() == null) {
            return null;
        }
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJIIJJI() instanceof IHostCheckLive)) {
            return this.LIZ.LJIIJJI();
        }
        return (IHostCheckLive) C687302fU.LIZ(IHostCheckLive.class, this.LIZ.LJIIJJI());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final IHostContext appContext() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.appContext() instanceof IHostContext)) {
            return this.LIZ.appContext();
        }
        return (IHostContext) C687302fU.LIZ(IHostContext.class, this.LIZ.appContext());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public final IHostShare share() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.share() instanceof IHostShare)) {
            return this.LIZ.share();
        }
        return (IHostShare) C687302fU.LIZ(IHostShare.class, this.LIZ.share());
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostFeed LJIJ() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJIJ() instanceof IHostFeed)) {
            return this.LIZ.LJIJ();
        }
        return (IHostFeed) C687302fU.LIZ(IHostFeed.class, this.LIZ.LJIJ());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIJI, reason: merged with bridge method [inline-methods] */
    public final IHostBusiness LJIIL() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJIIL() instanceof IHostBusiness)) {
            return this.LIZ.LJIIL();
        }
        return (IHostBusiness) C687302fU.LIZ(IHostBusiness.class, this.LIZ.LJIIL());
    }

    @Override // X.InterfaceC1486140ofR
    public final IHostLiveOpenPlatform LJIJJ() {
        if (this.LIZ.LJIJJ() == null) {
            return null;
        }
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJIJJ() instanceof IHostLiveOpenPlatform)) {
            return this.LIZ.LJIJJ();
        }
        return (IHostLiveOpenPlatform) C687302fU.LIZ(IHostLiveOpenPlatform.class, this.LIZ.LJIJJ());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJIJJLI, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1429040nBL LJIILLIIL() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJIILLIIL() instanceof InterfaceC1429040nBL)) {
            return this.LIZ.LJIILLIIL();
        }
        return (InterfaceC1429040nBL) C687302fU.LIZ(InterfaceC1429040nBL.class, this.LIZ.LJIILLIIL());
    }

    @Override // com.bytedance.android.livehostapi.IMiddleHostService
    /* renamed from: LJIL, reason: merged with bridge method [inline-methods] */
    public final IHostUser user() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.user() instanceof IHostUser)) {
            return this.LIZ.user();
        }
        return (IHostUser) C687302fU.LIZ(IHostUser.class, this.LIZ.user());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final IHostLiveAd LJIILIIL() {
        if (this.LIZ.LJIILIIL() == null) {
            return null;
        }
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJIILIIL() instanceof IHostLiveAd)) {
            return this.LIZ.LJIILIIL();
        }
        return (IHostLiveAd) C687302fU.LIZ(IHostLiveAd.class, this.LIZ.LJIILIIL());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public final IHostVerify LJIIIIZZ() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJIIIIZZ() instanceof IHostVerify)) {
            return this.LIZ.LJIIIIZZ();
        }
        return (IHostVerify) C687302fU.LIZ(IHostVerify.class, this.LIZ.LJIIIIZZ());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJIII, reason: merged with bridge method [inline-methods] */
    public final IHostNetwork network() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.network() instanceof IHostNetwork)) {
            return this.LIZ.network();
        }
        return (IHostNetwork) C687302fU.LIZ(IHostNetwork.class, this.LIZ.network());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJIIJ, reason: merged with bridge method [inline-methods] */
    public final IHostApp LJ() {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.LJ() instanceof IHostApp)) {
            return this.LIZ.LJ();
        }
        return (IHostApp) C687302fU.LIZ(IHostApp.class, this.LIZ.LJ());
    }

    @Override // X.InterfaceC1486140ofR
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public final IHostAction action() throws JSONException {
        if (LJJIIZ() && LiveFlavorUtils.isDouyin && (this.LIZ.action() instanceof IHostAction)) {
            return this.LIZ.action();
        }
        IHostAction iHostAction = (IHostAction) C687302fU.LIZ(IHostAction.class, this.LIZ.action());
        if (iHostAction == null) {
            LJJIIJZLJL("ProxyUtil return null ");
            if (this.LIZ.action() == null) {
                LJJIIJZLJL("mBaseHostService.action is null");
            } else if (this.LIZ.action() instanceof IHostAction) {
                return this.LIZ.action();
            }
        }
        return iHostAction;
    }

    public final boolean LJJIIZ() throws NoSuchMethodException, SecurityException {
        if (C1486150ofS.LIZ) {
            return true;
        }
        if (this.LIZIZ == null) {
            try {
                Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.config.LiveSettingKeysHelper").getMethod("get_LIVE_ENABLE_HOST_REFLECT_OPT", new Class[0]);
                method.setAccessible(true);
                this.LIZIZ = (Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv33.liv88", "reasetk", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.LIZIZ = Boolean.FALSE;
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.liv33.liv88", "reasetk", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                this.LIZIZ = Boolean.FALSE;
            } catch (NoSuchMethodException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.liv33.liv88", "reasetk", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                this.LIZIZ = Boolean.FALSE;
            } catch (InvocationTargetException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.liv33.liv88", "reasetk", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                this.LIZIZ = Boolean.FALSE;
            }
        }
        return this.LIZIZ.booleanValue();
    }

    public C1486130ofQ(InterfaceC1486140ofR interfaceC1486140ofR) {
        this.LIZ = interfaceC1486140ofR;
    }

    public static void LJJIIJZLJL(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("error_msg", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv33.liv88", "moe", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (ServiceManager.getService(InterfaceC936960aNf.class) != null) {
            ((InterfaceC936960aNf) ServiceManager.getService(InterfaceC936960aNf.class)).monitorEvent("ttlive_init_service_error", new JSONObject(), new JSONObject(), jSONObject);
        }
    }
}
