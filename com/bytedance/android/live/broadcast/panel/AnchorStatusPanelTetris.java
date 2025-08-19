package com.bytedance.android.live.broadcast.panel;

import X.AbstractC1443570nYm;
import X.AnonymousClass0630;
import X.C04YG;
import X.C06X9;
import X.C06XD;
import X.C07X7;
import X.C09V6;
import X.C1153904Wo;
import X.C14H2;
import X.C1579790r6U;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1639306Ng;
import X.C1699506eM;
import X.C1797806uD;
import X.C1798006uF;
import X.C1798206uH;
import X.C1902007Qh;
import X.C1918807Wt;
import X.C1919007Wv;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C274870AjC;
import X.C944660aa5;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1918907Wu;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.broadcast.panel.AnchorStatusPanelTetris;
import com.bytedance.android.live.broadcast.viewmodel.AnchorStatusViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.IDiscoveryService;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.model.AnchorStatusPanelMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class AnchorStatusPanelTetris extends LiveTetris implements AnonymousClass0630 {
    public TextView A;
    public TextView B;
    public boolean C;
    public long D;
    public long E;
    public AnimationSet F;
    public AnimationSet G;
    public AnchorStatusViewModel H;
    public CompositeDisposable K;
    public Disposable L;
    public Disposable M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public String f5608O;
    public View o;
    public DataCenter p;
    public View q;
    public HSImageView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public MarqueeTextView f5609t;
    public TabLayout u;
    public ImageView v;
    public LimitAnimViewPager w;
    public ViewGroup x;
    public ViewGroup y;
    public C1919007Wv z;
    public final AtomicBoolean I = new AtomicBoolean(true);

    /* renamed from: J, reason: collision with root package name */
    public final AtomicBoolean f5607J = new AtomicBoolean(false);
    public String P = "";

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJJJIL() {
        RoomContext roomContextLIZLLL;
        DataCenter dataCenter = this.p;
        if (dataCenter == null || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2)) == null) {
            return;
        }
        if (roomContextLIZLLL.Xn1().getValue() == null) {
            Context context = LJJIJIIJI().LIZ;
            DataCenter dataCenter2 = this.p;
            Intrinsics.checkNotNull(dataCenter2);
            this.H = new AnchorStatusViewModel(context, dataCenter2);
            roomContextLIZLLL.Xn1().LIZLLL(this.H);
            return;
        }
        this.H = (AnchorStatusViewModel) roomContextLIZLLL.Xn1().getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        CompositeDisposable compositeDisposable = this.K;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        Disposable disposable = this.M;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.L;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        AnchorStatusViewModel anchorStatusViewModel = this.H;
        if (anchorStatusViewModel != null) {
            CompositeDisposable compositeDisposable2 = anchorStatusViewModel.d.b;
            if (compositeDisposable2 != null) {
                compositeDisposable2.dispose();
            }
            Disposable disposable3 = anchorStatusViewModel.x;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            Disposable disposable4 = anchorStatusViewModel.y;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            Disposable disposable5 = anchorStatusViewModel.z;
            if (disposable5 != null) {
                disposable5.dispose();
            }
            CompositeDisposable compositeDisposable3 = anchorStatusViewModel.v;
            if (compositeDisposable3 != null) {
                compositeDisposable3.dispose();
            }
            CompositeDisposable compositeDisposable4 = anchorStatusViewModel.w;
            if (compositeDisposable4 != null) {
                compositeDisposable4.dispose();
            }
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4AAl1;
        PublishSubject publishSubjectOnEvent;
        C06X9 c06x9;
        Widget widgetNewInstance;
        ViewGroup viewGroup;
        LJJJIL();
        Class<? extends Widget> anchorPerfWidgetClass = ((IDiscoveryService) ServiceManager.LJIIJ(IDiscoveryService.class)).getAnchorPerfWidgetClass();
        if (anchorPerfWidgetClass != null && (widgetNewInstance = anchorPerfWidgetClass.newInstance()) != null && (viewGroup = this.y) != null) {
            Intrinsics.checkNotNull(viewGroup);
            LiveTetris.attachWidgetInstance$default(this, widgetNewInstance, viewGroup, false, null, false, 24, null);
        }
        if (C1798006uF.LIZ.getValue().LIZLLL() && SharedPrefHelper.LIZIZ(LJJIJIIJI().LIZ).LJFF("live.pref.PREF_LIVE_ANCHOR_STATUS_PANEL_ENTER_NEW", 0) != 1) {
            if (C1797806uD.LIZIZ()) {
                C1798206uH c1798206uH = C1798206uH.LIZ;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f112b65);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                c06x9 = new C06X9(c1798206uH, strLJJIII);
                c06x9.LJI = 15L;
                c06x9.LIZJ = "live.pref.PREF_LIVE_ANCHOR_STATUS_PANEL_ENTER_NEW";
                c06x9.LIZLLL = 1;
                c06x9.LJII = UtilityKotlinExtentionsKt.LJIIJ(183);
                C06XD c06xd = new C06XD();
                c06xd.LIZIZ = true;
                c06xd.LIZ = "anchor_panel_swipe_down_json.zip";
                c06x9.LJ = c06xd;
            } else {
                C1798206uH c1798206uH2 = C1798206uH.LIZ;
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f112b69);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                c06x9 = new C06X9(c1798206uH2, strLJJIII2);
                c06x9.LJI = 15L;
                c06x9.LIZJ = "live.pref.PREF_LIVE_ANCHOR_STATUS_PANEL_ENTER_NEW";
                c06x9.LIZLLL = 1;
                c06x9.LJII = UtilityKotlinExtentionsKt.LJIIJ(183);
                C06XD c06xd2 = new C06XD();
                c06xd2.LIZIZ = true;
                c06xd2.LIZ = "anchor_status_swipe_left_guide.zip";
                c06x9.LJ = c06xd2;
            }
            Observable observableDelay = Observable.just("").delay(60L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.L = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c06x9, 2), 7));
        }
        AnchorStatusViewModel anchorStatusViewModel = this.H;
        if (anchorStatusViewModel != null && (interfaceC1616790s4AAl1 = anchorStatusViewModel.al1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AAl1.onEvent()) != null) {
            disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 14), 7));
        } else {
            disposableSubscribe = null;
        }
        this.M = disposableSubscribe;
        C1153904Wo.LIZ(this, "AnchorStatusPanel");
    }

    @Override // X.AnonymousClass0630
    public final void closePanel() {
        C1919007Wv c1919007Wv;
        int currentItem;
        int currentItem2;
        if (!this.f5607J.get()) {
            return;
        }
        this.f5607J.set(false);
        RxBus.LIZJ().LIZ(new WidgetVisibilityChangeEvent(true));
        long j = this.D;
        if (j > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("duration", String.valueOf((System.currentTimeMillis() / 1000) - j));
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_status_panel_show_duration", linkedHashMap, new C274780Aj3(), Room.class);
        }
        this.D = 0L;
        if (this.E > 0 && this.C) {
            if (QrCodeConfigHelper.LIZIZ(this.P)) {
                C1919007Wv c1919007Wv2 = this.z;
                if (c1919007Wv2 != null) {
                    long j2 = this.E;
                    LimitAnimViewPager limitAnimViewPager = this.w;
                    if (limitAnimViewPager != null) {
                        currentItem2 = limitAnimViewPager.getCurrentItem();
                    } else {
                        currentItem2 = 0;
                    }
                    c1919007Wv2.LJJII(currentItem2, j2, this.P);
                }
            } else {
                C1919007Wv c1919007Wv3 = this.z;
                if (c1919007Wv3 != null) {
                    long j3 = this.E;
                    LimitAnimViewPager limitAnimViewPager2 = this.w;
                    if (limitAnimViewPager2 != null) {
                        currentItem = limitAnimViewPager2.getCurrentItem();
                    } else {
                        currentItem = 0;
                    }
                    c1919007Wv3.LJJII(currentItem, j3, "tab_switch");
                }
            }
            this.E = 0L;
            this.P = "";
        }
        this.E = 0L;
        this.N = false;
        CompositeDisposable compositeDisposable = this.K;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.f5608O = "";
        this.C = false;
        this.P = "";
        AnchorStatusViewModel anchorStatusViewModel = this.H;
        if (anchorStatusViewModel != null) {
            anchorStatusViewModel.d.getClass();
            Disposable disposable = anchorStatusViewModel.z;
            if (disposable != null) {
                disposable.dispose();
            }
            CompositeDisposable compositeDisposable2 = anchorStatusViewModel.w;
            if (compositeDisposable2 != null) {
                compositeDisposable2.clear();
            }
            anchorStatusViewModel.u = "";
        }
        LimitAnimViewPager limitAnimViewPager3 = this.w;
        if (limitAnimViewPager3 != null) {
            limitAnimViewPager3.setAdapter(null);
        }
        Boolean value = new SSettingKey<Boolean>() { // from class: X.07Wk
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && (c1919007Wv = this.z) != null) {
            HybridCard hybridCard = c1919007Wv.h;
            if (hybridCard != null) {
                hybridCard.release();
            }
            ((LinkedHashMap) c1919007Wv.g).clear();
            ((LinkedHashMap) c1919007Wv.i).clear();
            c1919007Wv.h = null;
        }
        this.z = null;
        final ViewGroup viewGroup = this.x;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06uB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TranslateAnimation translateAnimation;
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    if (C1797806uD.LIZIZ()) {
                        translateAnimation = new TranslateAnimation(0.0f, 0.0f, viewGroup.getTop(), -218.0f);
                    } else {
                        translateAnimation = new TranslateAnimation(0.0f, ScreenUtils.getPortraitWidth(), viewGroup.getTop(), viewGroup.getTop());
                    }
                    this.G = new AnimationSet(true);
                    AnimationSet animationSet = this.G;
                    if (animationSet != null) {
                        animationSet.addAnimation(alphaAnimation);
                    }
                    AnimationSet animationSet2 = this.G;
                    if (animationSet2 != null) {
                        animationSet2.addAnimation(translateAnimation);
                    }
                    AnimationSet animationSet3 = this.G;
                    if (animationSet3 != null) {
                        animationSet3.setDuration(200L);
                    }
                    AnimationSet animationSet4 = this.G;
                    if (animationSet4 != null) {
                        animationSet4.setFillAfter(true);
                    }
                    final AnchorStatusPanelTetris anchorStatusPanelTetris = this;
                    AnimationSet animationSet5 = anchorStatusPanelTetris.G;
                    if (animationSet5 != null) {
                        final ViewGroup viewGroup2 = viewGroup;
                        animationSet5.setAnimationListener(new Animation.AnimationListener() { // from class: X.06uA
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation) {
                                InterfaceC1162204Zt<Integer> interfaceC1162204ZtEl1;
                                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, anchorStatusPanelTetris.p, 0L, 2);
                                if (roomContextLIZLLL != null && (interfaceC1162204ZtEl1 = roomContextLIZLLL.el1()) != null) {
                                    interfaceC1162204ZtEl1.setValue(3);
                                }
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                InterfaceC1162204Zt<Integer> interfaceC1162204ZtEl1;
                                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, anchorStatusPanelTetris.p, 0L, 2);
                                if (roomContextLIZLLL != null && (interfaceC1162204ZtEl1 = roomContextLIZLLL.el1()) != null) {
                                    interfaceC1162204ZtEl1.setValue(0);
                                }
                                UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
                                viewGroup2.clearAnimation();
                                anchorStatusPanelTetris.I.set(true);
                            }
                        });
                    }
                    viewGroup.startAnimation(this.G);
                }
            });
        }
    }

    public final void LJJJJ(C1639306Ng c1639306Ng) {
        AnchorStatusViewModel anchorStatusViewModelLIZ;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.p, 0L, 2);
        if (roomContextLIZLLL != null && (anchorStatusViewModelLIZ = C1902007Qh.LIZ(roomContextLIZLLL)) != null) {
            anchorStatusViewModelLIZ.fl1(c1639306Ng);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        ViewGroup viewGroup;
        TabLayout tabLayout;
        ViewGroup viewGroup2;
        ImageView imageView;
        TextView textView;
        TextView textView2;
        LimitAnimViewPager limitAnimViewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        HSImageView hSImageView;
        ImageView imageView2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d37b3);
        this.o = viewLIZJ;
        MarqueeTextView marqueeTextView = null;
        if (viewLIZJ != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.content_layout);
        } else {
            viewGroup = null;
        }
        this.x = viewGroup;
        View view = this.o;
        if (view != null) {
            tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        } else {
            tabLayout = null;
        }
        this.u = tabLayout;
        View view2 = this.o;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ir0);
        } else {
            viewGroup2 = null;
        }
        this.y = viewGroup2;
        View view3 = this.o;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.c_x_res_0x7f0a19ab);
        } else {
            imageView = null;
        }
        this.v = imageView;
        View view4 = this.o;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._2g__res_0x7f0ab92c);
        } else {
            textView = null;
        }
        this.B = textView;
        View view5 = this.o;
        if (view5 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._2g__res_0x7f0ab92d);
        } else {
            textView2 = null;
        }
        this.A = textView2;
        View view6 = this.o;
        if (view6 != null) {
            limitAnimViewPager = (LimitAnimViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._4pn_res_0x7f0ac71e);
        } else {
            limitAnimViewPager = null;
        }
        this.w = limitAnimViewPager;
        View view7 = this.o;
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.zit);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view8 = this.o;
        if (view8 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.zis);
        } else {
            hSImageView = null;
        }
        this.r = hSImageView;
        View view9 = this.o;
        if (view9 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.zil);
        } else {
            imageView2 = null;
        }
        this.s = imageView2;
        View view10 = this.o;
        if (view10 != null) {
            marqueeTextView = (MarqueeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.zix);
        }
        this.f5609t = marqueeTextView;
        TabLayout tabLayout2 = this.u;
        if (tabLayout2 != null) {
            tabLayout2.setSelectedTabIndicatorHeight(0);
        }
        MarqueeTextView marqueeTextView2 = this.f5609t;
        if (marqueeTextView2 != null) {
            marqueeTextView2.setNeedLeftEdge(true);
        }
        MarqueeTextView marqueeTextView3 = this.f5609t;
        if (marqueeTextView3 != null) {
            marqueeTextView3.setUnbold();
        }
        MarqueeTextView marqueeTextView4 = this.f5609t;
        if (marqueeTextView4 != null) {
            marqueeTextView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e71));
        }
        MarqueeTextView marqueeTextView5 = this.f5609t;
        if (marqueeTextView5 != null) {
            marqueeTextView5.setMaxWidth(C1621630sBy.LIZJ(270.0f));
        }
        TabLayout tabLayout3 = this.u;
        if (tabLayout3 != null) {
            tabLayout3.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.07Wn
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(TabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    C1918807Wt.LIZ("tabLayout.onTabSelected");
                    C1919007Wv c1919007Wv = this.a.z;
                    if (c1919007Wv != null) {
                        InterfaceC1918907Wu interfaceC1918907Wu = (InterfaceC1918907Wu) ((LinkedHashMap) c1919007Wv.g).get(Integer.valueOf(tab.getPosition()));
                        if (interfaceC1918907Wu != null) {
                            interfaceC1918907Wu.LJJZZI();
                        }
                    }
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabSelected(TabLayout.Tab tab) throws JSONException {
                    TextView textView3;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    if (this.a.C) {
                        this.a.E = System.currentTimeMillis() / 1000;
                    }
                    if (QrCodeConfigHelper.LIZIZ(this.a.P)) {
                        AnchorStatusPanelTetris anchorStatusPanelTetris = this.a;
                        C1919007Wv c1919007Wv = anchorStatusPanelTetris.z;
                        if (c1919007Wv != null) {
                            c1919007Wv.LJJIFFI(tab, anchorStatusPanelTetris.P, anchorStatusPanelTetris.C);
                        }
                    } else {
                        AnchorStatusPanelTetris anchorStatusPanelTetris2 = this.a;
                        C1919007Wv c1919007Wv2 = anchorStatusPanelTetris2.z;
                        if (c1919007Wv2 != null) {
                            c1919007Wv2.LJJIFFI(tab, "tab_switch", anchorStatusPanelTetris2.C);
                        }
                    }
                    View customView = tab.getCustomView();
                    if ((customView instanceof TextView) && (textView3 = (TextView) customView) != null) {
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1621630sBy.LJIJI(), R.color.white));
                    }
                    C1919007Wv c1919007Wv3 = this.a.z;
                    if (c1919007Wv3 != null) {
                        String strLJJI = c1919007Wv3.LJJI(tab.getPosition());
                        AnchorStatusViewModel anchorStatusViewModel = this.a.H;
                        if (anchorStatusViewModel != null) {
                            anchorStatusViewModel.fl1(new C1918307Wo(strLJJI));
                        }
                    }
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(TabLayout.Tab tab) {
                    TextView textView3;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    AnchorStatusPanelTetris anchorStatusPanelTetris = this.a;
                    if (anchorStatusPanelTetris.E > 0 && anchorStatusPanelTetris.C) {
                        if (QrCodeConfigHelper.LIZIZ(anchorStatusPanelTetris.P)) {
                            AnchorStatusPanelTetris anchorStatusPanelTetris2 = this.a;
                            C1919007Wv c1919007Wv = anchorStatusPanelTetris2.z;
                            if (c1919007Wv != null) {
                                c1919007Wv.LJJII(tab.getPosition(), anchorStatusPanelTetris2.E, this.a.P);
                            }
                        } else {
                            AnchorStatusPanelTetris anchorStatusPanelTetris3 = this.a;
                            C1919007Wv c1919007Wv2 = anchorStatusPanelTetris3.z;
                            if (c1919007Wv2 != null) {
                                c1919007Wv2.LJJII(tab.getPosition(), anchorStatusPanelTetris3.E, "tab_switch");
                            }
                        }
                        AnchorStatusPanelTetris anchorStatusPanelTetris4 = this.a;
                        anchorStatusPanelTetris4.E = 0L;
                        anchorStatusPanelTetris4.P = "";
                    }
                    C1919007Wv c1919007Wv3 = this.a.z;
                    if (c1919007Wv3 != null) {
                        InterfaceC1918907Wu interfaceC1918907Wu = (InterfaceC1918907Wu) ((LinkedHashMap) c1919007Wv3.g).get(Integer.valueOf(tab.getPosition()));
                        if (interfaceC1918907Wu != null) {
                            interfaceC1918907Wu.LLJJI();
                        }
                    }
                    View customView = tab.getCustomView();
                    if ((customView instanceof TextView) && (textView3 = (TextView) customView) != null) {
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1621630sBy.LJIJI(), R.color.__res_0x7f062317));
                    }
                }
            });
        }
        View view11 = this.q;
        if (view11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view11, new ACListenerS41S0100000_3(this, 22));
        }
        MarqueeTextView marqueeTextView6 = this.f5609t;
        if (marqueeTextView6 != null) {
            marqueeTextView6.setOnClickListener(new ALambdaS887S0100000_3(this, 13));
        }
        ImageView imageView3 = this.v;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS41S0100000_3(this, 23));
        }
        this.p = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        View view12 = this.o;
        Intrinsics.checkNotNull(view12);
        return view12;
    }

    @Override // X.AnonymousClass0630
    public final void LJIILJJIL(String enterFromType, String str) {
        TranslateAnimation translateAnimation;
        Intrinsics.checkNotNullParameter(enterFromType, "enterFromType");
        C1918807Wt.LIZ("openPanel");
        if (this.I.get()) {
            this.I.set(false);
            RxBus.LIZJ().LIZ(new WidgetVisibilityChangeEvent(false));
            ALogger.i("AnchorStatuslogGesture", "打开面板");
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (lValueOf.longValue() != 0) {
                this.D = lValueOf.longValue() / 1000;
            }
            LJJJIL();
            if (this.H != null) {
                CompositeDisposable compositeDisposable = this.K;
                if (compositeDisposable != null) {
                    compositeDisposable.dispose();
                }
                this.K = new CompositeDisposable();
                AnchorStatusViewModel anchorStatusViewModel = this.H;
                if (anchorStatusViewModel != null) {
                    C951570alE c951570alE = anchorStatusViewModel.f5653m;
                    KProperty<?>[] kPropertyArr = AnchorStatusViewModel.B;
                    RxUtilKt.LIZIZ(((InterfaceC1162704Zy) c951570alE.LIZ(anchorStatusViewModel, kPropertyArr[8])).onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new Function1<AbstractC1443570nYm<? extends AnchorStatusPanelMessage>, Unit>() { // from class: com.bytedance.android.live.broadcast.panel.AnchorStatusPanelTetris$panelListen$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(AbstractC1443570nYm<? extends AnchorStatusPanelMessage> abstractC1443570nYm) throws JSONException {
                            C1919007Wv c1919007Wv;
                            AbstractC1443570nYm<? extends AnchorStatusPanelMessage> abstractC1443570nYm2 = abstractC1443570nYm;
                            Intrinsics.checkNotNull(abstractC1443570nYm2);
                            if (C1579790r6U.LIZIZ(abstractC1443570nYm2) != null && (c1919007Wv = this.this$0.z) != null) {
                                Object objLIZIZ = C1579790r6U.LIZIZ(abstractC1443570nYm2);
                                Intrinsics.checkNotNull(objLIZIZ);
                                AnchorStatusPanelMessage msg = (AnchorStatusPanelMessage) objLIZIZ;
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                Collection collectionValues = ((LinkedHashMap) c1919007Wv.g).values();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : collectionValues) {
                                    if (C14H2.LIZ(((InterfaceC1918907Wu) obj).Ua(), msg.getTabKey())) {
                                        arrayList.add(obj);
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC1918907Wu) it.next()).V1(msg);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("tab_key", msg.getTabKey());
                                    jSONObject.put(MiPushMessage.KEY_CONTENT, msg.getContent());
                                    jSONObject.put("params", msg.getParams());
                                    C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_REALTIME_PANEL_DATA_MSG, null, null, null);
                                    c944660aa5LIZJ.LJ = jSONObject;
                                    c944660aa5LIZJ.LJFF = true;
                                    c944660aa5LIZJ.getClass();
                                    c944660aa5LIZJ.LIZ().LIZ();
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, 7)), this.K);
                    RxUtilKt.LIZIZ(anchorStatusViewModel.dl1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 15), 7)), this.K);
                    RxUtilKt.LIZIZ(anchorStatusViewModel.el1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 16), 7)), this.K);
                    RxUtilKt.LIZIZ(anchorStatusViewModel.Zk1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new Function1<C09V6, Unit>() { // from class: com.bytedance.android.live.broadcast.panel.AnchorStatusPanelTetris$panelListen$1$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C09V6 c09v6) throws JSONException {
                            C09V6 bizMessage = c09v6;
                            C1919007Wv c1919007Wv = this.this$0.z;
                            if (c1919007Wv != null) {
                                Intrinsics.checkNotNull(bizMessage);
                                Intrinsics.checkNotNullParameter(bizMessage, "bizMessage");
                                Collection collectionValues = ((LinkedHashMap) c1919007Wv.g).values();
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : collectionValues) {
                                    if (C14H2.LIZ(((InterfaceC1918907Wu) obj).Ua(), bizMessage.b)) {
                                        arrayList.add(obj);
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    InterfaceC1918907Wu interfaceC1918907Wu = (InterfaceC1918907Wu) it.next();
                                    interfaceC1918907Wu.LLLILZ(bizMessage);
                                    C07X7.LIZIZ(interfaceC1918907Wu.Ua(), bizMessage.c, new JSONObject());
                                }
                                C09V6 c09v62 = c1919007Wv.j;
                                if (c09v62 != null) {
                                    Intrinsics.checkNotNull(c09v62);
                                    if (C274870AjC.LIZJ(c09v62.c)) {
                                        String str2 = bizMessage.b;
                                        C09V6 c09v63 = c1919007Wv.j;
                                        Intrinsics.checkNotNull(c09v63);
                                        if (!C14H2.LIZ(str2, c09v63.b)) {
                                            C09V6 c09v64 = new C09V6();
                                            C09V6 c09v65 = c1919007Wv.j;
                                            Intrinsics.checkNotNull(c09v65);
                                            String str3 = c09v65.b;
                                            Intrinsics.checkNotNullParameter(str3, "<set-?>");
                                            c09v64.b = str3;
                                            c09v64.c = "";
                                            Collection collectionValues2 = ((LinkedHashMap) c1919007Wv.g).values();
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj2 : collectionValues2) {
                                                String strUa = ((InterfaceC1918907Wu) obj2).Ua();
                                                C09V6 c09v66 = c1919007Wv.j;
                                                Intrinsics.checkNotNull(c09v66);
                                                if (C14H2.LIZ(strUa, c09v66.b)) {
                                                    arrayList2.add(obj2);
                                                }
                                            }
                                            Iterator it2 = arrayList2.iterator();
                                            while (it2.hasNext()) {
                                                InterfaceC1918907Wu interfaceC1918907Wu2 = (InterfaceC1918907Wu) it2.next();
                                                interfaceC1918907Wu2.LLLILZ(c09v64);
                                                C07X7.LIZIZ(interfaceC1918907Wu2.Ua(), c09v64.c, new JSONObject());
                                            }
                                        }
                                    }
                                }
                                c1919007Wv.j = bizMessage;
                            }
                            return Unit.INSTANCE;
                        }
                    }, 7)), this.K);
                    RxUtilKt.LIZIZ(anchorStatusViewModel.bl1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 17), 7)), this.K);
                    RxUtilKt.LIZIZ(((InterfaceC1616790s4A) anchorStatusViewModel.f.LIZ(anchorStatusViewModel, kPropertyArr[1])).onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 18), 7)), this.K);
                    RxUtilKt.LIZIZ(((InterfaceC1616790s4A) anchorStatusViewModel.g.LIZ(anchorStatusViewModel, kPropertyArr[2])).onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 19), 7)), this.K);
                }
            }
            ViewGroup viewGroup = this.x;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                if (C1797806uD.LIZIZ()) {
                    translateAnimation = new TranslateAnimation(0.0f, 0.0f, -218.0f, viewGroup.getTop());
                } else {
                    translateAnimation = new TranslateAnimation(ScreenUtils.getPortraitWidth(), 0.0f, viewGroup.getTop(), viewGroup.getTop());
                }
                AnimationSet animationSet = new AnimationSet(true);
                this.F = animationSet;
                animationSet.addAnimation(alphaAnimation);
                AnimationSet animationSet2 = this.F;
                if (animationSet2 != null) {
                    animationSet2.addAnimation(translateAnimation);
                }
                AnimationSet animationSet3 = this.F;
                if (animationSet3 != null) {
                    animationSet3.setDuration(200L);
                }
                AnimationSet animationSet4 = this.F;
                if (animationSet4 != null) {
                    animationSet4.setFillAfter(true);
                }
                AnimationSet animationSet5 = this.F;
                if (animationSet5 != null) {
                    animationSet5.setAnimationListener(new Animation.AnimationListener() { // from class: X.06uC
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            InterfaceC1162204Zt<Integer> interfaceC1162204ZtEl1;
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.p, 0L, 2);
                            if (roomContextLIZLLL != null && (interfaceC1162204ZtEl1 = roomContextLIZLLL.el1()) != null) {
                                interfaceC1162204ZtEl1.setValue(1);
                            }
                            ViewGroup viewGroup2 = this.a.x;
                            if (viewGroup2 != null) {
                                UtilityKotlinExtentionsKt.LJIL(viewGroup2);
                            }
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            InterfaceC1162204Zt<Integer> interfaceC1162204ZtEl1;
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.p, 0L, 2);
                            if (roomContextLIZLLL != null && (interfaceC1162204ZtEl1 = roomContextLIZLLL.el1()) != null) {
                                interfaceC1162204ZtEl1.setValue(2);
                            }
                            ViewGroup viewGroup2 = this.a.x;
                            if (viewGroup2 != null) {
                                viewGroup2.clearAnimation();
                            }
                            this.a.f5607J.set(true);
                            AnchorStatusPanelTetris anchorStatusPanelTetris = this.a;
                            anchorStatusPanelTetris.getClass();
                            if (C1798006uF.LIZ.getValue().LIZLLL() && SharedPrefHelper.LIZIZ(anchorStatusPanelTetris.LJJIJIIJI().LIZ).LJFF("live.pref.PREF_LIVE_ANCHOR_STATUS_PANEL_EXIT_NEW", 0) != 1) {
                                if (C1797806uD.LIZIZ()) {
                                    C1798206uH c1798206uH = C1798206uH.LIZ;
                                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f112c76);
                                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                    C06X9 c06x9 = new C06X9(c1798206uH, strLJJIII);
                                    c06x9.LJI = 5L;
                                    c06x9.LIZJ = "live.pref.PREF_LIVE_ANCHOR_STATUS_PANEL_EXIT_NEW";
                                    c06x9.LIZLLL = 1;
                                    c06x9.LJII = UtilityKotlinExtentionsKt.LJIIJ(183);
                                    C06XD c06xd = new C06XD();
                                    c06xd.LIZIZ = true;
                                    c06xd.LIZ = "anchor_panel_swipe_up_json.zip";
                                    c06x9.LJ = c06xd;
                                    RxBus.LIZJ().LIZ(c06x9);
                                    return;
                                }
                                C1798206uH c1798206uH2 = C1798206uH.LIZ;
                                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f112c72);
                                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                                C06X9 c06x92 = new C06X9(c1798206uH2, strLJJIII2);
                                c06x92.LJI = 5L;
                                c06x92.LIZJ = "live.pref.PREF_LIVE_ANCHOR_STATUS_PANEL_EXIT_NEW";
                                c06x92.LIZLLL = 1;
                                c06x92.LJII = UtilityKotlinExtentionsKt.LJIIJ(183);
                                C06XD c06xd2 = new C06XD();
                                c06xd2.LIZIZ = true;
                                c06xd2.LIZ = "anchor_status_swipe_right_guide.zip";
                                c06x92.LJ = c06xd2;
                                RxBus.LIZJ().LIZ(c06x92);
                            }
                        }
                    });
                }
                viewGroup.startAnimation(this.F);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from_type", enterFromType);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_status_panel_show", linkedHashMap, new C274780Aj3(), Room.class);
            LJJJJ(new C1639306Ng() { // from class: X.07Wl
            });
        }
        if (QrCodeConfigHelper.LIZIZ(str)) {
            this.N = true;
        }
        this.f5608O = str;
        this.P = enterFromType;
    }
}
