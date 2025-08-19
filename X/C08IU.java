package X;

import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.08IU, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C08IU {
    public final RenamedLruCache<String, Set<Integer>> LIZ = new RenamedLruCache<>(3);

    public final void LIZIZ(Aweme aweme) {
        Set<Integer> setLIZ = LIZ(aweme);
        if (setLIZ == null) {
            return;
        }
        setLIZ.add(1);
    }

    public final Set<Integer> LIZ(Aweme aweme) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Set<Integer> set = this.LIZ.get(aid);
            if (set == null) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                this.LIZ.put(aid, linkedHashSet);
                return linkedHashSet;
            }
            return set;
        }
        return null;
    }
}
