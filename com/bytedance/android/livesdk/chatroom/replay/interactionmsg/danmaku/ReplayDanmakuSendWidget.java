package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.AnonymousClass0731;
import X.AnonymousClass0753;
import X.C07SE;
import X.C1442720nXP;
import X.C1449730nii;
import X.C1478810oTc;
import X.C1696306dq;
import X.C1704406f9;
import X.C1704806fD;
import X.C1704906fE;
import X.C1724406iN;
import X.C1724606iP;
import X.C1726006id;
import X.C1726206if;
import X.C1726606ij;
import X.C1726806il;
import X.C1727206ip;
import X.C1741306l6;
import X.C1899907Pm;
import X.InterfaceC1034210cuW;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC1726106ie;
import X.InterfaceC1726506ii;
import X.InterfaceC1728406j1;
import X.InterfaceC1732506jg;
import X.InterfaceC1819206xf;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.replay.input.ReplayEmojiInputDialogFragment;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.ReplayMessageTracer;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentPresenter;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.dialog.ReplayDanmakuInputPortraitDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S0110000_3;
import kotlin.jvm.internal.ALambdaS74S0110000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.PortraitVideoDanmakuSend, type = PlayerViewControl.Type.BOTTOM)
/* loaded from: classes34.dex */
public final class ReplayDanmakuSendWidget extends LiveRecyclableWidget implements AnonymousClass0753, InterfaceC1726506ii {
    public ReplayCommentPresenter a;
    public DialogFragment c;
    public ReplayDataContext e;
    public View h;
    public Activity i;
    public Object k;
    public String b = "";
    public C1726806il d = new C1726806il();
    public final C1727206ip f = new C1727206ip(this);
    public final C1726606ij g = new InterfaceC1728406j1() { // from class: X.06ij
        @Override // X.InterfaceC1728406j1
        public final void LIZ() {
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_pre_show_keyboard", Boolean.FALSE);
            }
        }

