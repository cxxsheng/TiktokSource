package X;

import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FUG, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FUG {
    public final C0FUQ LIZ;
    public final C0FUV LIZIZ;
    public DuxButton LIZJ;

    public final void LIZ() {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.LIZIZ.LIZJ;
        if ((commonSubscribePanelTask2 != null && !commonSubscribePanelTask2.LIZIZ()) || ((commonSubscribePanelTask = this.LIZIZ.LIZJ) != null && commonSubscribePanelTask.LIZJ())) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.LIZ.LIZ(), this.LIZ.LIZ().getString(R.string.__res_0x7f111d78), null, null, 0, true, null, false, 220, null);
        }
    }

    public final void LIZIZ(C390130FBg c390130FBg) {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.LIZIZ.LIZJ;
        boolean z = true;
        if ((commonSubscribePanelTask2 == null || commonSubscribePanelTask2.LIZIZ()) && ((commonSubscribePanelTask = this.LIZIZ.LIZJ) == null || !commonSubscribePanelTask.LIZJ())) {
            z = false;
        }
        this.LIZ.LIZJ().Yk1().setValue(c390130FBg);
        this.LIZ.LIZJ().Zk1().setValue("click_positive_btn");
        if (!z || c390130FBg == null) {
            return;
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.LIZ.LIZ(), "取消订阅成功", null, null, 0, true, null, false, 220, null);
    }

    public C0FUG(C0FUQ panelContext, C0FUV panelParams) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.LIZ = panelContext;
        this.LIZIZ = panelParams;
    }
}
