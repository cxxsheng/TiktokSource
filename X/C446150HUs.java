package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446150HUs {
    public static Keva LIZ;

    @JvmStatic
    public static final String LIZ() {
        String string;
        String string2;
        if (LIZ == null) {
            LIZ = Keva.getRepo("PosterSR");
        }
        Keva keva = LIZ;
        String string3 = null;
        if (keva != null) {
            string = keva.getString("cpu_model", null);
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strLJIIIZ = DeviceInfo.LJIIIZ();
        if (strLJIIIZ != null) {
            string2 = StringsKt__StringsKt.trim((CharSequence) strLJIIIZ).toString();
        } else {
            string2 = null;
        }
        if (TextUtils.isEmpty(string2)) {
            string2 = Build.HARDWARE;
        }
        if (string2 != null) {
            string3 = StringsKt__StringsKt.trim((CharSequence) string2).toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not use cacheCpuModel:");
        sb.append(string3);
        CrashlyticsWrapper.log(4, "cacheCpuModel", StringBuilderCache.release(sb));
        Keva keva2 = LIZ;
        if (keva2 != null) {
            keva2.storeString("cpu_model", string3);
        }
        return string3;
    }
}
