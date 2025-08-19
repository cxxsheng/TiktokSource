package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0kkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335690kkm {
    public static List LIZ(List list) {
        Aweme aweme;
        ArrayList arrayList = null;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FlashMobItem flashMobItem = (FlashMobItem) it.next();
                if (flashMobItem != null && flashMobItem.getSource() == 1 && (aweme = flashMobItem.getAweme()) != null) {
                    arrayList.add(aweme);
                }
            }
        }
        return arrayList;
    }
}
