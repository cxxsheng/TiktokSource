package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01ZG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZG {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String AVersion) {
        Intrinsics.checkNotNullParameter(AVersion, "AVersion");
        if (!TextUtils.isEmpty(AVersion) && !TextUtils.isEmpty("6.12.0")) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) AVersion, new String[]{"."}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) "6.12.0", new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 3 && listSplit$default2.size() == 3) {
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(0, 0, 0);
                List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(0, 0, 0);
                int i = 0;
                do {
                    try {
                        listMutableListOf.set(i, Integer.valueOf(Integer.parseInt((String) listSplit$default.get(i))));
                        listMutableListOf2.set(i, Integer.valueOf(Integer.parseInt((String) listSplit$default2.get(i))));
                        i++;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.ut.sta84", "chavesma5oreqtbve", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Version parse error A[");
                        sb.append(AVersion);
                        sb.append("] B[");
                        sb.append("6.12.0");
                        sb.append(']');
                        BdpLogger.e("StarkVersionUtils", StringBuilderCache.release(sb));
                        return false;
                    }
                } while (i < 3);
                if (((Number) listMutableListOf.get(0)).intValue() >= ((Number) listMutableListOf2.get(0)).intValue()) {
                    if (((Number) listMutableListOf.get(0)).intValue() == ((Number) listMutableListOf2.get(0)).intValue() && ((Number) listMutableListOf.get(1)).intValue() < ((Number) listMutableListOf2.get(1)).intValue()) {
                        return true;
                    }
                    if (((Number) listMutableListOf.get(0)).intValue() == ((Number) listMutableListOf2.get(0)).intValue() && ((Number) listMutableListOf.get(1)).intValue() == ((Number) listMutableListOf2.get(1)).intValue() && ((Number) listMutableListOf.get(2)).intValue() <= ((Number) listMutableListOf2.get(2)).intValue()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Version invalid A[");
        sb2.append(AVersion);
        sb2.append("] B[");
        sb2.append("6.12.0");
        sb2.append(']');
        BdpLogger.e("StarkVersionUtils", StringBuilderCache.release(sb2));
        return false;
    }
}
