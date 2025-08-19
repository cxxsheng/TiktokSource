package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.CardName;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.model.SearchMusicHeaderInfoItem;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.dsp.ILunaExtService;
import com.ss.android.ugc.aweme.miniluna.LunaExtService;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Z1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897120Z1f extends AbstractC897200Z1n<SearchMusic, SearchMusicList> {
    public WeakReference<Activity> a;
    public List<SearchMusicHeaderInfoItem> b;
    public String c;
    public final HashMap<String, C0Z21> d = new HashMap<>();
    public boolean e = false;
    public List<Track> f = new ArrayList();

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((SearchMusicList) t2).hasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC897200Z1n
    public final void LJJJJZ(FragmentActivity activity) {
        this.a = new WeakReference<>(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
    public final void handleData(SearchMusicList searchMusicList) {
        try {
            if (this.e && searchMusicList.renderType != 0) {
                return;
            }
            super.handleData(searchMusicList);
            LJJZ(searchMusicList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea100", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            C0Z5W c0z5wLIZ = C888730Ymy.LIZ(hashCode(), C888370YmO.class);
            c0z5wLIZ.LJFF();
            c0z5wLIZ.LJ(this);
            c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0Z1g
                @Override // X.C0Z5Y
                public final void LIZIZ(Throwable th2) {
                    this.LIZIZ.mData = null;
                }
            });
            c0z5wLIZ.LIZLLL(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) throws JSONException {
        int cursor;
        int i;
        int cursor2;
        if (LJJLJLI()) {
            String strLJJII = LJJII(objArr);
            if (isDataEmpty()) {
                cursor2 = 0;
            } else {
                cursor2 = ((SearchMusicList) this.mData).getCursor();
            }
            i = 1;
            LJJZZI(cursor2, 1, 20, ((Integer) objArr[2]).intValue(), strLJJII, LJJJJ(), LJJJIL());
        } else {
            String strLJJII2 = LJJII(objArr);
            if (isDataEmpty()) {
                cursor = 0;
            } else {
                cursor = ((SearchMusicList) this.mData).getCursor();
            }
            i = 1;
            LJJZZI(cursor, 1, 20, ((Integer) objArr[3]).intValue(), strLJJII2, LJJJJ(), LJJJIL());
        }
        C1184950gpe.LIZJ(i, LJJJJI(), LJJII(objArr), isDataEmpty(), false);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) throws JSONException {
        if (LJJLJLI()) {
            if (objArr.length >= 4) {
                LJJZZI(0, ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), LJJII(objArr), "", LJJJIL());
            } else {
                LJJZZI(0, ((Integer) objArr[1]).intValue(), 20, ((Integer) objArr[2]).intValue(), LJJII(objArr), "", LJJJIL());
            }
        } else if (objArr.length >= 5) {
            LJJZZI(0, ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), ((Integer) objArr[4]).intValue(), LJJII(objArr), "", LJJJIL());
        } else {
            LJJZZI(0, ((Integer) objArr[2]).intValue(), 20, ((Integer) objArr[3]).intValue(), LJJII(objArr), "", LJJJIL());
        }
        C1184950gpe.LIZJ(1, LJJJJI(), LJJII(objArr), true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJZ(SearchMusicList searchMusicList) {
        SearchDynamicPatch searchDynamicPatch;
        NetTrack netTrack;
        List<SearchMusic> listLJJLIIIJLJLI;
        List<SearchMusic> listLJJLIIJ = searchMusicList.LJJLIIJ();
        this.mIsNewDataEmpty = CollectionUtils.isEmpty(listLJJLIIJ);
        boolean z = true;
        if (this.mListQueryType == 1) {
            this.b = null;
            this.f = new ArrayList();
        }
        int size = 0;
        if (searchMusicList.renderType != 0 && (listLJJLIIIJLJLI = searchMusicList.LJJLIIIJLJLI()) != null && this.mListQueryType == 1) {
            for (SearchMusic searchMusic : listLJJLIIIJLJLI) {
                if (!this.mIsNewDataEmpty && TextUtils.equals(searchMusic.cardName, CardName.PLAY_ALL_BUTTON.getValue())) {
                    listLJJLIIJ.add(0, searchMusic);
                } else if (TextUtils.equals(searchMusic.cardName, CardName.FILTER_TAB.getValue())) {
                    this.b = searchMusic.getItems();
                }
            }
        }
        boolean zIsEmpty = CollectionUtils.isEmpty(listLJJLIIJ);
        this.mIsNewDataEmpty = zIsEmpty;
        if (!zIsEmpty) {
            ILunaExtService iLunaExtServiceLIZLLL = LunaExtService.LIZLLL();
            for (SearchMusic searchMusic2 : listLJJLIIJ) {
                searchMusic2.setRequestId(LJJJ());
                searchMusic2.setLogPb(searchMusicList.logPb);
                if (searchMusicList.renderType != 0 && (searchDynamicPatch = searchMusic2.dynamicPatch) != null && (netTrack = searchDynamicPatch.musicInfo) != null) {
                    ((ArrayList) this.f).add(iLunaExtServiceLIZLLL.getTrack(netTrack, null));
                }
            }
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    LJIIZILJ(null, listLJJLIIJ);
                    SearchMusicList searchMusicList2 = (SearchMusicList) this.mData;
                    if (!searchMusicList.hasMore() || !((SearchMusicList) this.mData).hasMore()) {
                        z = false;
                    }
                    searchMusicList2.setHasMore(z);
                    ((SearchMusicList) this.mData).setCursor(searchMusicList.getCursor());
                }
            } else {
                this.mData = searchMusicList;
                searchMusicList.LJJLJ(new ArrayList());
                LJJLIIIJ(null, listLJJLIIJ);
            }
        } else {
            if (this.mListQueryType == 1) {
                this.mData = searchMusicList;
                LJIL(null);
            }
            T t2 = this.mData;
            if (t2 != 0) {
                ((SearchMusicList) t2).setHasMore(false);
            }
        }
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(LJJJJI());
        if (listLJJLIIJ != null) {
            size = listLJJLIIJ.size();
        }
        c1184960gpfLIZIZ.LIZJ(size);
        c1184960gpfLIZIZ.LIZ();
    }

    public final void LJJZZI(final int i, final int i2, final int i3, final int i4, final String str, final String str2, final String str3) {
        Activity activity;
        final String str4;
        WeakReference<Activity> weakReference = this.a;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        String str5 = this.c;
        if (str5 == null || !TextUtils.equals(str, str5)) {
            this.d.clear();
            this.c = str;
        }
        if (C0Z8X.LIZ(activity)) {
            str4 = "dark";
        } else {
            str4 = "light";
        }
        AbstractCallableC897150Z1i abstractCallableC897150Z1i = new AbstractCallableC897150Z1i(str, i, i2, i3, str2, i4, str3, str4) { // from class: X.0Z5P
            public final String c;
            public final int d;
            public final int e;
            public final int f;
            public final String g;
            public final int h;
            public final String i;
            public final String j;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00d3  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x012d  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0135  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x0153  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x01af  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x01b1  */
            @Override // X.AbstractCallableC897150Z1i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZJ() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 455
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0Z5P.LIZJ():java.lang.Object");
            }

            {
                this.c = str;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = str2;
                this.h = i4;
                this.i = str3;
                this.j = str4;
            }
        };
        abstractCallableC897150Z1i.b = LJJJJI();
        LJJJJZI(abstractCallableC897150Z1i);
        C896080Yyp c896080YypLIZ = SearchBulletSurlConf.LIZ("music");
        if (c896080YypLIZ != null && c896080YypLIZ.LIZLLL()) {
            try {
                Object objLIZJ = abstractCallableC897150Z1i.LIZJ();
                if ((objLIZJ instanceof Task) && !((Task) objLIZJ).isFaulted()) {
                    ((Task) objLIZJ).continueWithTask(new SearchBulletResourceLoaderTask("music", LJJJJI())).continueWith(new C888740Ymz(this.mHandler));
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre.sea100", "seamuli", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZJ("SearchMusicModel", "", e);
                return;
            }
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, abstractCallableC897150Z1i, 0);
    }
}
