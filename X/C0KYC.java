package X;

import Y.AObjectS21S0000000_12;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: X.0KYC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYC implements InterfaceC527130Kf6 {
    public final String LIZ;
    public Bitmap.CompressFormat LIZIZ = Bitmap.CompressFormat.PNG;
    public final SimpleDateFormat LIZJ;

    @Override // X.InterfaceC527130Kf6
    public final String LIZIZ() {
        String str;
        Locale locale = Locale.getDefault();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%s/IMG_%s");
        if (this.LIZIZ == Bitmap.CompressFormat.JPEG) {
            str = ".jpeg";
        } else {
            str = ".png";
        }
        sb.append(str);
        return String.format(locale, StringBuilderCache.release(sb), this.LIZ, this.LIZJ.format(new Date()));
    }

    @Override // X.InterfaceC527130Kf6
    public final String LIZ() {
        String str;
        Locale locale = Locale.getDefault();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%s/IMG_%s");
        if (this.LIZIZ == Bitmap.CompressFormat.JPEG) {
            str = ".jpeg";
        } else {
            str = ".png";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append("_random");
        return String.format(locale, strRelease, this.LIZ, StringBuilderCache.release(sb2));
    }

    public final String LIZJ() {
        String str;
        Locale locale = Locale.getDefault();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%s/IMG_%s");
        if (this.LIZIZ == Bitmap.CompressFormat.JPEG) {
            str = ".jpeg";
        } else {
            str = ".png";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append("_frame");
        return String.format(locale, strRelease, this.LIZ, StringBuilderCache.release(sb2));
    }

    public C0KYC(String str) {
        String strLIZIZ;
        if (TextUtils.isEmpty(str)) {
            strLIZIZ = (String) C19870712i6.LIZ(new AObjectS21S0000000_12(1), new AObjectS21S0000000_12(2));
        } else {
            strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(str, null);
        }
        File file = new File(strLIZIZ, UGCMonitor.TYPE_PHOTO);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.LIZ = file.getAbsolutePath();
        this.LIZJ = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
    }
}
