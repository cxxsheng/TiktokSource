package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchApi;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.WorkBenchDetailModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.MissionCardBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.RecommendMissionCardBody;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865230yWs extends ListViewModel<Object> {
    public Fragment e;
    public int f;
    public int g;
    public long h;
    public List<RecommendMissionCardBody> i;
    public WorkBenchDetailModel l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3842m;
    public boolean j = true;
    public int k = -1;
    public final HashSet<String> n = new HashSet<>();

    public final void kl1(final int i, final int i2, final boolean z) {
        il1();
        WorkBenchApi.LIZ.getClass();
        Observable<WorkBenchDetailModel> workBenchDetail = WorkBenchApi.Companion.LIZ().getWorkBenchDetail(1, i, i2, 0L);
        final Fragment fragment = this.e;
        C1831510xeU.LIZJ(workBenchDetail, new ApiObserver<WorkBenchDetailModel>(fragment) { // from class: X.0yWr
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                this.d.hl1(e);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(WorkBenchDetailModel workBenchDetailModel) {
                String str;
                WorkBenchDetailModel workBenchDetailModel2 = workBenchDetailModel;
                if (workBenchDetailModel2 != null && workBenchDetailModel2.status_code == 0) {
                    C1865230yWs c1865230yWs = this.d;
                    c1865230yWs.f3842m = true;
                    boolean z2 = z;
                    if (z2) {
                        c1865230yWs.f = i;
                        c1865230yWs.g = i2;
                    }
                    c1865230yWs.l = workBenchDetailModel2;
                    c1865230yWs.ll1(workBenchDetailModel2, z2, !z2);
                    return;
                }
                C1865230yWs c1865230yWs2 = this.d;
                if (workBenchDetailModel2 != null) {
                    str = workBenchDetailModel2.status_msg;
                } else {
                    str = null;
                }
                c1865230yWs2.hl1(new Throwable(str));
            }
        }, null);
    }

    public final void ll1(WorkBenchDetailModel workBenchDetailModel, boolean z, boolean z2) {
        long jLongValue;
        String strLIZ;
        ArrayList arrayList = new ArrayList();
        Long cursor = workBenchDetailModel.getCursor();
        if (cursor != null) {
            jLongValue = cursor.longValue();
        } else {
            jLongValue = 0;
        }
        this.h = jLongValue;
        List<MissionCardBody> listLJJLJ = workBenchDetailModel.LJJLJ();
        boolean zBooleanValue = false;
        boolean z3 = true;
        if (listLJJLJ != null && !listLJJLJ.isEmpty()) {
            arrayList.addAll(listLJJLJ);
            if (Intrinsics.areEqual(workBenchDetailModel.getHasMore(), Boolean.TRUE)) {
                arrayList.add(new C1865280yWx(true));
            } else {
                C1865270yWw c1865270yWwLJJLL = workBenchDetailModel.LJJLL();
                if (c1865270yWwLJJLL != null) {
                    strLIZ = c1865270yWwLJJLL.LIZ();
                } else {
                    strLIZ = null;
                }
                if (!TextUtils.isEmpty(strLIZ)) {
                    arrayList.add(new C1865260yWv(workBenchDetailModel.LJJLL()));
                }
            }
        } else if (z) {
            arrayList.add(new Object() { // from class: X.0yWz
            });
        } else {
            z3 = false;
        }
        this.j = z3;
        if (z2) {
            List<RecommendMissionCardBody> listLJJLJLI = workBenchDetailModel.LJJLJLI();
            if (listLJJLJLI != null) {
                arrayList.addAll(listLJJLJLI);
            }
            this.i = workBenchDetailModel.LJJLJLI();
        } else {
            List<RecommendMissionCardBody> list = this.i;
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        Boolean hasMore = workBenchDetailModel.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        }
        jl1(arrayList, zBooleanValue);
    }
}
