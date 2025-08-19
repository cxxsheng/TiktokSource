package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C551301ye {
    public final ConcurrentHashMap<String, String> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C551301ye(Aweme aweme, C1010430cIA type) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        this.LIZ = concurrentHashMap;
        Integer num = 1;
        if (num != null) {
            concurrentHashMap.put("homepage_square", num.toString());
        }
        String aid = aweme.getAid();
        if (aid != null) {
            aid.toString();
            concurrentHashMap.put("aweme_id", aid);
        }
        String authorUid = aweme.getAuthorUid();
        if (authorUid != null) {
            authorUid.toString();
            concurrentHashMap.put("author_id", authorUid);
        }
        Iterator<T> it = type.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                this.LIZ.put(key, value.toString());
            }
        }
    }
}
