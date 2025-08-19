package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0f2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116140f2f implements InterfaceC1117050f48 {
    public final /* synthetic */ C1116520f3H a;
    public final /* synthetic */ C1110470etW b;
    public final /* synthetic */ String c;
    public final /* synthetic */ InterfaceC1116160f2h d;

    @Override // X.InterfaceC1117050f48
    public final void LIZ(Bundle bundle) {
        InterfaceC1112950exW interfaceC1112950exW = this.b.LIZJ;
        if (interfaceC1112950exW != null) {
            interfaceC1112950exW.LIZLLL(C1116340f2z.LIZJ(bundle, this.c, false));
        }
        InterfaceC1116160f2h interfaceC1116160f2h = this.d;
        if (interfaceC1116160f2h != null) {
            interfaceC1116160f2h.onClickClose();
        }
    }

    @Override // X.InterfaceC1117050f48
    public final void LIZIZ(Bundle bundle) {
        InterfaceC1112950exW interfaceC1112950exW = this.b.LIZJ;
        if (interfaceC1112950exW != null) {
            interfaceC1112950exW.LIZ(C1116340f2z.LIZJ(bundle, this.c, false));
        }
        InterfaceC1116160f2h interfaceC1116160f2h = this.d;
        if (interfaceC1116160f2h != null) {
            interfaceC1116160f2h.LIZ(bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    @Override // X.InterfaceC1117050f48
    public final void LIZJ(Bundle bundle) {
        ?? LJIILL;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "小组件已添加至桌面";
        C1116520f3H c1116520f3H = this.a;
        if (c1116520f3H != null && (LJIILL = c1116520f3H.LJIILL()) != 0 && LJIILL.length() > 0) {
            objectRef.element = LJIILL;
        }
        if (!((String) objectRef.element).equals("empty")) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DesktopGuideStrategyAdapter$getSystemGuideListener$1_onInstallSuccess");
            transmitHandler.postDelayed(new Runnable() { // from class: X.086c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALog.i("DesktopGuideStrategyAdapter", "getSystemGuideListener onInstallSuccess, activity is activity");
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), objectRef.element, 1).show();
                }
            }, 500L);
        }
        ALog.i("DesktopGuideStrategyAdapter", "getSystemGuideListener finish Toast");
        InterfaceC1112950exW interfaceC1112950exW = this.b.LIZJ;
        if (interfaceC1112950exW != null) {
            interfaceC1112950exW.LIZIZ(C1116340f2z.LIZJ(bundle, this.c, false));
        }
        InterfaceC1116160f2h interfaceC1116160f2h = this.d;
        if (interfaceC1116160f2h != null) {
            interfaceC1116160f2h.LIZJ(bundle);
        }
    }

    public C1116140f2f(C1116520f3H c1116520f3H, C1110470etW c1110470etW, String str, InterfaceC1116160f2h interfaceC1116160f2h) {
        this.a = c1116520f3H;
        this.b = c1110470etW;
        this.c = str;
        this.d = interfaceC1116160f2h;
    }
}
