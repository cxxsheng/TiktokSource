package X;

import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBaseFragmentPresenter;
import com.bytedance.android.window.shop.home.tab.WindowTabViewModelDeprecated;
import com.bytedance.android.window.shop.repository.ShopRepository;
import com.bytedance.android.window.shop.repository.api.WindowTabRequestParam;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nlu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC607790Nlu extends ECWindowHolderBaseFragmentPresenter implements View.OnClickListener, ByteXGenericLifecycleObserver {
    public C607810Nlw d;
    public boolean e;
    public final String f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LLJL().getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.e) {
            ShopRepository shopRepository = ShopRepository.LIZ;
            WindowTabRequestParam windowTabRequestParam = new WindowTabRequestParam();
            windowTabRequestParam.setSecAuthorId(LLJJL().i.getSecAuthorId());
            windowTabRequestParam.setTabType(300);
            windowTabRequestParam.setEcExtra(C606130NjE.LIZ(LLJJL().i, LLJJL().L));
            shopRepository.getClass();
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(C607100Nkn.LIZJ(windowTabRequestParam)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 425), 83), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(205), 83));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, (IDisposableScope) getQContext().vmOfFragment(WindowTabViewModelDeprecated.class));
        }
        this.e = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC607790Nlu(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = "c3406.d99860";
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJLILLLLZIIL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC607790Nlu.class.getName());
            LLJLILLLLZIIL(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C607810Nlw c607810Nlw;
        if ((qModel instanceof C607810Nlw) && (c607810Nlw = (C607810Nlw) qModel) != null) {
            this.d = c607810Nlw;
            ((TextView) getQuery().find(R.id.ks__res_0x7f0a4973).view()).setText(c607810Nlw.j);
            View view = getQuery().find(R.id.ks__res_0x7f0a4972).view();
            TextView textView = (TextView) getQuery().find(R.id._2t7_res_0x7f0abb38).view();
            Integer num = c607810Nlw.l;
            if (num != null && num.intValue() == 1) {
                textView.setText(ResUtilKt.getString(R.string.__res_0x7f1128d8));
                textView.setTextColor(ResourcesCompat.getColor(textView.getContext().getResources(), R.color.__res_0x7f06084d, null));
            } else {
                textView.setText(ResUtilKt.getString(R.string.__res_0x7f1128fd));
                textView.setTextColor(ResourcesCompat.getColor(textView.getContext().getResources(), R.color.__res_0x7f060af3, null));
            }
            Integer num2 = c607810Nlw.l;
            if (num2 != null && num2.intValue() == 1) {
                view.setBackgroundResource(R.drawable.__res_0x7f085a92);
                getQuery().find(R.id.a3__res_0x7f0a0b54).view().setBackgroundResource(R.drawable.__res_0x7f081a99);
            } else {
                view.setBackgroundResource(R.drawable.__res_0x7f085a93);
                getQuery().find(R.id.a3__res_0x7f0a0b54).view().setBackgroundResource(R.drawable.__res_0x7f081a9a);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), this);
            LLJJL().doEventAction("show_live_appointment", TuplesKt.to("author_id", LLJJL().i.getAuthorId()), TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("entrance_location", LLJJL().i.getEntranceLocation()), TuplesKt.to("page_name", "store_page"), TuplesKt.to("store_type", "window"), C0DTW.LIZ(this.f, false));
        }
        LLJL().getLifecycle().removeObserver(this);
        LLJL().getLifecycle().addObserver(this);
    }

    public static void LLJLILLLLZIIL(ViewOnClickListenerC607790Nlu viewOnClickListenerC607790Nlu, View v) {
        viewOnClickListenerC607790Nlu.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C06TT.LIZ(v.getId())) {
            C607810Nlw c607810Nlw = viewOnClickListenerC607790Nlu.d;
            if (c607810Nlw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVO");
                c607810Nlw = null;
            }
            String str = c607810Nlw.f1885m;
            if (C337620D5h.LIZJ(str) && str != null) {
                viewOnClickListenerC607790Nlu.e = true;
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                Context context = viewOnClickListenerC607790Nlu.getQContext().context();
                String str2 = viewOnClickListenerC607790Nlu.f;
                PageFinder pageFinderVia = PageFinder.via(viewOnClickListenerC607790Nlu.getFragment());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                eCRouterService.openSchema(context, C606020Nj3.LIZJ(null, pageFinderVia, str, str2));
                viewOnClickListenerC607790Nlu.LLJJL().doEventAction("click_live_appointment", TuplesKt.to("author_id", viewOnClickListenerC607790Nlu.LLJJL().i.getAuthorId()), TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("entrance_location", viewOnClickListenerC607790Nlu.LLJJL().i.getEntranceLocation()), TuplesKt.to("page_name", "store_page"), TuplesKt.to("store_type", "window"), C0DTW.LIZ(viewOnClickListenerC607790Nlu.f, false));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC607790Nlu.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.pre.WindowHotsaleLiveOrderItemPresenter", "com_bytedance_android_window_shop_holder_presenter_WindowHotsaleLiveOrderItemPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
