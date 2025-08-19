package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0DRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343500DRx extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    public C343500DRx() {
        super("ec_inflow_lynx_card_monitor");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("type", str, c330210CqG);
        appendParam("status", this.b, c330210CqG);
        appendParam("uid", ECUserService.INSTANCE.getCurrentUserId(), c330210CqG);
        String serverDeviceId = ECAppInfoService.INSTANCE.getServerDeviceId();
        if (serverDeviceId == null) {
            serverDeviceId = "";
        }
        appendParam("did", serverDeviceId, c330210CqG);
        appendParam("log_id", this.c, c330210CqG);
        appendParam("error_code", this.d, c330210CqG);
        appendParam("error_msg", this.e, c330210CqG);
        appendParam(PushMessageHelper.ERROR_TYPE, this.f, c330210CqG);
    }
}
