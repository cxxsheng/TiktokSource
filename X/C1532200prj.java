package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0prj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532200prj {

    @SerializedName("bdx_monitor_applog_events")
    public String[] LIZ;

    @SerializedName("bdx_monitor_applog_urls")
    public String[] LIZIZ;

    @SerializedName("bdx_monitor_channel_whitelist")
    public String[] LIZJ;

    @SerializedName("bdx_force_skip_sample_urls")
    public String[] LIZLLL;

    @SerializedName("bdx_monitor_event_whitelist")
    public String[] LJ;

    public final String[] LIZ() {
        return this.LIZJ;
    }

    public final String[] LIZIZ() {
        return this.LIZ;
    }

    public final String[] LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String[] strArr = this.LIZ;
        if (strArr != null) {
            return ArraysKt___ArraysKt.contains(strArr, event);
        }
        return false;
    }

    public final boolean LJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        DefaultPathUtils defaultPathUtils = DefaultPathUtils.INSTANCE;
        String[] strArr = this.LIZIZ;
        String str = null;
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str2 = strArr[i];
                if (StringsKt__StringsJVMKt.startsWith$default(url, str2, false, 2, null)) {
                    str = str2;
                    break;
                }
                i++;
            }
        }
        return defaultPathUtils.isNotNullOrEmpty(str);
    }
}
