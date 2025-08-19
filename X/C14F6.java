package X;

import android.R;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.PageLoadReporter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.14F6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14F6 {
    static {
        new C14F6();
    }

    @JvmStatic
    public static final void LIZIZ(int i, boolean z) {
        C19353610gt.LIZIZ(LIZLLL(i, z));
    }

    @JvmStatic
    public static final InterfaceC20123613hn LIZJ(int i, boolean z) {
        return C19353610gt.LIZJ(LIZLLL(i, z));
    }

    @JvmStatic
    public static final void LIZ(int i, boolean z) {
        int i2;
        String strLIZLLL = LIZLLL(i, z);
        if (strLIZLLL != null) {
            if (i != 0 && i != 2) {
                i2 = R.bool.auto_data_switch_ping_test_before_switch;
            } else {
                i2 = 17895698;
            }
            C19353610gt.LIZ(i2, strLIZLLL);
        }
    }

    @JvmStatic
    public static final String LIZLLL(int i, boolean z) {
        String str;
        String str2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 16) {
                        return null;
                    }
                    str = "collect";
                } else {
                    str = "fav";
                }
            } else {
                str = "dongtai";
            }
        } else {
            str = "post";
        }
        if (z) {
            str2 = "personal_homepage";
        } else {
            str2 = "others_homepage";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(':');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LJ(int i, int i2, boolean z) {
        C19353610gt.LJ(i2, LIZLLL(i, z));
    }

    @JvmStatic
    public static final void LJFF(int i, int i2, boolean z) {
        InterfaceC20123613hn interfaceC20123613hn;
        String strLIZLLL = LIZLLL(i, z);
        if (strLIZLLL != null && (interfaceC20123613hn = PageLoadReporter.LJJIJL.get(strLIZLLL)) != null) {
            interfaceC20123613hn.LJIILL(i2);
        }
    }
}
