package X;

import Y.ACallableS413S0100000_26;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.discover.model.SearchEpisodeDataList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200830hFG extends AbstractC897200Z1n<EpisodeData, SearchEpisodeDataList> {
    public final List<EpisodeData> a = new ArrayList();
    public boolean b = true;
    public int c = 0;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 2;
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    @Override // X.AbstractC897200Z1n, X.AbstractC1023460cdB
    public final List<EpisodeData> getItems() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.b;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        return ((ArrayList) this.a).isEmpty();
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
    public final void handleData(SearchEpisodeDataList searchEpisodeDataList) {
        super.handleData(searchEpisodeDataList);
        List<EpisodeData> listLJJLJLI = searchEpisodeDataList.LJJLJLI();
        boolean zIsEmpty = CollectionUtils.isEmpty(listLJJLJLI);
        this.mIsNewDataEmpty = zIsEmpty;
        if (!zIsEmpty) {
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    LJIIZILJ(null, listLJJLJLI);
                    this.b = searchEpisodeDataList.getHasMore();
                    this.c = searchEpisodeDataList.getOffset();
                    return;
                }
                return;
            }
            this.b = searchEpisodeDataList.getHasMore();
            LJJLIIIJ(null, listLJJLJLI);
            this.c = searchEpisodeDataList.getOffset();
            return;
        }
        if (this.mListQueryType == 1) {
            LJIL(null);
        }
        this.b = false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        C1200840hFH c1200840hFH = new C1200840hFH();
        String albumId = (String) objArr[1];
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        c1200840hFH.LIZ = albumId;
        int size = this.c;
        if (size == 0) {
            size = ((ArrayList) this.a).size();
        }
        c1200840hFH.LIZIZ = size;
        c1200840hFH.LIZJ = ((Integer) objArr[3]).intValue();
        c1200840hFH.LIZLLL = ((Integer) objArr[4]).intValue();
        c1200840hFH.LJ = ((Integer) objArr[5]).intValue();
        c1200840hFH.LJFF = ((Integer) objArr[6]).intValue();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS413S0100000_26(c1200840hFH, 23), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        C1200840hFH c1200840hFH = new C1200840hFH();
        String albumId = (String) objArr[1];
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        c1200840hFH.LIZ = albumId;
        c1200840hFH.LIZIZ = ((Integer) objArr[2]).intValue();
        c1200840hFH.LIZJ = ((Integer) objArr[3]).intValue();
        c1200840hFH.LIZLLL = ((Integer) objArr[4]).intValue();
        c1200840hFH.LJ = ((Integer) objArr[5]).intValue();
        c1200840hFH.LJFF = ((Integer) objArr[6]).intValue();
        c1200840hFH.LJI = ((Integer) objArr[7]).intValue();
        c1200840hFH.LJII = ((Integer) objArr[8]).intValue();
        String alasrc = (String) objArr[10];
        Intrinsics.checkNotNullParameter(alasrc, "alasrc");
        c1200840hFH.LJIIIIZZ = alasrc;
        if (((Boolean) objArr[9]).booleanValue()) {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS413S0100000_26(c1200840hFH, 22), 0);
        } else {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS413S0100000_26(c1200840hFH, 23), 0);
        }
    }

    @Override // X.AbstractC897200Z1n
    public final void LJIIZILJ(String str, List list) {
        if (list != null) {
            ((ArrayList) this.a).addAll(list);
        }
    }

    @Override // X.AbstractC897200Z1n
    public final void LJJLIIIJ(String str, List list) {
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(list);
    }
}
