package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0IpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482660IpZ {
    public static void LIZ(final SchemaInfo schemaInfo, final String str, final Long l, final String str2, final boolean z, final int i, final String str3) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.0IpY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C481720Io3 c481720Io3 = new C481720Io3("bdp_plugin_load", schemaInfo);
                c481720Io3.LIZIZ(str, "load_status");
                c481720Io3.LIZIZ(l, "load_duration");
                c481720Io3.LIZIZ(str2, Constants.PACKAGE_NAME);
                c481720Io3.LIZIZ(Boolean.valueOf(z), "is_silent");
                c481720Io3.LIZIZ(Integer.valueOf(i), "error_code");
                c481720Io3.LIZIZ(str3, "error_msg");
                c481720Io3.LIZ();
            }
        });
    }
}
