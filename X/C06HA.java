package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.room.navi.tetris.RoomNavigatorTetris;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06HA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06HA extends RoomNavigatorTetris {
    public boolean C;
    public Activity D;
    public ViewGroup v;
    public LivePopupWindow w;
    public View x;
    public Disposable y;
    public Disposable z;
    public final long A = 30;
    public final long B = 7;
    public final CompositeDisposable E = new CompositeDisposable();

    @Override // com.bytedance.android.live.room.navi.tetris.RoomNavigatorTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.E.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onStart() {
        super.onStart();
        if (C06HC.LIZ.getValue().booleanValue() && !this.C) {
            this.C = true;
            if (!SharedPrefHelper.LIZIZ(LJJIJIIJI().LIZ).LJ("live.pref.PREF_CLOSE_LIVE_POPUP", false)) {
                this.y = Observable.timer(this.A, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 113), 58), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(50), 58));
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null) {
            dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        }
        this.s = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            LJJIL(viewGroup, ((INavigationService) ServiceManager.LJIIJ(INavigationService.class)).getUserInfoWidget(), true, false, null);
        }
        UIUtils.updateLayoutMargin(this.o, -3, -3, (int) UIUtils.dip2Px(C1621630sBy.LJI(), 12.0f), -3);
        if (C06HC.LIZ.getValue().booleanValue()) {
            ImageView imageView = this.r;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS41S0100000_3(this, 86));
            }
        } else {
            ImageView imageView3 = this.r;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        LJJJIL(LJJIJIIJI());
        this.E.add(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS936S0100000_52(this, 20), 58)));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIIZI(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        super.LJJIIZI(element);
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.z;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    @Override // com.bytedance.android.live.room.navi.tetris.RoomNavigatorTetris, X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event);
        if (event instanceof HideShortTouchAreaEvent) {
            boolean shouldHideShortTouchAreaEvent = ((HideShortTouchAreaEvent) event).getShouldHideShortTouchAreaEvent();
            View viewLJJIJIIJIL = LJJIJIIJIL();
            if (shouldHideShortTouchAreaEvent) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            viewLJJIJIIJIL.setAlpha(f);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Context context;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ImageView imageView;
        Context context2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d4031);
        this.x = viewLIZJ;
        ViewGroup viewGroup4 = null;
        if (viewLIZJ != null) {
            context = viewLIZJ.getContext();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            View view = this.x;
            if (view != null) {
                context2 = view.getContext();
            } else {
                context2 = null;
            }
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            this.D = (Activity) context2;
        }
        View view2 = this.x;
        if (view2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0sd_res_0x7f0aae5c);
        } else {
            viewGroup = null;
        }
        this.o = viewGroup;
        View view3 = this.x;
        if (view3 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._00o_res_0x7f0aafac);
        } else {
            viewGroup2 = null;
        }
        this.p = viewGroup2;
        View view4 = this.x;
        if (view4 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._00n_res_0x7f0aafab);
        } else {
            viewGroup3 = null;
        }
        this.q = viewGroup3;
        View view5 = this.x;
        if (view5 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.cjj);
        } else {
            imageView = null;
        }
        this.r = imageView;
        View view6 = this.x;
        if (view6 != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._00m_res_0x7f0aafaa);
        }
        this.v = viewGroup4;
        View view7 = this.x;
        Intrinsics.checkNotNull(view7);
        return view7;
    }
}
