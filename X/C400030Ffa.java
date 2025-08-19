package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Ffa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400030Ffa {
    public static final List<ChapterInfo> LIZ(Aweme aweme) {
        List<ChapterInfo> list;
        if (aweme != null && (list = aweme.chapterList) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((ChapterInfo) obj).addByClient) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }
}
