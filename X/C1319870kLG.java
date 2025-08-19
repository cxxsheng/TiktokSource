package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0kLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319870kLG {
    public final CopyOnWriteArrayList<HotSearchItem> LIZ = new CopyOnWriteArrayList<>();

    public final boolean LIZ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<HotSearchItem> it = this.LIZ.iterator();
        while (true) {
            String word = null;
            if (!it.hasNext()) {
                return false;
            }
            HotSearchItem next = it.next();
            HotSearchItem hotSearchItem = next;
            if (TextUtils.equals(hotSearchItem.getWord(), str)) {
                HotSearchItem parentWord = hotSearchItem.getParentWord();
                if (parentWord != null) {
                    word = parentWord.getWord();
                }
                if (TextUtils.equals(word, str2)) {
                    if (next == null) {
                        return false;
                    }
                    return true;
                }
            }
        }
    }
}
