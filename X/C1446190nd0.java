package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0nd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446190nd0 extends AbstractC1446310ndC {
    public StartLiveViewModel LIZ;

    public C1446190nd0() {
        TokenCert.with("bpea-live_start_live_network_check_user_interceptor");
    }

    public final String LIZJ() {
        StartLiveViewModel startLiveViewModel = this.LIZ;
        if (startLiveViewModel != null && startLiveViewModel.vl1() != null && this.LIZ.vl1().getValue() != null) {
            return this.LIZ.vl1().getValue().name();
        }
        return LiveMode.VIDEO.name();
    }

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL c1446400ndL) throws Resources.NotFoundException {
        String string;
        Context context = c1446400ndL.LIZJ.LIZ;
        if (((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().childrenManagerForbidCreateLiveRoom()) {
            String string2 = context.getResources().getString(R.string.__res_0x7f119371);
            C1478810oTc.LIZIZ(context, string2);
            String strLIZJ = LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CanUserStartLiveInterceptor");
            sb.append(string2);
            C639100OvJ.LIZIZ(strLIZJ, "child_forbidden", StringBuilderCache.release(sb));
            CoreLinkTrace.LJIIJ("game_broadcast_core_trace_check_params_click_start", "child_forbidden", LiveMode.valueOf(LIZJ()));
        } else if (((IHostContext) ServiceManager.getService(IHostContext.class)).isNeedProtectUnderage()) {
            if (this.LIZ.vl1() != null && this.LIZ.vl1().getValue() == LiveMode.ACQUAINTANCE) {
                string = context.getResources().getString(R.string.__res_0x7f11b108);
            } else {
                string = context.getResources().getString(R.string.__res_0x7f11b107);
            }
            C1478810oTc.LIZIZ(context, string);
            String strLIZJ2 = LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CanUserStartLiveInterceptor");
            sb2.append(string);
            C639100OvJ.LIZIZ(strLIZJ2, "protect_underage", StringBuilderCache.release(sb2));
            CoreLinkTrace.LJIIJ("game_broadcast_core_trace_check_params_click_start", "protect_underage", LiveMode.valueOf(LIZJ()));
        } else {
            c1446400ndL.process();
            return;
        }
        StartLiveViewModel startLiveViewModel = this.LIZ;
        if (startLiveViewModel != null) {
            InterfaceC1162204Zt<Message> interfaceC1162204ZtXl1 = startLiveViewModel.Xl1();
            StartLiveViewModel.A4.getClass();
            interfaceC1162204ZtXl1.setValue(C1445680ncB.LIZ(10, null));
        }
    }
}
