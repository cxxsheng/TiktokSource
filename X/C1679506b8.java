package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.06b8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1679506b8 {
    public static final List<Episode> LIZ(List<? extends EpisodeGroup> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<Episode> listEmptyList = ((EpisodeGroup) it.next()).episodes;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(listEmptyList);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
