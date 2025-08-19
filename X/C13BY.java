package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13BY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13BY {
    public static final ConcurrentHashMap<String, C13BX> LIZ = new ConcurrentHashMap<>();
    public static final String LIZIZ = "yyyy-MM-dd";
    public static final int LIZJ = 86400000;
    public static SimpleDateFormat LIZLLL;

    public static void LIZ(C13BX c13bx, String str, String str2) throws IOException {
        String str3;
        String strJoinToString$default;
        int i;
        C20010313Ba c20010313Ba = new C20010313Ba("0", "0", "0", "0", "");
        String[] strArrLJII = C199926134f.LJII(c13bx.LIZJ);
        if (strArrLJII != null && strArrLJII.length == 5) {
            c20010313Ba = new C20010313Ba(strArrLJII[0], strArrLJII[1], strArrLJII[2], strArrLJII[3], strArrLJII[4]);
        }
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = LIZLLL;
        if (simpleDateFormat != null && (str3 = simpleDateFormat.format(date)) != null) {
            if (!Intrinsics.areEqual(str3, c20010313Ba.LJ)) {
                C199926134f.LJIILJJIL(c13bx.LIZIZ, c20010313Ba.LIZIZ());
                C13BZ c13bz = new C13BZ();
                String[] strArrLJII2 = C199926134f.LJII(c13bx.LIZ);
                if (strArrLJII2 != null) {
                    c13bz.LIZ(strArrLJII2);
                }
                c13bz.LIZIZ.add(c20010313Ba);
                int size = c13bz.LIZIZ.size();
                if (size > 7 && 1 <= (i = size - 7)) {
                    int i2 = 1;
                    while (true) {
                        c13bz.LIZIZ.removeFirst();
                        if (i2 == i) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                String str4 = c13bx.LIZ;
                ArrayList arrayList = new ArrayList();
                Iterator<C20010313Ba> it = c13bz.LIZIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(ArraysKt___ArraysKt.joinToString$default(it.next().LIZIZ(), "#", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                }
                C199926134f.LJIILJJIL(str4, (String[]) arrayList.toArray(new String[0]));
                c20010313Ba = new C20010313Ba("0", "0", "0", "0", "0");
            }
            String strValueOf = c20010313Ba.LIZ;
            String strValueOf2 = c20010313Ba.LIZIZ;
            String strValueOf3 = c20010313Ba.LIZJ;
            String strValueOf4 = c20010313Ba.LIZLLL;
            if (Intrinsics.areEqual(str, "true") && Intrinsics.areEqual(str2, "true")) {
                strValueOf = String.valueOf(Integer.parseInt(strValueOf) + 1);
            } else if (Intrinsics.areEqual(str, "true") && Intrinsics.areEqual(str2, "false")) {
                strValueOf4 = String.valueOf(Integer.parseInt(strValueOf4) + 1);
            } else if (Intrinsics.areEqual(str, "false") && Intrinsics.areEqual(str2, "false")) {
                strValueOf2 = String.valueOf(Integer.parseInt(strValueOf2) + 1);
            } else {
                strValueOf3 = String.valueOf(Integer.parseInt(strValueOf3) + 1);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("todayPerformance=");
            sb.append(c20010313Ba);
            sb.append(", dailyPerformance=");
            String[] strArrLJII3 = C199926134f.LJII(c13bx.LIZIZ);
            String strJoinToString$default2 = null;
            if (strArrLJII3 != null) {
                strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(strArrLJII3, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            } else {
                strJoinToString$default = null;
            }
            sb.append(strJoinToString$default);
            sb.append(", weeklyPerformance=");
            String[] strArrLJII4 = C199926134f.LJII(c13bx.LIZ);
            if (strArrLJII4 != null) {
                strJoinToString$default2 = ArraysKt___ArraysKt.joinToString$default(strArrLJII4, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            }
            sb.append(strJoinToString$default2);
            StringBuilderCache.release(sb);
            C199926134f.LJIILJJIL(c13bx.LIZJ, new String[]{strValueOf, strValueOf2, strValueOf3, strValueOf4, str3});
        }
    }
}
