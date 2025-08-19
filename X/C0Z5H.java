package X;

import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.SearchUserList;
import com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Z5H, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z5H extends AbstractC897200Z1n<SearchUser, SearchUserList> {
    public String a;
    public C0Z5O b;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((SearchUserList) t2).hasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC897200Z1n
    public final void LJJJJZ(FragmentActivity fragmentActivity) {
        C888640Ymp.LIZ(fragmentActivity);
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (super.checkParams(objArr) && objArr.length >= 2 && (objArr[1] instanceof C0Z5J)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) throws JSONException {
        if (objArr.length >= 2) {
            Object obj = objArr[1];
            if (obj instanceof C0Z5J) {
                LJJZZI((C0Z5J) obj, true);
            }
        }
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
    public final void handleData(SearchUserList searchUserList) {
        try {
            super.handleData(searchUserList);
            LJJZ(searchUserList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea166", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            C0Z5W c0z5wLIZ = C888730Ymy.LIZ(hashCode(), C888370YmO.class);
            c0z5wLIZ.LJFF();
            c0z5wLIZ.LJ(this);
            c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0Z5L
                @Override // X.C0Z5Y
                public final void LIZIZ(Throwable th2) {
                    this.LIZIZ.mData = null;
                }
            });
            c0z5wLIZ.LIZLLL(th);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) throws JSONException {
        if (objArr.length >= 2) {
            Object obj = objArr[1];
            if (obj instanceof C0Z5J) {
                LJJZZI((C0Z5J) obj, false);
                C1184950gpe.LIZJ(0, LJJJJI(), LJJII(objArr), isDataEmpty(), false);
            }
        }
    }

    @Override // X.AbstractC897200Z1n
    public final void LJJJJLI(C897230Z1q<SearchUserList> c897230Z1q) {
        C896080Yyp c896080YypLIZ = SearchBulletSurlConf.LIZ("user");
        if (c896080YypLIZ != null && c896080YypLIZ.LIZLLL()) {
            AbstractSearchRequest<SearchUserList> request = c897230Z1q.c;
            Intrinsics.checkNotNullParameter(request, "request");
            Task taskLJ = SearchNiceRequestTools.LJ(SearchToken.LIZJ, request, null, AFLambdaS379S0000000_21.get$arr$(106));
            SearchBulletResourceLoaderTask searchBulletResourceLoaderTask = new SearchBulletResourceLoaderTask("user", LJJJJI());
            searchBulletResourceLoaderTask.b = LJJJJI();
            LJJJJZI(searchBulletResourceLoaderTask);
            if (taskLJ != null) {
                taskLJ.continueWithTask(searchBulletResourceLoaderTask).continueWith(new C888740Ymz(this.mHandler));
                return;
            }
            return;
        }
        super.LJJJJLI(c897230Z1q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ(com.ss.android.ugc.aweme.discover.model.SearchUserList r10) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z5H.LJJZ(com.ss.android.ugc.aweme.discover.model.SearchUserList):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZZI(X.C0Z5J r12, boolean r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z5H.LJJZZI(X.0Z5J, boolean):void");
    }
}
