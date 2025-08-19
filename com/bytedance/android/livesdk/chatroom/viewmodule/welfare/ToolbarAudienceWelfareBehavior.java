package com.bytedance.android.livesdk.chatroom.viewmodule.welfare;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C06TQ;
import X.C077J;
import X.C078W;
import X.C07B7;
import X.C07BH;
import X.C07NY;
import X.C0AE5;
import X.C0XNL;
import X.C1471820oIL;
import X.C1472030oIg;
import X.C1483980obx;
import X.C1486070ofK;
import X.C1616760s47;
import X.C1621630sBy;
import X.C1626410sJg;
import X.C1673506aA;
import X.C1808706vy;
import X.C1812906we;
import X.C1888507Lc;
import X.C1888807Lf;
import X.C2359291HGy;
import X.C2493909jC;
import X.C274780Aj3;
import X.C959440axv;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1623930sFg;
import X.InterfaceC1702406ep;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoader;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.WelfareLandscapeCardWindow;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.utils.WelfareAppLogger;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CLICK_DEBOUNCE_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_USE_COMMON_CARD_ENABLE;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.WelfareProjectInfo;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ResKeyEnum;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS74S0010000_4;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class ToolbarAudienceWelfareBehavior implements C078W, OnMessageListener, Observer<KVData> {
    public View a;
    public DataCenter b;
    public RoomContext c;
    public Disposable d;
    public Disposable e;
    public View f;
    public HSImageView g;
    public HSImageView h;
    public View i;
    public Disposable j;
    public CompositeDisposable k;
    public ToolbarAudienceWelfareBehavior$registerAnimation$1 l;

    /* renamed from: m, reason: collision with root package name */
    public C1472030oIg f6390m;
    public SkinLoader n;
    public boolean o;
    public C1471820oIL p;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LJIIIZ() {
        C06TQ.LIZIZ("showAudienceWelfareToolbar");
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        C1673506aA.LJFF().LIZ(ToolbarButton.WELFARE.extended());
        LJFF();
    }

    public final void LJFF() {
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            Object obj = null;
            Object obj2 = dataCenter.get("key_welfare_report_icon_show", (String) null);
            if (obj2 instanceof Boolean) {
                obj = obj2;
            }
            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                return;
            }
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("key_welfare_report_icon_show", Boolean.TRUE);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_user_welfare_show", C274780Aj3.class, Room.class);
    }

    public final String LIZIZ() {
        String normalToolbarAnimateUrl;
        if (C1808706vy.LIZIZ(Boolean.valueOf(DataCenterExtensionsKt.isAnchor(this.b, false)))) {
            normalToolbarAnimateUrl = C1812906we.LIZ("obj/live-ios-resource/welfare_normal_new.webp");
        } else {
            normalToolbarAnimateUrl = LIVE_WELFARE_CONFIG.INSTANCE.getValue().getNormalToolbarAnimateUrl();
        }
        if (C07NY.LIZ.getValue().booleanValue()) {
            normalToolbarAnimateUrl = "https://p3-webcast.douyinpic.com/obj/webcast/live_toolbar_ic_v2_welfare_effect_guide_3.webp";
        }
        if (!this.o) {
            return normalToolbarAnimateUrl;
        }
        SkinLoader skinLoader = this.n;
        if (skinLoader == null) {
            return null;
        }
        return skinLoader.LIZIZ(C07B7.LIZ(ResKeyEnum.GUIDE_ANIM_ICON, normalToolbarAnimateUrl));
    }

    public final void LIZJ() {
        boolean zIsPortrait;
        boolean zIsAnchor;
        int width;
        if (Intrinsics.areEqual(LIVE_WELFARE_USE_COMMON_CARD_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            C1471820oIL c1471820oIL = this.p;
            if (c1471820oIL != null) {
                c1471820oIL.LIZIZ();
                return;
            }
            return;
        }
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter, true);
        } else {
            zIsPortrait = true;
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null) {
            zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter2, false);
        } else {
            zIsAnchor = false;
        }
        if (!zIsPortrait && !zIsAnchor && C077J.LIZ.getValue().booleanValue()) {
            C1472030oIg c1472030oIg = this.f6390m;
            if (c1472030oIg != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("landscape resetAndShowWelfareProjectCard: dismissWithAnim: ");
                sb.append(false);
                C06TQ.LIZIZ(StringBuilderCache.release(sb));
                WelfareLandscapeCardWindow welfareLandscapeCardWindow = c1472030oIg.LIZIZ;
                welfareLandscapeCardWindow.o = false;
                welfareLandscapeCardWindow.dismiss();
                return;
            }
            return;
        }
        C06TQ.LIZIZ("hideWelfareProjectCard");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        int[] iArr = new int[2];
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        View view2 = this.a;
        if (view2 != null) {
            width = view2.getWidth();
        } else {
            width = 0;
        }
        rxBusLIZJ.LIZ(new C1483980obx(false, true, iArr, width));
    }

    public final void LIZLLL() {
        HSImageView hSImageView = this.g;
        if (hSImageView != null && hSImageView.getController() != null) {
            return;
        }
        AbstractDraweeController abstractDraweeControllerLJII = LJII(LIZIZ(), this.g, AFLambdaS328S0000000_30.get$arr$(386), AFLambdaS417S0000000_4.get$arr$(6));
        HSImageView hSImageView2 = this.g;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ()) {
            return;
        }
        LIVE_WELFARE_CONFIG live_welfare_config = LIVE_WELFARE_CONFIG.INSTANCE;
        if (live_welfare_config.getValue().getAnimationInterval() > 0) {
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            long animationInterval = live_welfare_config.getValue().getAnimationInterval();
            long animationInterval2 = live_welfare_config.getValue().getAnimationInterval();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            observableCompat.getClass();
            this.j = ObservableCompat.LIZ(animationInterval, animationInterval2, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS900S0100000_16(abstractDraweeControllerLJII, 13), 491));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarAudienceWelfareBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void onHide(boolean z) {
        InterfaceC1162704Zy<WelfareProjectInfo> interfaceC1162704ZyEo1;
        RoomContext roomContext = this.c;
        if (roomContext != null && (interfaceC1162704ZyEo1 = roomContext.Eo1()) != null) {
            interfaceC1162704ZyEo1.setValue(null);
        }
        LIZJ();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 2147375792 && key.equals("data_live_welfare_component_show")) {
            LJIIIIZZ(Intrinsics.areEqual(kVData.getData(), Boolean.TRUE));
        }
    }

    public final void LJIIJ(View view) {
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            Context context = view.getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
            builder.setSource("welfare_live");
            builder.setFromType(-1);
            this.e = interfaceC1485280oe3LJIIIIZZ.login(context, builder.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, view, 138), 491));
            return;
        }
        LJ(view);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1162704Zy<WelfareProjectInfo> interfaceC1162704ZyEo1;
        InterfaceC1162704Zy<WelfareProjectInfo> interfaceC1162704ZyEo12;
        InterfaceC1162704Zy<WelfareProjectInfo> interfaceC1162704ZyEo13;
        if (iMessage != null && (iMessage instanceof C2493909jC)) {
            C2493909jC c2493909jC = (C2493909jC) iMessage;
            int i = c2493909jC.a;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && !NewCommonSlotOpt.LIZIZ()) {
                        RoomContext roomContext = this.c;
                        if (roomContext != null && (interfaceC1162704ZyEo13 = roomContext.Eo1()) != null) {
                            interfaceC1162704ZyEo13.setValue(null);
                        }
                        LIZJ();
                        C06TQ.LIZIZ("hideAudienceWelfareToolbar");
                        if (!NewCommonSlotOpt.LIZIZ()) {
                            C1673506aA.LJFF().LJ(ToolbarButton.WELFARE.extended());
                            return;
                        }
                        return;
                    }
                    return;
                }
                RoomContext roomContext2 = this.c;
                if (roomContext2 != null && (interfaceC1162704ZyEo12 = roomContext2.Eo1()) != null) {
                    interfaceC1162704ZyEo12.setValue(c2493909jC.b);
                }
                LJI(false);
                return;
            }
            if (NewCommonSlotOpt.LIZIZ()) {
                return;
            }
            RoomContext roomContext3 = this.c;
            if (roomContext3 != null && (interfaceC1162704ZyEo1 = roomContext3.Eo1()) != null) {
                interfaceC1162704ZyEo1.setValue(c2493909jC.b);
            }
            WelfareProjectInfo welfareProjectInfo = c2493909jC.b;
            if (welfareProjectInfo == null || !welfareProjectInfo.isValid()) {
                return;
            }
            LJI(true);
            LJIIIZ();
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        Object objCreateFailure;
        InterfaceC1162704Zy<WelfareProjectInfo> interfaceC1162704ZyEo1;
        InterfaceC1162204Zt<Room> room;
        Room value;
        WelfareProjectInfo welfareProjectInfo = null;
        if (c1888507Lc != null) {
            try {
                objCreateFailure = GsonHelper.get().fromJson(c1888507Lc.LIZLLL, WelfareProjectInfo.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.wel.too34", "os", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            WelfareProjectInfo welfareProjectInfo2 = (WelfareProjectInfo) objCreateFailure;
            if (welfareProjectInfo2 != null && welfareProjectInfo2.isValid()) {
                LJFF();
                RoomContext roomContext = this.c;
                if (roomContext != null && (interfaceC1162704ZyEo1 = roomContext.Eo1()) != null) {
                    interfaceC1162704ZyEo1.setValue(welfareProjectInfo2);
                }
                LJI(true);
            }
        }
        if (this.o) {
            SkinLoader skinLoaderLIZLLL = C1888807Lf.LIZLLL(c1888507Lc);
            this.n = skinLoaderLIZLLL;
            View view = this.f;
            if (view != null) {
                skinLoaderLIZLLL.LIZJ(C07B7.LIZ(ResKeyEnum.STATIC_ICON, Integer.valueOf(R.drawable.__res_0x7f086a53)), view, new C07BH() { // from class: X.07a7
                    @Override // X.C07BH
                    public final void LIZ(Disposable disposable) {
                        RxUtilKt.LIZIZ(disposable, this.LIZ.k);
                    }

                    @Override // X.C07BH
                    public final void LIZIZ(SkinLoadResultType result, String str) {
                        Intrinsics.checkNotNullParameter(result, "result");
                    }
                });
            }
            RoomContext roomContext2 = this.c;
            if (roomContext2 != null && (room = roomContext2.getRoom()) != null && (value = room.getValue()) != null) {
                welfareProjectInfo = value.welfareProjectInfo;
            }
            LIVE_WELFARE_CONFIG live_welfare_config = LIVE_WELFARE_CONFIG.INSTANCE;
            if (live_welfare_config.getValue().isToolbarAnimatedEnable()) {
                if (!live_welfare_config.getValue().isWelfareCardBottomRight()) {
                    LIZLLL();
                    return;
                }
                if (welfareProjectInfo == null || !welfareProjectInfo.isValid()) {
                    LIZLLL();
                }
                DataCenter dataCenter = this.b;
                if (dataCenter != null) {
                    dataCenter.observe("data_live_welfare_component_show", this);
                }
                DataCenter dataCenter2 = this.b;
                if (dataCenter2 == null || !Intrinsics.areEqual(dataCenter2.get("data_live_welfare_component_show", (String) Boolean.FALSE), Boolean.TRUE)) {
                    return;
                }
                LJIIIIZZ(true);
                return;
            }
            View view2 = this.f;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(0);
        }
    }

    public final void LJ(View view) {
        InterfaceC1162704Zy<WelfareProjectInfo> interfaceC1162704ZyEo1;
        WelfareProjectInfo value;
        Long l;
        long jLongValue = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyEo1 = roomContextLIZLLL.Eo1()) != null && (value = interfaceC1162704ZyEo1.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudienceWelfareBehavior Open: url: ");
            sb.append(value.welfareDetailPageUrl);
            C06TQ.LIZIZ(StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(value.welfareDetailPageUrl)) {
                String welfareDetailPageUrl = value.welfareDetailPageUrl;
                Intrinsics.checkNotNullExpressionValue(welfareDetailPageUrl, "welfareDetailPageUrl");
                Uri uri = Uri.parse(WelfareAppLogger.LIZIZ(welfareDetailPageUrl));
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    iBaseLiveActionHandler.handle(view.getContext(), uri);
                }
                DataCenter dataCenter = this.b;
                boolean zIsPortrait = true;
                if (dataCenter != null) {
                    zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter, true);
                }
                WelfareAppLogger.LJIIIZ(zIsPortrait);
            }
            DataCenter dataCenter2 = this.b;
            if (dataCenter2 != null && (l = (Long) dataCenter2.get("data_live_welfare_donation_click_count", (String) 0L)) != null) {
                jLongValue = l.longValue();
            }
            DataCenter dataCenter3 = this.b;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("data_live_welfare_donation_click_count", Long.valueOf(jLongValue + 1));
            }
        }
    }

    public final void LJI(final boolean z) {
        boolean zIsPortrait;
        boolean zIsAnchor;
        int width;
        InterfaceC1162704Zy<WelfareProjectInfo> interfaceC1162704ZyEo1;
        WelfareProjectInfo value;
        if (Intrinsics.areEqual(LIVE_WELFARE_USE_COMMON_CARD_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            return;
        }
        DataCenter dataCenter = this.b;
        int width2 = 0;
        if (dataCenter != null) {
            zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter, true);
        } else {
            zIsPortrait = true;
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null) {
            zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter2, false);
        } else {
            zIsAnchor = false;
        }
        if (!zIsPortrait && !zIsAnchor && C077J.LIZ.getValue().booleanValue()) {
            View view = this.a;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0oIf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1472030oIg c1472030oIg = this.a.f6390m;
                        if (c1472030oIg != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("landscape resetAndShowWelfareProjectCard: dismissWithAnim: ");
                            sb.append(false);
                            C06TQ.LIZIZ(StringBuilderCache.release(sb));
                            WelfareLandscapeCardWindow welfareLandscapeCardWindow = c1472030oIg.LIZIZ;
                            welfareLandscapeCardWindow.o = false;
                            welfareLandscapeCardWindow.dismiss();
                        }
                        C1472030oIg c1472030oIg2 = this.a.f6390m;
                        if (c1472030oIg2 != null) {
                            boolean z2 = z;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("landscape resetAndShowWelfareProjectCard: showWithAnim: ");
                            sb2.append(z2);
                            C06TQ.LIZIZ(StringBuilderCache.release(sb2));
                            if (C06TQ.LIZ().booleanValue() && !DataCenterExtensionsKt.isAnchor(c1472030oIg2.LIZ, false) && LIVE_WELFARE_CONFIG.INSTANCE.getValue().isWelfareCardBottomRight() && C07NN.LIZLLL(c1472030oIg2.LIZ).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                                WelfareLandscapeCardWindow welfareLandscapeCardWindow2 = c1472030oIg2.LIZIZ;
                                welfareLandscapeCardWindow2.o = z2;
                                welfareLandscapeCardWindow2.show();
                                return;
                            }
                            C06TQ.LIZIZ("can not show");
                        }
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetAndShowWelfareProjectCard: showWithAnim: ");
        sb.append(z);
        C06TQ.LIZIZ(StringBuilderCache.release(sb));
        RxBus rxBusLIZJ = RxBus.LIZJ();
        int[] iArr = new int[2];
        View view2 = this.a;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
        }
        View view3 = this.a;
        if (view3 != null) {
            width = view3.getWidth();
        } else {
            width = 0;
        }
        rxBusLIZJ.LIZ(new C1483980obx(false, false, iArr, width));
        RxBus rxBusLIZJ2 = RxBus.LIZJ();
        int[] iArr2 = new int[2];
        View view4 = this.a;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view4, iArr2);
        }
        View view5 = this.a;
        if (view5 != null) {
            width2 = view5.getWidth();
        }
        rxBusLIZJ2.LIZ(new C1483980obx(true, z, iArr2, width2));
        RoomContext roomContext = this.c;
        if (roomContext != null && (interfaceC1162704ZyEo1 = roomContext.Eo1()) != null && (value = interfaceC1162704ZyEo1.getValue()) != null) {
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            this.d = Observable.timer(Math.max(value.showFrequency, 1L), TimeUnit.MINUTES).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1095), 491));
        }
    }

    public final void LJIIIIZZ(boolean z) {
        String inToolbarAnimateUrl;
        HSImageView hSImageView = this.g;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        HSImageView hSImageView2 = this.h;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
        String strLIZIZ = null;
        if (z) {
            if (C1808706vy.LIZIZ(Boolean.valueOf(DataCenterExtensionsKt.isAnchor(this.b, false)))) {
                inToolbarAnimateUrl = C1812906we.LIZ("obj/live-ios-resource/welfare_card_out_new.webp");
            } else {
                inToolbarAnimateUrl = LIVE_WELFARE_CONFIG.INSTANCE.getValue().getOutToolbarAnimateUrl();
            }
            if (C07NY.LIZ.getValue().booleanValue()) {
                inToolbarAnimateUrl = "https://p3-webcast.douyinpic.com/obj/webcast/live_toolbar_ic_v2_welfare_effect_link_card_out_2.webp";
            }
            if (this.o) {
                SkinLoader skinLoader = this.n;
                if (skinLoader != null) {
                    strLIZIZ = skinLoader.LIZIZ(C07B7.LIZ(ResKeyEnum.INTRO_CARD_SHOW_ANIM, inToolbarAnimateUrl));
                }
                inToolbarAnimateUrl = strLIZIZ;
            }
        } else {
            if (C1808706vy.LIZIZ(Boolean.valueOf(DataCenterExtensionsKt.isAnchor(this.b, false)))) {
                inToolbarAnimateUrl = C1812906we.LIZ("obj/live-ios-resource/welfare_card_back_new.webp");
            } else {
                inToolbarAnimateUrl = LIVE_WELFARE_CONFIG.INSTANCE.getValue().getInToolbarAnimateUrl();
            }
            if (C07NY.LIZ.getValue().booleanValue()) {
                inToolbarAnimateUrl = "https://p3-webcast.douyinpic.com/obj/webcast/live_toolbar_ic_v2_welfare_effect_link_card_in_2.webp";
            }
            if (this.o) {
                SkinLoader skinLoader2 = this.n;
                if (skinLoader2 != null) {
                    strLIZIZ = skinLoader2.LIZIZ(C07B7.LIZ(ResKeyEnum.INTRO_CARD_HIDE_ANIM, inToolbarAnimateUrl));
                }
                inToolbarAnimateUrl = strLIZIZ;
            }
        }
        LJII(inToolbarAnimateUrl, this.h, new ALambdaS861S0100000_30(this, 682), new ALambdaS74S0010000_4(z, 0));
    }

    public static void LIZ(ToolbarAudienceWelfareBehavior toolbarAudienceWelfareBehavior, View view) {
        String simpleName;
        toolbarAudienceWelfareBehavior.getClass();
        if (view != null && (!LIVE_WELFARE_CLICK_DEBOUNCE_ENABLE.INSTANCE.getValue().booleanValue() || !DoubleClickUtil.isDoubleClick(view.getId()))) {
            toolbarAudienceWelfareBehavior.LJIIJ(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarAudienceWelfareBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.wel.too34", "com_bytedance_android_livesdk_chatroom_viewmodule_welfare_ToolbarAudienceWelfareBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Function0<Unit> function0;
        IAnimationScheduler iAnimationSchedulerLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ()) {
            ToolbarAudienceWelfareBehavior$registerAnimation$1 toolbarAudienceWelfareBehavior$registerAnimation$1 = this.l;
            if (toolbarAudienceWelfareBehavior$registerAnimation$1 != null && (iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(this.b)) != null) {
                iAnimationSchedulerLIZ.F11(toolbarAudienceWelfareBehavior$registerAnimation$1);
            }
            this.l = null;
        }
        dataCenter.removeObserver("data_live_welfare_component_show", this);
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.j;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        C1472030oIg c1472030oIg = this.f6390m;
        if (c1472030oIg != null) {
            c1472030oIg.LIZIZ.dismiss();
        }
        C1471820oIL c1471820oIL = this.p;
        if (c1471820oIL != null) {
            c1471820oIL.LIZIZ();
        }
        C1471820oIL c1471820oIL2 = this.p;
        if (c1471820oIL2 != null && (function0 = c1471820oIL2.LIZ.LJI) != null) {
            function0.invoke();
        }
        CompositeDisposable compositeDisposable = this.k;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean z;
        Observable<C1626410sJg> observableLIZ;
        Disposable disposableSubscribe;
        int width;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.k = new CompositeDisposable();
        this.o = C1888807Lf.LIZIZ();
        this.a = view;
        this.b = dataCenter;
        this.c = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        DataCenter dataCenter2 = this.b;
        WelfareProjectInfo welfareProjectInfo = null;
        if (dataCenter2 != null && !DataCenterExtensionsKt.isPortrait(dataCenter2, true) && !DataCenterExtensionsKt.isAnchor(dataCenter2, false) && C077J.LIZ.getValue().booleanValue()) {
            this.f6390m = new C1472030oIg(dataCenter);
        }
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7);
        this.g = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aw3);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axa);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
        if (C1808706vy.LIZIZ(Boolean.valueOf(DataCenterExtensionsKt.isAnchor(dataCenter, false)))) {
            C1808706vy.LIZ(this.a);
            C1808706vy.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_m_res_0x7f0aca9b));
            C1808706vy.LIZ(this.f);
            View view3 = this.f;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.__res_0x7f086a53);
            }
        }
        if (!DataCenterExtensionsKt.isAnchor(dataCenter, false) && C07NY.LIZ.getValue().booleanValue() && (view2 = this.f) != null) {
            view2.setBackgroundResource(R.drawable.__res_0x7f0843aa);
        }
        RoomContext roomContext = this.c;
        if (roomContext != null && (interfaceC1702406epLJIIL = roomContext.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS914S0100000_30(this, 1093));
        }
        RoomContext roomContext2 = this.c;
        if (roomContext2 != null && (room = roomContext2.getRoom()) != null && (value = room.getValue()) != null) {
            welfareProjectInfo = value.welfareProjectInfo;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarAudienceWelfareBehavior onLoad, has valid project: ");
        if (welfareProjectInfo != null && welfareProjectInfo.isValid()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C06TQ.LIZIZ(StringBuilderCache.release(sb));
        if (welfareProjectInfo != null && welfareProjectInfo.isValid()) {
            if (!NewCommonSlotOpt.LIZIZ()) {
                RxBus rxBusLIZJ = RxBus.LIZJ();
                int[] iArr = new int[2];
                View view4 = this.a;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view4, iArr);
                }
                View view5 = this.a;
                if (view5 != null) {
                    width = view5.getWidth();
                } else {
                    width = 0;
                }
                rxBusLIZJ.LIZ(new C1483980obx(true, true, iArr, width));
            }
            LJIIIZ();
        } else {
            C06TQ.LIZIZ("hideAudienceWelfareToolbar");
            if (!NewCommonSlotOpt.LIZIZ()) {
                C1673506aA.LJFF().LJ(ToolbarButton.WELFARE.extended());
            }
        }
        if (!this.o) {
            LIVE_WELFARE_CONFIG live_welfare_config = LIVE_WELFARE_CONFIG.INSTANCE;
            if (live_welfare_config.getValue().isToolbarAnimatedEnable()) {
                if (!live_welfare_config.getValue().isWelfareCardBottomRight()) {
                    LIZLLL();
                } else {
                    if (welfareProjectInfo == null || !welfareProjectInfo.isValid()) {
                        LIZLLL();
                    }
                    dataCenter.observe("data_live_welfare_component_show", this);
                    if (((Boolean) dataCenter.get("data_live_welfare_component_show", (String) Boolean.FALSE)).booleanValue()) {
                        LJIIIIZZ(true);
                    }
                }
            } else {
                View view6 = this.f;
                if (view6 != null) {
                    view6.setVisibility(0);
                }
            }
        }
        if (Intrinsics.areEqual(LIVE_WELFARE_USE_COMMON_CARD_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            InterfaceC1623930sFg interfaceC1623930sFgCardStateDispatcher = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(this.b);
            C0AE5 c0ae5 = new C0AE5();
            c0ae5.a = 1;
            c0ae5.b = 4;
            C1616760s47<C1626410sJg> c1616760s47LIZ = interfaceC1623930sFgCardStateDispatcher.LIZ(c0ae5, MsgWindowPosition.BOTTOM_RIGHT);
            if (c1616760s47LIZ != null && (observableLIZ = c1616760s47LIZ.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS937S0100000_53(this, 41), 491))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.k);
            }
            Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C959440axv.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1094), 491));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.k);
            }
        }
    }

    public static AbstractDraweeController LJII(String str, HSImageView hSImageView, final Function0 function0, final Function2 function2) {
        if (hSImageView != null && !TextUtils.isEmpty(str)) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.07LS
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, final Animatable animatable) {
                    if (animatable != null) {
                        animatable.start();
                    }
                    if (animatable instanceof AnimatedDrawable2) {
                        final Function0<Unit> function02 = function0;
                        final Function2<Integer, Integer, Unit> function22 = function2;
                        ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.07LR
                            public int a = -1;
                            public int b = -1;

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                            }

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                function02.invoke();
                            }

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                                int frameCount = this.b;
                                if (frameCount < 0) {
                                    if (animatedDrawable2 != null) {
                                        frameCount = animatedDrawable2.getFrameCount();
                                    }
                                    this.b = frameCount;
                                }
                                if (this.b > 0) {
                                    function22.invoke(Integer.valueOf(i), Integer.valueOf(this.b));
                                }
                                if (i < this.a) {
                                    ((AnimatedDrawable2) animatable).stop();
                                    if (this.b < 0) {
                                        function22.invoke(Integer.valueOf(i), Integer.valueOf(i));
                                    }
                                }
                                this.a = i;
                            }
                        });
                    }
                }
            });
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            hSImageView.setController(abstractDraweeControllerBuild);
            return abstractDraweeControllerBuild;
        }
        return null;
    }
}
