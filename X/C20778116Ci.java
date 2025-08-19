package X;

import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.poi.api.PoiFeedApi;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.16Ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20778116Ci extends C20778216Cj implements C0LMX {
    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return LJIL(getItems());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, X.16Ck] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<BaseFlowFeed> list) {
        if (this.mData == 0) {
            this.mData = new C20778316Ck();
        }
        ((C20778316Ck) this.mData).LIZ = list;
    }

    public static List<Aweme> LJIL(List<BaseFlowFeed> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseFlowFeed baseFlowFeed : list) {
            if (baseFlowFeed.getFeedType() == 65280) {
                arrayList.add(baseFlowFeed.getAweme());
            }
        }
        return arrayList;
    }

    @Override // X.C20778216Cj, X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        if (objArr != null && objArr.length == 2) {
            C16CH c16ch = (C16CH) objArr[1];
            PoiFeedApi.LIZ.getAwemeList(c16ch.LIZ, c16ch.LIZLLL, 20, 0L, c16ch.LIZIZ, 0L, this.c).continueWith(new C20778416Cl(this.mHandler, 65281, null), Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C20778216Cj, X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        long j;
        if (objArr != null && objArr.length == 2) {
            C16CH c16ch = (C16CH) objArr[1];
            String str = c16ch.LIZ;
            int i = c16ch.LIZLLL;
            String str2 = c16ch.LIZIZ;
            PoiFeedApi poiFeedApi = PoiFeedApi.LIZ;
            if (CollectionUtils.isEmpty(getItems())) {
                j = 0;
            } else {
                j = ((C20778316Ck) this.mData).LIZJ;
            }
            poiFeedApi.getAwemeList(str, i, 20, j, str2, 0L, this.c).continueWith(new C20778416Cl(this.mHandler, 65282, null), Task.UI_THREAD_EXECUTOR);
        }
    }
}
