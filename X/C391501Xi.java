package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C391501Xi {
    public static final HashMap<String, ArrayList<String>> LIZ = new HashMap<>();

    public static void LIZ(String tag, String str, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (str == null) {
            return;
        }
        HashMap<String, ArrayList<String>> map = LIZ;
        ArrayList<String> arrayList = map.get(tag);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (!arrayList.contains(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append("-> aid: ");
            sb.append(str);
            sb.append(", ");
            sb.append(msg);
            ALog.i("VideoScaling", StringBuilderCache.release(sb));
            arrayList.add(str);
            map.put(tag, arrayList);
        }
    }
}
