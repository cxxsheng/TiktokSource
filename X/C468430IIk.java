package X;

import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468430IIk {
    public static final int LIZ(String str) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.mix1.loa5.ut.ColorUtilKt", "convertColorInt", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid color hex: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        if (StringsKt__StringsJVMKt.startsWith(str, "rgba", true)) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfter$default(str, "(", (String) null, 2, (Object) null), ")", (String) null, 2, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
            }
            if (arrayList.size() == 4) {
                return Color.argb((int) (LIZIZ(1.0f, (String) arrayList.get(3)) * 255), (int) LIZIZ(255.0f, (String) arrayList.get(0)), (int) LIZIZ(255.0f, (String) arrayList.get(1)), (int) LIZIZ(255.0f, (String) arrayList.get(2)));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Invalid RGBA format: ");
            sb2.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        if (StringsKt__StringsJVMKt.startsWith(str, "rgb", true)) {
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfter$default(str, "(", (String) null, 2, (Object) null), ")", (String) null, 2, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it2 = listSplit$default2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(StringsKt__StringsKt.trim((CharSequence) it2.next()).toString());
            }
            if (arrayList2.size() == 3) {
                return Color.rgb((int) LIZIZ(255.0f, (String) arrayList2.get(0)), (int) LIZIZ(255.0f, (String) arrayList2.get(1)), (int) LIZIZ(255.0f, (String) arrayList2.get(2)));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Invalid RGB format: ");
            sb3.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.mix1.loa5.ut.ColorUtilKt", "parseNamedColor", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            if (!StringsKt__StringsJVMKt.equals(str, "transparent", true)) {
                throw new IllegalArgumentException("Unknown color name: " + str);
            }
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }

    public static final float LIZIZ(float f, String str) throws NumberFormatException {
        boolean z;
        try {
            float f2 = Float.parseFloat(str);
            if (StringsKt__StringsJVMKt.endsWith$default(str, "%", false, 2, null)) {
                f2 = (f2 / 100.0f) * f;
            } else {
                if (f == 255.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && f2 <= 1.0f) {
                    f2 *= 255.0f;
                } else if (f == 1.0f && f2 > 1.0f) {
                    f2 /= 255.0f;
                }
            }
            return RangesKt___RangesKt.coerceIn(f2, 0.0f, f);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.mix1.loa5.ut.ColorUtilKt", "parseColorComponent", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid color component: ");
            sb.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
