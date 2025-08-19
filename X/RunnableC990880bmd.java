package X;

import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC990880bmd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CustomTabLayout a;
    public final /* synthetic */ C990910bmg b;

    public RunnableC990880bmd(CustomTabLayout customTabLayout, C990910bmg c990910bmg) {
        this.a = customTabLayout;
        this.b = c990910bmg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        float f2;
        float fDip2Px;
        View view = this.a.g;
        if (view != null) {
            C996820bwD.LJI(view);
        }
        CustomTabLayout customTabLayout = this.a;
        View view2 = customTabLayout.g;
        if (view2 != null) {
            C990910bmg c990910bmg = this.b;
            customTabLayout.getClass();
            GrouponRedDotStruct grouponRedDotStruct = c990910bmg.LIZIZ.LJ;
            if (grouponRedDotStruct != null && grouponRedDotStruct.isShowing()) {
                fDip2Px = UIUtils.dip2Px(c990910bmg.LIZ.getContext(), 4.0f) / 2;
            } else {
                fDip2Px = 0.0f;
            }
            view2.setX(((c990910bmg.LIZ.getX() + c990910bmg.LIZ.getPaddingLeft()) + ((c990910bmg.LIZJ - customTabLayout.f7919m) / 2.0f)) - fDip2Px);
        }
        CustomTabLayout customTabLayout2 = this.a;
        View view3 = customTabLayout2.d;
        if (view3 != null) {
            C990910bmg c990910bmg2 = this.b;
            if (customTabLayout2.n) {
                f = customTabLayout2.j + (c990910bmg2.LIZJ / 2.0f);
                f2 = customTabLayout2.f7919m;
            } else {
                f = customTabLayout2.k + (customTabLayout2.s / 2.0f) + (c990910bmg2.LIZJ / 2.0f);
                f2 = customTabLayout2.f7919m;
            }
            view3.setX(f - (f2 / 2.0f));
        }
    }
}
