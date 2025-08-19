package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901980ZJx {
    public final C1183050gma LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;

    public C901980ZJx(C1183050gma sceneKey) {
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        this.LIZ = sceneKey;
    }

    public final void LIZ(String str) {
        boolean z;
        try {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.LIZ);
            if (str == null || !DitoExtUtilsKt.isNotNullOrEmpty(str)) {
                z = false;
            } else {
                z = true;
            }
            if (z && str != null) {
                if (searchResultShowEventLJIIIZ != null) {
                    searchResultShowEventLJIIIZ.LJJI(1, "ecom_search_support_card_patch_pre_render");
                    searchResultShowEventLJIIIZ.LJJI(str, "ecom_search_support_card_patch_pre_render_type");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.LJI;
                if (j > 0) {
                    if (searchResultShowEventLJIIIZ != null) {
                        searchResultShowEventLJIIIZ.LJJI(Long.valueOf(jCurrentTimeMillis - j), "ecom_search_card_patch_gap_gs");
                    }
                } else if (searchResultShowEventLJIIIZ != null) {
                    searchResultShowEventLJIIIZ.LJJI(0, "ecom_search_card_patch_gap_gs");
                }
                long j2 = this.LJFF;
                if (j2 > 0) {
                    if (searchResultShowEventLJIIIZ != null) {
                        searchResultShowEventLJIIIZ.LJJI(Long.valueOf(jCurrentTimeMillis - j2), "ecom_search_card_patch_gap_filter");
                    }
                } else if (searchResultShowEventLJIIIZ != null) {
                    searchResultShowEventLJIIIZ.LJJI(0, "ecom_search_card_patch_gap_filter");
                }
                this.LJI = 0L;
                this.LJFF = 0L;
                return;
            }
            if (searchResultShowEventLJIIIZ != null) {
                searchResultShowEventLJIIIZ.LJJI(0, "ecom_search_support_card_patch_pre_render");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.pre43", "rec1ran1chu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
