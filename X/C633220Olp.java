package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Olp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C633220Olp {
    public static final String LIZ = new SSettingKey<String>() { // from class: X.0Olo
    }.getValue();

    public static String LIZ() {
        String str = LIZ;
        if (str == null || str.length() == 0) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11acd1);
            Intrinsics.checkNotNull(strLJJIII);
            return strLJJIII;
        }
        return str;
    }
}
