package X;

import com.ss.android.ugc.aweme.poi.bean.PoiUgcCoiFeedItem;
import com.ss.android.ugc.aweme.poi.coi.model.PoiCoiResp;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166O, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C166O extends C166N {
    public final List<PoiUgcCoiFeedItem> c = new ArrayList();
    public C166T d;

    @Override // X.C166N, X.C0G80
    public final /* bridge */ /* synthetic */ void handleData(Object obj) {
        handleData((PoiCoiResp) obj);
    }

    public static List LJIJJ(PoiCoiResp poiCoiResp) {
        List<RelationPoiCommonItem> listLJJLIIJ;
        if (poiCoiResp != null && (listLJJLIIJ = poiCoiResp.LJJLIIJ()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIJ, 10));
            Iterator<T> it = listLJJLIIJ.iterator();
            while (it.hasNext()) {
                arrayList.add(new PoiUgcCoiFeedItem(null, (RelationPoiCommonItem) it.next(), null));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C166N
    /* renamed from: LJIIZILJ */
    public final void handleData(PoiCoiResp poiCoiResp) {
        List<RelationPoiCommonItem> listLJJLIIJ;
        List<RelationPoiCommonItem> listLJJLIIJ2;
        List<RelationPoiCommonItem> listLJJLIIJ3;
        List<RelationPoiCommonItem> listEmptyList;
        int i = this.mListQueryType;
        int hasMore = 0;
        if (i != 1) {
            if (i == 4) {
                PoiCoiResp poiCoiResp2 = (PoiCoiResp) this.mData;
                if (poiCoiResp2 != null) {
                    if (poiCoiResp != 0) {
                        hasMore = poiCoiResp.getHasMore();
                    }
                    poiCoiResp2.setHasMore(hasMore);
                }
                PoiCoiResp poiCoiResp3 = (PoiCoiResp) this.mData;
                Long nextCursor = null;
                if (poiCoiResp3 != null) {
                    if (poiCoiResp != 0) {
                        nextCursor = poiCoiResp.getNextCursor();
                    }
                    poiCoiResp3.setNextCursor(nextCursor);
                }
                PoiCoiResp poiCoiResp4 = (PoiCoiResp) this.mData;
                if (poiCoiResp4 != null && (listLJJLIIJ3 = poiCoiResp4.LJJLIIJ()) != null) {
                    if (poiCoiResp == 0 || (listEmptyList = poiCoiResp.LJJLIIJ()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    listLJJLIIJ3.addAll(listEmptyList);
                }
                ((ArrayList) this.c).clear();
                ((ArrayList) this.c).addAll(LJIJJ(poiCoiResp));
                return;
            }
            return;
        }
        this.mData = poiCoiResp;
        if (poiCoiResp != 0 && (listLJJLIIJ2 = poiCoiResp.LJJLIIJ()) != null && listLJJLIIJ2.isEmpty()) {
            return;
        }
        ((ArrayList) this.c).clear();
        if (poiCoiResp != 0 && (listLJJLIIJ = poiCoiResp.LJJLIIJ()) != null && (!listLJJLIIJ.isEmpty())) {
            List<RelationPoiCommonItem> listLJJLIIJ4 = poiCoiResp.LJJLIIJ();
            Intrinsics.checkNotNull(listLJJLIIJ4);
            RelationPoiCommonItem relationPoiCommonItem = listLJJLIIJ4.get(0);
            relationPoiCommonItem.setNeedGradientBg(true);
            String strLJJLIIIJLLLLLLLZ = poiCoiResp.LJJLIIIJLLLLLLLZ();
            if (strLJJLIIIJLLLLLLLZ == null) {
                strLJJLIIIJLLLLLLLZ = "";
            }
            relationPoiCommonItem.setDividerDesc(strLJJLIIIJLLLLLLLZ);
        }
        ((ArrayList) this.c).addAll(LJIJJ(poiCoiResp));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.ss.android.ugc.aweme.poi.coi.model.PoiCoiResp] */
    public final void LJIL(List<RelationPoiCommonItem> list, boolean z) {
        if (this.mData == 0) {
            this.mData = new PoiCoiResp(new ArrayList(), null, null, 0L, 0, 0);
        }
        PoiCoiResp poiCoiResp = (PoiCoiResp) this.mData;
        List<RelationPoiCommonItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        if (mutableList == null) {
            mutableList = new ArrayList<>();
        }
        poiCoiResp.LJJLJ(mutableList);
        ((PoiCoiResp) this.mData).setHasMore(z ? 1 : 0);
    }
}
