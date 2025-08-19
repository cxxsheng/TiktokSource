package X;

import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0evu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111950evu extends AbstractC464630I3u {
    public final C1112020ew1 LIZ;

    @Override // X.AbstractC464630I3u
    public final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.app3.str.dis27", "g", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "ecom_desktop_widget_v2", 31744, 0) != 1) {
            return false;
        }
        return true;
    }

    public C1111950evu(C1112020ew1 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(kotlin.jvm.functions.Function0 r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1111950evu.LIZJ(kotlin.jvm.functions.Function0, android.os.Bundle):void");
    }

    @Override // X.AbstractC464630I3u
    public final void LIZIZ(final Context context, final Function0<Unit> onFinish, final Function0<Unit> onCancel, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MarketingWidgetGuideStrategy_request");
            transmitHandler.post(new Runnable(context, onFinish, onCancel, bundle) { // from class: X.0evv
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0<Unit> b;
                public final /* synthetic */ Function0<Unit> c;
                public final /* synthetic */ Bundle d;

                {
                    this.b = onFinish;
                    this.c = onCancel;
                    this.d = bundle;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(this.b, this.d);
                }
            });
            return;
        }
        LIZJ(onFinish, bundle);
    }
}
