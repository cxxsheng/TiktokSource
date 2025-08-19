package com.bytedance.android.live.broadcastgame.openplatform.behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C07Y1;
import X.C0QFO;
import X.C0QFP;
import X.C0XNL;
import X.C1465310o7q;
import X.C1467560oBT;
import X.C1486650ogG;
import X.C1634230sWI;
import X.C1888507Lc;
import X.C637580Osr;
import X.InterfaceC1419010mvA;
import X.InterfaceC1460840o0d;
import X.InterfaceC1460850o0e;
import X.InterfaceC1616790s4A;
import X.InterfaceC18593079w;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS91S0100000_3;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.util.Property;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.broadcast.api.BubblePosition;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.message.model.AnchorCommonBubbleMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ToolbarInteractPlayControlBehavior implements C078W, Observer<KVData>, OnMessageListener {
    public View a;
    public ObjectAnimator c;
    public boolean e;
    public String f;
    public IMessageManager g;
    public boolean b = true;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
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

    public final void LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.a;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tf__res_0x7f0a8017)) != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (Property<View, Float>) View.SCALE_X, 1.0f, 0.85f);
            this.c = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(200L);
            }
            Observable<Long> observableInterval = Observable.interval(0L, 3L, TimeUnit.SECONDS);
            Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableInterval).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 672), 303)), this.d);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarInteractPlayControlBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        View view;
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getKey(), "cmd_notify_live_game_play_toolbar_show_bubble") && (view = this.a) != null && C637580Osr.LIZ()) {
            this.d.add(((InterfaceC1419010mvA) Single.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) view.getContext()))).LIZ(new AConsumerS91S0100000_3(view, 25)));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        View view;
        ItemBubbleInfo itemBubbleInfo;
        IBroadcastService iBroadcastService;
        InterfaceC18593079w broadcastBubbleManager;
        CompositeDisposable compositeDisposableLIZ;
        if (iMessage instanceof AnchorCommonBubbleMessage) {
            AnchorCommonBubbleMessage anchorCommonBubbleMessage = (AnchorCommonBubbleMessage) iMessage;
            if (anchorCommonBubbleMessage.getIntType() == MessageType.ANCHOR_COMMON_BUBBLE_MESSAGE.getIntType() && (view = this.a) != null && (itemBubbleInfo = anchorCommonBubbleMessage.b) != null && Intrinsics.areEqual(itemBubbleInfo.getShowItemId(), "6") && itemBubbleInfo != null && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null && (broadcastBubbleManager = iBroadcastService.getBroadcastBubbleManager()) != null && (compositeDisposableLIZ = broadcastBubbleManager.LIZ(view.getContext(), view, itemBubbleInfo, "room_toolbar_anchor", BubblePosition.Top)) != null) {
                RxUtilKt.LIZIZ(compositeDisposableLIZ, this.d);
            }
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        IMessageManager iMessageManager = this.g;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.b = true;
        this.a = null;
        this.d.dispose();
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Pair pair;
        InterfaceC1460840o0d controlService;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = view;
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        if (this.e) {
            pair = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f086b53), C1467560oBT.LIZIZ(XplayScene.RevenueLink, true, false));
        } else {
            pair = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f0869e6), C1467560oBT.LIZIZ(XplayScene.Video, true, false));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str = (String) pair.getSecond();
        if (str != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            LiveImageUtils.loadImage(hSImageView, str);
        } else if (hSImageView != null) {
            hSImageView.setActualImageResource(iIntValue);
        }
        if (this.e) {
            HashMap<String, String> map = new HashMap<>();
            map.put("user_type", "anchor");
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null && (controlService = iLinkServiceExternal.getControlService()) != null) {
                controlService.LIZ("livesdk_cohost_game_operate_icon_show", map);
            }
        }
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.g = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_COMMON_BUBBLE_MESSAGE.getIntType(), this);
        }
        dataCenter.observe("cmd_notify_live_game_play_toolbar_show_bubble", this);
    }

    public static void LIZ(ToolbarInteractPlayControlBehavior toolbarInteractPlayControlBehavior, View view) {
        String simpleName;
        InterfaceC1616790s4A interfaceC1616790s4A;
        Context context;
        Object objCreateFailure;
        String string;
        InterfaceC1460840o0d controlService;
        if (toolbarInteractPlayControlBehavior.b) {
            String str = "";
            if (toolbarInteractPlayControlBehavior.e && IsNotNullOrEmptyKt.isNotNullOrEmpty(toolbarInteractPlayControlBehavior.f)) {
                String str2 = toolbarInteractPlayControlBehavior.f;
                if (str2 != null) {
                    if (toolbarInteractPlayControlBehavior.e) {
                        HashMap<String, String> map = new HashMap<>();
                        map.put("user_type", "anchor");
                        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                        if (iLinkServiceExternal != null && (controlService = iLinkServiceExternal.getControlService()) != null) {
                            controlService.LIZ("livesdk_cohost_game_operate_icon_click", map);
                        }
                    }
                    C07Y1 c07y1 = new C07Y1(str2);
                    C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                    InterfaceC1460850o0e revenueLinkDataHolder = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevenueLinkDataHolder();
                    if (revenueLinkDataHolder != null && (string = Long.valueOf(revenueLinkDataHolder.getChannelId()).toString()) != null) {
                        str = string;
                    }
                    c07y1LIZLLL.LIZIZ("channel_id", str);
                    Uri uriLIZJ = c07y1.LIZJ();
                    View view2 = toolbarInteractPlayControlBehavior.a;
                    if (view2 != null && (context = view2.getContext()) != null) {
                        try {
                            objCreateFailure = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(context, uriLIZJ, new CommonLifecycle() { // from class: X.0o0Y
                                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                public final boolean onFallback(int i, String errorMessage) {
                                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("show rev link lynx dialog failed, errorCode: ");
                                    sb.append(i);
                                    sb.append(", errorMesage: ");
                                    sb.append(errorMessage);
                                    C1465310o7q.LJ("ToolbarInteractPlayControlBehavior", StringBuilderCache.release(sb));
                                    return super.onFallback(i, errorMessage);
                                }
                            });
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.o.beh.too31", "oprev4linpan", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("rev link lynx start failed, cause: ");
                            sb.append(thM1869exceptionOrNullimpl.getCause());
                            sb.append(", message: ");
                            sb.append(thM1869exceptionOrNullimpl.getMessage());
                            C1465310o7q.LJ("ToolbarInteractPlayControlBehavior", StringBuilderCache.release(sb));
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                }
            } else {
                C0QFP.f.getClass();
                C0QFP c0qfpLIZ = C0QFO.LIZ();
                if (c0qfpLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c0qfpLIZ.e.LIZ(c0qfpLIZ, C0QFP.g[3])) != null) {
                    interfaceC1616790s4A.LIZ("");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(toolbarInteractPlayControlBehavior.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.beh.too31", "com_bytedance_android_live_broadcastgame_openplatform_behavior_ToolbarInteractPlayControlBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
