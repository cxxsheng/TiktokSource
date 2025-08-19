package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.utils.VideoChannelLiveAnimUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0aW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942220aW9 extends AbstractViewOnClickListenerC945310ab8 {
    public final C0M4N i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public C10933049g f2741m;
    public C1684220tov n;
    public IPaidLivePresenter o;
    public final C942250aWC p;
    public IMessageManager q;
    public final C941950aVi r;
    public final C942240aWB s;

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final SmartImageView getCoverView() {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_a_res_0x7f0a657c);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxTextView k2() {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_k_res_0x7f0a6586);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final SmartImageView l2() {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o9__res_0x7f0a657b);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxImageView m2() {
        return (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_j_res_0x7f0a6585);
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8
    public final DuxTextView o2() {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_b_res_0x7f0a657d);
    }

    public final DuxTextView u2() {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_e_res_0x7f0a6580);
    }

    public final void x2() {
        boolean z;
        IPaidLivePresenter iPaidLivePresenter = this.o;
        if (iPaidLivePresenter != null && iPaidLivePresenter.LJIIIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_c_res_0x7f0a657e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            DuxTextView duxTextViewU2 = u2();
            if (duxTextViewU2 != null) {
                duxTextViewU2.setVisibility(0);
            }
            w2(C922990a18.LIZIZ(44));
            DuxTextView duxTextViewU22 = u2();
            if (duxTextViewU22 != null) {
                duxTextViewU22.setText("已购买");
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_c_res_0x7f0a657e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        }
        IPaidLivePresenter iPaidLivePresenter2 = this.o;
        if (iPaidLivePresenter2 != null && iPaidLivePresenter2.checkTempWatchEndMaskShow()) {
            p2();
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() throws JSONException {
        ViewParent parent;
        AnimatorSet animatorSet;
        InterfaceC909370ZfA live;
        q2();
        DuxTextView duxTextViewU2 = u2();
        if (duxTextViewU2 != null) {
            duxTextViewU2.setVisibility(8);
        }
        IPaidLivePresenter iPaidLivePresenter = this.o;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.release();
        }
        this.o = null;
        IMessageManager iMessageManager = this.q;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
            IMessageManager iMessageManager2 = this.q;
            if (iMessageManager2 != null) {
                iMessageManager2.release();
            }
        }
        this.q = null;
        C1684220tov c1684220tov = this.n;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.LJJLIIIJLJLI(this.s);
        }
        C1684220tov c1684220tov2 = this.n;
        if (c1684220tov2 != null) {
            c1684220tov2.release();
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o9__res_0x7f0a657a);
        C10933049g c10933049g = this.f2741m;
        if (c10933049g != null && viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c10933049g);
        }
        Map<FrameLayout, C942390aWQ> map = VideoChannelLiveAnimUtils.LIZ;
        if (viewGroup != null) {
            parent = viewGroup.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof FrameLayout) && parent != null) {
            VideoChannelLiveAnimUtils.LIZ.remove(parent);
        }
        if (VideoChannelLiveAnimUtils.LIZ.isEmpty() && (animatorSet = (AnimatorSet) VideoChannelLiveAnimUtils.LIZIZ.getValue()) != null) {
            animatorSet.cancel();
        }
        this.f2741m = null;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
    }

    @Override // X.AbstractViewOnClickListenerC945310ab8, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            t2(this, view);
        } else {
            OperateMonitor.onClick(view, C942220aW9.class.getName());
            t2(this, view);
        }
    }

    public final void w2(int i) {
        ViewGroup.LayoutParams layoutParams;
        DuxTextView duxTextViewU2 = u2();
        if (duxTextViewU2 != null && (layoutParams = duxTextViewU2.getLayoutParams()) != null) {
            layoutParams.width = i;
            DuxTextView duxTextViewU22 = u2();
            if (duxTextViewU22 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextViewU22, layoutParams);
            }
        }
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        InterfaceC909370ZfA live;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        q2();
        p2();
        IMessageManager iMessageManager = this.q;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        C1684220tov c1684220tov = this.n;
        if (c1684220tov != null && (live = c1684220tov.getLive()) != null) {
            live.stopLive();
        }
        IPaidLivePresenter iPaidLivePresenter = this.o;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZIZ();
        }
        v2(true);
    }

    public final void v2(boolean z) {
        long roomId;
        IRoom liveRoom;
        C945410abI c945410abI;
        if (this.j > 0) {
            this.l += System.currentTimeMillis() - this.j;
        }
        this.j = 0L;
        if (z) {
            C2Model mCurrentData = getMCurrentData();
            Aweme aweme = null;
            if ((mCurrentData instanceof C945410abI) && (c945410abI = (C945410abI) mCurrentData) != null) {
                aweme = c945410abI.a;
            }
            int adapterPosition = getAdapterPosition();
            long j = this.l;
            if (j >= 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
                    roomId = liveRoom.getRoomId();
                } else {
                    roomId = 0;
                }
                MLVideoCommonMobExtentionsKt.LIZJ(eventMapBuilderNewBuilder, adapterPosition, roomId, "live_cell", "large");
                eventMapBuilderNewBuilder.appendParam(C942350aWM.LIZIZ(aweme));
                eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(j));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_duration_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobLivePlayingCardDuration", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;IJ)V", ProfileManager.VERSION);
            }
            this.l = 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0380  */
    @Override // X.AbstractViewOnClickListenerC945310ab8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(X.InterfaceC945330abA r27) {
        /*
            Method dump skipped, instructions count: 955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C942220aW9.j2(X.0abA):void");
    }

    public static void t2(C942220aW9 c942220aW9, View view) {
        C945410abI c945410abI;
        Aweme aweme;
        IRoom liveRoom;
        Room room;
        super.onClick(view);
        C2Model mCurrentData = c942220aW9.getMCurrentData();
        String simpleName = null;
        if ((mCurrentData instanceof C945410abI) && (c945410abI = (C945410abI) mCurrentData) != null && (aweme = c945410abI.a) != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            Context context = c942220aW9.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C923160a1P c923160a1P = new C923160a1P(context, room);
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = "homepage_mediumvideo";
            abstractC922680a0d.LJFF = "live_cell";
            Bundle bundle = new Bundle();
            bundle.putString("live.intent.extra.PULL_STREAM_DATA", room.getMultiStreamData());
            bundle.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
            Bundle bundle2 = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle2, "show_order", String.valueOf(c942220aW9.getAdapterPosition()));
            FragmentBundleDataDelegateKt.put(bundle2, "is_medium_video_page", "2");
            FragmentBundleDataDelegateKt.put(bundle2, "data_type", "live");
            FragmentBundleDataDelegateKt.put(bundle2, "card_type", "large");
            FragmentBundleDataDelegateKt.put(bundle2, "id", String.valueOf(room.getId()));
            bundle.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
            c923160a1P.LIZIZ.LJII = bundle;
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZJ(c923160a1P);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c942220aW9.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.l.LivePlayingFullSpanCardHolder", "com_ss_android_ugc_aweme_ml_video_channel_card_playable_live_LivePlayingFullSpanCardHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    @Override // X.C1B93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLZZLLIL(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState r14, X.C1B9A r15) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C942220aW9.LLZZLLIL(com.ss.android.ugc.aweme.o.focusplay.common.CardContextState, X.1B9A):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0aWC] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0aVi] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0aWB] */
    public C942220aW9(View itemView, IC2DisplayListener displayListener, C0M4N c0m4n) {
        super(itemView, displayListener, c0m4n);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        this.i = c0m4n;
        this.p = new PaidLiveCallback() { // from class: X.0aWC
            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LLJJ(Bundle bundle) {
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void refreshStreamUrl(IRoom iRoom) {
                C1684220tov c1684220tov;
                InterfaceC909370ZfA live;
                if ((iRoom instanceof Room) && iRoom != null && (c1684220tov = this.a.n) != null && (live = c1684220tov.getLive()) != null) {
                    boolean z = C1686790tt4.LIZ;
                    LivePlayerScene.LIZ.getClass();
                    live.LLILIL(z, LivePlayerScene.LIZJ, (Room) iRoom);
                }
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LIZ(int i, Long l, String str, boolean z) {
                IPaidLivePresenter iPaidLivePresenter;
                IPaidLivePresenter iPaidLivePresenter2;
                IPaidLivePresenter iPaidLivePresenter3 = this.a.o;
                if (iPaidLivePresenter3 == null || !iPaidLivePresenter3.LJIIIZ() || ((iPaidLivePresenter2 = this.a.o) != null && iPaidLivePresenter2.checkTempWatchEndMaskShow())) {
                    IPaidLivePresenter iPaidLivePresenter4 = this.a.o;
                    if (iPaidLivePresenter4 == null || !iPaidLivePresenter4.checkTempWatchEndMaskShow()) {
                        DuxTextView duxTextViewU2 = this.a.u2();
                        if (duxTextViewU2 != null) {
                            duxTextViewU2.setVisibility(0);
                        }
                        if (l != null) {
                            C942220aW9 c942220aW9 = this.a;
                            long jLongValue = l.longValue();
                            c942220aW9.w2(C922990a18.LIZIZ(65));
                            DuxTextView duxTextViewU22 = c942220aW9.u2();
                            if (duxTextViewU22 != null) {
                                duxTextViewU22.setText(C942350aWM.LIZJ(jLongValue));
                            }
                        } else {
                            DuxTextView duxTextViewU23 = this.a.u2();
                            if (duxTextViewU23 != null) {
                                duxTextViewU23.setVisibility(8);
                            }
                        }
                        this.a.r2();
                    }
                } else {
                    this.a.j = System.currentTimeMillis();
                    DuxTextView duxTextViewU24 = this.a.u2();
                    if (duxTextViewU24 != null) {
                        duxTextViewU24.setVisibility(0);
                    }
                    this.a.w2(C922990a18.LIZIZ(44));
                    DuxTextView duxTextViewU25 = this.a.u2();
                    if (duxTextViewU25 != null) {
                        duxTextViewU25.setText("已购买");
                    }
                    this.a.r2();
                }
                IPaidLivePresenter iPaidLivePresenter5 = this.a.o;
                if (iPaidLivePresenter5 != null && !iPaidLivePresenter5.LJIIIZ() && (iPaidLivePresenter = this.a.o) != null && iPaidLivePresenter.checkTempWatchEndMaskShow()) {
                    this.a.v2(false);
                }
                this.a.x2();
            }
        };
        this.r = new C07V1() { // from class: X.0aVi
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.q;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.q;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.q;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.q;
                if (iMessageManager2 != null) {
                    iMessageManager2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }
        };
        this.s = new InterfaceC942190aW6() { // from class: X.0aWB
            @Override // X.InterfaceC942190aW6
            public final void LIZ(int i, int i2) {
            }

            @Override // X.InterfaceC942190aW6
            public final void LJJIJL() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onLiveEnd() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onPlay() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onPlayFailed(String str) {
            }

            @Override // X.InterfaceC942190aW6
            public final void onReplayFreePlayCountDown(long j) {
            }

            @Override // X.InterfaceC942190aW6
            public final void onReplayFreePlayEnd() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onReplayFreePlayStart() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onReplayHasFullRight() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onStallStart() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onStopped() {
            }

            @Override // X.InterfaceC942190aW6
            public final void onPlayCompleted() {
                IPaidLivePresenter iPaidLivePresenter = this.a.o;
                if (iPaidLivePresenter != null) {
                    iPaidLivePresenter.LIZ();
                }
                this.a.q2();
                this.a.p2();
            }

            @Override // X.InterfaceC942190aW6
            public final void onRenderFirstFrame() {
                SmartImageView coverView;
                C945410abI c945410abI;
                Aweme aweme;
                long roomId;
                long id;
                boolean z;
                this.a.j = System.currentTimeMillis();
                C942220aW9 c942220aW9 = this.a;
                SmartImageView coverView2 = c942220aW9.getCoverView();
                if ((coverView2 == null || coverView2.getVisibility() != 8) && (coverView = c942220aW9.getCoverView()) != null) {
                    coverView.setVisibility(8);
                }
                this.a.r2();
                C2Model mCurrentData = this.a.getMCurrentData();
                if ((mCurrentData instanceof C945410abI) && (c945410abI = (C945410abI) mCurrentData) != null && (aweme = c945410abI.a) != null) {
                    C942220aW9 c942220aW92 = this.a;
                    int adapterPosition = c942220aW92.getAdapterPosition();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null) {
                        roomId = liveRoom.getRoomId();
                    } else {
                        roomId = 0;
                    }
                    MLVideoCommonMobExtentionsKt.LIZJ(eventMapBuilderNewBuilder, adapterPosition, roomId, "live_cell", "large");
                    eventMapBuilderNewBuilder.appendParam(C942350aWM.LIZIZ(aweme));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobLivePlayingCardPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", ProfileManager.VERSION);
                    IRoom liveRoom2 = aweme.getLiveRoom();
                    if (liveRoom2 != null) {
                        id = liveRoom2.getId();
                    } else {
                        id = 0;
                    }
                    long j = c942220aW92.j - c942220aW92.k;
                    IRoom liveRoom3 = aweme.getLiveRoom();
                    if (liveRoom3 != null && liveRoom3.isMergeVSRoom()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C941400aUp.LIZ(id, j, "live", z);
                    c942220aW92.k = 0L;
                }
            }

            @Override // X.InterfaceC942190aW6
            public final void LIZIZ(Pair<Integer, Integer> size) {
                Intrinsics.checkNotNullParameter(size, "size");
            }

            @Override // X.InterfaceC942190aW6
            public final void onSeiUpdate(String sei) {
                Intrinsics.checkNotNullParameter(sei, "sei");
            }
        };
    }
}
