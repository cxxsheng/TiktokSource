package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.02As, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C587502As {
    public static List LIZIZ(JSONArray jSONArray) {
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            numValueOf = null;
        } else {
            try {
                numValueOf = Integer.valueOf(jSONArray.length());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.con14", "jsonArray2List", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        if (iIntValue >= 0) {
            int i = 0;
            while (true) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                if (i == iIntValue) {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static String LIZ(long j) {
        if (j >= 0) {
            if (j < 1024) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("%.");
                sb.append(3);
                sb.append("fB");
                String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Double.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            if (j < Config.DEFAULT_MAX_FILE_LENGTH) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("%.");
                sb2.append(3);
                sb2.append("fKB");
                String str2 = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Double.valueOf(j / 1024)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            }
            if (j < 1073741824) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("%.");
                sb3.append(3);
                sb3.append("fMB");
                String str3 = String.format(StringBuilderCache.release(sb3), Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                return str3;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("%.");
            sb4.append(3);
            sb4.append("fGB");
            String str4 = String.format(StringBuilderCache.release(sb4), Arrays.copyOf(new Object[]{Double.valueOf(j / 1073741824)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        }
        throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
    }
}
