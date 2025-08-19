package X;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;

/* renamed from: X.0VG1, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VG1 implements C0VIV {
    public final Context LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;

    public static C797980VBx LJFF(Bundle bundle) {
        long j;
        long j2;
        if (bundle == null) {
            return new C797980VBx();
        }
        C797980VBx c797980VBx = new C797980VBx();
        Bundle bundle2 = bundle.getBundle("server_app_original_result");
        long j3 = 0;
        c797980VBx.LIZ = bundle.getLong("monitor_start_activity_time", 0L);
        c797980VBx.LIZIZ = bundle.getLong("monitor_server_app_callback_time", 0L);
        if (bundle2 != null) {
            j = bundle2.getLong("server_app_auth_wait_sdk_init_time", 0L);
        } else {
            j = 0;
        }
        c797980VBx.LJ = j;
        if (bundle2 != null) {
            j2 = bundle2.getLong("server_app_start_request_get_token_time", 0L);
        } else {
            j2 = 0;
        }
        c797980VBx.LJFF = j2;
        if (bundle2 != null) {
            j3 = bundle2.getLong("server_app_end_request_get_token_time", 0L);
        }
        c797980VBx.LJI = j3;
        int i = -1;
        if (bundle2 != null) {
            i = bundle2.getInt("server_app_is_cold_launch", -1);
        }
        c797980VBx.LIZLLL = i;
        return c797980VBx;
    }

    public C0VG1(Context context, String str, Map<String, String> map) {
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
