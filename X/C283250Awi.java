package X;

import android.app.Activity;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectSettingService;
import com.ss.android.ugc.aweme.payment.service.PaymentInjectSettingService;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Awi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283250Awi implements C1CZQ {
    public final String LIZ;
    public Map<String, InterfaceC1685090tqK> LIZIZ;

    public C283250Awi() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentForbidRecordAbility[");
        sb.append(hashCode());
        sb.append(']');
        this.LIZ = StringBuilderCache.release(sb);
    }

    @Override // X.C1A9D
    public final void LIZLLL(Map<String, InterfaceC1685090tqK> managers) {
        Intrinsics.checkNotNullParameter(managers, "managers");
        this.LIZIZ = managers;
    }

    @Override // X.C1CZQ
    public final void LJII(final Activity activity, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IPaymentInjectSettingService iPaymentInjectSettingServiceLIZLLL = PaymentInjectSettingService.LIZLLL();
        boolean z2 = false;
        if (iPaymentInjectSettingServiceLIZLLL != null && !iPaymentInjectSettingServiceLIZLLL.LIZ()) {
            ALog.i(this.LIZ, "record screen for test opened, do not forbid record");
        } else {
            if (z) {
                ALog.i(this.LIZ, "need forbid record");
                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0Awg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = this.a.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("final forbid status ");
                        sb.append(z);
                        ALog.i(str, StringBuilderCache.release(sb));
                        if (z) {
                            Window window = activity.getWindow();
                            if (window != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8192, 8192);
                                return;
                            }
                            return;
                        }
                        Window window2 = activity.getWindow();
                        if (window2 == null) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 8192);
                    }
                });
            }
            Map<String, InterfaceC1685090tqK> map = this.LIZIZ;
            if (map != null) {
                for (Map.Entry<String, InterfaceC1685090tqK> entry : map.entrySet()) {
                    if (entry.getValue().LJJIIJZLJL()) {
                        String str = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("manager ");
                        sb.append(entry.getKey());
                        sb.append(" need forbid record");
                        ALog.i(str, StringBuilderCache.release(sb));
                        z2 = true;
                    }
                }
            }
        }
        z = z2;
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0Awg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = this.a.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("final forbid status ");
                sb2.append(z);
                ALog.i(str2, StringBuilderCache.release(sb2));
                if (z) {
                    Window window = activity.getWindow();
                    if (window != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8192, 8192);
                        return;
                    }
                    return;
                }
                Window window2 = activity.getWindow();
                if (window2 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 8192);
            }
        });
    }
}
