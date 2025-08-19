package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IMatchHotMessage;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.LiveMatchMessageDegradeConfig;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0s3G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616230s3G extends FrameLayout implements InterfaceC1609780rsr {
    public final ViewGroup a;
    public final GroupMsgView b;
    public final GroupMsgView c;
    public InterfaceC1616640s3v d;
    public C1616300s3N e;
    public final View f;
    public RunnableC1616500s3h g;
    public RunnableC1616510s3i h;
    public RunnableC1616520s3j i;
    public RunnableC1616280s3L j;
    public RunnableC1616540s3l k;
    public RunnableC1616550s3m l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3504m;
    public final int n;
    public final int o;
    public final int p;
    public int q;
    public final long r;
    public final long s;

    /* renamed from: t, reason: collision with root package name */
    public final long f3505t;

    public final void setRunning(boolean z) {
    }

    @Override // X.InterfaceC1609780rsr
    public final boolean LIZ() {
        LiveMatchMessageDegradeConfig value = C1609750rso.LIZ.getValue();
        if (value == null || !value.getConfrontDegradeConfig()) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        GroupMsgView groupMsgView = this.b;
        if (groupMsgView != null) {
            groupMsgView.LJIIL();
        }
        GroupMsgView groupMsgView2 = this.c;
        if (groupMsgView2 != null) {
            groupMsgView2.LJIIL();
        }
        this.q = this.f3504m;
        this.e = null;
        this.d = null;
        TimonTransmit.android_view_View_removeCallbacks(this, this.g);
        TimonTransmit.android_view_View_removeCallbacks(this, this.j);
        TimonTransmit.android_view_View_removeCallbacks(this, this.h);
        TimonTransmit.android_view_View_removeCallbacks(this, this.i);
        TimonTransmit.android_view_View_removeCallbacks(this, this.k);
        TimonTransmit.android_view_View_removeCallbacks(this, this.l);
        clearAnimation();
    }

    public final void LIZIZ() {
        long curCombo;
        GroupMsgView.GroupAnimType pos;
        GroupMsgView.GroupAnimType pos2;
        GroupMsgView groupMsgView = this.b;
        long curCombo2 = 0;
        if (groupMsgView != null) {
            curCombo = groupMsgView.getCurCombo();
        } else {
            curCombo = 0;
        }
        GroupMsgView groupMsgView2 = this.c;
        if (groupMsgView2 != null) {
            curCombo2 = groupMsgView2.getCurCombo();
        }
        GroupMsgView.GroupAnimType pos3 = null;
        if (curCombo < curCombo2) {
            GroupMsgView groupMsgView3 = this.b;
            if (groupMsgView3 != null) {
                pos2 = groupMsgView3.getPos();
            } else {
                pos2 = null;
            }
            GroupMsgView.GroupAnimType groupAnimType = GroupMsgView.GroupAnimType.TOP;
            if (pos2 == groupAnimType) {
                GroupMsgView groupMsgView4 = this.c;
                if (groupMsgView4 != null) {
                    pos3 = groupMsgView4.getPos();
                }
                GroupMsgView.GroupAnimType groupAnimType2 = GroupMsgView.GroupAnimType.DOWN;
                if (pos3 == groupAnimType2) {
                    GroupMsgView groupMsgView5 = this.b;
                    if (groupMsgView5 != null) {
                        groupMsgView5.LJIILIIL(groupAnimType2);
                    }
                    GroupMsgView groupMsgView6 = this.c;
                    if (groupMsgView6 != null) {
                        groupMsgView6.LJIILIIL(groupAnimType);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (curCombo <= curCombo2) {
            return;
        }
        GroupMsgView groupMsgView7 = this.b;
        if (groupMsgView7 != null) {
            pos = groupMsgView7.getPos();
        } else {
            pos = null;
        }
        GroupMsgView.GroupAnimType groupAnimType3 = GroupMsgView.GroupAnimType.DOWN;
        if (pos != groupAnimType3) {
            return;
        }
        GroupMsgView groupMsgView8 = this.c;
        if (groupMsgView8 != null) {
            pos3 = groupMsgView8.getPos();
        }
        GroupMsgView.GroupAnimType groupAnimType4 = GroupMsgView.GroupAnimType.TOP;
        if (pos3 != groupAnimType4) {
            return;
        }
        GroupMsgView groupMsgView9 = this.b;
        if (groupMsgView9 != null) {
            groupMsgView9.LJIILIIL(groupAnimType4);
        }
        GroupMsgView groupMsgView10 = this.c;
        if (groupMsgView10 == null) {
            return;
        }
        groupMsgView10.LJIILIIL(groupAnimType3);
    }

    public void setManagerCallBack(InterfaceC1616640s3v c) {
        Intrinsics.checkNotNullParameter(c, "c");
        this.d = c;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.mat3.ui.ConfrontMsgView", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_match_ui_ConfrontMsgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0s3N, X.0s3k] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0s3h] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0s3i] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0s3j] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0s3L] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0s3l] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0s3m] */
    public C1616230s3G(Context context) {
        ViewGroup viewGroupLJIILLIIL;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3504m = -1;
        this.n = 1;
        this.o = 2;
        this.p = 3;
        this.q = 0;
        this.r = PageSessionHandleDelay.DEFAULT;
        this.s = 15000L;
        this.f3505t = 500L;
        this.f = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4224, this);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ew__res_0x7f0a240f);
        this.a = viewGroup;
        GroupMsgView groupMsgView = (GroupMsgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qeh);
        this.b = groupMsgView;
        GroupMsgView groupMsgView2 = (GroupMsgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kau);
        this.c = groupMsgView2;
        if (viewGroup != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGroup)) != null) {
            viewGroupLJIILLIIL.setClipChildren(false);
        }
        ?? r0 = new InterfaceC1616530s3k() { // from class: X.0s3N
            @Override // X.InterfaceC1616530s3k
            public final void onEnd() {
                GroupMsgView groupMsgView3;
                InterfaceC1616640s3v interfaceC1616640s3v;
                C1616230s3G c1616230s3G = this.LIZ;
                GroupMsgView groupMsgView4 = c1616230s3G.b;
                if (groupMsgView4 != null && groupMsgView4.getDismissed() && (groupMsgView3 = c1616230s3G.c) != null && groupMsgView3.getDismissed() && (interfaceC1616640s3v = c1616230s3G.d) != null) {
                    interfaceC1616640s3v.onDismiss();
                }
            }

            @Override // X.InterfaceC1616530s3k
            public final void LIZ() {
                GroupMsgView groupMsgView3;
                InterfaceC1616640s3v interfaceC1616640s3v;
                GroupMsgView groupMsgView4 = this.LIZ.b;
                if (((groupMsgView4 != null && Intrinsics.areEqual(groupMsgView4.getImgLoadStatus(), Boolean.FALSE)) || ((groupMsgView3 = this.LIZ.c) != null && Intrinsics.areEqual(groupMsgView3.getImgLoadStatus(), Boolean.FALSE))) && (interfaceC1616640s3v = this.LIZ.d) != null) {
                    interfaceC1616640s3v.LIZ();
                }
            }

            @Override // X.InterfaceC1616530s3k
            public final void LIZIZ() {
                GroupMsgView groupMsgView3;
                InterfaceC1616640s3v interfaceC1616640s3v;
                GroupMsgView groupMsgView4 = this.LIZ.b;
                if (groupMsgView4 != null && Intrinsics.areEqual(groupMsgView4.getImgLoadStatus(), Boolean.TRUE) && (groupMsgView3 = this.LIZ.c) != null && Intrinsics.areEqual(groupMsgView3.getImgLoadStatus(), Boolean.TRUE) && (interfaceC1616640s3v = this.LIZ.d) != null) {
                    interfaceC1616640s3v.LIZIZ();
                }
            }

            @Override // X.InterfaceC1616530s3k
            public final void LIZLLL() {
                GroupMsgView groupMsgView3;
                GroupMsgView groupMsgView4 = this.LIZ.b;
                if (groupMsgView4 != null && groupMsgView4.getEntered() && (groupMsgView3 = this.LIZ.c) != null && groupMsgView3.getEntered()) {
                    C1616230s3G c1616230s3G = this.LIZ;
                    TimonTransmit.android_view_View_post(c1616230s3G, c1616230s3G.h);
                }
            }

            @Override // X.InterfaceC1616530s3k
            public final void LJ() {
                GroupMsgView groupMsgView3;
                GroupMsgView groupMsgView4 = this.LIZ.b;
                if (groupMsgView4 != null && groupMsgView4.getWebpEntered() && (groupMsgView3 = this.LIZ.c) != null && groupMsgView3.getWebpEntered()) {
                    C1616230s3G c1616230s3G = this.LIZ;
                    c1616230s3G.q = c1616230s3G.o;
                    TimonTransmit.android_view_View_post(c1616230s3G, c1616230s3G.i);
                }
            }

            @Override // X.InterfaceC1616530s3k
            public final void LIZJ() {
                GroupMsgView groupMsgView3;
                GroupMsgView groupMsgView4 = this.LIZ.b;
                if (groupMsgView4 != null && groupMsgView4.getBattleEnd() && (groupMsgView3 = this.LIZ.c) != null && groupMsgView3.getBattleEnd()) {
                    GroupMsgView groupMsgView5 = this.LIZ.b;
                    if (groupMsgView5 != null) {
                        groupMsgView5.setBattleEnd(false);
                    }
                    GroupMsgView groupMsgView6 = this.LIZ.c;
                    if (groupMsgView6 != null) {
                        groupMsgView6.setBattleEnd(false);
                    }
                    C1616230s3G c1616230s3G = this.LIZ;
                    int i = c1616230s3G.q;
                    if (i == c1616230s3G.n) {
                        GroupMsgView groupMsgView7 = c1616230s3G.b;
                        if (groupMsgView7 != null) {
                            groupMsgView7.LJIILJJIL();
                        }
                        GroupMsgView groupMsgView8 = this.LIZ.c;
                        if (groupMsgView8 != null) {
                            groupMsgView8.LJIILJJIL();
                        }
                        this.LIZ.getClass();
                        return;
                    }
                    if (i == c1616230s3G.p) {
                        GroupMsgView groupMsgView9 = c1616230s3G.b;
                        if (groupMsgView9 != null) {
                            groupMsgView9.LJIIIIZZ();
                        }
                        GroupMsgView groupMsgView10 = this.LIZ.c;
                        if (groupMsgView10 == null) {
                            return;
                        }
                        groupMsgView10.LJIIIIZZ();
                        return;
                    }
                    if (i == 0) {
                        TimonTransmit.android_view_View_post(c1616230s3G, c1616230s3G.h);
                    } else {
                        if (i != c1616230s3G.o) {
                            return;
                        }
                        TimonTransmit.android_view_View_post(c1616230s3G, c1616230s3G.i);
                    }
                }
            }
        };
        this.e = r0;
        if (groupMsgView != 0) {
            groupMsgView.setCallback(r0);
        }
        if (groupMsgView2 != null) {
            groupMsgView2.setCallback(this.e);
        }
        this.g = new Runnable() { // from class: X.0s3h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GroupMsgView groupMsgView3 = this.a.b;
                if (groupMsgView3 != null) {
                    groupMsgView3.LJII();
                }
                GroupMsgView groupMsgView4 = this.a.c;
                if (groupMsgView4 != null) {
                    groupMsgView4.LJII();
                }
            }
        };
        this.h = new Runnable() { // from class: X.0s3i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GroupMsgView groupMsgView3 = this.a.b;
                if (groupMsgView3 != null) {
                    groupMsgView3.LIZJ();
                }
                GroupMsgView groupMsgView4 = this.a.c;
                if (groupMsgView4 != null) {
                    groupMsgView4.LIZJ();
                }
            }
        };
        this.i = new Runnable() { // from class: X.0s3j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GroupMsgView groupMsgView3 = this.a.b;
                if (groupMsgView3 != null) {
                    groupMsgView3.LIZIZ();
                }
                GroupMsgView groupMsgView4 = this.a.c;
                if (groupMsgView4 != null) {
                    groupMsgView4.LIZIZ();
                }
            }
        };
        this.j = new Runnable() { // from class: X.0s3L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PriorityBlockingQueue<IMatchHotMessage> priorityBlockingQueue;
                IMatchHotMessage iMatchHotMessagePoll;
                IMatchHotMessage iMatchHotMessagePoll2;
                C1616230s3G c1616230s3G = this.a;
                c1616230s3G.getClass();
                if ((C1616140s37.LIZ != null && (!r0.isEmpty())) || ((priorityBlockingQueue = C1616140s37.LIZIZ) != null && (!priorityBlockingQueue.isEmpty()))) {
                    PriorityBlockingQueue<IMatchHotMessage> priorityBlockingQueue2 = C1616140s37.LIZ;
                    if (priorityBlockingQueue2 != null && (iMatchHotMessagePoll2 = priorityBlockingQueue2.poll()) != null) {
                        C1616140s37.LIZJ = iMatchHotMessagePoll2;
                        GroupMsgView groupMsgView3 = c1616230s3G.b;
                        if (groupMsgView3 != null) {
                            groupMsgView3.LJFF(Long.valueOf(iMatchHotMessagePoll2.getCount()), C1609740rsn.LIZ(c1616230s3G));
                        }
                    }
                    PriorityBlockingQueue<IMatchHotMessage> priorityBlockingQueue3 = C1616140s37.LIZIZ;
                    if (priorityBlockingQueue3 != null && (iMatchHotMessagePoll = priorityBlockingQueue3.poll()) != null) {
                        C1616140s37.LIZLLL = iMatchHotMessagePoll;
                        GroupMsgView groupMsgView4 = c1616230s3G.c;
                        if (groupMsgView4 != null) {
                            groupMsgView4.LJFF(Long.valueOf(iMatchHotMessagePoll.getCount()), C1609740rsn.LIZ(c1616230s3G));
                        }
                    }
                    c1616230s3G.LIZIZ();
                }
                C1616230s3G c1616230s3G2 = this.a;
                TimonTransmit.android_view_View_postDelayed(c1616230s3G2, c1616230s3G2.j, c1616230s3G2.f3505t);
            }
        };
        this.k = new Runnable() { // from class: X.0s3l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1616230s3G c1616230s3G = this.a;
                c1616230s3G.q = c1616230s3G.n;
            }
        };
        this.l = new Runnable() { // from class: X.0s3m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1616230s3G c1616230s3G = this.a;
                c1616230s3G.q = c1616230s3G.p;
            }
        };
    }
}
