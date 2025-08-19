package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.PageLoadReportTeaSettings;
import com.ss.android.ugc.aweme.utils.PageLoadReporter;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.random.Random;

/* renamed from: X.10gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19353610gt {
    @JvmStatic
    public static InterfaceC20123613hn LIZJ(String str) {
        InterfaceC20123613hn interfaceC20123613hn;
        if (str == null || (interfaceC20123613hn = PageLoadReporter.LJJIJL.get(str)) == null) {
            return PageLoadReporter.LJJIJIL;
        }
        return interfaceC20123613hn;
    }

    @JvmStatic
    public static void LIZIZ(String str) {
        if (str != null && PageLoadReporter.LJJIJL.remove(str) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drop(): ");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    @JvmStatic
    public static InterfaceC20123613hn LIZLLL(int i, String str) {
        InterfaceC20123613hn interfaceC20123613hn = PageLoadReporter.LJJIJL.get(str);
        if (interfaceC20123613hn == null) {
            return LIZ(i, str);
        }
        return interfaceC20123613hn;
    }

    @JvmStatic
    public static InterfaceC20123613hn LJ(int i, String str) {
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = PageLoadReporter.LJJIJL;
            InterfaceC20123613hn interfaceC20123613hnLIZ = map.get(str);
            if (interfaceC20123613hnLIZ != null || (interfaceC20123613hnLIZ = LIZ(i, str)) != null) {
                interfaceC20123613hnLIZ.LJIIZILJ();
                map.put(str, interfaceC20123613hnLIZ);
                return interfaceC20123613hnLIZ;
            }
            return null;
        }
        return null;
    }

    @JvmStatic
    public static InterfaceC20123613hn LIZ(int i, String str) {
        if (str != null) {
            Lazy lazy = PageLoadReportTeaSettings.LIZ;
            if (Random.Default.nextFloat() < ((Number) PageLoadReportTeaSettings.LIZ.getValue()).floatValue()) {
                PageLoadReporter pageLoadReporter = new PageLoadReporter(str, i);
                PageLoadReporter.LJJIJL.put(str, pageLoadReporter);
                return pageLoadReporter;
            }
            return PageLoadReporter.LJJIJIL;
        }
        return null;
    }
}
