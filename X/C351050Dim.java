package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0Dim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351050Dim implements InterfaceC351080Dip {
    public final InterfaceC351070Dio LIZ;
    public final String LIZIZ;

    public C351050Dim(C351030Dik c351030Dik) {
        this.LIZ = c351030Dik.LIZ;
        this.LIZIZ = c351030Dik.LIZIZ;
    }

    public final void LIZ(int i, String str, String str2) {
        str2.getClass();
        for (String str3 : str2.split(System.getProperty("line.separator"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("│ ");
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.getClass();
            this.LIZ.LIZ(i, strRelease);
        }
    }

    @Override // X.InterfaceC351080Dip
    public final void log(int i, String str, String str2) {
        String strRelease;
        String str3;
        str2.getClass();
        int i2 = 0;
        if (str != null && str.length() != 0 && (str3 = this.LIZIZ) != str && (str3 == null || str == null || str3.length() != str.length() || !str3.equals(str))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = this.LIZIZ;
        }
        this.LIZ.LIZ(i, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        byte[] bytes = str2.getBytes();
        int length = bytes.length;
        if (length <= 4000) {
            LIZ(i, strRelease, str2);
            this.LIZ.LIZ(i, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            do {
                LIZ(i, strRelease, new String(bytes, i2, Math.min(length - i2, ReportExperiment.REPORT_RANDOM_MAX)));
                i2 += ReportExperiment.REPORT_RANDOM_MAX;
            } while (i2 < length);
            this.LIZ.LIZ(i, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }
}
