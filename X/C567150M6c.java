package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567150M6c {
    public ConcurrentHashMap<MediaAlbum2, CopyOnWriteArrayList<MediaModel>> LIZ = new ConcurrentHashMap<>();
    public final MediaAlbum2 LIZIZ;
    public boolean LIZJ;
    public C0M7V LIZLLL;

    public final void LIZJ() {
        C566920M5f.LIZ("clear data start");
        this.LIZ.clear();
        this.LIZJ = false;
    }

    public C567150M6c() {
        String str = MediaAlbum2.h;
        this.LIZIZ = C439630H5q.LIZIZ();
    }

    public final boolean LJIIIIZZ() {
        if (this.LIZJ && ImMediaDataSetting.LIZIZ().LJIIL()) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        int size;
        if (!C1748690vUu.LIZIZ(this.LIZ.keySet())) {
            return false;
        }
        Set<MediaAlbum2> setKeySet = this.LIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        int i = 0;
        while (it.hasNext()) {
            CopyOnWriteArrayList<MediaModel> copyOnWriteArrayList = this.LIZ.get(it.next());
            if (copyOnWriteArrayList != null) {
                size = copyOnWriteArrayList.size();
            } else {
                size = 0;
            }
            i += size;
        }
        if (i <= 0) {
            return false;
        }
        return true;
    }

    public final List<MediaModel> LJFF(QueryMediaType queryType) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        return LJ(queryType, this.LIZIZ);
    }

    public final Pair<Integer, Integer> LJII(QueryMediaType queryType) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        List<MediaModel> listLJ = LJ(queryType, this.LIZIZ);
        int i = 0;
        if (!(listLJ instanceof Collection) || !listLJ.isEmpty()) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (((MediaModel) it.next()).isVideo() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return TuplesKt.to(Integer.valueOf(listLJ.size() - i), Integer.valueOf(i));
    }

    public static List LIZLLL(QueryMediaType queryMediaType, List list) {
        int i = C567180M6f.LIZ[queryMediaType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error happen getTypeListModel ");
                    sb.append(queryMediaType);
                    C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((MediaModel) obj).isVideo()) {
                            arrayList.add(obj);
                        }
                    }
                    return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    MediaModel mediaModel = (MediaModel) obj2;
                    if (mediaModel.isImage() || mediaModel.isGif()) {
                        arrayList2.add(obj2);
                    }
                }
                return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            }
        }
        return list;
    }

    public final List<MediaModel> LJ(QueryMediaType queryType, MediaAlbum2 mediaAlbum) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        Intrinsics.checkNotNullParameter(mediaAlbum, "mediaAlbum");
        List arrayList = (CopyOnWriteArrayList) this.LIZ.get(mediaAlbum);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (LJIIIIZZ() && !C683590Qks.LIZIZ(C1740710vI2.LIZJ()) && (!this.LIZ.isEmpty()) && mediaAlbum.LIZIZ() && queryType == QueryMediaType.All && arrayList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<MediaAlbum2, CopyOnWriteArrayList<MediaModel>> entry : this.LIZ.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[album: ");
                sb2.append(entry.getKey().e);
                sb2.append(' ');
                sb2.append(entry.getKey().b);
                sb2.append(" size: ");
                sb2.append(entry.getValue().size());
                sb2.append("],");
                sb.append(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkAllAlbumData invalid all album data,album list size ");
            sb3.append(this.LIZ.size());
            sb3.append(", ");
            sb3.append((Object) sb);
            String strRelease = StringBuilderCache.release(sb3);
            EnsureManager.ensureNotReachHere(strRelease);
            C0M7U.LIZJ("checkAllAlbumData", queryType, 0, -1, this.LIZ.size(), 1, strRelease);
        }
        return LIZLLL(queryType, arrayList);
    }

    public final void LIZ(QueryMediaType queryType, MediaAlbum2 mediaAlbum2, List mediaList) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(mediaAlbum2, "mediaAlbum2");
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        List listLIZLLL = LIZLLL(queryType, mediaList);
        this.LIZ.put(mediaAlbum2, new CopyOnWriteArrayList<>(listLIZLLL));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFolerData album: 【");
        sb.append(mediaAlbum2.e);
        sb.append("】 【");
        sb.append(mediaAlbum2.b);
        sb.append("】 queryType ");
        sb.append(queryType);
        sb.append(" origin size: ");
        sb.append(mediaList.size());
        sb.append(", filter size: ");
        sb.append(listLIZLLL.size());
        sb.append(", save size ");
        CopyOnWriteArrayList<MediaModel> copyOnWriteArrayList = this.LIZ.get(mediaAlbum2);
        if (copyOnWriteArrayList != null) {
            numValueOf = Integer.valueOf(copyOnWriteArrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }
}
