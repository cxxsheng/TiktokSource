package X;

import Y.AObjectS152S0100000_14;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.p005const.LiveStyles;
import com.bytedance.android.ec.store.common.p005const.VolumeTypes;
import com.bytedance.android.shopping.store.home.presenter.AbsECShopPresenter;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0NVM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVM extends AbsECShopPresenter {
    public View e;
    public View f;
    public View g;
    public boolean h;
    public boolean i;
    public Boolean j;
    public boolean k;

    public final void o0() {
        boolean z;
        C598100NRd value;
        List<C598120NRf> list;
        Pair<Integer, Integer> value2;
        C600060NYr c600060NYr;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        Activity activityFindActivity;
        if (this.i || !d0().isFullScreen()) {
            return;
        }
        this.i = true;
        boolean zU = U();
        boolean zK0 = k0();
        if (this.h) {
            if (zK0 && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && (activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context())) != null) {
                liveWindowService.startShowFloat(activityFindActivity, new FloatExtra());
            }
            if (zU) {
                C0NXQ value3 = d0().f7288m.getValue();
                if (value3 != null && (c600060NYr = value3.LJ) != null && Intrinsics.areEqual(c600060NYr.LJIIIZ, Boolean.TRUE)) {
                    TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NVP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.d0().p2.LIZJ(false);
                        }
                    });
                    return;
                }
                Integer liveStyle = d0().f.getStoreUIParam().getLiveStyle();
                int type = LiveStyles.FLOATWINDOW.getType();
                if (liveStyle != null && liveStyle.intValue() == type) {
                    ECLogService.INSTANCE.tag("收起七分屏").d("直播渐进收起直播");
                    d0().z.setValue(new C602170Ncq(3, (ShopStatus) null, 6));
                    final C602640Ndb c602640Ndb = d0().p2;
                    TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NVL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z2;
                            C602640Ndb c602640Ndb2 = c602640Ndb;
                            Integer volume = this.d0().f.getStoreUIParam().getVolume();
                            int type2 = VolumeTypes.MUTE.getType();
                            if (volume != null && volume.intValue() == type2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            C602640Ndb.LJIIIZ(c602640Ndb2, false, z2, 1);
                        }
                    });
                } else {
                    ECLogService.INSTANCE.tag("点击进直播间").d("直播展开状态");
                    d0().z.setValue(new C602170Ncq(4, (ShopStatus) null, 6));
                }
            } else if (d0().Cl1() && C0NV6.LIZ && !d0().i) {
                ECLogService.INSTANCE.tag("点击进直播间").d("没有直播,是红人店,展开状态");
                d0().z.setValue(new C602170Ncq(4, (ShopStatus) null, 6));
            } else {
                ECLogService.INSTANCE.tag("收起七分屏").d("没有直播,收起状态");
                d0().z.setValue(new C602170Ncq(3, (ShopStatus) null, 6));
            }
            d0().q.LIZIZ(i0(), new AObjectS152S0100000_14(this, 194), false);
            if (zU && !d0().u1) {
                d0().u1 = true;
            }
            this.i = false;
            this.h = false;
            return;
        }
        ECLogService.INSTANCE.tag("收起七分屏").d("切tab收起直播预览流");
        d0().z.setValue(new C602170Ncq(3, (ShopStatus) null, 6));
        if (n0()) {
            if (C337620D5h.LJ(d0().y1.getValue()) >= 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((C0NV6.LJ || C0NV6.LJFF || C0NV6.LIZ) && (value = d0().p.getValue()) != null && (list = value.LIZIZ) != null && (value2 = d0().n4.getValue()) != null && C0NNU.LIZ(list.get(value2.getFirst().intValue()).LJJIJIL) && !z) {
                d0().F.LIZ(new C602230Ncw(1));
            }
        }
        if (m0()) {
            d0().F.LIZ(new C602230Ncw(0));
        }
        this.i = false;
    }

    public C0NVM(Fragment fragment) {
        super(fragment);
        this.h = true;
        this.k = true;
    }

    public static void p0(C0NVM c0nvm) {
        boolean zY = c0nvm.Y();
        if (!Intrinsics.areEqual(Boolean.valueOf(zY), c0nvm.j)) {
            c0nvm.j = Boolean.valueOf(zY);
            c0nvm.getView().requestLayout();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        getQuery().find(R.id.g83).view();
        this.e = getQuery().find(R.id.g23).view();
        this.f = getQuery().find(R.id.g_a_res_0x7f0a32af).view();
        this.g = getQuery().find(R.id.g_m).view();
        View view = null;
        if (d0().Cl1()) {
            View view2 = this.e;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adjustHeightView");
            } else {
                view = view2;
            }
            view.setVisibility(8);
        } else if (!d0().i) {
            View view3 = this.g;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topbarView");
            } else {
                view = view3;
            }
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0NVN
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    View view5 = this.a.e;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adjustHeightView");
                        view5 = null;
                    }
                    C0DU9.LIZLLL(view5, ((Math.abs(i4 - i2) - UIUtils.getStatusBarHeight(this.a.getQContext().context())) - C357840Dtj.LIZIZ(44)) + C357840Dtj.LIZIZ(13));
                }
            });
        } else {
            View view4 = this.g;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topbarView");
            } else {
                view = view4;
            }
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0NVO
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view5, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    View view6 = this.a.e;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adjustHeightView");
                        view6 = null;
                    }
                    C0DU9.LIZLLL(view6, (Math.abs(i4 - i2) - UIUtils.getStatusBarHeight(this.a.getQContext().context())) + C357840Dtj.LIZIZ(13));
                }
            });
        }
        d0().p.LIZIZ(i0(), new AObjectS152S0100000_14(this, 191), false);
        d0().f7289t.LIZIZ(i0(), new AObjectS152S0100000_14(this, 192), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 193), false);
    }
}
