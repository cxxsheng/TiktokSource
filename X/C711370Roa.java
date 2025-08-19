package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Roa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711370Roa {
    public static boolean LIZ(HashMap textMapList, int i, List contentTextList) {
        Collection collection;
        Intrinsics.checkNotNullParameter(textMapList, "textMapList");
        Intrinsics.checkNotNullParameter(contentTextList, "contentTextList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check text:");
        sb.append(i);
        sb.append(',');
        sb.append(contentTextList);
        UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
        if (!textMapList.keySet().contains(Integer.valueOf(i)) || (collection = (Collection) textMapList.get(Integer.valueOf(i))) == null || collection.isEmpty()) {
            return false;
        }
        for (Object obj : contentTextList) {
            List list = (List) textMapList.get(Integer.valueOf(i));
            if (list != null && !list.contains(obj)) {
                return false;
            }
        }
        return true;
    }
}
