package X;

import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.167Y, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C167Y implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DitoUgcRateListActivity a;

    public C167Y(DitoUgcRateListActivity ditoUgcRateListActivity) {
        this.a = ditoUgcRateListActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PoiBundle poiBundle = this.a.c;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue()) {
            DitoUgcRateListActivity ditoUgcRateListActivity = this.a;
            ditoUgcRateListActivity.p.LIZ(ditoUgcRateListActivity.c, "project_detail_page");
        }
    }
}
