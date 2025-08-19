package X;

import Y.AObjectS141S0100000_1;
import Y.AObjectS147S0100000_7;
import Y.AObjectS68S0200000_7;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0E4W, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4W extends ECShopBasePresenter implements View.OnClickListener {
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public final float f1529t;

    public C0E4W(Fragment fragment) {
        super(fragment);
        this.f1529t = 12.0f;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            M0(this, view);
        } else {
            OperateMonitor.onClick(view, C0E4W.class.getName());
            M0(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View view = getQuery().find(R.id.gzz).view();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = C357840Dtj.LIZIZ(94);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f085ca1);
        view.requestLayout();
        this.r = getView();
        this.s = getQuery().find(R.id.g91).view();
        d0().n.LIZIZ(i0(), new AObjectS141S0100000_1(view, 6), false);
        d0().s.LIZIZ(i0(), new AObjectS147S0100000_7(this, 140), false);
        d0().w.LIZIZ(i0(), new AObjectS147S0100000_7(this, 141), false);
        d0().x2.LIZIZ(i0(), new AObjectS68S0200000_7(this, view, 6), false);
        d0().C1.LIZIZ(i0(), new AObjectS147S0100000_7(this, 142), false);
        d0().y1.LIZIZ(i0(), new AObjectS147S0100000_7(this, 143), false);
        getView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0NXH
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ECStoreViewModel eCStoreViewModelD0 = this.a.d0();
                ShopContainerType shopContainerType = ShopContainerType.SHOP_INFO_CONTAINER;
                C0NXG c0nxg = new C0NXG(view2.getLayoutParams().width, view2.getLayoutParams().height);
                c0nxg.LIZLLL = view2.getHeight();
                c0nxg.LJ = view2.getWidth();
                eCStoreViewModelD0.Kl1(shopContainerType, c0nxg);
            }
        });
    }

    public static void M0(C0E4W c0e4w, View view) {
        String simpleName;
        c0e4w.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0e4w.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopInfoGroupPresenter", "com_bytedance_android_shopping_store_home_presenter_ECShopInfoGroupPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
