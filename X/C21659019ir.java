package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21659019ir {
    public static final C21659019ir LJI = new C21659019ir(new String[]{"https://log.snssdk.com/service/2/app_log/", "https://applog.snssdk.com/service/2/app_log/"}, new String[]{"https://rtlog.snssdk.com/service/2/app_log/", "https://rtapplog.snssdk.com/service/2/app_log/"}, new String[]{"https://log.snssdk.com/service/2/device_register/", "https://log.snssdk.com/service/2/device_register/"}, new String[]{"https://ichannel.snssdk.com/service/2/app_alert_check/"}, new String[]{"https://log.snssdk.com/service/2/app_log/", "https://applog.snssdk.com/service/2/app_log/"});
    public final String[] LIZ;
    public final String[] LIZIZ;
    public final String[] LIZJ;
    public final String[] LIZLLL;
    public final String[] LJ;
    public final String LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(":\nmApplogURL : ");
        sb.append(this.LIZ);
        sb.append("\nmApplogTimelyUrl : ");
        sb.append(this.LIZIZ);
        sb.append("\nmDeviceRegisterUrl : ");
        sb.append(this.LIZLLL);
        sb.append("\nmAppActiveUrl : ");
        sb.append(this.LIZJ);
        sb.append("\nmApplogSettingsUrl : ");
        sb.append("https://log.snssdk.com/service/2/log_settings/");
        sb.append("\n\nmApplogFallbackUrl : ");
        sb.append(this.LJ);
        sb.append("\nmApplogSettingsFallbackUrl : ");
        sb.append("https://log.snssdk.com/service/2/log_settings/");
        sb.append("\nmApplogMonitorUrl : ");
        sb.append(this.LJFF);
        sb.append("\nmUserProfileUrl : ");
        sb.append("https://dpprofile.snssdk.com");
        sb.append("\n\n\n\n");
        return StringBuilderCache.release(sb);
    }

    public C21659019ir(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5) {
        this.LIZ = strArr;
        this.LIZIZ = strArr2;
        this.LIZJ = strArr4;
        this.LIZLLL = strArr3;
        this.LJ = strArr5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("log.snssdk.com");
        sb.append("/service/2/app_log_monitor/");
        this.LJFF = StringBuilderCache.release(sb);
    }
}
