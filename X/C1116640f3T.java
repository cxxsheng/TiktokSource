package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.guide.init.InitWidgetSDKUtils;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1116640f3T extends AbstractC464630I3u {
    public static Disposable LIZJ;
    public final C1116390f34 LIZ;
    public final String LIZIZ;

    public C1116640f3T(C1116390f34 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = "DirectAddWidgetStrategy";
    }

    public final void LIZJ(Context context, C1116390f34 config, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        final String str = config.LIZIZ;
        if (str.length() == 0) {
            str = "小组件已添加至桌面";
        }
        if (Intrinsics.areEqual(str, "empty")) {
            return;
        }
        if (!z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DirectAddWidgetStrategy_showResultToast");
            transmitHandler.post(new Runnable() { // from class: X.0evN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ActivityStack.getValidTopActivity();
                    InitWidgetSDKUtils.LIZ.showToast("添加失败，去设置开快捷方式权限");
                }
            });
            return;
        }
        String str2 = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showResultToast Success, toast is ");
        sb.append(str);
        ALog.i(str2, StringBuilderCache.release(sb));
        if (!str.equals("empty")) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "DirectAddWidgetStrategy_showResultToast");
            transmitHandler2.post(new Runnable() { // from class: X.0evY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    String str3 = this.a.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showResultToast Success, activity is ");
                    sb2.append(validTopActivity);
                    ALog.i(str3, StringBuilderCache.release(sb2));
                    InitWidgetSDKUtils.LIZ.showToast(str);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a7  */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.0f3h, X.0f3l] */
    @Override // X.AbstractC464630I3u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ(android.content.Context r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1116640f3T.LIZIZ(android.content.Context, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, android.os.Bundle):void");
    }

    public static void LIZLLL(final C1116640f3T c1116640f3T, final Context context, final C1116390f34 c1116390f34, long j, final Bundle bundle, int i) {
        if ((i & 4) != 0) {
            j = 250;
        }
        if ((i & 8) != 0) {
            bundle = null;
        }
        c1116640f3T.getClass();
        C0I4L.LIZ(context, c1116390f34.LIZ);
        String str = c1116640f3T.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryRequestPinWidget: config: ");
        sb.append(c1116390f34);
        ALog.i(str, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DirectAddWidgetStrategy_checkInstallStatus");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0f3S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = this.a.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryRequestPinWidget: key is ");
                sb2.append(c1116390f34.LIZ.getValue());
                sb2.append(", result ");
                AppWidgetUtils.LIZ.getClass();
                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                AppWidgetKey appWidgetKey = c1116390f34.LIZ;
                installStatusUtilLIZIZ.getClass();
                sb2.append(InstallStatusUtil.LJIIIIZZ(appWidgetKey));
                ALog.i(str2, StringBuilderCache.release(sb2));
                InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
                AppWidgetKey appWidgetKey2 = c1116390f34.LIZ;
                installStatusUtilLIZIZ2.getClass();
                if (InstallStatusUtil.LJIIIIZZ(appWidgetKey2)) {
                    InterfaceC1116770f3g interfaceC1116770f3g = c1116390f34.LJIIJ;
                    if (interfaceC1116770f3g != null) {
                        interfaceC1116770f3g.LIZIZ(bundle);
                    }
                    this.a.LIZJ(context, c1116390f34, true);
                    return;
                }
                InterfaceC1116770f3g interfaceC1116770f3g2 = c1116390f34.LJIIJ;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZLLL(bundle);
                }
                this.a.LIZJ(context, c1116390f34, false);
            }
        }, j);
    }
}
