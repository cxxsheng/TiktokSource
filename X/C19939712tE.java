package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19939712tE {
    public static void LIZ(String aidKey, AbstractC19939812tF info) {
        String nickname;
        User author;
        Intrinsics.checkNotNullParameter(aidKey, "aidKey");
        Intrinsics.checkNotNullParameter(info, "info");
        ConcurrentHashMap<String, AbstractC19939812tF> concurrentHashMap = AbstractC19939812tF.LJI;
        if (concurrentHashMap.containsKey(aidKey)) {
            return;
        }
        concurrentHashMap.put(aidKey, info);
        AbstractC19939812tF.LJIIIIZZ++;
        int i = AbstractC19939812tF.LJII + 1;
        AbstractC19939812tF.LJII = i;
        info.LIZIZ = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putCache putIndex:");
        sb.append(AbstractC19939812tF.LJII);
        sb.append(" putCount:");
        sb.append(AbstractC19939812tF.LJIIIIZZ);
        sb.append(" importantCount:");
        sb.append(0);
        sb.append(" cache:");
        sb.append(concurrentHashMap.size());
        sb.append(' ');
        sb.append(aidKey);
        sb.append(' ');
        Aweme awemeLJIIIZ = info.LJIIIZ();
        if (awemeLJIIIZ != null && (author = awemeLJIIIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        int i2 = AbstractC19939812tF.LJIIIIZZ;
        int i3 = AbstractC19939812tF.LJIIIZ;
        if (i2 > AbstractC19939812tF.LJIIJ + i3) {
            int i4 = AbstractC19939812tF.LJII - i3;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, AbstractC19939812tF> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue().LIZIZ < i4) {
                    entry.getValue().getClass();
                    arrayList.add(entry.getKey());
                }
            }
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                AbstractC19939812tF.LJI.remove(next);
                AbstractC19939812tF.LJIIIIZZ--;
            }
        }
    }
}
