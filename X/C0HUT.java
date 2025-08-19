package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.SameCityShowTimesSetting;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: X.0HUT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUT {
    public static final C0HUT LIZJ = new C0HUT();
    public final Keva LIZ = Keva.getRepo("show_same_city_toast_frequency_control");
    public final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyy-MM-dd");

    public final Boolean LIZ(String str) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("total_toast_show_times");
        sb.append(str);
        int i = keva.getInt(StringBuilderCache.release(sb), 0);
        String str2 = this.LIZIZ.format(Calendar.getInstance().getTime());
        Keva keva2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("today_show_toast");
        sb2.append(str);
        if (!TextUtils.equals(keva2.getString(StringBuilderCache.release(sb2), ""), str2) && i < SameCityShowTimesSetting.getToastMaxShowTimes) {
            Keva keva3 = this.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("total_toast_show_times");
            sb3.append(str);
            keva3.storeInt(StringBuilderCache.release(sb3), i + 1);
            Keva keva4 = this.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("today_show_toast");
            sb4.append(str);
            keva4.storeString(StringBuilderCache.release(sb4), str2);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
