package X;

import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563130Lw4 {
    public static final boolean LIZIZ(C563140Lw5 c563140Lw5) {
        if (c563140Lw5 != null && c563140Lw5.LIZ != -1 && c563140Lw5.LIZIZ != -1) {
            return true;
        }
        return false;
    }

    public static final String LIZJ(C563140Lw5 c563140Lw5) {
        Intrinsics.checkNotNullParameter(c563140Lw5, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c563140Lw5.LIZ);
        sb.append('-');
        sb.append(c563140Lw5.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static final void LIZ(C563140Lw5 c563140Lw5, Map<String, Integer> layoutIdMap, Map<String, Integer> viewIdMap) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(c563140Lw5, "<this>");
        Intrinsics.checkNotNullParameter(layoutIdMap, "layoutIdMap");
        Intrinsics.checkNotNullParameter(viewIdMap, "viewIdMap");
        try {
            String str = c563140Lw5.LIZJ;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                String str2 = c563140Lw5.LIZJ;
                Intrinsics.checkNotNull(str2);
                Integer num = layoutIdMap.get(str2);
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = -1;
                }
                if (iIntValue2 != -1 && iIntValue2 != c563140Lw5.LIZ) {
                    AccessibilityCommonToolExtKt.LJ("autoReplace layoutIdName " + c563140Lw5.LIZJ + " from " + c563140Lw5.LIZ + " to " + iIntValue2);
                    c563140Lw5.LIZ = iIntValue2;
                }
                String str3 = c563140Lw5.LIZJ;
                Intrinsics.checkNotNull(str3);
                Integer num2 = viewIdMap.get(str3);
                if (num2 != null && (iIntValue3 = num2.intValue()) != -1 && iIntValue3 != c563140Lw5.LIZ) {
                    AccessibilityCommonToolExtKt.LJ("autoReplace layoutIdName " + c563140Lw5.LIZJ + " from " + c563140Lw5.LIZ + " to " + iIntValue3);
                    c563140Lw5.LIZ = iIntValue3;
                }
            }
            String str4 = c563140Lw5.LIZLLL;
            if (str4 != null && str4.length() != 0) {
                String str5 = c563140Lw5.LIZLLL;
                Intrinsics.checkNotNull(str5);
                Integer num3 = viewIdMap.get(str5);
                if (num3 != null && (iIntValue = num3.intValue()) != -1 && iIntValue != c563140Lw5.LIZIZ) {
                    AccessibilityCommonToolExtKt.LJ("autoReplace viewIdName " + c563140Lw5.LIZLLL + " from " + c563140Lw5.LIZIZ + " to " + iIntValue);
                    c563140Lw5.LIZIZ = iIntValue;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.dsl.dsl8", "autrep", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ("Try exception occur " + e.getMessage());
        }
    }
}
