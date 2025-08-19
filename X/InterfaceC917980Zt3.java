package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Zt3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC917980Zt3 {
    public static final SettingKey LIZ;

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Boolean] */
    static {
        C917990Zt4 c917990Zt4 = new C917990Zt4();
        c917990Zt4.LIZ = "enable_pb_requests";
        c917990Zt4.LIZIZ = "PB 请求开关";
        c917990Zt4.LIZLLL = Boolean.class;
        c917990Zt4.LIZJ = Boolean.TRUE;
        boolean zIsEnableSettingPreload = SlowFuncOpt.isEnableSettingPreload();
        c917990Zt4.LJI = zIsEnableSettingPreload;
        LIZ = new SettingKey(c917990Zt4.LIZ, c917990Zt4.LIZIZ, c917990Zt4.LIZJ, c917990Zt4.LIZLLL, c917990Zt4.LJFF, c917990Zt4.LJ, zIsEnableSettingPreload);
    }
}
