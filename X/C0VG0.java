package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ugc.aweme.account.business.experiment.AccountCertIdReportSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VG0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VG0 extends C0VG1 {
    public final /* synthetic */ Function0<Unit> LIZLLL;
    public final /* synthetic */ Function2<C795340V1t, C797980VBx, Unit> LJ;
    public final /* synthetic */ Function2<C795340V1t, Map<String, String>, Unit> LJFF;
    public final /* synthetic */ Map<String, String> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0VFz] */
    @Override // X.C0VIV
    public final void LIZ(final Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZLLL.invoke();
        String string = bundle.getString("auth_token");
        String string2 = bundle.getString("token_verifier");
        String packageName = this.LIZ.getPackageName();
        String strLIZIZ = C0H84.LIZIZ(C0H84.LIZ(this.LIZ, packageName));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((C0VF9) C0VF9.LJII()).LJIIIIZZ(this.LIZIZ, packageName, strLIZIZ, string, string2, this.LIZJ, new AbsApiCall<C795340V1t>() { // from class: X.0VFz
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                C0VG1 c0vg1 = this;
                Bundle bundle2 = bundle;
                c0vg1.getClass();
                C797980VBx c797980VBxLJFF = C0VG1.LJFF(bundle2);
                c797980VBxLJFF.LIZJ = jCurrentTimeMillis;
                if (baseApiResponse.success) {
                    C0VG0 c0vg0 = (C0VG0) this;
                    c0vg0.getClass();
                    AccountLog.LIZJ("openApi", "sdk auth login success");
                    c0vg0.LJ.invoke(baseApiResponse, c797980VBxLJFF);
                    return;
                }
                C0VG0 c0vg02 = (C0VG0) this;
                c0vg02.getClass();
                AccountLog.LIZJ("openApi", "sdk auth login failed");
                c0vg02.LJFF.invoke(baseApiResponse, c0vg02.LJI);
            }
        });
        if (AccountCertIdReportSettings.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("1026218754");
        }
    }

    @Override // X.C0VIV
    public final void LJ(C0V1C msg) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZLLL.invoke();
        C795340V1t c795340V1t = new C795340V1t(false, 10047);
        if (msg.LIZIZ) {
            i = -1001;
        } else {
            i = -1004;
        }
        c795340V1t.error = i;
        c795340V1t.mDetailErrorCode = i;
        try {
            if (!TextUtils.isEmpty(msg.LIZJ)) {
                String str2 = msg.LIZJ;
                Intrinsics.checkExpressionValueIsNotNull(str2, "msg.platformErrorCode");
                c795340V1t.mDetailErrorCode = Integer.parseInt(str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ac.group_onekey.GroupShareLoginAdapter", "gerres1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (TextUtils.isEmpty(msg.LIZLLL)) {
            str = msg.LJ;
        } else {
            str = msg.LIZLLL;
        }
        c795340V1t.mDetailErrorMsg = str;
        C797980VBx extra = C0VG1.LJFF(msg.LJFF);
        Intrinsics.checkNotNullParameter(extra, "extra");
        AccountLog.LIZJ("openApi", "sdk auth login failed");
        this.LJFF.invoke(c795340V1t, this.LJI);
        if (AccountCertIdReportSettings.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("1026218754");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0VG0(Function0<Unit> function0, Function2<? super C795340V1t, ? super C797980VBx, Unit> function2, Function2<? super C795340V1t, ? super Map<String, String>, Unit> function22, Map<String, String> map, FragmentActivity fragmentActivity, String str, HashMap<String, String> map2) {
        super(fragmentActivity, str, map2);
        this.LIZLLL = function0;
        this.LJ = function2;
        this.LJFF = function22;
        this.LJI = map;
    }
}
