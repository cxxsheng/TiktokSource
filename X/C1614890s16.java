package X;

import Y.ACListenerS38S1100000_32;
import Y.ATListenerS638S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.browser.jsbridge.event.RoomBannerBarEvent;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.activity.BannerFullMonitor;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.ui.BannerFrameLayout;
import com.bytedance.android.livesdk.chatroom.view.LiveBannerNameView;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vs.model.VSBannerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@PlayerViewControl(key = PlayerViewControl.KEY.ActivityBannerWidget, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* renamed from: X.0s16, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614890s16 extends BaseBannerWidget<TopRightBannerPresenter> implements InterfaceC267430ATi, C06HS, InterfaceC1668106Yi, InterfaceC1593270rSE {
    public BannerFrameLayout i;
    public LiveBannerNameView j;
    public ImageView k;

    /* renamed from: m, reason: collision with root package name */
    public C1615230s1e f3499m;
    public boolean n;
    public C1614960s1D o;
    public FrameLayout p;
    public ViewPager2 q;
    public long s;
    public final TopRightBannerPresenter h = new TopRightBannerPresenter(this);
    public Boolean l = Boolean.FALSE;
    public final C1615160s1X r = new SSettingKey<C1615160s1X>() { // from class: X.0s1V
        {
            new C1615160s1X();
            new C1615160s1X();
        }
    }.getValue();

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Bc() {
        return C1593260rSD.LIZIZ(this);
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Wb() {
        return C1593260rSD.LIZJ(this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4394;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a311";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "ActivityTopBannerWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget, X.AbstractC1614980s1F, X.AbstractC1614910s18, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 24;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.l;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return this.contentView;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        Jg(new C1615030s1K(ActivityTopBannerViewIntent.LifeCycle.ON_PAUSE));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        Jg(new C1615030s1K(ActivityTopBannerViewIntent.LifeCycle.ON_RESUME));
    }

    public final void zh() {
        if (this.h.LJFF()) {
            UIUtils.setViewVisibility(this.containerView, 0);
        } else {
            UIUtils.setViewVisibility(this.containerView, 8);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget
    public final void Lg() {
        Long lValueOf;
        String str;
        IRoom iRoom = this.h.LJI;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        String str2 = this.d;
        BannerFullMonitor.BannerType bannerType = BannerFullMonitor.BannerType.TOP_RIGHT;
        if (this.h.LJII) {
            str = "isAnchor";
        } else {
            str = " false isAnchor";
        }
        BannerFullMonitor.LIZ("ttlive_activity_banner_on_click", 0, strValueOf, str2, null, bannerType, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget, X.AbstractC1614910s18, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1614970s1E c1614970s1E;
        ViewPager2 viewPager2;
        TransmitHandler transmitHandler;
        super.onUnload();
        ALogger.i("tag_banner_TOP", "onUnload");
        this.l = Boolean.FALSE;
        this.n = false;
        this.k = null;
        this.f3499m = null;
        C1614960s1D c1614960s1D = this.o;
        if (c1614960s1D != null) {
            RunnableC1615080s1P runnableC1615080s1P = c1614960s1D.LIZLLL;
            if (runnableC1615080s1P != null && (transmitHandler = c1614960s1D.LIZJ) != null) {
                QmiHandler.removeCallbacks2(transmitHandler, runnableC1615080s1P);
            }
            c1614960s1D.LJFF = true;
            c1614960s1D.LJI = null;
        }
        C1614960s1D c1614960s1D2 = this.o;
        if (c1614960s1D2 != null && (c1614970s1E = c1614960s1D2.LJ) != null && (viewPager2 = this.q) != null) {
            viewPager2.unregisterOnPageChangeCallback(c1614970s1E);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget
    public final void wh() {
        ViewGroup viewGroup;
        super.wh();
        if (!this.n) {
            View view = this.contentView;
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    LiveBannerNameView liveBannerNameView = this.j;
                    if (childAt != liveBannerNameView && childAt != this.q) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, childAt);
                    } else {
                        UIUtils.setViewVisibility(liveBannerNameView, 4);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Long lValueOf;
        super.onDestroy();
        IRoom iRoom = this.h.LJI;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getRoomId());
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            try {
                ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).clearLiveBannerTag(String.valueOf(lValueOf.longValue()));
                ALogger.i("reportLiveBanner", "clearLiveBannerTag success");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.dep3", "clelivbantag", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("clearLiveBannerTag", th);
            }
        }
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.l = bool;
    }

    @Override // X.C06HS
    public final void b2(int i) {
        UIUtils.setViewVisibility(this.j, i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget
    public final void vh(BannerInRoomCollection.BannerInfo bannerInfo) {
        Ah(new C1614770s0u(true, bannerInfo, "fallback to web"), true, true);
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!PadConfigUtils.LIZJ() && !C079C.LIZJ(this.dataCenter, true)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View view;
        if ((i != 8 && i != 16) || (view = this.contentView) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View view;
        if ((i != 8 && i != 16) || (view = this.contentView) == null) {
            return;
        }
        view.setVisibility(0);
    }

    @Override // X.InterfaceC267430ATi
    public final void ve(IInRoomBannerMessage iInRoomBannerMessage) {
        if (isViewValid() && iInRoomBannerMessage != null && iInRoomBannerMessage.getExtra() != null) {
            Jg(new C1614880s15(iInRoomBannerMessage));
        }
    }

    @Override // X.AbstractC1614910s18, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ViewPager2 viewPager2;
        ALogger.i("tag_banner_TOP", "onInit");
        View view = this.contentView;
        if (view != null) {
            viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0z__res_0x7f0aaf9d);
        } else {
            viewPager2 = null;
        }
        this.q = viewPager2;
        this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.w__res_0x7f0a03f2);
        this.i = (BannerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.w9);
        this.j = (LiveBannerNameView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wl);
        if (this.r.LIZIZ()) {
            this.o = new C1614960s1D(this.contentView, this.context);
        }
    }

    @Override // X.AbstractC1614910s18, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        PlayerViewControl playerViewControl;
        C06XK c06xkProvideVSPlayerViewControlService;
        long id;
        super.onLoad(objArr);
        boolean z = !this.r.LIZIZ();
        if (z && !PerformanceTestSettings.TEST_DISABLE_BANNER.getValue().booleanValue()) {
            IRoom iRoom = this.h.LJI;
            if (iRoom != null) {
                id = iRoom.getId();
            } else {
                id = 0;
            }
            C1615230s1e c1615230s1e = new C1615230s1e(id, z);
            this.f3499m = c1615230s1e;
            c1615230s1e.LIZLLL("BANNER_WIDGET_ONLOAD");
        }
        final BaseBannerWidget.BannerPosition bannerPosition = BaseBannerWidget.BannerPosition.TOP_RIGHT;
        Jg(new ActivityTopBannerViewIntent(bannerPosition) { // from class: X.0s1N
            public final BaseBannerWidget.BannerPosition LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("ActivityTopBannerViewIntent$FetchBannerDataViewIntent:%s", this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(bannerPosition, "bannerPosition");
                this.LIZ = bannerPosition;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1615060s1N)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C1615060s1N) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
        ALogger.i("tag_banner_TOP", "onLoad");
        C1615230s1e c1615230s1e2 = this.f3499m;
        if (c1615230s1e2 != null) {
            c1615230s1e2.LIZLLL("FETCH_BANNER_DATA_START");
        }
        if (objArr != null && objArr.length != 0 && Intrinsics.areEqual(objArr[0], Boolean.TRUE) && (playerViewControl = (PlayerViewControl) C1614890s16.class.getAnnotation(PlayerViewControl.class)) != null) {
            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            if (iVSPlayerService != null) {
                c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter);
            } else {
                c06xkProvideVSPlayerViewControlService = null;
            }
            PlayerViewControl.KEY key = playerViewControl.key();
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            C06YQ c06yq = new C06YQ(0.0f, containerView, null, key, playerViewControl.style(), playerViewControl.type(), true, false, false);
            if (c06xkProvideVSPlayerViewControlService != null) {
                c06xkProvideVSPlayerViewControlService.LJ(playerViewControl.key());
                c06xkProvideVSPlayerViewControlService.LIZIZ(c06yq);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v91, types: [X.0b6K] */
    public final void Ch(AbstractC1614720s0p abstractC1614720s0p) {
        C1614770s0u c1614770s0u;
        JSONObject jSONObject;
        int i;
        View viewLIZLLL;
        AbstractC1614710s0o abstractC1614710s0o = (AbstractC1614710s0o) abstractC1614720s0p;
        if (!(abstractC1614710s0o instanceof C1614590s0c)) {
            if (abstractC1614710s0o instanceof C1614770s0u) {
                C1615230s1e c1615230s1e = this.f3499m;
                if (c1615230s1e != null) {
                    c1615230s1e.LIZLLL("FETCH_BANNER_DATA_END");
                }
                final ALambdaS557S0200000_32 aLambdaS557S0200000_32 = new ALambdaS557S0200000_32(this, abstractC1614710s0o, 13);
                if (WidgetFrameworkOptHelper.LIZ()) {
                    this.c = new Runnable() { // from class: X.0b6K
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            aLambdaS557S0200000_32.invoke();
                        }
                    };
                    if (WidgetFrameworkOptHelper.LIZIZ()) {
                        GlobalHandler.LIZJ(this.c);
                    } else {
                        GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.dataCenter), this.c);
                    }
                } else {
                    aLambdaS557S0200000_32.invoke();
                }
            } else {
                int i2 = 0;
                BannerInRoomCollection.BannerInfo bannerInfo = null;
                Long lValueOf = null;
                bannerInfo = null;
                if (abstractC1614710s0o instanceof C1614750s0s) {
                    C1614750s0s c1614750s0s = (C1614750s0s) abstractC1614710s0o;
                    this.s = System.currentTimeMillis();
                    C1615230s1e c1615230s1e2 = this.f3499m;
                    if (c1615230s1e2 != null) {
                        c1615230s1e2.LIZLLL("LOAD_URL_START");
                    }
                    String str = c1614750s0s.LIZIZ;
                    if (str != null) {
                        this.b = false;
                        InterfaceC1614920s19 interfaceC1614920s19 = this.e;
                        if (interfaceC1614920s19 != null) {
                            interfaceC1614920s19.loadUrl(str);
                        }
                        this.d = str;
                    }
                    if (this.h.LJII(c1614750s0s.LIZIZ) && this.context != null && (this.contentView instanceof ViewGroup) && this.k == null) {
                        ImageView imageView = new ImageView(this.context);
                        this.k = imageView;
                        imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0868d8));
                        ImageView imageView2 = this.k;
                        if (imageView2 != null) {
                            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        }
                        ImageView imageView3 = this.k;
                        if (imageView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, new FrameLayout.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d61)));
                        }
                        View view = this.contentView;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) view).addView(this.k, 1);
                        ImageView imageView4 = this.k;
                        if (imageView4 != null) {
                            imageView4.setVisibility(8);
                        }
                    }
                    zh();
                    IRoom iRoom = this.h.LJI;
                    if (iRoom != null) {
                        lValueOf = Long.valueOf(iRoom.getId());
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    String str2 = c1614750s0s.LIZIZ;
                    BannerFullMonitor.BannerType bannerType = BannerFullMonitor.BannerType.TOP_RIGHT;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("origin url= ");
                    sb.append(c1614750s0s.LIZ);
                    BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_start", 0, strValueOf, str2, null, bannerType, StringBuilderCache.release(sb));
                    C1615230s1e c1615230s1e3 = this.f3499m;
                    if (c1615230s1e3 != null) {
                        c1615230s1e3.LIZLLL("LOAD_URL_END");
                    }
                } else if (abstractC1614710s0o instanceof C1614580s0b) {
                    C1614580s0b c1614580s0b = (C1614580s0b) abstractC1614710s0o;
                    xh(c1614580s0b.LIZ, c1614580s0b.LIZIZ);
                } else if (abstractC1614710s0o instanceof C1614700s0n) {
                    boolean z = ((C1614700s0n) abstractC1614710s0o).LIZ;
                    View view2 = this.contentView;
                    if (z) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    UIUtils.setViewVisibility(view2, i);
                    LiveBannerNameView liveBannerNameView = this.j;
                    if (liveBannerNameView != null) {
                        if (z) {
                            UIUtils.setViewVisibility(liveBannerNameView, 8);
                        } else {
                            if (C1623206Hb.LIZ(this.h.LJII) != 0) {
                                i2 = 8;
                            }
                            UIUtils.setViewVisibility(liveBannerNameView, i2);
                        }
                    }
                    boolean z2 = !z;
                    InterfaceC1614920s19 interfaceC1614920s192 = this.e;
                    if (interfaceC1614920s192 != null && (viewLIZLLL = interfaceC1614920s192.LIZLLL()) != null) {
                        viewLIZLLL.setFocusable(z2);
                    }
                } else if (abstractC1614710s0o instanceof C1614690s0m) {
                    if (((C1614690s0m) abstractC1614710s0o).LIZ) {
                        UIUtils.setViewVisibility(this.containerView, 0);
                    } else {
                        UIUtils.setViewVisibility(this.containerView, 8);
                    }
                } else if (abstractC1614710s0o instanceof C1614760s0t) {
                    LiveBannerNameView liveBannerNameView2 = this.j;
                    RoomBannerBarEvent roomBannerBarEvent = ((C1614760s0t) abstractC1614710s0o).LIZ;
                    if (roomBannerBarEvent != null && liveBannerNameView2 != null) {
                        liveBannerNameView2.setText(roomBannerBarEvent.getTitle());
                        float fontSize = roomBannerBarEvent.getFontSize();
                        liveBannerNameView2.a.setTextSize(1, fontSize);
                        liveBannerNameView2.b.setTextSize(1, fontSize);
                        liveBannerNameView2.c.setTextSize(1, fontSize);
                        liveBannerNameView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(roomBannerBarEvent.getBackgroundColor()));
                        liveBannerNameView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(roomBannerBarEvent.getColor()));
                    }
                } else if (abstractC1614710s0o instanceof C1614670s0k) {
                    UIUtils.setViewVisibility(this.contentView, ((C1614670s0k) abstractC1614710s0o).LIZ);
                } else if (abstractC1614710s0o instanceof C1614570s0a) {
                    C1614570s0a c1614570s0a = (C1614570s0a) abstractC1614710s0o;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("message: operationType=");
                    sb2.append(c1614570s0a.LIZIZ);
                    sb2.append(", bannerInfo = ");
                    sb2.append(c1614570s0a.LIZ);
                    ALogger.i("tag_banner_TOP", StringBuilderCache.release(sb2));
                    if (this.e != null && !this.b) {
                        BannerInRoomCollection.BannerInfo bannerInfo2 = c1614570s0a.LIZ;
                        if (bannerInfo2.isLoadMessageBanner && (jSONObject = bannerInfo2.loadMessageBannerJson) != null) {
                            xh("H5_roomStatusChange", jSONObject);
                        }
                    } else if (this.n) {
                        C1614960s1D c1614960s1D = this.o;
                        if (c1614960s1D != null && (c1614770s0u = c1614960s1D.LJI) != null && (bannerInfo = c1614770s0u.LIZIZ) != null) {
                            BannerInRoomCollection.BannerInfo bannerInfo3 = c1614570s0a.LIZ;
                            bannerInfo.isLoadMessageBanner = bannerInfo3.isLoadMessageBanner;
                            bannerInfo.loadMessageBannerJson = bannerInfo3.loadMessageBannerJson;
                        }
                        Ah(new C1614770s0u(true, bannerInfo, "reloadBanner"), false, true);
                    } else if (c1614570s0a.LIZIZ == 1) {
                        Ah(new C1614770s0u(true, c1614570s0a.LIZ, "reloadBanner"), false, false);
                    }
                } else if (abstractC1614710s0o instanceof C1614680s0l) {
                    int i3 = ((C1614680s0l) abstractC1614710s0o).LIZ;
                    TopRightBannerPresenter topRightBannerPresenter = this.h;
                    topRightBannerPresenter.LJIIIZ(true);
                    DataCenter dataCenter = topRightBannerPresenter.LIZLLL;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_activity_banner_number", Integer.valueOf(i3));
                    }
                    C1922007Xz.LIZ(i3, topRightBannerPresenter.LIZLLL);
                    zh();
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("state =");
        sb3.append(abstractC1614710s0o);
        ALogger.i("tag_banner_TOP", StringBuilderCache.release(sb3));
    }

    public final void Bh(final BannerInRoomCollection.BannerInfo bannerInfo, BaseHybridParamVo.HybridType hybridType) {
        Activity activity;
        View viewLIZLLL;
        View viewLIZ;
        String url;
        BaseHybridParamVo.HybridType hybridType2;
        ViewGroup.LayoutParams layoutParams;
        C1631206Kd c1631206KdLIZ;
        InterfaceC1614920s19 interfaceC1614920s19;
        ViewGroup viewGroup;
        View viewLIZ2;
        ViewGroup viewGroup2;
        View viewLIZLLL2;
        View viewLIZLLL3;
        View viewLIZLLL4;
        View viewLIZLLL5;
        wh();
        C1615230s1e c1615230s1e = this.f3499m;
        if (c1615230s1e != null) {
            String containerType = hybridType.toString();
            Intrinsics.checkNotNullParameter(containerType, "containerType");
            c1615230s1e.LJII = containerType;
        }
        Context context = this.context;
        String str = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null) {
            if (hybridType != null) {
                int i = C1481770oYO.LIZ[hybridType.ordinal()];
                if (i != 1) {
                    if (i == 2 && bannerInfo != null) {
                        if (this.e == null) {
                            this.e = C1486510og2.LIZ();
                        }
                        if (bannerInfo.lynxUrl != null || !new SSettingKey<Boolean>() { // from class: X.0OkP
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            InterfaceC1614920s19 interfaceC1614920s192 = this.e;
                            if (interfaceC1614920s192 != null) {
                                String lynxUrl = bannerInfo.lynxUrl;
                                Intrinsics.checkNotNullExpressionValue(lynxUrl, "lynxUrl");
                                interfaceC1614920s192.LIZJ(activity, lynxUrl, LynxThreadStrategy.ALL_ON_UI, new C1486500og1() { // from class: X.0s1H
                                    @Override // X.C1486500og1
                                    public final void LIZ() {
                                        this.vh(bannerInfo);
                                    }

                                    @Override // X.C1486500og1
                                    public final void LJFF(View lynxView) {
                                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                                        BaseBannerWidget<AbstractC1614850s12> baseBannerWidget = this;
                                        BannerInRoomCollection.BannerInfo bannerInfo2 = bannerInfo;
                                        baseBannerWidget.th(lynxView, bannerInfo2.lynxUrl, bannerInfo2);
                                    }

                                    @Override // X.C1486500og1
                                    public final void LJ(View lynxView, String str2) {
                                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                                        BaseBannerWidget<AbstractC1614850s12> baseBannerWidget = this;
                                        baseBannerWidget.b = true;
                                        baseBannerWidget.uh(lynxView, bannerInfo.lynxUrl, str2);
                                    }
                                });
                            }
                            this.f = BaseHybridParamVo.HybridType.LYNX;
                        }
                    }
                } else {
                    Kg(activity, bannerInfo);
                }
            }
            InterfaceC1614920s19 interfaceC1614920s193 = this.e;
            if (interfaceC1614920s193 != null && !interfaceC1614920s193.LIZIZ()) {
                Kg(activity, bannerInfo);
            }
            InterfaceC1614920s19 interfaceC1614920s194 = this.e;
            if (interfaceC1614920s194 != null && (viewLIZLLL5 = interfaceC1614920s194.LIZLLL()) != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZLLL5, new ATListenerS638S0100000_32(this, 11));
            }
        }
        InterfaceC1614920s19 interfaceC1614920s195 = this.e;
        if (interfaceC1614920s195 != null) {
            viewLIZLLL = interfaceC1614920s195.LIZLLL();
        } else {
            viewLIZLLL = null;
        }
        if (viewLIZLLL instanceof WebView) {
            InterfaceC1614920s19 interfaceC1614920s196 = this.e;
            if (interfaceC1614920s196 != null && (viewLIZLLL4 = interfaceC1614920s196.LIZLLL()) != null) {
                viewLIZLLL4.setBackgroundColor(0);
            }
            InterfaceC1614920s19 interfaceC1614920s197 = this.e;
            if (interfaceC1614920s197 != null && (viewLIZLLL3 = interfaceC1614920s197.LIZLLL()) != null) {
                viewLIZLLL3.setVisibility(8);
            }
        }
        InterfaceC1614920s19 interfaceC1614920s198 = this.e;
        if (interfaceC1614920s198 != null && (viewLIZLLL2 = interfaceC1614920s198.LIZLLL()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZLLL2, new FrameLayout.LayoutParams(-1, -1));
        }
        ViewPager2 viewPager2 = this.q;
        if (viewPager2 != null) {
            viewPager2.setVisibility(8);
        }
        InterfaceC1614920s19 interfaceC1614920s199 = this.e;
        if (interfaceC1614920s199 != null && (viewLIZ2 = interfaceC1614920s199.LIZ()) != null) {
            View view = this.contentView;
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                viewGroup2.addView(viewLIZ2, 0);
            }
        }
        LiveBannerNameView liveBannerNameView = this.j;
        if (liveBannerNameView != null && liveBannerNameView.getParent() == null) {
            View view2 = this.contentView;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                viewGroup.addView(this.j);
            }
        }
        InterfaceC1614920s19 interfaceC1614920s1910 = this.e;
        if (interfaceC1614920s1910 != null) {
            viewLIZ = interfaceC1614920s1910.LIZ();
        } else {
            viewLIZ = null;
        }
        LiveAccessibilityHelper.LJIIIIZZ(viewLIZ);
        View view3 = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, new ViewGroup.LayoutParams(-1, -1));
        View view4 = this.contentView;
        Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((ViewGroup) view4).addView(view3);
        view3.setBackground(new ColorDrawable(0));
        this.contentView.setFocusable(true);
        this.contentView.setFocusableInTouchMode(true);
        if (C1439190nRi.LIZ.getValue().booleanValue()) {
            this.contentView.setOnHoverListener(new View.OnHoverListener() { // from class: X.0s1Y
                @Override // android.view.View.OnHoverListener
                public final boolean onHover(View view5, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
        LiveAccessibilityHelper.LIZIZ(this.contentView, "活动入口", true);
        if (new SSettingKey<Boolean>() { // from class: X.0Oki
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && (interfaceC1614920s19 = this.e) != null) {
            interfaceC1614920s19.registerMethod("setContentDescription", new BaseStatefulMethod.Provider() { // from class: X.0s1Q
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1439180nRh(this.contentView, "活动入口");
                }
            });
        }
        if (C1623506He.LIZ.getValue().booleanValue() && (hybridType2 = this.f) != BaseHybridParamVo.HybridType.LYNX) {
            if (hybridType2 == BaseHybridParamVo.HybridType.H5 && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode()))) != null) {
                c1631206KdLIZ.LIZIZ(new C1528505rs() { // from class: X.06Hg
                });
            }
            UIUtils.setLayoutParams(this.i, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d62), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ca9));
            if (!isScreenPortrait() && (!isScreenPortrait()) && C1623206Hb.LIZ(this.h.LJII) == 0 && this.containerView.getId() == R.id.n9b) {
                BannerFrameLayout bannerFrameLayout = this.i;
                if (bannerFrameLayout != null) {
                    layoutParams = bannerFrameLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = C1621630sBy.LIZJ(21.0f);
                    }
                } else {
                    layoutParams = null;
                }
                BannerFrameLayout bannerFrameLayout2 = this.i;
                if (bannerFrameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bannerFrameLayout2, layoutParams);
                }
            }
        }
        if (bannerInfo != null) {
            if (bannerInfo.isLoadMessageBanner && bannerInfo.loadMessageBannerJson != null) {
                TopRightBannerPresenter topRightBannerPresenter = this.h;
                topRightBannerPresenter.LJIIIZ(true);
                C1922007Xz.LIZ(1, topRightBannerPresenter.LIZLLL);
                DataCenter dataCenter = topRightBannerPresenter.LIZLLL;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_activity_banner_number", 1);
                }
            } else {
                this.h.LJIIIIZZ(bannerInfo);
            }
        }
        if (hybridType == BaseHybridParamVo.HybridType.H5) {
            if (bannerInfo != null) {
                url = bannerInfo.getUrl();
                str = bannerInfo.logId;
            }
            url = null;
        } else {
            if (bannerInfo != null) {
                url = bannerInfo.lynxUrl;
                str = bannerInfo.logId;
            }
            url = null;
        }
        Jg(new C1614870s14(url, str));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget
    public final void uh(View view, String str, String str2) {
        Long lValueOf;
        C1614740s0r c1614740s0r = this.h.LJ;
        if (c1614740s0r != null) {
            c1614740s0r.LIZIZ(false);
        }
        UIUtils.setViewVisibility(this.contentView, 8);
        if (this.h.LJII(str) && this.k != null && !TextUtils.isEmpty(str)) {
            UIUtils.setViewVisibility(view, 8);
            UIUtils.setViewVisibility(this.contentView, 0);
            UIUtils.setViewVisibility(this.k, 0);
            ImageView imageView = this.k;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS38S1100000_32(this, str, 0));
            }
        }
        IRoom iRoom = this.h.LJI;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        BannerFullMonitor.BannerType bannerType = BannerFullMonitor.BannerType.TOP_RIGHT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg=");
        sb.append(str2);
        BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_error", 0, strValueOf, str, str2, bannerType, StringBuilderCache.release(sb));
        C944740aaD.LIZ(-1, System.currentTimeMillis() - this.s, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget
    public final void th(View view, String str, BannerInRoomCollection.BannerInfo bannerInfo) throws JSONException {
        Long lValueOf;
        Long lValueOf2;
        List<String> list;
        Long lValueOf3;
        List<IBannerInRoom> bannerList;
        JSONObject jSONObject;
        C1614740s0r c1614740s0r = this.h.LJ;
        if (c1614740s0r != null) {
            c1614740s0r.LIZIZ(true);
        }
        if (this.isViewValid && view != null) {
            C1615230s1e c1615230s1e = this.f3499m;
            if (c1615230s1e != null) {
                c1615230s1e.LIZLLL("ON_PAGE_FINISHED");
                c1615230s1e.LJI();
            }
            view.setVisibility(0);
            zh();
            if (InterfaceC1584170rDY.LJI.LIZ().booleanValue() && !isScreenPortrait()) {
                UIUtils.setViewVisibility(this.containerView, 8);
            }
            if (bannerInfo != null && bannerInfo.isLoadMessageBanner && (jSONObject = bannerInfo.loadMessageBannerJson) != null) {
                xh("H5_roomStatusChange", jSONObject);
            }
            final BaseBannerWidget.BannerPosition bannerPosition = BaseBannerWidget.BannerPosition.TOP_RIGHT;
            Jg(new C1614950s1C(bannerPosition, bannerInfo));
            Jg(new ActivityTopBannerViewIntent(bannerPosition) { // from class: X.0s1L
                public final BaseBannerWidget.BannerPosition LIZ;

                public final int hashCode() {
                    return Objects.hash(this.LIZ);
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("ActivityTopBannerViewIntent$JsBannerStatusViewIntent:%s", this.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(bannerPosition, "source");
                    this.LIZ = bannerPosition;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C1615040s1L)) {
                        return false;
                    }
                    return CheckNpe.checkEqual(new Object[]{((C1615040s1L) obj).LIZ}, new Object[]{this.LIZ});
                }
            });
            IRoom iRoom = this.h.LJI;
            if (iRoom != null) {
                lValueOf = Long.valueOf(iRoom.getId());
            } else {
                lValueOf = null;
            }
            BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_finish", 0, String.valueOf(lValueOf), str, null, BannerFullMonitor.BannerType.TOP_RIGHT, "");
            C944740aaD.LIZ(0, System.currentTimeMillis() - this.s, str);
            IRoom iRoom2 = this.h.LJI;
            if (iRoom2 != null) {
                lValueOf2 = Long.valueOf(iRoom2.getId());
            } else {
                lValueOf2 = null;
            }
            if (bannerInfo != null) {
                list = bannerInfo.tokenList;
            } else {
                list = null;
            }
            if (lValueOf2 != null && list != null && (!list.isEmpty())) {
                try {
                    ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).reportLiveBanner(lValueOf2.toString(), list);
                    ALogger.i("reportLiveBanner", "reportLiveBanner success");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.dep3", "rlivban", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.e("reportLiveBanner", th);
                }
            }
            IRoom iRoom3 = this.h.LJI;
            if (iRoom3 != null) {
                lValueOf3 = Long.valueOf(iRoom3.getId());
            } else {
                lValueOf3 = null;
            }
            String strValueOf = String.valueOf(lValueOf3);
            BannerFullMonitor.BannerType bannerType = BannerFullMonitor.BannerType.TOP_RIGHT;
            if (bannerInfo != null) {
                bannerList = bannerInfo.getBannerList();
            } else {
                bannerList = null;
            }
            try {
                if (ActivityMonitor.enableSLReport()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("position", bannerType.type);
                    if (bannerList != null && !bannerList.isEmpty()) {
                        for (int i = 0; i < bannerList.size(); i++) {
                            jSONObject2.put("banner" + i, bannerList.get(i).getId());
                        }
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("room_id", strValueOf);
                    jSONObject3.put("url", str);
                    ActivityMonitor.report("ttlive_banner_id_on_load_finish", jSONObject2, null, jSONObject3);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.act.ban5", "rbanlofin1fobanid", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("BannerFullMonitor", e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v85, types: [X.0s1E, androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback] */
    public final void Ah(C1614770s0u c1614770s0u, boolean z, boolean z2) {
        boolean z3;
        Integer numValueOf;
        Boolean bool;
        BaseHybridParamVo.HybridType hybridType;
        List<IBannerInRoom> bannerList;
        BannerInRoomCollection.BannerInfo bannerInfo;
        String str;
        VSBannerInfo vSBannerInfo;
        String str2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        String strLIZIZ;
        String url;
        String str3;
        List<IBannerInRoom> bannerList2;
        String url2;
        String str4;
        C1615230s1e c1615230s1e = this.f3499m;
        if (c1615230s1e != null) {
            c1615230s1e.LIZLLL("PROCESS_BANNER_DATA_START");
        }
        View view = this.contentView;
        if (view != null) {
            view.setTranslationX(0.0f);
        }
        LiveBannerNameView liveBannerNameView = this.j;
        if (liveBannerNameView != null) {
            liveBannerNameView.setVisibility(8);
        }
        BannerInRoomCollection.BannerInfo bannerInfo2 = c1614770s0u.LIZIZ;
        if (bannerInfo2 == null || (!bannerInfo2.isLoadMessageBanner ? !isViewValid() || ((((url = bannerInfo2.getUrl()) == null || url.length() == 0) && ((str3 = bannerInfo2.lynxUrl) == null || str3.length() == 0)) || ((bannerList2 = bannerInfo2.getBannerList()) != null && bannerList2.isEmpty())) : !isViewValid() || (((url2 = bannerInfo2.getUrl()) == null || url2.length() == 0) && ((str4 = bannerInfo2.lynxUrl) == null || str4.length() == 0)))) {
            z3 = true;
        } else {
            z3 = false;
        }
        Long lValueOf = null;
        if (!z3 && c1614770s0u.LIZ) {
            C1615230s1e c1615230s1e2 = this.f3499m;
            if (c1615230s1e2 != null) {
                c1615230s1e2.LIZLLL("PROCESS_BANNER_DATA_END");
            }
            C1615230s1e c1615230s1e3 = this.f3499m;
            if (c1615230s1e3 != null) {
                c1615230s1e3.LIZLLL("CREATE_HYBRID_VIEW_START");
            }
            if (z) {
                hybridType = BaseHybridParamVo.HybridType.H5;
            } else if (z2) {
                TopRightBannerPresenter topRightBannerPresenter = this.h;
                BannerInRoomCollection.BannerInfo bannerInfo3 = c1614770s0u.LIZIZ;
                topRightBannerPresenter.getClass();
                if (bannerInfo3 != null && (vSBannerInfo = (VSBannerInfo) bannerInfo3.castToOrNull(VSBannerInfo.class)) != null && vSBannerInfo.isLynxContainerEnabled() && (bannerInfo3 == null || (str2 = bannerInfo3.lynxUrl) == null || str2.length() == 0)) {
                    hybridType = BaseHybridParamVo.HybridType.LYNX;
                } else {
                    hybridType = BaseHybridParamVo.HybridType.H5;
                }
            } else {
                TopRightBannerPresenter topRightBannerPresenter2 = this.h;
                BannerInRoomCollection.BannerInfo bannerInfo4 = c1614770s0u.LIZIZ;
                topRightBannerPresenter2.getClass();
                if (bannerInfo4 != null && (bannerList = bannerInfo4.getBannerList()) != null) {
                    if (!(bannerList instanceof Collection) || !bannerList.isEmpty()) {
                        Iterator<T> it = bannerList.iterator();
                        while (it.hasNext()) {
                            if (((IBannerInRoom) it.next()).getFrameType() != 1) {
                                hybridType = BaseHybridParamVo.HybridType.H5;
                                break;
                            }
                        }
                    }
                    if (this.r.LIZIZ() && this.o != null) {
                        hybridType = BaseHybridParamVo.HybridType.NATIVE;
                    } else if (this.r.LIZ() && (bannerInfo = c1614770s0u.LIZIZ) != null && (str = bannerInfo.lynxUrl) != null && str.length() > 0) {
                        hybridType = BaseHybridParamVo.HybridType.LYNX;
                    } else {
                        hybridType = BaseHybridParamVo.HybridType.H5;
                    }
                } else {
                    hybridType = BaseHybridParamVo.HybridType.H5;
                    break;
                }
            }
            int i = C1481760oYN.LIZ[hybridType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.n = true;
                        ALogger.i("tag_banner_TOP", "loadStaticNative");
                        BannerInRoomCollection.BannerInfo bannerInfo5 = c1614770s0u.LIZIZ;
                        if (bannerInfo5 != null) {
                            Intrinsics.checkNotNullExpressionValue(bannerInfo5.getBannerList(), "getBannerList(...)");
                            if (!r0.isEmpty()) {
                                InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                                if (interfaceC1591810rPsLJ != null && Intrinsics.areEqual(interfaceC1591810rPsLJ.LLFZ(), Boolean.TRUE)) {
                                    Boolean boolLJJJJZI = C313670CBe.LJ().LJJJJZI();
                                    if (boolLJJJJZI != null) {
                                        zBooleanValue = boolLJJJJZI.booleanValue();
                                    } else {
                                        zBooleanValue = true;
                                    }
                                    Boolean boolLLJJIJIIJIL = C313670CBe.LJ().LLJJIJIIJIL();
                                    if (boolLLJJIJIIJIL != null) {
                                        zBooleanValue2 = boolLLJJIJIIJIL.booleanValue();
                                    } else {
                                        zBooleanValue2 = false;
                                    }
                                    C07OP c07op = new C07OP(zBooleanValue, zBooleanValue2);
                                    List<IBannerInRoom> bannerList3 = bannerInfo5.getBannerList();
                                    Intrinsics.checkNotNullExpressionValue(bannerList3, "getBannerList(...)");
                                    for (IBannerInRoom iBannerInRoom : bannerList3) {
                                        String schemaUrl = iBannerInRoom.getSchemaUrl();
                                        if (schemaUrl != null && schemaUrl.length() > 0 && (strLIZIZ = c07op.LIZIZ(schemaUrl)) != null) {
                                            iBannerInRoom.setSchemaUrl(strLIZIZ);
                                        }
                                    }
                                }
                                UIUtils.setViewVisibility(this.containerView, 0);
                                BannerFrameLayout bannerFrameLayout = this.i;
                                if (bannerFrameLayout != null) {
                                    bannerFrameLayout.setVisibility(8);
                                }
                                UIUtils.setViewVisibility(this.contentView, 0);
                                ViewPager2 viewPager2 = this.q;
                                if (viewPager2 != null) {
                                    viewPager2.setVisibility(0);
                                }
                                final C1614960s1D c1614960s1D = this.o;
                                if (c1614960s1D != null) {
                                    final List<IBannerInRoom> bannerList4 = bannerInfo5.getBannerList();
                                    Intrinsics.checkNotNullExpressionValue(bannerList4, "getBannerList(...)");
                                    final ViewPager2 viewPager22 = this.q;
                                    C1614960s1D c1614960s1D2 = this.o;
                                    final String str5 = bannerInfo5.logId;
                                    if (viewPager22 != 0) {
                                        viewPager22.setAdapter(new C076H(bannerList4, c1614960s1D2, str5));
                                    }
                                    C1614970s1E c1614970s1E = c1614960s1D.LJ;
                                    if (c1614970s1E != null && viewPager22 != 0) {
                                        viewPager22.unregisterOnPageChangeCallback(c1614970s1E);
                                    }
                                    ?? r0 = new ViewPager2.OnPageChangeCallback() { // from class: X.0s1E
                                        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                                        public final void onPageScrollStateChanged(int i2) {
                                            TransmitHandler transmitHandler;
                                            super.onPageScrollStateChanged(i2);
                                            if (i2 == 1) {
                                                C1614960s1D c1614960s1D3 = c1614960s1D;
                                                RunnableC1615080s1P runnableC1615080s1P = c1614960s1D3.LIZLLL;
                                                if (runnableC1615080s1P != null && (transmitHandler = c1614960s1D3.LIZJ) != null) {
                                                    QmiHandler.removeCallbacks2(transmitHandler, runnableC1615080s1P);
                                                }
                                                c1614960s1D3.LJFF = false;
                                            }
                                        }

                                        /* JADX WARN: Type inference failed for: r2v3, types: [X.0s1P, java.lang.Runnable] */
                                        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                                        public final void onPageSelected(final int i2) {
                                            String strRelease;
                                            TransmitHandler transmitHandler;
                                            if (i2 >= 0 && i2 < bannerList4.size()) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(bannerList4.get(i2).getTitle());
                                                sb.append("，当前第");
                                                sb.append(i2 + 1);
                                                sb.append("项，共");
                                                sb.append(bannerList4.size());
                                                sb.append((char) 39033);
                                                strRelease = StringBuilderCache.release(sb);
                                            } else {
                                                strRelease = "";
                                            }
                                            LiveAccessibilityHelper.LIZIZ(c1614960s1D.LIZ, strRelease, true);
                                            View view2 = c1614960s1D.LIZ;
                                            if (view2 != null && view2.isAccessibilityFocused()) {
                                                LiveAccessibilityHelper.LJIILL(c1614960s1D.LIZIZ, strRelease);
                                            }
                                            super.onPageSelected(i2);
                                            try {
                                                if (bannerList4.size() - 1 >= i2) {
                                                    C076F.LIZ(bannerList4.get(i2), i2, str5);
                                                }
                                                if (c1614960s1D.LJFF && bannerList4.size() >= 2) {
                                                    C1614960s1D c1614960s1D3 = c1614960s1D;
                                                    final ViewPager2 viewPager23 = viewPager22;
                                                    final List<IBannerInRoom> list = bannerList4;
                                                    ?? r2 = new Runnable() { // from class: X.0s1P
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ViewPager2 viewPager24 = viewPager23;
                                                            if (viewPager24 != null) {
                                                                viewPager24.setCurrentItem((i2 + 1) % list.size());
                                                            }
                                                        }
                                                    };
                                                    c1614960s1D3.LIZLLL = r2;
                                                    TransmitHandler transmitHandler2 = c1614960s1D3.LIZJ;
                                                    if (transmitHandler2 != null) {
                                                        QmiHandler.removeCallbacks2(transmitHandler2, r2);
                                                    }
                                                    C1614960s1D c1614960s1D4 = c1614960s1D;
                                                    RunnableC1615080s1P runnableC1615080s1P = c1614960s1D4.LIZLLL;
                                                    if (runnableC1615080s1P != null && (transmitHandler = c1614960s1D4.LIZJ) != null) {
                                                        transmitHandler.postDelayed(runnableC1615080s1P, 5000L);
                                                    }
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.act.ban.NativeTopRightComponent$buildAdapter$2", "opagsel1", "java/lang/Exception", ProfileManager.VERSION);
                                                ALogger.e("tag_banner_TOP", e);
                                            }
                                        }
                                    };
                                    c1614960s1D.LJ = r0;
                                    if (viewPager22 != 0) {
                                        viewPager22.registerOnPageChangeCallback(r0);
                                    }
                                    c1614960s1D.LJI = c1614770s0u;
                                    ALogger.i("tag_banner_TOP", "native buildAdapter");
                                }
                                Intrinsics.checkNotNullExpressionValue(bannerInfo5.getBannerList(), "getBannerList(...)");
                                if (!r0.isEmpty()) {
                                    this.contentView.setFocusable(true);
                                    this.contentView.setImportantForAccessibility(1);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(bannerInfo5.getBannerList().get(0).getTitle());
                                    sb.append("，当前第1项，共");
                                    sb.append(bannerInfo5.getBannerList().size());
                                    sb.append((char) 39033);
                                    LiveAccessibilityHelper.LIZIZ(this.contentView, StringBuilderCache.release(sb), true);
                                }
                                LiveAccessibilityHelper.LJIIIIZZ(this.q);
                                this.h.LJIIIIZZ(bannerInfo5);
                                zh();
                            }
                        }
                        ALogger.i("tag_banner_TOP", "loadStaticNativeComponent");
                    }
                } else {
                    Bh(c1614770s0u.LIZIZ, BaseHybridParamVo.HybridType.LYNX);
                    ALogger.i("tag_banner_TOP", "lynx loadHybridComponent");
                }
            } else {
                Bh(c1614770s0u.LIZIZ, BaseHybridParamVo.HybridType.H5);
                ALogger.i("tag_banner_TOP", "h5 loadHybridComponent");
            }
            C1615230s1e c1615230s1e4 = this.f3499m;
            if (c1615230s1e4 != null) {
                c1615230s1e4.LIZLLL("CREATE_HYBRID_VIEW_END");
                return;
            }
            return;
        }
        UIUtils.setViewVisibility(this.containerView, 8);
        TopRightBannerPresenter topRightBannerPresenter3 = this.h;
        DataCenter dataCenter = topRightBannerPresenter3.LIZLLL;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            bool.booleanValue();
        }
        DataCenter dataCenter2 = topRightBannerPresenter3.LIZLLL;
        if (dataCenter2 != null) {
            numValueOf = Integer.valueOf(dataCenter2.hashCode());
        } else {
            numValueOf = null;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(new C1528505rs() { // from class: X.06Hh
            });
        }
        this.h.LJIIIZ(false);
        C1922007Xz.LIZ(0, this.dataCenter);
        IRoom iRoom = this.h.LJI;
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        }
        BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_error", -2, String.valueOf(lValueOf), "", "", BannerFullMonitor.BannerType.TOP_RIGHT, "collection 返回数据不对，collection 元素为空了");
    }
}
