package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01cY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C414301cY {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
        Iterator it = data.iterator();
        while (it.hasNext()) {
            String aid = ((Aweme) it.next()).getAid();
            if (aid == null) {
                aid = "";
            }
            arrayList.add(aid);
        }
        return arrayList;
    }

    public static String LIZIZ(List list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
            }
            String strSubstring = sb.substring(0, sb.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }
}
