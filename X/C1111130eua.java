package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.marketing.api.IMarketingFakeIconService;
import com.ss.android.ugc.aweme.marketing.impl.service.MarketingFakeIconService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0eua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1111130eua implements InterfaceC1110430etS {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ C20518415Al f;

    @Override // X.InterfaceC1110430etS
    public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILIIL(C1110350etK c1110350etK) {
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIJI(C1110240et9 c1110240et9) {
    }

    @Override // X.InterfaceC1110430etS
    public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        IMarketingFakeIconService iMarketingFakeIconServiceLIZIZ = MarketingFakeIconService.LIZIZ();
        if (iMarketingFakeIconServiceLIZIZ != null) {
            iMarketingFakeIconServiceLIZIZ.LIZ();
            C1111120euZ.a.LJII(c1110350etK, c1110230et8);
        }
        this.d.invoke();
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
        C20518415Al c20518415Al = this.f;
        String str = this.a;
        String str2 = this.b;
        c20518415Al.getClass();
        DesktopAppServiceImpl.LJIIZILJ().LIZLLL(str, str2);
        this.e.invoke();
    }

    @Override // X.InterfaceC1110430etS
    public final void LIZIZ(C1110350etK c1110350etK, String str) {
        C20518415Al c20518415Al = this.f;
        String str2 = this.a;
        String str3 = this.b;
        c20518415Al.getClass();
        DesktopAppServiceImpl.LJIIZILJ().LIZLLL(str2, str3);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveHostBusiness$29_onDesktopShowFailed");
        transmitHandler.post(new Runnable() { // from class: X.0eub
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.invoke();
            }
        });
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
        if (c1110250etA.LIZJ.equals("cancel") || c1110250etA.LIZJ.equals("close")) {
            C20518415Al c20518415Al = this.f;
            String str = this.a;
            String str2 = this.b;
            c20518415Al.getClass();
            DesktopAppServiceImpl.LJIIZILJ().LIZLLL(str, str2);
            this.e.invoke();
        }
    }

    @Override // X.InterfaceC1110430etS
    public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
        String str = c1110250etA.LIZJ;
        if (c1110250etA.LJ.equals("add_pop_long_pic_teach") && !str.equals(IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE.getType())) {
            return;
        }
        if (c1110250etA.LJ.equals("widget_quick_addition") && (str.equals(IDesktopInstallListener.WidgetGuideClickType.CLICK_FINISH_TYPE.getType()) || str.equals(IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE.getType()))) {
            return;
        }
        C20518415Al c20518415Al = this.f;
        String str2 = this.a;
        String str3 = this.b;
        c20518415Al.getClass();
        DesktopAppServiceImpl.LJIIZILJ().LIZLLL(str2, str3);
        this.e.invoke();
    }

    public C1111130eua(C20518415Al c20518415Al, String str, String str2, Function0 function0, Function0 function02, Function0 function03) {
        this.f = c20518415Al;
        this.a = str;
        this.b = str2;
        this.c = function0;
        this.d = function02;
        this.e = function03;
    }
}
