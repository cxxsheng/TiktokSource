package X;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ncJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445760ncJ extends AbstractC1446310ndC {
    public StartLiveViewModel LIZ;

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL chain) {
        LiveMode value;
        String str;
        long j;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtXl1;
        InterfaceC1162204Zt<C1445510nbu> interfaceC1162204ZtZl1;
        C1445510nbu value2;
        InterfaceC1162204Zt<C1445510nbu> interfaceC1162204ZtZl12;
        C1445510nbu value3;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        Intrinsics.checkNotNullParameter(chain, "chain");
        StartLiveViewModel startLiveViewModel = this.LIZ;
        if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        StartLiveViewModel startLiveViewModel2 = this.LIZ;
        if (startLiveViewModel2 == null || (interfaceC1162204ZtZl12 = startLiveViewModel2.zl1()) == null || (value3 = interfaceC1162204ZtZl12.getValue()) == null || (str = value3.LIZIZ) == null) {
            str = "";
        }
        StartLiveViewModel startLiveViewModel3 = this.LIZ;
        if (startLiveViewModel3 != null && (interfaceC1162204ZtZl1 = startLiveViewModel3.zl1()) != null && (value2 = interfaceC1162204ZtZl1.getValue()) != null) {
            j = value2.LIZ;
        } else {
            j = 0;
        }
        if (value == LiveMode.THIRD_PARTY && j > 1 && !TextUtils.isEmpty(str)) {
            StartLiveViewModel startLiveViewModel4 = this.LIZ;
            if (startLiveViewModel4 != null && (interfaceC1162204ZtXl1 = startLiveViewModel4.Xl1()) != null) {
                StartLiveViewModel.A4.getClass();
                interfaceC1162204ZtXl1.setValue(C1445680ncB.LIZ(10, null));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_pc_live_application_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("obs_audit_status", String.valueOf(j))), new Object[0]);
            C639100OvJ.LIZIZ("THIRD_PARTY", "check obsAuditStatus failed", "ReviewPcListInterceptorV2check obsAuditStatus failed");
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
            Context context = chain.LIZJ.LIZ;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            iBaseBrowserService.buildFullScreenWebPage(context, str).jump();
            return;
        }
        chain.process();
    }
}
