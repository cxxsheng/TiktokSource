package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.core.IAppInfo;

/* renamed from: X.0IpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482590IpS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IAppInfo iAppInfo, String str, String str2) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_auth_alert_result", iAppInfo);
        builder.kv("auth_type", str);
        builder.kv("fail_type", str2);
        builder.kv("result", "fail");
        builder.build().flush();
    }
}
