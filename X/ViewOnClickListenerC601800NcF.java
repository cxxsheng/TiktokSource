package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.store.view.ECHeaderSlideIndicator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.ECShopHeaderVideoManager;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC601800NcF extends ECShopBasePresenter implements View.OnClickListener, ByteXGenericLifecycleObserver {
    public View A;
    public ECHeaderSlideIndicator B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final List<String> F;
    public final Map<String, String> G;
    public Pair<Integer, Integer> r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f1868t;
    public ViewGroup u;
    public SimpleDraweeView v;
    public ViewGroup w;
    public View x;
    public View y;
    public View z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.C) {
            d0().u2.LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ECShopHeaderVideoManager eCShopHeaderVideoManager = d0().u2;
        ViewGroup viewGroup = this.u;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSceneContainer");
            viewGroup = null;
        }
        eCShopHeaderVideoManager.LJI(viewGroup);
        E0().removeObserver(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int R0() {
        /*
            r3 = this;
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r3.d0()
            boolean r0 = r0.Cl1()
            if (r0 == 0) goto L29
            boolean r0 = X.C0NV6.LIZ
            boolean r0 = X.C0NV6.LIZ
            if (r0 == 0) goto L29
            r2 = 2131166529(0x7f070541, float:1.7947306E38)
        L13:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r3.getQContext()
            android.content.Context r1 = r0.context()
            r0 = 1
            android.content.Context r0 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.pluginContext(r1, r0)
            android.content.res.Resources r0 = r0.getResources()
            int r0 = r0.getDimensionPixelSize(r2)
            return r0
        L29:
            r2 = 2131166528(0x7f070540, float:1.7947304E38)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC601800NcF.R0():int");
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter
    public final View K0() {
        View view = getView();
        while (view.getParent() instanceof ViewGroup) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            if (((View) parent).getId() == R.id.g_w_res_0x7f0a32c5) {
                Object parent2 = view.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                return (View) parent2;
            }
            Object parent3 = view.getParent();
            Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.View");
            view = (View) parent3;
        }
        ECBaseExceptionMonitor eCBaseExceptionMonitor = ECBaseExceptionMonitor.INSTANCE;
        String stackTraceString = Log.getStackTraceString(new Throwable());
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        eCBaseExceptionMonitor.ensureNotReachHere(stackTraceString);
        return super.K0();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        boolean z;
        Float value = d0().C1.getValue();
        if (value != null && value.floatValue() < 1.0f) {
            z = true;
        } else {
            z = false;
        }
        this.D = false;
        if (X() && this.E) {
            d0().z.setValue(new C602170Ncq(4, (ShopStatus) null, 6));
        }
        if (this.C && z) {
            d0().u2.LJII();
        }
    }

    public ViewOnClickListenerC601800NcF(Fragment fragment) {
        super(fragment);
        this.F = new ArrayList();
        this.G = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().w.LIZIZ(i0(), new AObjectS152S0100000_14(this, NitaOptAB.OPEN_ALL), false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            M0(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC601800NcF.class.getName());
            M0(this, view);
        }
    }

    public final void Q0(int i) {
        String str;
        Boolean value = d0().u2.LJII.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        this.E = true;
        Context context = getQContext().context();
        if (i != 0 && i == 1) {
            str = "slide";
        } else {
            str = "click";
        }
        d0().u2.LJII.setValue(bool);
        ViewGroup viewGroup = null;
        if (i == 1) {
            if (!this.D) {
                this.D = true;
                d0().z.setValue(new C602170Ncq(5, (ShopStatus) null, 6));
                ECShopHeaderVideoManager eCShopHeaderVideoManager = d0().u2;
                ViewGroup viewGroup2 = this.u;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoSceneContainer");
                } else {
                    viewGroup = viewGroup2;
                }
                eCShopHeaderVideoManager.LIZ(context, viewGroup, this.a);
            }
        } else {
            ECShopHeaderVideoManager eCShopHeaderVideoManager2 = d0().u2;
            ViewGroup viewGroup3 = this.u;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSceneContainer");
            } else {
                viewGroup = viewGroup3;
            }
            eCShopHeaderVideoManager2.LIZ(context, viewGroup, this.a);
        }
        ECStoreViewModel eCStoreViewModelD0 = d0();
        Pair<String, String>[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("video_id", d0().u2.LIZIZ);
        pairArr[1] = TuplesKt.to("click_type", str);
        Object obj = ((LinkedHashMap) this.G).get(d0().u2.LIZIZ);
        if (obj == null) {
            obj = "";
        }
        pairArr[2] = TuplesKt.to("author_id", obj);
        eCStoreViewModelD0.doEventAction("store_video_click", pairArr);
    }

    public static void M0(ViewOnClickListenerC601800NcF viewOnClickListenerC601800NcF, View v) {
        String str;
        viewOnClickListenerC601800NcF.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C362780E4b.LIZ(v.getId()) && !viewOnClickListenerC601800NcF.d0().f.isPreview()) {
            int id = v.getId();
            if (id == R.id.g33) {
                ECShopHeaderVideoManager eCShopHeaderVideoManager = viewOnClickListenerC601800NcF.d0().u2;
                if (eCShopHeaderVideoManager.LIZJ()) {
                    eCShopHeaderVideoManager.LJIIIIZZ();
                } else {
                    eCShopHeaderVideoManager.LIZLLL();
                }
                Boolean value = viewOnClickListenerC601800NcF.d0().u2.LJFF.getValue();
                ECStoreViewModel eCStoreViewModelD0 = viewOnClickListenerC601800NcF.d0();
                Pair<String, String>[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("video_id", viewOnClickListenerC601800NcF.d0().u2.LIZIZ);
                if (Intrinsics.areEqual(value, Boolean.FALSE)) {
                    str = "on";
                } else {
                    str = "off";
                }
                pairArr[1] = TuplesKt.to("status_to", str);
                eCStoreViewModelD0.doEventAction("store_video_audio_click", pairArr);
            } else if (id == R.id.g32) {
                viewOnClickListenerC601800NcF.Q0(0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC601800NcF.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopLinkageHeaderVideoPresenter", "com_bytedance_android_shopping_store_home_presenter_ECShopLinkageHeaderVideoPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
