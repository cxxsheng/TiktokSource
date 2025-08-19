package X;

import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821670xOc implements InterfaceC1821500xOL {
    public final FrameLayout a;
    public final List<C1821510xOM> b;
    public final XrRoomInfo c;
    public FeedShareMemberInfoDisplayView d;
    public VideoWindowPreviewConfig$VideoWindowPreviewRegion e;
    public boolean f;
    public C1821850xOu g;
    public Function0<Unit> h;
    public volatile boolean i;
    public HandlerC791130Utw j;

    @Override // X.InterfaceC1821500xOL
    public final IAvCallViewController$AvCallPreviewStyle LJI() {
        return null;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIIIZZ(ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p) {
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIJ(boolean z) {
    }

    static {
        new Object() { // from class: X.0xFM
        };
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJFF(C1821660xOb c1821660xOb) {
        C1821850xOu c1821850xOu = this.g;
        if (c1821850xOu != null) {
            c1821850xOu.LJIIJJI = c1821660xOb;
        }
    }

    public final boolean LIZLLL(C1821510xOM member) {
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        ItemSharingParam itemSharingParam;
        Intrinsics.checkNotNullParameter(member, "member");
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            Long sharing_user = itemSharingParam.getSharing_user();
            long j = member.LIZ;
            if (sharing_user != null && sharing_user.longValue() == j) {
                return true;
            }
        }
        XrRoomInfo xrRoomInfo = this.c;
        if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) != null && xrGameSceneManagerLJIJJLI.LJIIJJI(member.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZ(long j, CameraState status) {
        C1821510xOM currentModel;
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView;
        Intrinsics.checkNotNullParameter(status, "status");
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2 = this.d;
        if (feedShareMemberInfoDisplayView2 != null && (currentModel = feedShareMemberInfoDisplayView2.getCurrentModel()) != null && j == currentModel.LIZ && (feedShareMemberInfoDisplayView = this.d) != null) {
            feedShareMemberInfoDisplayView.LJIILL(status);
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZJ(int i, long j) {
        Long lValueOf;
        C1821510xOM currentModel;
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView;
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2;
        boolean z;
        ItemSharingParam itemSharingParam;
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null && (itemSharingParam = xrFeedShareLocalInfo.LIZ) != null) {
            lValueOf = itemSharingParam.getSharing_user();
        } else {
            lValueOf = null;
        }
        if (i > 0) {
            lValueOf = Long.valueOf(j);
        }
        if (this.i) {
            this.i = false;
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canChangeAvatar targetUser = ");
            sb.append(lValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] AbsorbWindowDelegate", StringBuilderCache.release(sb), 1);
            for (C1821510xOM c1821510xOM : this.b) {
                long j2 = c1821510xOM.LIZ;
                if (lValueOf != null && j2 == lValueOf.longValue() && (feedShareMemberInfoDisplayView2 = this.d) != null) {
                    if (c1821510xOM.LJFF == CameraState.CLOSE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    feedShareMemberInfoDisplayView2.LJIIZILJ(c1821510xOM, z);
                }
            }
            HandlerC791130Utw handlerC791130Utw = this.j;
            if (handlerC791130Utw != null) {
                QmiHandler.removeMessages2(handlerC791130Utw, 1002);
            }
            HandlerC791130Utw handlerC791130Utw2 = this.j;
            if (handlerC791130Utw2 != null) {
                handlerC791130Utw2.sendEmptyMessageDelayed(1002, PageSessionHandleDelay.DEFAULT);
            }
        }
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView3 = this.d;
        if (feedShareMemberInfoDisplayView3 != null && (currentModel = feedShareMemberInfoDisplayView3.getCurrentModel()) != null && j == currentModel.LIZ && (feedShareMemberInfoDisplayView = this.d) != null) {
            feedShareMemberInfoDisplayView.LJIILJJIL(i);
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIIZ(List<C1821510xOM> memberList, Function0<Unit> initEnd) {
        C1821850xOu c1821850xOu;
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView;
        boolean z;
        float x;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(initEnd, "initEnd");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDisplayLayout, width = ");
        sb.append(this.a.getWidth());
        sb.append(", height = ");
        sb.append(this.a.getHeight());
        sb.append(", memberList: ");
        sb.append(memberList.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] AbsorbWindowDelegate", StringBuilderCache.release(sb), 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("layoutDisplayContainer, memberList.size = ");
        sb2.append(memberList.size());
        sb2.append(", absorbWindowView = ");
        sb2.append(this.d);
        sb2.append(", absorbWindowDetectListener = ");
        sb2.append(this.g);
        sb2.append(" lastRegion = ");
        sb2.append(this.e);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] AbsorbWindowDelegate", StringBuilderCache.release(sb2), 1);
        if (!this.f) {
            for (C1821510xOM c1821510xOM : memberList) {
                if (LIZLLL(c1821510xOM)) {
                    FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2 = this.d;
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("addViewToContainer, multiCallerModel ");
                    sb3.append(c1821510xOM);
                    sb3.append(", isMemberShowTop = ");
                    sb3.append(LIZLLL(c1821510xOM));
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] AbsorbWindowDelegate", StringBuilderCache.release(sb3), 1);
                    if (feedShareMemberInfoDisplayView2 != null) {
                        C1822360xPj.LJFF(feedShareMemberInfoDisplayView2);
                        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView3 = this.d;
                        Intrinsics.checkNotNull(feedShareMemberInfoDisplayView3, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewGroup.LayoutParams layoutParams = feedShareMemberInfoDisplayView3.getLayoutParams();
                        layoutParams.width = C1814110xCQ.LIZJ(64);
                        layoutParams.height = C1814110xCQ.LIZJ(64);
                        feedShareMemberInfoDisplayView2.setCornerRadius(C1814110xCQ.LIZIZ(6));
                        if (c1821510xOM.LJFF == CameraState.CLOSE) {
                            z = true;
                        } else {
                            z = false;
                        }
                        feedShareMemberInfoDisplayView2.LJIIZILJ(c1821510xOM, z);
                        C1822360xPj.LJI(feedShareMemberInfoDisplayView2);
                        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView4 = this.d;
                        float y = 0.0f;
                        if (feedShareMemberInfoDisplayView4 != null) {
                            x = feedShareMemberInfoDisplayView4.getX();
                        } else {
                            x = 0.0f;
                        }
                        feedShareMemberInfoDisplayView2.setX(x);
                        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView5 = this.d;
                        if (feedShareMemberInfoDisplayView5 != null) {
                            y = feedShareMemberInfoDisplayView5.getY();
                        }
                        feedShareMemberInfoDisplayView2.setY(y);
                        this.d = feedShareMemberInfoDisplayView2;
                    }
                }
            }
        }
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView6 = this.d;
        if (feedShareMemberInfoDisplayView6 != null) {
            this.g = new C1821850xOu(feedShareMemberInfoDisplayView6);
        }
        final Function0<Unit> function0 = this.h;
        if (function0 != null && (feedShareMemberInfoDisplayView = this.d) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedShareMemberInfoDisplayView, new View.OnClickListener() { // from class: X.04k4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1225304k4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1225304k4 viewOnClickListenerC1225304k4, View view) {
                    String simpleName;
                    function0.invoke();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(System.currentTimeMillis());
                            sb4.append(",2,");
                            sb4.append(viewOnClickListenerC1225304k4.toString());
                            sb4.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb4.append(simpleName);
                            sb4.append(',');
                            sb4.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb4.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.AbsorbWindowDelegate$layoutDisplayContainer$3$1", "com_bytedance_android_xr_fusion_view_AbsorbWindowDelegate$layoutDisplayContainer$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView7 = this.d;
        if (feedShareMemberInfoDisplayView7 != null) {
            feedShareMemberInfoDisplayView7.setOnMoveGestureListener(this.g);
        }
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion = this.e;
        if (videoWindowPreviewConfig$VideoWindowPreviewRegion == VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_LEFT) {
            C1821850xOu c1821850xOu2 = this.g;
            if (c1821850xOu2 != null) {
                VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion2 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_ONE;
                Intrinsics.checkNotNullParameter(videoWindowPreviewConfig$VideoWindowPreviewRegion2, "<set-?>");
                c1821850xOu2.LJIIIZ = videoWindowPreviewConfig$VideoWindowPreviewRegion2;
            }
        } else if (videoWindowPreviewConfig$VideoWindowPreviewRegion == VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_RIGHT && (c1821850xOu = this.g) != null) {
            VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion3 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FOUR;
            Intrinsics.checkNotNullParameter(videoWindowPreviewConfig$VideoWindowPreviewRegion3, "<set-?>");
            c1821850xOu.LJIIIZ = videoWindowPreviewConfig$VideoWindowPreviewRegion3;
        }
        initEnd.invoke();
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0Utw
            public final WeakReference<C1821670xOc> r;

            {
                Intrinsics.checkNotNullParameter(this, "absorbWindowDelegate");
                this.r = new WeakReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                C1821670xOc c1821670xOc;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    WeakReference<C1821670xOc> weakReference = this.r;
                    if (weakReference != null && (c1821670xOc = weakReference.get()) != null && msg.what == 1002) {
                        c1821670xOc.i = true;
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AbsorbWindowDelegate_initDisplayLayout_avatarChangeHandler");
        HandlerC791130Utw handlerC791130Utw = (HandlerC791130Utw) transmitHandler;
        this.j = handlerC791130Utw;
        if (handlerC791130Utw != null) {
            handlerC791130Utw.sendEmptyMessageDelayed(1002, PageSessionHandleDelay.DEFAULT);
        }
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView8 = this.d;
        if (feedShareMemberInfoDisplayView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedShareMemberInfoDisplayView8, new View.OnClickListener() { // from class: X.04nE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1244904nE.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1244904nE viewOnClickListenerC1244904nE, View view) {
                    String simpleName;
                    Function0<Unit> function02 = viewOnClickListenerC1244904nE.a.h;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(System.currentTimeMillis());
                            sb4.append(",2,");
                            sb4.append(viewOnClickListenerC1244904nE.toString());
                            sb4.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb4.append(simpleName);
                            sb4.append(',');
                            sb4.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb4.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.AbsorbWindowDelegate$initDisplayLayout$1", "com_bytedance_android_xr_fusion_view_AbsorbWindowDelegate$initDisplayLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZIZ(Integer num, C1821510xOM callerModel, Function0<Unit> animateDoneCallback) {
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMember, callerModel = ");
        sb.append(callerModel);
        sb.append(", memberList: ");
        sb.append(this.b.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] AbsorbWindowDelegate", StringBuilderCache.release(sb), 1);
        animateDoneCallback.invoke();
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIL(long j, Function1 onRemoveView, Function0 animateDoneCallback) {
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        Intrinsics.checkNotNullParameter(onRemoveView, "onRemoveView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMember, imuid = ");
        sb.append(j);
        sb.append(", size = ");
        sb.append(this.b.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] AbsorbWindowDelegate", StringBuilderCache.release(sb), 1);
        animateDoneCallback.invoke();
    }

    public C1821670xOc(Context context, FrameLayout containerView, List<C1821510xOM> memberList, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        this.a = containerView;
        this.b = memberList;
        this.c = xrRoomInfo;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJ(long j, CallerState status, C1828450xZY c1828450xZY, boolean z, boolean z2, Function0<Unit> function0) {
        C1821510xOM currentModel;
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView;
        Intrinsics.checkNotNullParameter(status, "status");
        FeedShareMemberInfoDisplayView feedShareMemberInfoDisplayView2 = this.d;
        if (feedShareMemberInfoDisplayView2 != null && (currentModel = feedShareMemberInfoDisplayView2.getCurrentModel()) != null && j == currentModel.LIZ && (feedShareMemberInfoDisplayView = this.d) != null) {
            feedShareMemberInfoDisplayView.LJIJI(status, c1828450xZY);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
