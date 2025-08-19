package X;

import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Fg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400320Fg3 {
    public static final List<ChapterInfo> LIZ(List<? extends ChapterInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((ChapterInfo) obj).addByClient) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
