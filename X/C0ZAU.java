package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.search.mob.SearchFreqControlShowMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZAU {
    public static final /* synthetic */ int LIZJ = 0;
    public final Context LIZ;
    public final SearchBaseFragment LIZIZ;

    public static void LIZLLL() {
        String str;
        SearchFreqControlShowMobEvent searchFreqControlShowMobEvent = new SearchFreqControlShowMobEvent();
        if (AccountProxyService.userService().isLogin()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        searchFreqControlShowMobEvent.LJJI("is_login", str);
        searchFreqControlShowMobEvent.post();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment r0 = r3.LIZIZ
            boolean r0 = r0 instanceof X.C898190Z5i
            r2 = 0
            if (r0 == 0) goto L15
            X.1Imx r1 = X.C2397761Imx.LIZIZ
            boolean r0 = r1.isUserWithPlayHistory()
            if (r0 != 0) goto L4a
            boolean r0 = r1.hasViewHistoryPermission()
            if (r0 == 0) goto L4a
        L15:
            com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment r0 = r3.LIZIZ
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r0.LJJ()
            boolean r0 = X.C0YN2.LJII(r0)
            if (r0 != 0) goto L46
            com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment r0 = r3.LIZIZ
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment
            if (r0 == 0) goto L47
            X.1Imx r0 = X.C2397761Imx.LIZIZ
            boolean r0 = r0.hasViewHistoryPermission()
            if (r0 != 0) goto L47
            com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment r1 = r3.LIZIZ
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment r1 = (com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment) r1
            X.0Z1j r0 = r1.V1
            if (r0 == 0) goto L48
            java.lang.String r1 = r0.b
        L3e:
            java.lang.String r0 = "aweme_viewed_video"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L47
        L46:
            r2 = 1
        L47:
            return r2
        L48:
            r1 = 0
            goto L3e
        L4a:
            com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment r0 = r3.LIZIZ
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r0.LJJ()
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.search.filter.FilterOption r0 = r0.getFilterOption()
            boolean r0 = X.C0Z5D.LIZ(r0)
            if (r0 != 0) goto L46
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZAU.LIZJ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x015f A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus LIZ() {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZAU.LIZ():com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus");
    }

    public C0ZAU(Context context, SearchBaseFragment searchFragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchFragment, "searchFragment");
        this.LIZ = context;
        this.LIZIZ = searchFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus LIZIZ(final X.C0ZAU r14, com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel r15, java.lang.Exception r16, int r17) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZAU.LIZIZ(X.0ZAU, com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel, java.lang.Exception, int):com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus");
    }
}
