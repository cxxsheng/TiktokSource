package X;

import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Y6P, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y6P {
    public static List LIZ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
            if ((!list.isEmpty()) && ((ChapterInfo) list.get(0)).timestamp != 0) {
                ChapterInfo chapterInfo = new ChapterInfo();
                chapterInfo.timestamp = 0;
                chapterInfo.addByClient = true;
                arrayList.add(0, chapterInfo);
            }
        }
        return arrayList;
    }
}
