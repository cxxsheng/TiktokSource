package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: X.0KXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C523270KXi implements InterfaceC527130Kf6 {
    public final String LIZ;
    public Bitmap.CompressFormat LIZIZ = Bitmap.CompressFormat.PNG;
    public final SimpleDateFormat LIZJ;

    public C523270KXi() {
        File file = new File(AVServiceImpl.LIZ().shortVideoDir(), UGCMonitor.TYPE_PHOTO);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.LIZ = file.getAbsolutePath();
        this.LIZJ = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
    }

    @Override // X.InterfaceC527130Kf6
    public String LIZIZ() {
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
    public String LIZ() {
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
}
