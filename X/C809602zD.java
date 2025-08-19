package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C809602zD {
    public static CompositeDisposable LIZ = new CompositeDisposable();
    public static final Map<String, List<Aweme>> LIZIZ = new LinkedHashMap();

    public static Aweme LIZ(String str) {
        String authorUid;
        String aid;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) LIZIZ).values().iterator();
        while (true) {
            authorUid = null;
            if (!it.hasNext()) {
                break;
            }
            List<Aweme> list = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Aweme aweme : list) {
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    arrayList2.add(aid);
                }
            }
            arrayList.addAll(arrayList2);
        }
        if (!CollectionsKt___CollectionsKt.contains(arrayList, str)) {
            C813402zp.LIZ("UcMomentMemoryCacheHelper getAweme return null as !allAids.contains(aid) ");
            return null;
        }
        Aweme awemeLIZIZ = LIZIZ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentMemoryCacheHelper getAweme aid = ");
        sb.append(str);
        sb.append(", authorUid = ");
        if (awemeLIZIZ != null) {
            authorUid = awemeLIZIZ.getAuthorUid();
        }
        sb.append(authorUid);
        C813402zp.LIZ(StringBuilderCache.release(sb));
        return awemeLIZIZ;
    }

    public static Aweme LIZIZ(String str) {
        String aid;
        Object obj = null;
        if (str == null) {
            return null;
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null) {
            return awemeById;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) LIZIZ).values().iterator();
        while (it.hasNext()) {
            arrayList.addAll((List) it.next());
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            Aweme aweme = (Aweme) next;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, str)) {
                obj = next;
                break;
            }
        }
        return (Aweme) obj;
    }
}
