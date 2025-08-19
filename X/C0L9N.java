package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.StyleItem;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0L9N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L9N {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String str, String str2, int i, StyleItem[] styles) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(styles, "styles");
        if (styles.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            int i2 = i + 1;
            if (i2 >= styles.length) {
                i2 = 0;
            }
            int i3 = i2;
            do {
                Integer[] needParams = styles[i3].getNeedParams();
                if (needParams != null) {
                    boolean z3 = true;
                    for (Integer num : needParams) {
                        if (num.intValue() == 2 && (str2 == null || str2.length() == 0)) {
                            z3 = false;
                        }
                    }
                    if (!z3) {
                        i3++;
                        if (i3 >= styles.length) {
                            i3 = 0;
                        }
                    }
                }
                z2 = true;
                break;
            } while (i3 != i2);
            z2 = false;
            i3 = -1;
            if ((str != null || (str2 != null && str2.length() != 0)) && z2) {
                return i3;
            }
        }
        return -1;
    }

    public static int LIZIZ(String str, String str2, String str3, Integer num, StyleItem[] styles) {
        int iIntValue;
        int length;
        Intrinsics.checkNotNullParameter(styles, "styles");
        int iIntValue2 = 0;
        if (TextUtils.isEmpty(str3)) {
            if (num != null) {
                iIntValue2 = num.intValue();
            }
            return LIZ(str, str2, iIntValue2, styles);
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (str3 == null) {
            str3 = "";
        }
        try {
            length = new JSONArray(str3).length();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.can1.sha32", "gnexind", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (length == 1) {
            return -1;
        }
        iIntValue++;
        if (iIntValue >= length) {
            return 0;
        }
        return iIntValue;
    }
}
