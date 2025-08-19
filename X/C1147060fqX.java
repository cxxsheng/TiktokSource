package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147060fqX {
    public static boolean LIZ;
    public static InterfaceC1147070fqY LIZIZ;

    public static String[] LIZ(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        if (str != null && str3 != null) {
            if (LIZ) {
                str4 = "49077650b1c008ddd3556a1afa08abd1";
            } else {
                str4 = "2e00ab79b254b2f09ca94ea913ac333c";
            }
            InterfaceC1147070fqY interfaceC1147070fqY = LIZIZ;
            if (interfaceC1147070fqY != null) {
                interfaceC1147070fqY.LIZ();
                str5 = "offlineX";
            } else {
                str5 = null;
            }
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                int size = listSplit$default.size();
                for (int i = 0; i < size; i++) {
                    if (C1145310fni.LIZ(context, str5, str4, str2)) {
                        String strLIZIZ = C1145310fni.LIZIZ(context, str5, str4, str2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file://");
                        sb.append(strLIZIZ);
                        sb.append('/');
                        sb.append((String) listSplit$default.get(i));
                        arrayList.add(StringBuilderCache.release(sb));
                    }
                }
                if (LIZ) {
                    arrayList.add("assets://adDebug.js");
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    return (String[]) array;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.lok.preloadjs.pre51", "gprejspat5", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        if (!LIZ) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("assets://adDebug.js");
        Object[] array2 = arrayList2.toArray(new String[0]);
        if (array2 != null) {
            return (String[]) array2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
