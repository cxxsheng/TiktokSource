package com.bytedance.android.live.componentsmarket.impl.components.title;

import X.C04YG;
import X.C06EV;
import X.C06KT;
import X.C06KU;
import X.C06XK;
import X.C0XNL;
import X.C1528505rs;
import X.C1559205wp;
import X.C1567205y7;
import X.C1618306Fe;
import X.C1621630sBy;
import X.C1690206cr;
import X.C1690806cx;
import X.C1692406dD;
import X.C1692706dG;
import X.C1692806dH;
import X.C1699506eM;
import X.C1756906nc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1631406Kf;
import X.InterfaceC1668106Yi;
import X.InterfaceC1691406d3;
import X.InterfaceC1693106dK;
import X.InterfaceC1702406ep;
import X.InterfaceC1876707Go;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.componentsmarket.impl.components.title.TitleTetris;
import com.bytedance.android.live.componentsmarket.impl.components.title.model.BaseTitleViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.common.IMarqueeView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPlatformComponentsData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomTitle;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraType;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSTitleIcon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class TitleTetris extends C06KT implements InterfaceC1693106dK, InterfaceC1631406Kf, InterfaceC1668106Yi {
    public Disposable A;
    public HSImageView B;
    public Disposable C;
    public ObjectAnimator D;
    public boolean E;
    public final TitleTetris$timerListener$1 F = new RoomTimer.Listener() { // from class: com.bytedance.android.live.componentsmarket.impl.components.title.TitleTetris$timerListener$1
        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final String getTag() {
            return "MergedTitle";
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final boolean onTick(long j, long j2, int i) {
            long j3 = j * j2;
            if (j3 >= PageSessionHandleDelay.DEFAULT && i == 0 && this.LIZ.isScreenPortrait()) {
                TitleTetris titleTetris = this.LIZ;
                IMarqueeView iMarqueeView = titleTetris.z;
                if (iMarqueeView != null) {
                    iMarqueeView.startMarqueeIfNeed(new ALambdaS887S0100000_3(titleTetris, 63));
                }
                return true;
            }
            if (j3 >= 103000 && i == 1 && this.LIZ.isScreenPortrait()) {
                TitleTetris titleTetris2 = this.LIZ;
                IMarqueeView iMarqueeView2 = titleTetris2.z;
                if (iMarqueeView2 != null) {
                    iMarqueeView2.startMarqueeIfNeed(new ALambdaS887S0100000_3(titleTetris2, 64));
                }
                return true;
            }
            return false;
        }
    };
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ConstraintLayout f5741t;
    public TextView u;
    public View v;
    public View w;
    public TextView x;
    public View y;
    public IMarqueeView z;

    @Override // X.C06KT, com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onStop() {
        super.onStop();
    }

    @Override // X.C06KT
    public final C06KU LJJJJJL() {
        return new C06KU() { // from class: X.06cq
            public BaseTitleViewModel LIZ;

            @Override // X.C06KU
            public final void LIZ() {
            }

            @Override // X.C06KU
            public final void LIZJ() {
            }

            @Override // X.C06KU
            public final void LIZLLL() {
            }

            @Override // X.C06KU
            public final void LJ(ViewModel viewModel) {
                if (viewModel instanceof BaseTitleViewModel) {
                    this.LIZ = (BaseTitleViewModel) viewModel;
                }
            }

            public static boolean LJFF(Room room, DataCenter dataCenter) {
                RoomPlatformComponentsData roomPlatformComponentsData;
                RoomTitle roomTitle;
                VSTitleIcon leftIcon;
                if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true) && room != null && (roomPlatformComponentsData = room.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData.getRoomTitle()) != null && (leftIcon = roomTitle.getLeftIcon()) != null && leftIcon.isAvailable()) {
                    return true;
                }
                return false;
            }

            @Override // X.C06KU
            public final void LIZIZ(Room room, DataCenter dataCenter) {
                RoomPlatformComponentsData roomPlatformComponentsData;
                RoomPlatformComponentsData roomPlatformComponentsData2;
                RoomTitle roomTitle;
                String str;
                BaseTitleViewModel baseTitleViewModel;
                String leftPeriod;
                String leftPeriod2;
                String text;
                RoomPlatformComponentsData roomPlatformComponentsData3;
                RoomTitle roomTitle2;
                RoomPlatformComponentsData roomPlatformComponentsData4;
                RoomTitle roomTitle3;
                BaseTitleViewModel baseTitleViewModel2;
                NextLiveData<Boolean> nextLiveData;
                RoomTitle roomTitle4;
                RoomTitle roomTitle5;
                RoomPlatformComponentsData roomPlatformComponentsData5;
                RoomTitle roomTitle6;
                String title;
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI;
                VSCameraInfo vSCameraInfoLJIILLIIL;
                EpisodeExtraInfo episodeExtraInfo;
                VSCameraInfo vSCameraInfoLJIILLIIL2;
                String leftPeriod3;
                String leftPeriod4;
                String text2;
                RoomPlatformComponentsData roomPlatformComponentsData6;
                RoomTitle roomTitle7;
                RoomPlatformComponentsData roomPlatformComponentsData7;
                RoomTitle roomTitle8;
                VSTitleIcon leftIcon;
                RoomPlatformComponentsData roomPlatformComponentsData8;
                RoomTitle roomTitle9;
                boolean z;
                RoomPlatformComponentsData roomPlatformComponentsData9;
                RoomTitle roomTitle10;
                String introduction;
                BaseTitleViewModel baseTitleViewModel3 = this.LIZ;
                if (baseTitleViewModel3 != null) {
                    if (room != null && (roomPlatformComponentsData9 = room.roomPlatformComponentsData) != null && (roomTitle10 = roomPlatformComponentsData9.getRoomTitle()) != null && (introduction = roomTitle10.getIntroduction()) != null && introduction.length() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    baseTitleViewModel3.d.setValue(Boolean.valueOf(z));
                }
                BaseTitleViewModel baseTitleViewModel4 = this.LIZ;
                String str2 = null;
                if (baseTitleViewModel4 != null) {
                    if (room != null && (roomPlatformComponentsData8 = room.roomPlatformComponentsData) != null && (roomTitle9 = roomPlatformComponentsData8.getRoomTitle()) != null) {
                        leftIcon = roomTitle9.getLeftIcon();
                    } else {
                        leftIcon = null;
                    }
                    baseTitleViewModel4.f.setValue(leftIcon);
                }
                String str3 = "  |  ";
                String text3 = "";
                if (LJFF(room, dataCenter)) {
                    BaseTitleViewModel baseTitleViewModel5 = this.LIZ;
                    if (baseTitleViewModel5 != null) {
                        baseTitleViewModel5.e.setValue(Boolean.valueOf(LJFF(room, dataCenter)));
                    }
                    BaseTitleViewModel baseTitleViewModel6 = this.LIZ;
                    if (baseTitleViewModel6 != null) {
                        if (room != null && (roomPlatformComponentsData7 = room.roomPlatformComponentsData) != null && (roomTitle8 = roomPlatformComponentsData7.getRoomTitle()) != null) {
                            leftPeriod3 = roomTitle8.getLeftPeriod();
                        } else {
                            leftPeriod3 = null;
                        }
                        if (TextUtils.isEmpty(leftPeriod3)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            sb.append("  |  ");
                            text2 = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append("  |  ");
                            if (room != null && (roomPlatformComponentsData6 = room.roomPlatformComponentsData) != null && (roomTitle7 = roomPlatformComponentsData6.getRoomTitle()) != null) {
                                leftPeriod4 = roomTitle7.getLeftPeriod();
                            } else {
                                leftPeriod4 = null;
                            }
                            sb2.append(leftPeriod4);
                            text2 = StringBuilderCache.release(sb2);
                        }
                        Intrinsics.checkNotNullParameter(text2, "text");
                        baseTitleViewModel6.b.setValue(text2);
                    }
                } else if (room != null && (((roomPlatformComponentsData = room.roomPlatformComponentsData) != null && (roomTitle5 = roomPlatformComponentsData.getRoomTitle()) != null && roomTitle5.getLeftTag() == RoomTitle.RoomTitleTag.RoomTitleTagVSLive.getType()) || ((roomPlatformComponentsData2 = room.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData2.getRoomTitle()) != null && roomTitle.getLeftTag() == RoomTitle.RoomTitleTag.RoomTitleTagVSPremiere.getType()))) {
                    RoomPlatformComponentsData roomPlatformComponentsData10 = room.roomPlatformComponentsData;
                    if (roomPlatformComponentsData10 != null && (roomTitle4 = roomPlatformComponentsData10.getRoomTitle()) != null && roomTitle4.getLeftTag() == RoomTitle.RoomTitleTag.RoomTitleTagVSLive.getType()) {
                        str = "直播";
                    } else if (dataCenter != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                        if (new SSettingKey<Boolean>() { // from class: X.06dE
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue() && (baseTitleViewModel = this.LIZ) != null) {
                            baseTitleViewModel.c.setValue(Boolean.FALSE);
                        }
                        str = "首播";
                    } else {
                        BaseTitleViewModel baseTitleViewModel7 = this.LIZ;
                        if (baseTitleViewModel7 != null) {
                            baseTitleViewModel7.c.setValue(Boolean.TRUE);
                        }
                        str = "";
                    }
                    if (new SSettingKey<Boolean>() { // from class: X.06dE
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue() && (baseTitleViewModel2 = this.LIZ) != null && (nextLiveData = baseTitleViewModel2.c) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
                        str3 = "";
                    }
                    BaseTitleViewModel baseTitleViewModel8 = this.LIZ;
                    if (baseTitleViewModel8 != null) {
                        if (room != null && (roomPlatformComponentsData4 = room.roomPlatformComponentsData) != null && (roomTitle3 = roomPlatformComponentsData4.getRoomTitle()) != null) {
                            leftPeriod = roomTitle3.getLeftPeriod();
                        } else {
                            leftPeriod = null;
                        }
                        if (TextUtils.isEmpty(leftPeriod)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append(str3);
                            text = StringBuilderCache.release(sb3);
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(str);
                            sb4.append(str3);
                            if (room != null && (roomPlatformComponentsData3 = room.roomPlatformComponentsData) != null && (roomTitle2 = roomPlatformComponentsData3.getRoomTitle()) != null) {
                                leftPeriod2 = roomTitle2.getLeftPeriod();
                            } else {
                                leftPeriod2 = null;
                            }
                            sb4.append(leftPeriod2);
                            text = StringBuilderCache.release(sb4);
                        }
                        Intrinsics.checkNotNullParameter(text, "text");
                        baseTitleViewModel8.b.setValue(text);
                    }
                }
                if (dataCenter != null && (interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI()) != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI.LJIILLIIL(dataCenter)) != null && vSCameraInfoLJIILLIIL.cameraType == VSCameraType.CAMERA_TYPE_MATCH.getValue()) {
                    InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
                    if (interfaceC1876707GoLJIIJJI2 == null || (vSCameraInfoLJIILLIIL2 = interfaceC1876707GoLJIIJJI2.LJIILLIIL(dataCenter)) == null || (text3 = vSCameraInfoLJIILLIIL2.getTitle()) == null) {
                        if (room != null && (episodeExtraInfo = room.episodeExtra) != null) {
                            str2 = episodeExtraInfo.title;
                        }
                        text3 = String.valueOf(str2);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("currentTitle is ");
                        sb5.append(text3);
                        sb5.append(" current cameratype is CAMERA_TYPE_MATCH");
                        ALogger.d("Title", StringBuilderCache.release(sb5));
                    }
                } else {
                    if (room != null && (roomPlatformComponentsData5 = room.roomPlatformComponentsData) != null && (roomTitle6 = roomPlatformComponentsData5.getRoomTitle()) != null && (title = roomTitle6.getTitle()) != null) {
                        text3 = title;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("currentTitle is ");
                    sb6.append(text3);
                    sb6.append(" current cameratype is not CAMERA_TYPE_MATCH");
                    ALogger.d("Title", StringBuilderCache.release(sb6));
                }
                BaseTitleViewModel baseTitleViewModel9 = this.LIZ;
                if (baseTitleViewModel9 != null) {
                    Intrinsics.checkNotNullParameter(text3, "text");
                    baseTitleViewModel9.a.setValue(text3);
                }
            }
        };
    }

    public final boolean LJJJLIIL() {
        if (this.E && isScreenPortrait()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C06EV.class, C1559205wp.class});
    }

    public final String LJJJJZI() {
        ViewModel viewModel = this.p;
        if (viewModel != null && (viewModel instanceof BaseTitleViewModel)) {
            Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type com.bytedance.android.live.componentsmarket.impl.components.title.model.BaseTitleViewModel");
            String value = ((BaseTitleViewModel) viewModel).a.getValue();
            if (value != null) {
                return value;
            }
        }
        return "";
    }

    @Override // X.C06KT, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtWl1;
        Observable<Long> observableOnValueChanged;
        super.LJJIJLIJ();
        Disposable disposableSubscribe = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtWl1 = roomContextLIZLLL.wl1()) != null && (observableOnValueChanged = interfaceC1162204ZtWl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 60), 31));
        }
        this.A = disposableSubscribe;
        ConstraintLayout constraintLayout = this.f5741t;
        if (constraintLayout != null) {
            constraintLayout.setPadding(0, 0, 0, 0);
        }
    }

    @Override // X.C06KT
    public final void LJJJIL() {
        View view;
        final ILiveSdkProjectModeService iLiveSdkProjectModeService = (ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class);
        if (iLiveSdkProjectModeService != null && iLiveSdkProjectModeService.isPerfToolsDebug() && (view = this.y) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.06NO
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, C06NO.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(C06NO c06no, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c06no.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.com47.im.com7.tit1.TitleTetris$bindAction$1$1", "com_bytedance_android_live_componentsmarket_impl_components_title_TitleTetris$bindAction$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Context context = c06no.a.LJJIJIIJI().LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    iLiveSdkProjectModeService.initAndShowPerfTools((Activity) context);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        View view2 = this.y;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 310));
        }
        View view3 = this.v;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 311));
        }
        ArrayList<InterfaceC1693106dK> arrayList = C1690206cr.LIZIZ;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        super.LJJJIL();
    }

    @Override // X.C06KT
    public final void LJJJJL() {
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null) {
            dataCenter.observe("data_is_hiding_landscape_buttons", this);
        }
        if (C1692406dD.LIZ.getValue().booleanValue()) {
            DataCenter dataCenter2 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
            if (dataCenter2 != null) {
                dataCenter2.observe("data_room_title", this);
            }
            DataCenter dataCenter3 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
            if (dataCenter3 != null) {
                dataCenter3.observe("data_room_short_title", this);
            }
        }
    }

    @Override // X.C06KT, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        InterfaceC1702406ep<RoomTimer> interfaceC1702406epHm1;
        RoomTimer value;
        Disposable disposable;
        IMarqueeView iMarqueeView = this.z;
        if (iMarqueeView != null) {
            iMarqueeView.cancelAnimation();
        }
        Disposable disposable2 = this.C;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.C) != null) {
            disposable.dispose();
        }
        RoomContext roomContextLIZIZ = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1702406epHm1 = roomContextLIZIZ.Hm1()) != null && (value = interfaceC1702406epHm1.getValue()) != null) {
            value.removeListener(this.F);
        }
        Disposable disposable3 = this.A;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        super.onDestroy();
    }

    @Override // X.InterfaceC1693106dK
    public final void onHide() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        MiddlewareBaseLayerContext middlewareBaseLayerContext;
        DataCenter dataCenter;
        if (isScreenPortrait() && (middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI()) != null && (dataCenter = middlewareBaseLayerContext.getDataCenter()) != null) {
            dataCenter.lambda$put$1("data_media_introduction_showing", Boolean.FALSE);
        }
        View view = this.v;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(0.0f)) != null && (duration = viewPropertyAnimatorRotation.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new DecelerateInterpolator())) != null) {
            interpolator.start();
        }
        if (LiveAccessibilityHelper.LJIIIZ(LJJIJIIJI().LIZ)) {
            LiveAccessibilityHelper.LJIILL(LJJIJIIJI().LIZ, "已收起");
        }
        LJJL(null);
    }

    @Override // X.InterfaceC1693106dK
    public final void onShow() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        MiddlewareBaseLayerContext middlewareBaseLayerContext;
        DataCenter dataCenter;
        if (isScreenPortrait() && (middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI()) != null && (dataCenter = middlewareBaseLayerContext.getDataCenter()) != null) {
            dataCenter.lambda$put$1("data_media_introduction_showing", Boolean.TRUE);
        }
        View view = this.v;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(180.0f)) != null && (duration = viewPropertyAnimatorRotation.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new DecelerateInterpolator())) != null) {
            interpolator.start();
        }
        if (LiveAccessibilityHelper.LJIIIZ(LJJIJIIJI().LIZ)) {
            LiveAccessibilityHelper.LJIILL(LJJIJIIJI().LIZ, "已展开");
        }
        LJJL(null);
    }

    @Override // X.C06KT
    public final void LJJJJLI() {
        C06XK c06xkProvideVSPlayerViewControlService;
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id.xgi);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id.xh6);
        this.f5741t = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id._0p8_res_0x7f0aadf0);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id.tv_title);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id.tv_desc);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id.z4u);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id.vx1);
        this.z = (IMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id.qjb);
        this.B = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJJJI(), R.id.nc__res_0x7f0a59fd);
        super.LJJJJLI();
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
            c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, LJJJJI(), this, PlayerViewControl.KEY.LandscapeRoomTitle, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.TOP, true, false, false);
        }
    }

    public final void LJJJLL() {
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomTitle roomTitle;
        String introduction;
        ViewGroup viewGroup;
        Integer numValueOf;
        ViewGroup viewGroupV;
        ViewGroup viewGroupV2;
        ViewGroup viewGroupV3;
        ViewGroup viewGroupV4;
        ViewGroup viewGroup2;
        Integer numValueOf2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroupLLLZLZ;
        ViewGroup viewGroupLLLZLZ2;
        ViewGroup viewGroupLLLZLZ3;
        ViewGroup viewGroup3;
        Integer numValueOf3;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup viewGroupLLZZJLIL;
        ViewGroup viewGroupLLZZJLIL2;
        Room room = this.q;
        if (room != null && (roomPlatformComponentsData = room.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData.getRoomTitle()) != null && (introduction = roomTitle.getIntroduction()) != null && introduction.length() != 0 && isScreenPortrait()) {
            ConstraintLayout constraintLayout = this.f5741t;
            Intrinsics.checkNotNull(constraintLayout);
            int width = constraintLayout.getWidth();
            C1690206cr.LIZJ = constraintLayout;
            C1690206cr.LIZLLL = width;
            InterfaceC1691406d3 interfaceC1691406d3 = C1690206cr.LIZ;
            if (interfaceC1691406d3 != null && interfaceC1691406d3.isShowing()) {
                C1690206cr.LIZ();
                return;
            }
            if (C1690206cr.LIZ == null || C1690206cr.LIZJ == null || C1690206cr.LJII == null || C1690206cr.LJIIJJI == null || !(!r1.isShowing())) {
                return;
            }
            View view = C1690206cr.LJII;
            ViewGroup.LayoutParams layoutParams3 = null;
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup3 = (ViewGroup) parent;
                } else {
                    viewGroup3 = null;
                }
                C1690206cr.LJIIIZ = viewGroup3;
                if (viewGroup3 != null) {
                    numValueOf3 = Integer.valueOf(viewGroup3.indexOfChild(C1690206cr.LJII));
                } else {
                    numValueOf3 = null;
                }
                C1690206cr.LJIIIIZZ = numValueOf3;
                View view2 = C1690206cr.LJII;
                if (view2 != null) {
                    layoutParams2 = view2.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                C1690206cr.LJIIJ = layoutParams2;
                ViewGroup viewGroup4 = C1690206cr.LJIIIZ;
                if (viewGroup4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, C1690206cr.LJII);
                }
                InterfaceC1691406d3 interfaceC1691406d32 = C1690206cr.LIZ;
                if (interfaceC1691406d32 != null && (viewGroupLLZZJLIL2 = interfaceC1691406d32.LLZZJLIL()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLLZZJLIL2);
                }
                InterfaceC1691406d3 interfaceC1691406d33 = C1690206cr.LIZ;
                if (interfaceC1691406d33 != null && (viewGroupLLZZJLIL = interfaceC1691406d33.LLZZJLIL()) != null) {
                    viewGroupLLZZJLIL.addView(C1690206cr.LJII);
                }
            }
            View view3 = C1690206cr.LJIIJJI;
            if (view3 != null) {
                ViewParent parent2 = view3.getParent();
                if (parent2 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) parent2;
                } else {
                    viewGroup2 = null;
                }
                C1690206cr.LJIILIIL = viewGroup2;
                if (viewGroup2 != null) {
                    numValueOf2 = Integer.valueOf(viewGroup2.indexOfChild(C1690206cr.LJIIJJI));
                } else {
                    numValueOf2 = null;
                }
                C1690206cr.LJIIL = numValueOf2;
                View view4 = C1690206cr.LJIIJJI;
                if (view4 != null) {
                    layoutParams = view4.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                C1690206cr.LJIILJJIL = layoutParams;
                ViewGroup viewGroup5 = C1690206cr.LJIILIIL;
                if (viewGroup5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup5, C1690206cr.LJIIJJI);
                }
                InterfaceC1691406d3 interfaceC1691406d34 = C1690206cr.LIZ;
                if (interfaceC1691406d34 != null && (viewGroupLLLZLZ3 = interfaceC1691406d34.LLLZLZ()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLLLZLZ3);
                }
                InterfaceC1691406d3 interfaceC1691406d35 = C1690206cr.LIZ;
                if (interfaceC1691406d35 != null && (viewGroupLLLZLZ2 = interfaceC1691406d35.LLLZLZ()) != null) {
                    viewGroupLLLZLZ2.addView(C1690206cr.LJIIJJI);
                }
                InterfaceC1691406d3 interfaceC1691406d36 = C1690206cr.LIZ;
                if (interfaceC1691406d36 != null && (viewGroupLLLZLZ = interfaceC1691406d36.LLLZLZ()) != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroupLLLZLZ);
                }
            }
            View view5 = C1690206cr.LIZJ;
            if (view5 != null) {
                ViewParent parent3 = view5.getParent();
                if (parent3 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent3;
                } else {
                    viewGroup = null;
                }
                C1690206cr.LJFF = viewGroup;
                if (viewGroup != null) {
                    numValueOf = Integer.valueOf(viewGroup.indexOfChild(C1690206cr.LIZJ));
                } else {
                    numValueOf = null;
                }
                C1690206cr.LJ = numValueOf;
                View view6 = C1690206cr.LIZJ;
                if (view6 != null) {
                    layoutParams3 = view6.getLayoutParams();
                }
                C1690206cr.LJI = layoutParams3;
                ViewGroup viewGroup6 = C1690206cr.LJFF;
                if (viewGroup6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup6, C1690206cr.LIZJ);
                }
                ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(C1690206cr.LIZLLL, C1621630sBy.LIZJ(52.0f));
                InterfaceC1691406d3 interfaceC1691406d37 = C1690206cr.LIZ;
                if (interfaceC1691406d37 != null && (viewGroupV4 = interfaceC1691406d37.v()) != null) {
                    LayoutParamExtensionsKt.LJIIIZ(viewGroupV4, 16);
                }
                InterfaceC1691406d3 interfaceC1691406d38 = C1690206cr.LIZ;
                if (interfaceC1691406d38 != null && (viewGroupV3 = interfaceC1691406d38.v()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupV3, layoutParams4);
                }
                InterfaceC1691406d3 interfaceC1691406d39 = C1690206cr.LIZ;
                if (interfaceC1691406d39 != null && (viewGroupV2 = interfaceC1691406d39.v()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupV2);
                }
                InterfaceC1691406d3 interfaceC1691406d310 = C1690206cr.LIZ;
                if (interfaceC1691406d310 != null && (viewGroupV = interfaceC1691406d310.v()) != null) {
                    viewGroupV.addView(C1690206cr.LIZJ);
                }
            }
            InterfaceC1691406d3 interfaceC1691406d311 = C1690206cr.LIZ;
            if (interfaceC1691406d311 != null) {
                interfaceC1691406d311.LLJJJJ();
            }
            Iterator<InterfaceC1693106dK> it = C1690206cr.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().onShow();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x023e  */
    @Override // X.C06KT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ() {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.componentsmarket.impl.components.title.TitleTetris.LJJJJ():void");
    }

    @Override // X.C06KT, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.C06KT, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return super.LJJIIZ(inflater);
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C1618306Fe.LJII((C1567205y7) LJJIJIIJI());
    }

    @Override // X.C06KT
    public final ConstraintLayout LJJJJJ(C1699506eM inflater) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (isScreenPortrait()) {
            i = R.layout.__res_0x7f0d41a6;
        } else {
            i = R.layout.__res_0x7f0d41a4;
        }
        View viewLIZJ = inflater.LIZJ(i);
        Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return (ConstraintLayout) viewLIZJ;
    }

    @Override // X.C06KT, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJJJZ(this, view);
        } else {
            OperateMonitor.onClick(view, TitleTetris.class.getName());
            LJJJJZ(this, view);
        }
    }

    @Override // X.C06KT
    public final ViewModel LJJJJIZL(FragmentActivity cxt) {
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        BaseTitleViewModel.ComponentsType componentsType = BaseTitleViewModel.ComponentsType.IS_VS;
        Intrinsics.checkNotNullParameter(componentsType, "componentsType");
        int i = C1690806cx.LIZ[componentsType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return ViewModelProviders.of(cxt).get(C1692806dH.class);
            }
            throw new NoWhenBranchMatchedException();
        }
        return ViewModelProviders.of(cxt).get(C1692706dG.class);
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1559205wp) {
            int i2 = ((C1559205wp) event).LIZ;
            View view = this.y;
            if (view != null) {
                view.setTranslationY(i2);
            }
            View view2 = this.v;
            if (view2 != null) {
                view2.setTranslationY(i2);
                return;
            }
            return;
        }
        if (!(event instanceof C06EV)) {
            return;
        }
        if (((C06EV) event).LIZ) {
            i = 4;
        } else {
            i = 0;
        }
        View view3 = this.y;
        if (view3 != null) {
            view3.setVisibility(i);
        }
        View view4 = this.v;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(i);
    }

    public final void LJJJLZIJ(final boolean z) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.D;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.D) != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = null;
        if (z) {
            ConstraintLayout constraintLayout = this.f5741t;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f5741t, "alpha", 0.0f, 1.0f);
            }
        } else {
            ConstraintLayout constraintLayout2 = this.f5741t;
            if (constraintLayout2 != null) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout2, "alpha", 1.0f, 0.0f);
            }
        }
        this.D = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
        }
        ObjectAnimator objectAnimator3 = this.D;
        if (objectAnimator3 != null) {
            objectAnimator3.removeAllListeners();
        }
        ObjectAnimator objectAnimator4 = this.D;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
        ObjectAnimator objectAnimator5 = this.D;
        if (objectAnimator5 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator5, new AnimatorListenerAdapter() { // from class: X.06cy
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    ConstraintLayout constraintLayout3;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    if (!z && (constraintLayout3 = this.f5741t) != null) {
                        constraintLayout3.setVisibility(8);
                    }
                    TitleTetris titleTetris = this;
                    boolean z2 = z;
                    ConstraintLayout constraintLayout4 = titleTetris.f5741t;
                    if (constraintLayout4 != null) {
                        float alpha = constraintLayout4.getAlpha();
                        float f = 1.0f;
                        if (z2) {
                            if (alpha == 1.0f) {
                                return;
                            }
                        } else if (alpha == 0.0f) {
                            return;
                        } else {
                            f = 0.0f;
                        }
                        constraintLayout4.setAlpha(f);
                    }
                }
            });
        }
    }

    public final void LJJL(String str) {
        boolean zAreEqual;
        String string;
        String str2;
        String str3;
        View a11yDescView;
        CharSequence text;
        DataCenter dataCenter;
        if (isScreenPortrait()) {
            MiddlewareBaseLayerContext middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI();
            if (middlewareBaseLayerContext != null && (dataCenter = middlewareBaseLayerContext.getDataCenter()) != null) {
                zAreEqual = Intrinsics.areEqual(dataCenter.get("data_media_introduction_showing", (String) Boolean.FALSE), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            TextView textView = this.x;
            StringBuilder sb = StringBuilderCache.get();
            TextView textView2 = this.x;
            String content = null;
            if (textView2 != null && (text = textView2.getText()) != null) {
                string = text.toString();
            } else {
                string = null;
            }
            ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
            if (utils.isNotNullOrEmpty(str)) {
                str2 = str;
            } else {
                str2 = null;
            }
            String str4 = "";
            if (str2 == null) {
                if (string == null) {
                    string = "";
                }
                str2 = string;
            }
            sb.append(str2);
            sb.append(' ');
            String str5 = "收起";
            if (zAreEqual) {
                str3 = "收起";
            } else {
                str3 = "展开";
            }
            sb.append(str3);
            sb.append(", 按钮");
            LiveAccessibilityHelper.LIZ(textView, StringBuilderCache.release(sb));
            IMarqueeView iMarqueeView = this.z;
            if (iMarqueeView != null) {
                a11yDescView = iMarqueeView.getA11yDescView();
            } else {
                a11yDescView = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            IMarqueeView iMarqueeView2 = this.z;
            if (iMarqueeView2 != null) {
                content = iMarqueeView2.getContent();
            }
            if (!utils.isNotNullOrEmpty(str) || str == null) {
                if (content != null) {
                    str4 = content;
                }
                str = str4;
            }
            sb2.append(str);
            sb2.append(' ');
            if (!zAreEqual) {
                str5 = "展开";
            }
            sb2.append(str5);
            sb2.append(", 按钮");
            LiveAccessibilityHelper.LIZ(a11yDescView, StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C06KT
    /* renamed from: LJJJJLL */
    public final void onChanged(KVData kVData) {
        String str;
        Room room;
        EpisodeExtraInfo episodeExtraInfo;
        Room room2;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomTitle roomTitle;
        View view;
        Boolean bool;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != 956730793) {
                if (iHashCode != 1511434086) {
                    if (iHashCode == 1883240861 && key.equals("data_is_hiding_landscape_buttons")) {
                        Object data = kVData.getData();
                        if ((data instanceof Boolean) && (bool = (Boolean) data) != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            if (this.E && !isScreenPortrait()) {
                                IMarqueeView iMarqueeView = this.z;
                                if (iMarqueeView != null) {
                                    iMarqueeView.cancelAnimation();
                                }
                                IMarqueeView iMarqueeView2 = this.z;
                                if (iMarqueeView2 != null) {
                                    iMarqueeView2.scrollToOrigin();
                                }
                                if (!zBooleanValue) {
                                    TimonTransmit.android_view_View_postDelayed(LJJJJI(), new Runnable() { // from class: X.06d4
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final TitleTetris titleTetris = this.a;
                                            IMarqueeView iMarqueeView3 = titleTetris.z;
                                            if (iMarqueeView3 != null) {
                                                iMarqueeView3.startMarqueeIfNeed(new IMarqueeView.MarqueeCallback() { // from class: X.06d5
                                                    @Override // com.bytedance.android.livesdk.common.IMarqueeView.MarqueeCallback
                                                    public final void onStart() {
                                                        IMarqueeView iMarqueeView4 = titleTetris.z;
                                                        if (iMarqueeView4 != null) {
                                                            iMarqueeView4.textNeedLeftEdge(true);
                                                        }
                                                    }

                                                    @Override // com.bytedance.android.livesdk.common.IMarqueeView.MarqueeCallback
                                                    public final void onEnd() {
                                                        IMarqueeView iMarqueeView4 = titleTetris.z;
                                                        if (iMarqueeView4 != null) {
                                                            iMarqueeView4.cancelAnimation();
                                                        }
                                                        TitleTetris titleTetris2 = titleTetris;
                                                        IMarqueeView iMarqueeView5 = titleTetris2.z;
                                                        if (iMarqueeView5 != null) {
                                                            iMarqueeView5.setTextWithFadingMode(titleTetris2.LJJJJZI());
                                                        }
                                                    }
                                                });
                                            }
                                        }
                                    }, 800L);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!key.equals("data_room_short_title")) {
                    return;
                }
                if (LJJJLIIL()) {
                    Object obj = this.z;
                    if ((obj instanceof FrameLayout) && (view = (View) obj) != null) {
                        LayoutParamExtensionsKt.LJIIL(view, C1621630sBy.LIZJ(0.0f));
                    }
                } else {
                    TextView textView = this.x;
                    if (textView != null) {
                        LayoutParamExtensionsKt.LJIIL(textView, C1621630sBy.LIZJ(8.0f));
                    }
                }
                C06KU c06ku = this.r;
                if (c06ku == null) {
                    return;
                }
                c06ku.LIZJ();
                return;
            }
            if (!key.equals("data_room_title")) {
                return;
            }
            Object data2 = kVData.getData();
            if (!(data2 instanceof String) || (str = (String) data2) == null || Intrinsics.areEqual(str, "")) {
                return;
            }
            if (C1692406dD.LIZ.getValue().booleanValue()) {
                DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
                if (dataCenter != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null && (roomPlatformComponentsData = room2.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData.getRoomTitle()) != null) {
                    roomTitle.setTitle(str);
                }
                ViewModel viewModel = this.p;
                Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type com.bytedance.android.live.componentsmarket.impl.components.title.model.BaseTitleViewModel");
                BaseTitleViewModel baseTitleViewModel = (BaseTitleViewModel) viewModel;
                baseTitleViewModel.getClass();
                baseTitleViewModel.a.setValue(str);
            }
            if (LJJJLIIL()) {
                DataCenter dataCenter2 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
                if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null && (episodeExtraInfo = room.episodeExtra) != null) {
                    episodeExtraInfo.title = str;
                }
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
                if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LJIIJJI(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) {
                    return;
                } else {
                    LJJJZ(false);
                }
            }
            if (LJJJLIIL()) {
                if (this.E) {
                    IMarqueeView iMarqueeView3 = this.z;
                    if (iMarqueeView3 == null) {
                        return;
                    }
                    iMarqueeView3.setTextWithFadingMode(str);
                    return;
                }
                IMarqueeView iMarqueeView4 = this.z;
                if (iMarqueeView4 == null) {
                    return;
                }
                iMarqueeView4.setTextWithEllipsis(str);
                return;
            }
            TextView textView2 = this.x;
            if (textView2 != null) {
                textView2.setEllipsize(TextUtils.TruncateAt.END);
            }
            TextView textView3 = this.x;
            if (textView3 == null) {
                return;
            }
            textView3.setText(str);
        }
    }

    public final void LJJJZ(boolean z) {
        String strLJJJJZI;
        View view;
        View view2;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomTitle roomTitle;
        String title;
        RoomPlatformComponentsData roomPlatformComponentsData2;
        RoomTitle roomTitle2;
        String title2;
        VSCameraInfo vSCameraInfoLJIILLIIL;
        VSCameraInfo vSCameraInfoLJIILLIIL2;
        if (z) {
            strLJJJJZI = "";
            if (((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter() != null) {
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
                if (interfaceC1876707GoLJIIJJI != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null && vSCameraInfoLJIILLIIL.cameraType == VSCameraType.CAMERA_TYPE_MATCH.getValue()) {
                    InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
                    if (interfaceC1876707GoLJIIJJI2 == null || (vSCameraInfoLJIILLIIL2 = interfaceC1876707GoLJIIJJI2.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) == null || (strLJJJJZI = vSCameraInfoLJIILLIIL2.getTitle()) == null) {
                        strLJJJJZI = LJJJJZI();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("currentVsTitle is ");
                        sb.append(strLJJJJZI);
                        sb.append(" current cameratype is CAMERA_TYPE_MATCH");
                        ALogger.d("VSMediaMergeTitle", StringBuilderCache.release(sb));
                    }
                } else {
                    Room room = this.q;
                    if (room != null && (roomPlatformComponentsData2 = room.roomPlatformComponentsData) != null && (roomTitle2 = roomPlatformComponentsData2.getRoomTitle()) != null && (title2 = roomTitle2.getTitle()) != null) {
                        strLJJJJZI = title2;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("currentVsTitle is ");
                    sb2.append(strLJJJJZI);
                    sb2.append(" current cameratype is not CAMERA_TYPE_MATCH");
                    ALogger.d("VSMediaMergeTitle", StringBuilderCache.release(sb2));
                }
            } else {
                Room room2 = this.q;
                if (room2 != null && (roomPlatformComponentsData = room2.roomPlatformComponentsData) != null && (roomTitle = roomPlatformComponentsData.getRoomTitle()) != null && (title = roomTitle.getTitle()) != null) {
                    strLJJJJZI = title;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("currentVsTitle is ");
                sb3.append(strLJJJJZI);
                sb3.append(" current cameratype is not CAMERA_TYPE_MATCH");
                ALogger.d("VSMediaMergeTitle", StringBuilderCache.release(sb3));
            }
        } else {
            strLJJJJZI = LJJJJZI();
        }
        IMarqueeView iMarqueeView = this.z;
        String originText = null;
        if (iMarqueeView != null) {
            originText = iMarqueeView.getOriginText();
        }
        if (strLJJJJZI.equals(originText)) {
            return;
        }
        IMarqueeView iMarqueeView2 = this.z;
        if (iMarqueeView2 != null) {
            iMarqueeView2.cancelAnimation();
        }
        if (LJJJLIIL()) {
            Object obj = this.z;
            if ((obj instanceof FrameLayout) && (view2 = (View) obj) != null) {
                view2.setAlpha(1.0f);
            }
            Object obj2 = this.z;
            if ((obj2 instanceof FrameLayout) && (view = (View) obj2) != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.z, "alpha", 1.0f, 0.0f).setDuration(200L);
            AnimatorUtilsKt.doOnComplete(duration, new ALambdaS129S1100000_3(this, strLJJJJZI, 3));
            duration.start();
        } else {
            TextView textView = this.x;
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            TextView textView2 = this.x;
            if (textView2 != null) {
                textView2.setText(strLJJJJZI);
            }
        }
        LJJL(strLJJJJZI);
    }

    public static void LJJJJZ(TitleTetris titleTetris, View view) {
        String simpleName;
        titleTetris.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(titleTetris.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.com47.im.com7.tit1.TitleTetris", "com_bytedance_android_live_componentsmarket_impl_components_title_TitleTetris_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
