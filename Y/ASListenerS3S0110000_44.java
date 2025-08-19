package Y;

import X.C19UQ;
import X.C21587819Tt;
import X.C21588019Tv;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ASListenerS3S0110000_44 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS3S0110000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b A[PHI: r10
      0x005b: PHI (r10v4 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:19:0x0059, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[PHI: r10
      0x005f: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:19:0x0059, B:21:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrollStateChanged$0(Y.ASListenerS3S0110000_44 r9, androidx.recyclerview.widget.RecyclerView r10, int r11) {
        /*
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.onScrollStateChanged(r10, r11)
            if (r11 != 0) goto L6a
            boolean r0 = r9.z1
            if (r0 == 0) goto L67
            r3 = 0
            r9.z1 = r3
            X.19Tv r2 = X.C21588019Tv.LIZ
            java.lang.Object r1 = r9.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment r1 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment) r1
            X.19Uv r0 = r1.g
            if (r0 == 0) goto L68
            java.lang.String r4 = r0.LIZIZ
        L1d:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1.f
            if (r5 == 0) goto L31
            java.util.List r0 = r5.getMoreChapterList()
            if (r0 == 0) goto L31
            java.util.List r0 = X.C400320Fg3.LIZ(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = r0.size()
        L31:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment r0 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment) r0
            java.util.List<X.19UR> r0 = r0.d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            boolean r7 = r0 instanceof X.C19UV
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment r0 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment) r0
            boolean r8 = r0.zH()
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment r0 = (com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment) r0
            int r9 = r0.q
            X.19Uv r0 = r0.g
            if (r0 == 0) goto L57
            java.lang.String r10 = r0.LJ
            if (r10 != 0) goto L5b
        L57:
            java.lang.String r10 = "normal"
            if (r0 == 0) goto L5f
        L5b:
            java.lang.String r11 = r0.LJI
            if (r11 != 0) goto L61
        L5f:
            java.lang.String r11 = ""
        L61:
            r2.getClass()
            X.C21588019Tv.LJFF(r4, r5, r6, r7, r8, r9, r10, r11)
        L67:
            return
        L68:
            r4 = 0
            goto L1d
        L6a:
            r0 = 1
            if (r11 != r0) goto L67
            r9.z1 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS3S0110000_44.onScrollStateChanged$0(Y.ASListenerS3S0110000_44, androidx.recyclerview.widget.RecyclerView, int):void");
    }

    public static final void onScrollStateChanged$1(ASListenerS3S0110000_44 aSListenerS3S0110000_44, RecyclerView recyclerView, int i) {
        int size;
        int i2;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            if (aSListenerS3S0110000_44.z1) {
                aSListenerS3S0110000_44.z1 = false;
                C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                Aweme aweme = ((C21587819Tt) aSListenerS3S0110000_44.l0).LJJIZ().getAweme();
                List<C19UQ> list = ((C21587819Tt) aSListenerS3S0110000_44.l0).u;
                if (list != null) {
                    size = ((ArrayList) list).size();
                } else {
                    size = 0;
                }
                DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = ((C21587819Tt) aSListenerS3S0110000_44.l0).LJJJJZ();
                if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.o) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                    i2 = 6;
                } else {
                    i2 = ((C21587819Tt) aSListenerS3S0110000_44.l0).y;
                }
                Integer numValueOf = Integer.valueOf(size);
                c21588019Tv.getClass();
                C21588019Tv.LJFF("recommend_page", aweme, numValueOf, false, false, i2, "rec_page_panel", "");
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        aSListenerS3S0110000_44.z1 = true;
    }
}