        @Override // X.InterfaceC1728406j1
        public final boolean isPortrait() {
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                Object obj = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
                Intrinsics.checkNotNull(obj);
                return ((Boolean) obj).booleanValue();
            }
            return true;
        }
    };
    public final CompositeDisposable j = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4107;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass0753
    public final Context getViewContext() {
        return this.context;
    }

    public final boolean Ig() {
        if (C1704806fD.LIZ(this.dataCenter)) {
            if (!C1704806fD.LIZIZ(this.dataCenter)) {
                return true;
            }
            return false;
        }
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
        Boolean boolLIZ = AnonymousClass0731.LJII.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ReplayCommentPresenter replayCommentPresenter = this.a;
        if (replayCommentPresenter != null) {
            replayCommentPresenter.LJFF();
        }
        InterfaceC1726106ie interfaceC1726106ieLIZ = C1704906fE.LIZ();
        if (interfaceC1726106ieLIZ != null) {
            interfaceC1726106ieLIZ.LIZIZ(this);
        }
        DialogFragment dialogFragment = this.c;
        if (dialogFragment != null) {
            Intrinsics.checkNotNull(dialogFragment);
            dialogFragment.dismissAllowingStateLoss();
            this.c = null;
        }
        this.j.clear();
        this.e = null;
    }

    @Override // X.AnonymousClass0753
    public final void Lc() {
        Episode episodeLJI;
        IRoomAuthStatus roomAuthStatus;
        int i;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (episodeLJI = DataCenterExtensionsKt.LJI(dataCenter)) != null && (roomAuthStatus = episodeLJI.getRoomAuthStatus()) != null) {
            boolean zIsEnableChat = roomAuthStatus.isEnableChat();
            ViewGroup viewGroup = this.containerView;
            if (zIsEnableChat) {
                i = 0;
            } else {
                i = 8;
            }
            UIUtils.setViewVisibility(viewGroup, i);
            this.dataCenter.lambda$put$1("data_room_comment_status", Boolean.valueOf(roomAuthStatus.isEnableChat()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReplayDanmakuSendWidget canCommentStatusChanged: ");
            sb.append(zIsEnableChat);
            ReplayMessageTracer.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuSendWidget$onLoad$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Object, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, ReplayDanmakuSendWidget.class, "wannaSendMessage", "wannaSendMessage(Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object obj) {
            ReplayDanmakuSendWidget replayDanmakuSendWidget = (ReplayDanmakuSendWidget) this.receiver;
            View view = replayDanmakuSendWidget.contentView;
            if (view != null && view.getVisibility() == 8) {
                C1741306l6.LIZ(R.string.__res_0x7f11b2e0);
            } else {
                if (obj == null || replayDanmakuSendWidget.k == obj) {
                    return;
                }
                replayDanmakuSendWidget.k = obj;
                replayDanmakuSendWidget.Jg(0);
            }
        }
    }

    public final void Kg(boolean z) {
        if (z) {
            View view = this.contentView;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.contentView;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.06ik, androidx.fragment.app.DialogFragment] */
    @Override // X.AnonymousClass0753
    public final void kI0(C07SE c07se) {
        InterfaceC1162704Zy<IMessageManager> interfaceC1162704ZyJl1;
        IMessageManager value;
        ?? r0 = this.c;
        if (r0 != 0) {
            r0.updateInput("");
        } else {
            this.d.LJFF = "";
        }
        ReplayDataContext replayDataContext = this.e;
        if (replayDataContext != null && (interfaceC1162704ZyJl1 = replayDataContext.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
            value.insertMessage(c07se, true);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Episode episodeLIZ;
        IRoomAuthStatus roomAuthStatus;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.i = (Activity) context;
        this.a = new ReplayCommentPresenter();
        Object obj = this.dataCenter.get("log_enter_live_source", "");
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.b = (String) obj;
        View view = this.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nh5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            DataCenter dataCenter = this.dataCenter;
            boolean z = false;
            if (dataCenter != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && (roomAuthStatus = episodeLIZ.getRoomAuthStatus()) != null && roomAuthStatus.isEnableChat()) {
                z = true;
            }
            UtilityKotlinExtentionsKt.LJIIJ(viewGroup, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.06ik, androidx.fragment.app.DialogFragment] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.dialog.ReplayDanmakuInputDialog, com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.dialog.ReplayDanmakuInputPortraitDialog] */
    public final void Jg(int i) {
        String str;
        ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null && !interfaceC1819206xfLIZJ.LJIJ(this.dataCenter, PaidInteractEntry.CONTROL_ENTRY_DANMAKU)) {
            return;
        }
        ReplayDataContext replayDataContext = this.e;
        if (replayDataContext != null && (interfaceC1702406epEl1 = replayDataContext.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null) {
            Boolean bool = Boolean.TRUE;
            if (value.LIZJ(bool, bool, true)) {
                return;
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (i != 1 && i != 2) {
            str = "unknown";
        } else {
            str = "send_barrage";
        }
        ReplayCommentStatisticLog.LIZIZ(dataCenter, str);
        C1726806il c1726806il = this.d;
        if (c1726806il.LIZJ) {
            C1478810oTc.LIZ(this.i, R.string.__res_0x7f11adb8);
            return;
        }
        c1726806il.LIZLLL = false;
        if (i == 2) {
            ?? replayDanmakuInputPortraitDialog = new ReplayDanmakuInputPortraitDialog();
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            Episode episodeLJI = DataCenterExtensionsKt.LJI(dataCenter2);
            replayEmojiInputDialogFragment = replayDanmakuInputPortraitDialog;
            if (episodeLJI != null) {
                DataCenter dataCenter3 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
                replayDanmakuInputPortraitDialog.setDialogParam(C1899907Pm.LIZ(i, episodeLJI, dataCenter3, this.d, true, new ALambdaS118S0110000_3(this, true, 2), new ALambdaS74S0110000_3(true, this, 6)));
                replayEmojiInputDialogFragment = replayDanmakuInputPortraitDialog;
            }
        } else {
            ReplayEmojiInputDialogFragment replayEmojiInputDialogFragmentNewInstance = ReplayEmojiInputDialogFragment.newInstance(c1726806il, this.g, this.dataCenter);
            Intrinsics.checkNotNull(replayEmojiInputDialogFragmentNewInstance);
            replayEmojiInputDialogFragment = replayEmojiInputDialogFragmentNewInstance;
        }
        this.c = replayEmojiInputDialogFragment;
        if (replayEmojiInputDialogFragment != null) {
            replayEmojiInputDialogFragment.setInputListener(this.f);
        }
        C1724406iN.LIZLLL(this.dataCenter);
        C1724406iN.LIZIZ(this.dataCenter);
        try {
            ?? r2 = this.c;
            if (r2 != 0) {
                r2.show(this.i, "INPUT");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.rep49", "sinpdi", "java/lang/IllegalStateException", ProfileManager.VERSION);
            this.c = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.06ik, androidx.fragment.app.DialogFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.06ik, androidx.fragment.app.DialogFragment] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.06ik, androidx.fragment.app.DialogFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.06ik, androidx.fragment.app.DialogFragment] */
    @Override // X.AnonymousClass0753
    public final void e8(Exception exc) {
        int errorCode;
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            errorCode = apiServerException.getErrorCode();
            if (AnonymousClass0701.LJIILIIL().LIZLLL() == errorCode) {
                if (isViewValid()) {
                    ?? r0 = this.c;
                    if (r0 != 0) {
                        r0.updateBanned(true);
                    } else {
                        this.d.LIZJ = true;
                    }
                }
                C1478810oTc.LIZIZ(this.i, apiServerException.getPrompt());
            } else if (AnonymousClass0701.LJIILIIL().LIZIZ() == errorCode) {
                ?? r02 = this.c;
                if (r02 != 0) {
                    r02.updateInput("");
                } else {
                    this.d.LJFF = "";
                }
                if (this.c != null && isViewValid()) {
                    ?? r03 = this.c;
                    Intrinsics.checkNotNull(r03);
                    r03.dismissInputDialog();
                    this.dataCenter.lambda$put$1("data_pre_show_keyboard", Boolean.FALSE);
                }
                C1478810oTc.LIZIZ(this.i, apiServerException.getPrompt());
            } else if (errorCode == AnonymousClass0701.LJIILIIL().LJFF()) {
                if (this.c != null && isViewValid()) {
                    ?? r04 = this.c;
                    Intrinsics.checkNotNull(r04);
                    r04.dismissInputDialog();
                    this.dataCenter.lambda$put$1("data_pre_show_keyboard", Boolean.FALSE);
                }
                Activity activity = this.i;
                if (activity != null) {
                    C1449730nii.LIZ(activity, new InterfaceC1034210cuW() { // from class: X.06in
                        @Override // X.InterfaceC1034210cuW
                        public final void LIZ(boolean z) {
                            if (this.LIZ.isViewValid() && z) {
                                this.LIZ.Jg(0);
                            }
                        }
                    }, new View.OnClickListener() { // from class: X.06fe
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1707506fe.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1707506fe viewOnClickListenerC1707506fe, View view) {
                            viewOnClickListenerC1707506fe.getClass();
                            C1706406fT.LIZ().LIZIZ(view.getContext());
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1707506fe.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.ReplayDanmakuSendWidget$onMessageSendFailed$1$2", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_ReplayDanmakuSendWidget$onMessageSendFailed$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            } else {
                C1478810oTc.LIZIZ(this.i, apiServerException.getPrompt());
            }
            if (C1442720nXP.LIZIZ(apiServerException)) {
                C1724606iP.LIZ().LJFF(this.i, new ALambdaS887S0100000_3(this, 300));
            }
        } else {
            C1741306l6.LIZ(R.string.__res_0x7f11ad93);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReplayDanmakuSendWidget unknown exception ");
            sb.append(exc);
            ReplayMessageTracer.LIZIZ(StringBuilderCache.release(sb));
            errorCode = -1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ReplayDanmakuSendWidget send danmaku failed with error code: ");
        sb2.append(errorCode);
        ReplayMessageTracer.LIZIZ(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue;
        ReplayCommentPresenter replayCommentPresenter = this.a;
        if (replayCommentPresenter != null) {
            replayCommentPresenter.LJI(this);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1726006id.class);
        View view = this.h;
        abstractC1711206gFLIZ.getClass();
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f0870cf);
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        this.e = C1704406f9.LIZIZ(dataCenter);
        View view2 = this.h;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C1726206if.LIZ(new ALambdaS887S0100000_3(this, 301)));
        }
        Lc();
        Kg(Ig());
        ReplayDataContext replayDataContext = this.e;
        if (replayDataContext != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) replayDataContext.x.LIZ(replayDataContext, ReplayDataContext.R[22])) != null && (observableOnValueChanged2 = interfaceC1162704Zy.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged2.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 302), 164));
        }
        ReplayCommentStatisticLog.LIZJ(this.dataCenter);
        InterfaceC1726106ie interfaceC1726106ieLIZ = C1704906fE.LIZ();
        if (interfaceC1726106ieLIZ != null) {
            interfaceC1726106ieLIZ.LIZ(this);
        }
        Disposable disposableLJIILIIL = AnonymousClass0701.LJFF().LJIILIIL(new AnonymousClass3(this));
        if (disposableLJIILIIL != null) {
            RxUtilKt.LIZIZ(disposableLJIILIIL, this.j);
        }
        ((InterfaceC918970Zue) C1696306dq.LIZ().followStateChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 303), 164));
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZIZ = AnonymousClass0701.LIZIZ().LIZIZ(this.dataCenter);
        if (interfaceC1162204ZtLIZIZ != null && (observableOnValueChanged = interfaceC1162204ZtLIZIZ.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 304), 164))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.j);
        }
    }

    @Override // X.InterfaceC1726506ii
    public final void l6(int i, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        Kg(z);
    }
}
