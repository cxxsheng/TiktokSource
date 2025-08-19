package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IMatchHotMessage;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.NativePSTopViewType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils.HotMsgType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils.MatchLogHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0s3B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616180s3B extends AbstractC1597600rZD<IMatchHotMessage> {
    public final ViewGroup LJIILIIL;
    public final InterfaceC1616170s3A LJIILJJIL;
    public C1616230s3G LJIILL;
    public long LJIILLIIL;
    public boolean LJIIZILJ;

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LIZ(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchConfrontPSTopView onShowFinish. id=");
        sb.append(this.LIZ);
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
        LJIILL(container);
        return CleanStrategy.NONE;
    }

    @Override // X.InterfaceC1597630rZG
    public final void LIZIZ(DiscardReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchConfrontPSTopView onDiscard. id=");
        sb.append(this.LIZ);
        sb.append(" reason=");
        sb.append(reason);
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LJIILL(InterfaceC1597590rZC interfaceC1597590rZC) {
        long jCurrentTimeMillis;
        this.LJIILJJIL.LIZIZ(this);
        if (this.LJIIZILJ) {
            this.LJIILIIL.setPadding(0, C1621630sBy.LIZJ(4.0f), 0, 0);
            Boolean bool = MatchLogHelper.LIZ;
            HotMsgType hotMsgType = HotMsgType.ConfrontMsg;
            DataCenter dataCenter = interfaceC1597590rZC.getDataCenter();
            if (this.LJIILLIIL != 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LJIILLIIL;
                this.LJIILLIIL = 0L;
            } else {
                jCurrentTimeMillis = 0;
            }
            MatchLogHelper.LJ(hotMsgType, dataCenter, false, null, jCurrentTimeMillis);
        }
        C1616230s3G c1616230s3G = this.LJIILL;
        if (c1616230s3G != null) {
            c1616230s3G.LIZJ();
            c1616230s3G.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJIILIIL, c1616230s3G);
            this.LJIILL = null;
        }
        C1587390rIk.LIZ(0);
        C1616140s37.LIZ = null;
        C1616140s37.LIZIZ = null;
        C1616140s37.LIZJ = null;
        C1616140s37.LIZLLL = null;
    }

    @Override // X.InterfaceC1597630rZG
    public final void LJII(final InterfaceC1597590rZC container) {
        IMatchHotMessage iMatchHotMessagePoll;
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchConfrontPSTopView onShow. id=");
        sb.append(this.LIZ);
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
        this.LJIILJJIL.LIZ(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIILIIL);
        C1616230s3G c1616230s3G = this.LJIILL;
        if (c1616230s3G != null) {
            c1616230s3G.LIZJ();
        }
        Context context = this.LJIILIIL.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1616230s3G c1616230s3G2 = new C1616230s3G(context);
        this.LJIILL = c1616230s3G2;
        this.LJIILIIL.addView(c1616230s3G2, 1, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1616230s3G2, new View.OnClickListener() { // from class: X.04ez
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1193804ez.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1193804ez viewOnClickListenerC1193804ez, View view) {
                String simpleName;
                viewOnClickListenerC1193804ez.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC1193804ez.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.mat3.MatchConfrontPSTopView$createConfrontMsgView$1$1", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_match_MatchConfrontPSTopView$createConfrontMsgView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        c1616230s3G2.setManagerCallBack(new InterfaceC1616640s3v() { // from class: X.0s3F
            @Override // X.InterfaceC1616640s3v
            public final void LIZ() {
                this.LIZ.getClass();
                C1616160s39.LIZIZ("ConfrontView img load FAILED, dismissed");
                this.LIZ.LJIILJJIL(container);
            }

            @Override // X.InterfaceC1616640s3v
            public final void onDismiss() {
                this.LIZ.getClass();
                C1616160s39.LIZIZ("ConfrontView dismissed");
                this.LIZ.LJIILJJIL(container);
            }

            @Override // X.InterfaceC1616640s3v
            public final void LIZIZ() {
                FrameLayout.LayoutParams layoutParams;
                Integer numValueOf;
                Integer numValueOf2;
                ViewGroup viewGroupLJIILLIIL;
                int iIntValue;
                Float fLIZLLL;
                Float fLIZLLL2;
                C1616180s3B c1616180s3B = this.LIZ;
                c1616180s3B.LJIIZILJ = true;
                c1616180s3B.LJIILLIIL = System.currentTimeMillis();
                this.LIZ.LJIILIIL.setPadding(0, 0, 0, 0);
                final C1616180s3B c1616180s3B2 = this.LIZ;
                C1616230s3G c1616230s3G3 = c1616180s3B2.LJIILL;
                if (c1616230s3G3 != null) {
                    C1616160s39.LIZIZ("ConfrontView img load success, start anim");
                    ViewGroup.LayoutParams layoutParams2 = c1616230s3G3.getLayoutParams();
                    ViewGroup.LayoutParams layoutParams3 = null;
                    if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                        layoutParams = (FrameLayout.LayoutParams) layoutParams2;
                        if (layoutParams != null) {
                            layoutParams.width = -1;
                            layoutParams.height = -1;
                        }
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1616230s3G3, layoutParams);
                    c1616230s3G3.setVisibility(0);
                    GroupMsgView groupMsgView = c1616230s3G3.c;
                    if (groupMsgView != null && (fLIZLLL2 = groupMsgView.LIZLLL()) != null) {
                        numValueOf = Integer.valueOf((int) fLIZLLL2.floatValue());
                    } else {
                        numValueOf = null;
                    }
                    GroupMsgView groupMsgView2 = c1616230s3G3.b;
                    if (groupMsgView2 != null && (fLIZLLL = groupMsgView2.LIZLLL()) != null) {
                        numValueOf2 = Integer.valueOf((int) fLIZLLL.floatValue());
                    } else {
                        numValueOf2 = null;
                    }
                    ViewGroup viewGroup = c1616230s3G3.a;
                    if (viewGroup != null && (layoutParams3 = viewGroup.getLayoutParams()) != null) {
                        int iIntValue2 = 60;
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 60;
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        }
                        layoutParams3.width = Math.max(iIntValue, iIntValue2) + C1621630sBy.LIZJ(20.0f) + C1621630sBy.LIZJ(60.0f);
                    }
                    ViewGroup viewGroup2 = c1616230s3G3.a;
                    if (viewGroup2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams3);
                    }
                    ViewGroup viewGroup3 = c1616230s3G3.a;
                    if (viewGroup3 != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGroup3)) != null) {
                        viewGroupLJIILLIIL.setClipChildren(false);
                    }
                    GroupMsgView groupMsgView3 = c1616230s3G3.b;
                    if (groupMsgView3 != null) {
                        groupMsgView3.setClipChildren(false);
                    }
                    GroupMsgView groupMsgView4 = c1616230s3G3.c;
                    if (groupMsgView4 != null) {
                        groupMsgView4.setClipChildren(false);
                    }
                    if (C1609740rsn.LIZ(c1616230s3G3)) {
                        GroupMsgView groupMsgView5 = c1616230s3G3.b;
                        if (groupMsgView5 != null) {
                            groupMsgView5.LIZ();
                        }
                        GroupMsgView groupMsgView6 = c1616230s3G3.c;
                        if (groupMsgView6 != null) {
                            groupMsgView6.LIZ();
                        }
                        TimonTransmit.android_view_View_postDelayed(c1616230s3G3, c1616230s3G3.j, c1616230s3G3.f3505t);
                    } else {
                        TimonTransmit.android_view_View_postDelayed(c1616230s3G3, c1616230s3G3.k, c1616230s3G3.r);
                        TimonTransmit.android_view_View_postDelayed(c1616230s3G3, c1616230s3G3.l, c1616230s3G3.s);
                        TimonTransmit.android_view_View_postDelayed(c1616230s3G3, c1616230s3G3.j, c1616230s3G3.f3505t);
                        TimonTransmit.android_view_View_post(c1616230s3G3, c1616230s3G3.g);
                    }
                    TimonTransmit.android_view_View_post(c1616230s3G3, new Runnable() { // from class: X.0s3d
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1587390rIk.LIZ(c1616180s3B2.LJIILIIL.getHeight() + C1616600s3r.LIZ + C1616600s3r.LIZIZ);
                        }
                    });
                }
                Boolean bool = MatchLogHelper.LIZ;
                MatchLogHelper.LJ(HotMsgType.ConfrontMsg, container.getDataCenter(), true, null, -1L);
            }
        });
        PriorityBlockingQueue<IMatchHotMessage> priorityBlockingQueue = C1616140s37.LIZ;
        IMatchHotMessage iMatchHotMessagePoll2 = null;
        if (priorityBlockingQueue != null) {
            iMatchHotMessagePoll = priorityBlockingQueue.poll();
        } else {
            iMatchHotMessagePoll = null;
        }
        PriorityBlockingQueue<IMatchHotMessage> priorityBlockingQueue2 = C1616140s37.LIZIZ;
        if (priorityBlockingQueue2 != null) {
            iMatchHotMessagePoll2 = priorityBlockingQueue2.poll();
        }
        C1616140s37.LIZJ = iMatchHotMessagePoll;
        C1616140s37.LIZLLL = iMatchHotMessagePoll2;
        GroupMsgView groupMsgView = c1616230s3G2.b;
        if (groupMsgView != null) {
            groupMsgView.LJIIIZ(iMatchHotMessagePoll);
        }
        GroupMsgView groupMsgView2 = c1616230s3G2.c;
        if (groupMsgView2 != null) {
            groupMsgView2.LJIIIZ(iMatchHotMessagePoll2);
        }
        c1616230s3G2.LIZIZ();
        GroupMsgView groupMsgView3 = c1616230s3G2.b;
        if (groupMsgView3 != null) {
            groupMsgView3.LJIIJ();
        }
        GroupMsgView groupMsgView4 = c1616230s3G2.c;
        if (groupMsgView4 != null) {
            groupMsgView4.LJIIJ();
        }
    }

    @Override // X.InterfaceC1597630rZG
    public final CleanStrategy LJIIL(InterfaceC1597590rZC container, InterfaceC1597630rZG interfaceC1597630rZG) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchConfrontPSTopView onInterrupt. id=");
        sb.append(this.LIZ);
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
        LJIILL(container);
        return CleanStrategy.NONE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1616180s3B(ViewGroup rootView, IMatchHotMessage msg, C1616110s34 listener) {
        super(String.valueOf(msg.getMessageId()), NativePSTopViewType.Confront, 0L, UserPublishActiveness.INVALID_VALUE, 0, 0, 0L, ConflictStrategy.DISCARD, ConflictStrategy.QUEUE, ConflictStrategy.INTERRUPT, false, null, msg, 2048);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILIIL = rootView;
        this.LJIILJJIL = listener;
    }
}
