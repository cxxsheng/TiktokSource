package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;

/* renamed from: X.0F92, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F92 {
    public final ParcelableSnapshotMutableState LIZ;
    public final /* synthetic */ C0F93 LIZIZ;

    public final void LIZ() {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.LIZIZ.b.LIZJ;
        if ((commonSubscribePanelTask2 != null && !commonSubscribePanelTask2.LIZIZ()) || ((commonSubscribePanelTask = this.LIZIZ.b.LIZJ) != null && commonSubscribePanelTask.LIZJ())) {
            C2219741BnV.LIZJ(new C784560UjL("网络错误，请重试", 30));
        }
    }

    public C0F92(C0F93 c0f93) {
        this.LIZIZ = c0f93;
        Boolean boolValueOf = Boolean.valueOf(C389380F8j.LJFF(c0f93.e.getValue()));
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
    }

    public final void LIZIZ(SubscribeSetRequest subscribeSetRequest) {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.LIZIZ.b.LIZJ;
        boolean z = true;
        if ((commonSubscribePanelTask2 == null || commonSubscribePanelTask2.LIZIZ()) && ((commonSubscribePanelTask = this.LIZIZ.b.LIZJ) == null || !commonSubscribePanelTask.LIZJ())) {
            z = false;
        }
        this.LIZIZ.Zk1(subscribeSetRequest);
        this.LIZIZ.al1("click_positive_btn");
        if (!z || subscribeSetRequest == null) {
            return;
        }
        C2219741BnV.LIZJ(new C784560UjL("取消订阅成功", 30));
    }
}
