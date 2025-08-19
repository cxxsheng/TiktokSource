package X;

import android.text.TextUtils;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ubl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779860Ubl {
    @JvmStatic
    public static final void LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str2 != null) {
            ALog.i(str, str2);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str2 != null) {
            if (str == null) {
                str = "GoldLog";
            }
            ALog.e(str, str2);
        }
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str2 != null) {
            if (str == null) {
                str = "GoldLog";
            }
            ALog.i(str, str2);
        }
    }

    @JvmStatic
    public static final void LIZLLL(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str2 != null) {
            if (str == null) {
                str = "GoldLog";
            }
            ALog.w(str, str2);
        }
    }
}
