package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong;

import X.AbstractC670310QAw;
import X.C0CID;
import X.C0CIO;
import X.C0Q5Y;
import X.C0Q6W;
import X.C0QB3;
import X.C0QB9;
import X.C0QBB;
import X.C0QBD;
import X.C0XNL;
import X.C1621630sBy;
import X.C1812906we;
import X.C274780Aj3;
import X.C300350BjC;
import X.C306630BtK;
import X.C308510BwM;
import X.C308710Bwg;
import X.C653730Pdo;
import X.C668970Q5s;
import X.C670340QAz;
import X.C902903Ya;
import X.InterfaceC664060PuT;
import Y.AConsumerS102S0100000_15;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.view.MicSeatSponsorView;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.livesdk.chatroom.model.interact.OrderSingItemAction;
import com.bytedance.android.livesdk.config.LiveMultiOrderSingLabelConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes8.dex */
public final class RequestSongMicSeatView extends FrameLayout {
    public final boolean a;
    public RequestSongGoldMicrophoneState b;
    public RequestSongGoldMicrophoneState c;
    public final Handler d;
    public final Lazy e;
    public int f;
    public MicSeatScene g;
    public View h;
    public View i;
    public View j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f5838m;
    public Disposable n;
    public PositionNameTv o;
    public SeatPosTagLabelTextView p;
    public boolean q;
    public C670340QAz r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC664060PuT f5839t;
    public ILinkPlayerInfoBridge u;
    public final float v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RequestSongMicSeatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, false, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ILinkPlayerInfoBridge getMCurPositionInfo() {
        return this.u;
    }

    private final boolean getShowAnchorLabel() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.u;
        if (iLinkPlayerInfoBridge == null) {
            return false;
        }
        return LJIILIIL(iLinkPlayerInfoBridge, false, false);
    }

    public final boolean LIZJ() {
        if (this.b == RequestSongGoldMicrophoneState.PLUS_ANIM) {
            return true;
        }
        return false;
    }

    public final String getMAnchorId() {
        return (String) this.e.getValue();
    }

    private final C0CIO getCurrentMicInfo() {
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            concurrentHashMapBl1 = interactiveSongContextLIZIZ.bl1();
        } else {
            concurrentHashMapBl1 = null;
        }
        String currentUserId = getCurrentUserId();
        if (concurrentHashMapBl1 == null) {
            return null;
        }
        return concurrentHashMapBl1.get(currentUserId);
    }

    private final float getMSingingTextWidth() {
        float fLIZ = C0Q5Y.LIZ(this.f5838m, getSingText());
        float f = this.v;
        if (fLIZ < f) {
            return f;
        }
        return fLIZ;
    }

    public final String getCurrentUserId() {
        IBaseUser user;
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.u;
        if (iLinkPlayerInfoBridge == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    private final String getSingText() {
        MicSeatScene micSeatScene = this.g;
        if (micSeatScene != MicSeatScene.AUDIO_LINK_LARGE && micSeatScene != MicSeatScene.AUDIO_LINK && micSeatScene != MicSeatScene.AUDIO_LINK_C_POSITION && micSeatScene != MicSeatScene.AUDIO_LINK_C_POSITION_V2 && micSeatScene != MicSeatScene.AUDIO_LINK_ANCHOR) {
            String str = ((LiveMultiOrderSingLabelConfig) C668970Q5s.B0.getValue(null, C668970Q5s.LIZ[312])).video;
            Intrinsics.checkNotNull(str);
            return str;
        }
        String str2 = ((LiveMultiOrderSingLabelConfig) C668970Q5s.B0.getValue(null, C668970Q5s.LIZ[312])).audio;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public final void LJFF() {
        LIZ(this).LIZ();
        clearAnimation();
        C670340QAz c670340QAz = this.r;
        if (c670340QAz != null) {
            HSImageView hSImageView = c670340QAz.LIZIZ;
            if (hSImageView != null) {
                hSImageView.setController(null);
            }
            HSImageView hSImageView2 = c670340QAz.LIZ;
            if (hSImageView2 != null) {
                hSImageView2.setController(null);
            }
        }
        LIZIZ(new ALambdaS846S0100000_15(this, 154));
    }

    public final void LJIIJ() {
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        this.n = null;
        LIZ(this).LIZ();
        clearAnimation();
        C670340QAz c670340QAz = this.r;
        if (c670340QAz != null) {
            HSImageView hSImageView = c670340QAz.LIZIZ;
            if (hSImageView != null) {
                hSImageView.setController(null);
            }
            HSImageView hSImageView2 = c670340QAz.LIZ;
            if (hSImageView2 != null) {
                hSImageView2.setController(null);
            }
        }
        LJIILLIIL();
    }

    public final boolean LJIIL() {
        if (!getShowAnchorLabel()) {
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF()) {
                TeamFightContext.j.getClass();
                if (!C306630BtK.LJIIIIZZ() || C308510BwM.LJI(null)) {
                    LinkRoomFightContext.i.getClass();
                    if (!C308710Bwg.LIZLLL()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void LJIILL() {
        SeatPosTagLabelTextView seatPosTagLabelTextView;
        UtilityKotlinExtentionsKt.LJIL(this);
        View view = this.i;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        PositionNameTv positionNameTv = this.o;
        if (positionNameTv != null) {
            PositionNameTv.LJIJJ(positionNameTv, this.u, this.q, 0, null, false, 60);
        }
        if ((!LJIILIIL(this.u, false, false) || !C0Q6W.LJJJJJ()) && (seatPosTagLabelTextView = this.p) != null) {
            UtilityKotlinExtentionsKt.LJIJI(seatPosTagLabelTextView);
        }
    }

    public final RequestSongGoldMicrophoneState getMicState() {
        ConcurrentHashMap concurrentHashMap;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (concurrentHashMap = (ConcurrentHashMap) interactiveSongContextLIZIZ.p.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getCurrentUserId());
            sb.append('&');
            sb.append(hashCode());
            RequestSongGoldMicrophoneState requestSongGoldMicrophoneState = (RequestSongGoldMicrophoneState) concurrentHashMap.get(StringBuilderCache.release(sb));
            if (requestSongGoldMicrophoneState != null) {
                return requestSongGoldMicrophoneState;
            }
        }
        return RequestSongGoldMicrophoneState.HIDDEN;
    }

    public final int getSingState() {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (concurrentHashMap = interactiveSongContextLIZIZ.q) != null && (num = concurrentHashMap.get(getCurrentUserId())) != null) {
            return num.intValue();
        }
        return RequestSongSingState.STATE_NOSING.getValue();
    }

    public final class EndSingTask extends AbstractC670310QAw {
        @Override // X.AbstractC670310QAw
        public final void LIZ() {
            C0QB9 c0qb9 = this.LIZIZ;
            if (c0qb9 != null) {
                c0qb9.LIZ(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EndSingTask.Start.");
            sb.append(RequestSongMicSeatView.this.getMCurPositionInfo());
            sb.append(",state:");
            sb.append(RequestSongMicSeatView.this.getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            if (RequestSongMicSeatView.this.getMicState() != RequestSongGoldMicrophoneState.SHOW_ANCHOR && RequestSongMicSeatView.this.getMicState() != RequestSongGoldMicrophoneState.NOSING) {
                if (RequestSongMicSeatView.this.getMicState() == RequestSongGoldMicrophoneState.SINGING) {
                    RequestSongMicSeatView requestSongMicSeatView = RequestSongMicSeatView.this;
                    requestSongMicSeatView.LJIIZILJ(new ALambdaS846S0100000_15(requestSongMicSeatView, 145));
                }
                C0QB9 c0qb92 = this.LIZIZ;
                if (c0qb92 != null) {
                    c0qb92.LIZIZ(this);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EndSingTask.End2.");
                sb2.append(RequestSongMicSeatView.this.getMCurPositionInfo());
                sb2.append(",state:");
                sb2.append(RequestSongMicSeatView.this.getMicState());
                C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
                RequestSongMicSeatView requestSongMicSeatView2 = RequestSongMicSeatView.this;
                requestSongMicSeatView2.LIZ(requestSongMicSeatView2).LIZ();
                RequestSongMicSeatView.this.LJIILLIIL();
                return;
            }
            C0QB9 c0qb93 = this.LIZIZ;
            if (c0qb93 != null) {
                c0qb93.LIZIZ(this);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("EndSingTask.End1.");
            sb3.append(RequestSongMicSeatView.this.getMCurPositionInfo());
            sb3.append(",state:");
            sb3.append(RequestSongMicSeatView.this.getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb3));
        }

        public EndSingTask() {
            super(null);
        }
    }

    public final class ShowAnchorTask extends AbstractC670310QAw {
        public final String LIZLLL;
        public final /* synthetic */ RequestSongMicSeatView LJ;

        @Override // X.AbstractC670310QAw
        public final void LIZ() {
            C0QB9 c0qb9 = this.LIZIZ;
            if (c0qb9 != null) {
                c0qb9.LIZ(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowAnchorTask ;; Start ;; ");
            sb.append(this.LJ.getMCurPositionInfo());
            sb.append(" ;; state == ");
            sb.append(this.LJ.getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(this.LIZLLL, this.LJ.getMAnchorId())) {
                C0QB9 c0qb92 = this.LIZIZ;
                if (c0qb92 != null) {
                    c0qb92.LIZIZ(this);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ShowAnchorTask ;; End1 ;; ");
                sb2.append(this.LJ.getMCurPositionInfo());
                sb2.append(" ;; state == ");
                sb2.append(this.LJ.getMicState());
                C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
                return;
            }
            RequestSongMicSeatView requestSongMicSeatView = this.LJ;
            requestSongMicSeatView.LIZIZ(new ALambdaS846S0100000_15(requestSongMicSeatView, 146));
            C0QB9 c0qb93 = this.LIZIZ;
            if (c0qb93 != null) {
                c0qb93.LIZIZ(this);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ShowAnchorTask ;; End2 ;; ");
            sb3.append(this.LJ.getMCurPositionInfo());
            sb3.append(" ;; state == ");
            sb3.append(this.LJ.getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb3));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowAnchorTask(RequestSongMicSeatView requestSongMicSeatView, String curUserId) {
            super(null);
            Intrinsics.checkNotNullParameter(curUserId, "curUserId");
            this.LJ = requestSongMicSeatView;
            this.LIZLLL = curUserId;
        }
    }

    public final void LJIILLIIL() {
        int i;
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, BuildConfig.VERSION_CODE);
        C0CIO currentMicInfo = getCurrentMicInfo();
        if (LJIIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showNoSingViewDirectly ;;  ");
            sb.append(this.u);
            sb.append(" ;; label == ");
            sb.append(getShowAnchorLabel());
            sb.append(" ;; micInfo == ");
            sb.append(currentMicInfo);
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            LIZIZ(new ALambdaS846S0100000_15(this, 156));
            aLambdaS899S0100000_15.invoke(Boolean.FALSE);
            return;
        }
        LJIILL();
        if (currentMicInfo != null) {
            i = currentMicInfo.LIZIZ;
        } else {
            i = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showNoSingViewDirectly ;;  count == ");
        sb2.append(i);
        sb2.append(" ;; last count == ");
        sb2.append(this.f);
        C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
        LJIIJJI(i, true);
        View view = this.i;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        View view2 = this.i;
        if (view2 != null) {
            C653730Pdo.LIZ(view2, (int) C0Q5Y.LIZ(this.l, String.valueOf(i)));
        }
        TextView textView = this.l;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        View view3 = this.h;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIL(view3);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView2.setAlpha(1.0f);
        }
        View view4 = this.h;
        if (view4 != null) {
            view4.setScaleX(1.0f);
            view4.setScaleY(1.0f);
            view4.setAlpha(1.0f);
        }
        TextView textView3 = this.f5838m;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView3);
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView4);
        }
        aLambdaS899S0100000_15.invoke(Boolean.TRUE);
    }

    public final class ShowScoreTask extends AbstractC670310QAw {
        public final String LIZLLL;
        public final /* synthetic */ RequestSongMicSeatView LJ;

        @Override // X.AbstractC670310QAw
        public final void LIZ() {
            if (this.LJ.LIZJ()) {
                return;
            }
            C0QB9 c0qb9 = this.LIZIZ;
            if (c0qb9 != null) {
                c0qb9.LIZ(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowScoreTask.Start.");
            sb.append(this.LJ.getMCurPositionInfo());
            sb.append(",state:");
            sb.append(this.LJ.getMicState());
            sb.append(",token:");
            sb.append(this.LIZ);
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            if (this.LIZJ && Intrinsics.areEqual(this.LIZLLL, this.LJ.getCurrentUserId()) && this.LJ.getSingState() != RequestSongSingState.STATE_NOSING.getValue()) {
                Object obj = this.LIZ;
                if (Intrinsics.areEqual(obj, obj)) {
                    RequestSongMicSeatView.LJII(this.LJ);
                    this.LJ.setState(RequestSongGoldMicrophoneState.DIGITAL);
                    Disposable disposable = this.LJ.n;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    RequestSongMicSeatView requestSongMicSeatView = this.LJ;
                    Observable<Long> observableTimer = Observable.timer(5000L, TimeUnit.MILLISECONDS);
                    Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                    requestSongMicSeatView.n = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, this.LJ, 29), 66));
                    return;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShowScoreTask.Preempted1.");
            sb2.append(this.LJ.getMCurPositionInfo());
            sb2.append(",state:");
            sb2.append(this.LJ.getMicState());
            sb2.append(",token:");
            sb2.append(this.LIZ);
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
            if (this.LIZJ) {
                C0QB9 c0qb92 = this.LIZIZ;
                if (c0qb92 != null) {
                    c0qb92.LIZIZ(this);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ShowScoreTask.End1.");
                sb3.append(this.LJ.getMCurPositionInfo());
                sb3.append(",state:");
                sb3.append(this.LJ.getMicState());
                sb3.append(",token:");
                sb3.append(this.LIZ);
                C0Q5Y.LIZLLL(StringBuilderCache.release(sb3));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowScoreTask(RequestSongMicSeatView requestSongMicSeatView, String userId, RequestSongMicSeatView requestSongMicSeatView2) {
            super(requestSongMicSeatView2);
            Intrinsics.checkNotNullParameter(userId, "userId");
            this.LJ = requestSongMicSeatView;
            this.LIZLLL = userId;
        }
    }

    public final class ShowSingLabelTask extends AbstractC670310QAw {
        public final String LIZLLL;
        public final /* synthetic */ RequestSongMicSeatView LJ;

        @Override // X.AbstractC670310QAw
        public final void LIZ() {
            if (this.LJ.LIZJ()) {
                return;
            }
            C0QB9 c0qb9 = this.LIZIZ;
            if (c0qb9 != null) {
                c0qb9.LIZ(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowSingLabelTask.Start.");
            sb.append(this.LJ.getMCurPositionInfo());
            sb.append(",state:");
            sb.append(this.LJ.getMicState());
            sb.append(",token:");
            sb.append(this.LIZ);
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF() && this.LIZJ && Intrinsics.areEqual(this.LIZLLL, this.LJ.getCurrentUserId())) {
                Object obj = this.LIZ;
                if (Intrinsics.areEqual(obj, obj)) {
                    this.LJ.LJIILL();
                    RequestSongMicSeatView requestSongMicSeatView = this.LJ;
                    requestSongMicSeatView.LJIIJJI(C0Q5Y.LIZIZ(requestSongMicSeatView.getMCurPositionInfo()), true);
                    RequestSongMicSeatView requestSongMicSeatView2 = this.LJ;
                    requestSongMicSeatView2.LJIIIZ(new ALambdaS846S0100000_15(requestSongMicSeatView2, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                    this.LJ.setState(RequestSongGoldMicrophoneState.SINGING);
                    Disposable disposable = this.LJ.n;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    RequestSongMicSeatView requestSongMicSeatView3 = this.LJ;
                    Observable<Long> observableTimer = Observable.timer(5000L, TimeUnit.MILLISECONDS);
                    Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                    requestSongMicSeatView3.n = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, this.LJ, 30), 66));
                    return;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShowSingLabelTask.Preempted1.");
            sb2.append(this.LJ.getMCurPositionInfo());
            sb2.append(",token:");
            sb2.append(this.LIZ);
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
            if (this.LIZJ) {
                C0QB9 c0qb92 = this.LIZIZ;
                if (c0qb92 != null) {
                    c0qb92.LIZIZ(this);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ShowSingLabelTask.End1.");
                sb3.append(this.LJ.getMCurPositionInfo());
                sb3.append(",token:");
                sb3.append(this.LIZ);
                C0Q5Y.LIZLLL(StringBuilderCache.release(sb3));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowSingLabelTask(RequestSongMicSeatView requestSongMicSeatView, String userId, Object obj) {
            super(obj);
            Intrinsics.checkNotNullParameter(userId, "userId");
            this.LJ = requestSongMicSeatView;
            this.LIZLLL = userId;
        }
    }

    public final class ShowStartSingTask extends AbstractC670310QAw {
        public final String LIZLLL;
        public final /* synthetic */ RequestSongMicSeatView LJ;

        @Override // X.AbstractC670310QAw
        public final void LIZ() {
            C0QB9 c0qb9 = this.LIZIZ;
            if (c0qb9 != null) {
                c0qb9.LIZ(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShowStartSingTask.Start.");
            sb.append(this.LJ.getMCurPositionInfo());
            sb.append(",state:");
            sb.append(this.LJ.getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            if (this.LIZJ && Intrinsics.areEqual(this.LIZLLL, this.LJ.getCurrentUserId())) {
                this.LJ.setState(RequestSongGoldMicrophoneState.START_ANIM);
                RequestSongMicSeatView requestSongMicSeatView = this.LJ;
                requestSongMicSeatView.LJIIIIZZ(new ALambdaS846S0100000_15(requestSongMicSeatView, 148));
                C670340QAz c670340QAz = this.LJ.r;
                if (c670340QAz != null) {
                    HSImageView hSImageView = c670340QAz.LIZ;
                    if (hSImageView != null) {
                        UtilityKotlinExtentionsKt.LJIL(hSImageView);
                    }
                    AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(c670340QAz.LIZ);
                    animatorBuilderLIZ.LIZ.interpolator(C0Q5Y.LIZ);
                    animatorBuilderLIZ.LIZLLL(0.0f, 1.03f, 0.98f, 1.01f, 1.0f);
                    animatorBuilderLIZ.LIZ.LIZIZ = 500L;
                    animatorBuilderLIZ.LJ();
                    HSImageView hSImageView2 = c670340QAz.LIZ;
                    if (hSImageView2 != null) {
                        C0Q5Y.LIZJ(hSImageView2, C1812906we.LIZ("obj/live-android/ttlive_request_song_start_sing_pro.webp"), new ALambdaS846S0100000_15(c670340QAz, 144));
                    }
                }
                Disposable disposable = this.LJ.n;
                if (disposable != null) {
                    disposable.dispose();
                }
                RequestSongMicSeatView requestSongMicSeatView2 = this.LJ;
                Observable<Long> observableTimer = Observable.timer(5000L, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                requestSongMicSeatView2.n = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, this.LJ, 31), 66));
                return;
            }
            C0QB9 c0qb92 = this.LIZIZ;
            if (c0qb92 != null) {
                c0qb92.LIZIZ(this);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShowStartSingTask.End1.");
            sb2.append(this.LJ.getMCurPositionInfo());
            sb2.append(",state:");
            sb2.append(this.LJ.getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowStartSingTask(RequestSongMicSeatView requestSongMicSeatView, String userId, Object obj) {
            super(obj);
            Intrinsics.checkNotNullParameter(userId, "userId");
            this.LJ = requestSongMicSeatView;
            this.LIZLLL = userId;
        }
    }

    public final class UpdateScoreTask extends AbstractC670310QAw {
        public final C0CIO LIZLLL;

        @Override // X.AbstractC670310QAw
        public final void LIZ() {
            IBaseUser iBaseUser;
            C670340QAz c670340QAz;
            String idString;
            IBaseUser user;
            String strLIZ;
            C0QB9 c0qb9 = this.LIZIZ;
            if (c0qb9 != null) {
                c0qb9.LIZ(this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UpdateScoreTask.Start.");
            sb.append(RequestSongMicSeatView.this.getMCurPositionInfo());
            sb.append(",state:");
            sb.append(RequestSongMicSeatView.this.getMicState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            if (RequestSongMicSeatView.this.getMicState() == RequestSongGoldMicrophoneState.HIDDEN) {
                C0QB9 c0qb92 = this.LIZIZ;
                if (c0qb92 != null) {
                    c0qb92.LIZIZ(this);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UpdateScoreTask.End1.");
                sb2.append(RequestSongMicSeatView.this.getMCurPositionInfo());
                sb2.append(",state:");
                sb2.append(RequestSongMicSeatView.this.getMicState());
                C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
                return;
            }
            RequestSongMicSeatView.this.setState(RequestSongGoldMicrophoneState.PLUS_ANIM);
            C0CIO c0cio = this.LIZLLL;
            ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(RequestSongMicSeatView.this, 149);
            final Function0 function0 = null;
            if (RequestSongMicSeatView.this.getMicState() == RequestSongGoldMicrophoneState.SINGING) {
                RequestSongMicSeatView.this.LJIIZILJ(null);
            } else {
                RequestSongMicSeatView requestSongMicSeatView = RequestSongMicSeatView.this;
                AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(requestSongMicSeatView.l, requestSongMicSeatView.h);
                animatorBuilderLIZ.LIZ.interpolator(C0Q5Y.LIZ);
                animatorBuilderLIZ.LIZLLL(1.0f, 1.15f, 0.0f);
                animatorBuilderLIZ.LIZ.LIZIZ = 500L;
                animatorBuilderLIZ.LJ().LJIIIIZZ = new C0QBB() { // from class: X.0QB8
                    @Override // X.C0QBB
                    public final void onStop() {
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                };
            }
            RequestSongMicSeatView.this.LJI(c0cio, aLambdaS846S0100000_15);
            C670340QAz c670340QAz2 = RequestSongMicSeatView.this.r;
            if (c670340QAz2 != null) {
                HSImageView hSImageView = c670340QAz2.LIZIZ;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJIL(hSImageView);
                }
                AnimatorBuilder animatorBuilderLIZ2 = LiveAnimator.LIZ(c670340QAz2.LIZIZ);
                animatorBuilderLIZ2.LIZ.interpolator(C0Q5Y.LIZ);
                animatorBuilderLIZ2.LIZLLL(0.0f, 1.15f, 1.0f);
                animatorBuilderLIZ2.LIZ.LIZIZ = 500L;
                animatorBuilderLIZ2.LJ();
                HSImageView hSImageView2 = c670340QAz2.LIZIZ;
                if (hSImageView2 != null) {
                    C0Q5Y.LIZJ(hSImageView2, C1812906we.LIZ("obj/live-android/ttlive_request_song_increase.webp"), new ALambdaS846S0100000_15(c670340QAz2, 143));
                }
            }
            if (c0cio != null && (iBaseUser = c0cio.LJ) != null && (c670340QAz = RequestSongMicSeatView.this.r) != null) {
                MicSeatSponsorView micSeatSponsorView = c670340QAz.LIZJ;
                if (micSeatSponsorView != null) {
                    UtilityKotlinExtentionsKt.LJIL(micSeatSponsorView);
                }
                MicSeatSponsorView micSeatSponsorView2 = c670340QAz.LIZJ;
                if (micSeatSponsorView2 != null) {
                    IImageModel avatarThumb = iBaseUser.getAvatarThumb();
                    if (avatarThumb == null || (strLIZ = C0QB3.LIZ(avatarThumb)) == null) {
                        strLIZ = "";
                    }
                    micSeatSponsorView2.LIZ(strLIZ, (String) C0Q6W.LJJIL.getValue(null, C0Q6W.LIZ[36]));
                }
                AnimatorSet animatorSet = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c670340QAz.LIZJ, "alpha", 0.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                objectAnimatorOfFloat.setDuration(300L);
                arrayList.add(objectAnimatorOfFloat);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c670340QAz.LIZJ, "alpha", 1.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                objectAnimatorOfFloat2.setDuration(2400L);
                arrayList.add(objectAnimatorOfFloat2);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c670340QAz.LIZJ, "alpha", 1.0f, 0.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
                objectAnimatorOfFloat3.setDuration(300L);
                C902903Ya.LIZ(objectAnimatorOfFloat3, new ALambdaS899S0100000_15(c670340QAz, 120));
                arrayList.add(objectAnimatorOfFloat3);
                animatorSet.playSequentially(arrayList);
                animatorSet.start();
                Pair[] pairArr = new Pair[5];
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c670340QAz.LIZLLL;
                if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                pairArr[0] = TuplesKt.to("to_user_id", String.valueOf(idString));
                pairArr[1] = TuplesKt.to("play_stage", "ongoing");
                pairArr[2] = TuplesKt.to("naming_userid", iBaseUser.getIdString());
                pairArr[3] = TuplesKt.to("hornor_detail", "golden_microphone");
                pairArr[4] = TuplesKt.to("crown_type", "golden_microphone");
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LLIFFJFJJ(mapMutableMapOf);
                MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_game_naming_show", mapMutableMapOf, IRoom.class, C274780Aj3.class);
            }
            Disposable disposable = RequestSongMicSeatView.this.n;
            if (disposable != null) {
                disposable.dispose();
            }
            RequestSongMicSeatView requestSongMicSeatView2 = RequestSongMicSeatView.this;
            Observable<Long> observableTimer = Observable.timer(5000L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            requestSongMicSeatView2.n = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, RequestSongMicSeatView.this, 32), 66));
        }

        public UpdateScoreTask(C0CIO c0cio) {
            super(null);
            this.LIZLLL = c0cio;
        }
    }

    public final void setMCurPositionInfo(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        C670340QAz c670340QAz = this.r;
        if (c670340QAz != null) {
            c670340QAz.LIZLLL = iLinkPlayerInfoBridge;
        }
        this.u = iLinkPlayerInfoBridge;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (LJIIL() && i == 0) {
            return;
        }
        super.setVisibility(i);
    }

    private final void setPlusN(int i) {
        TextView textView = this.k;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(i);
            textView.setText(StringBuilderCache.release(sb));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.sea388.lay1.interactivesong.RequestSongMicSeatView", "com_bytedance_android_live_liveinteract_chatroom_chatroom_seat_layer_interactivesong_RequestSongMicSeatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Function0<Unit> function0) {
        IMicPosTagInfo micPosTagInfo;
        boolean z;
        UtilityKotlinExtentionsKt.LJIJI(this);
        PositionNameTv positionNameTv = this.o;
        if (positionNameTv != null) {
            PositionNameTv.LJIJJ(positionNameTv, this.u, this.q, 0, null, false, 60);
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.u;
        if (iLinkPlayerInfoBridge != null && (micPosTagInfo = iLinkPlayerInfoBridge.getMicPosTagInfo()) != null) {
            if (C668970Q5s.LJJJJ().LJFF()) {
                InterfaceC664060PuT interfaceC664060PuT = this.f5839t;
                if (interfaceC664060PuT != null && interfaceC664060PuT.getFeedType() > 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = this.s;
            }
            C300350BjC.LIZIZ(this.p, micPosTagInfo, this.u, z, this.g);
        }
        function0.invoke();
    }

    public final void LJIIZILJ(final Function0<Unit> function0) {
        if (this.j == null) {
            return;
        }
        AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(this.h, this.f5838m);
        animatorBuilderLIZ.LIZ.interpolator(C0Q5Y.LIZ);
        animatorBuilderLIZ.LIZLLL(1.0f, 1.15f, 0.0f);
        animatorBuilderLIZ.LIZ.LIZIZ = 500L;
        animatorBuilderLIZ.LJ().LJIIIIZZ = new C0QBB() { // from class: X.0QAx
            @Override // X.C0QBB
            public final void onStop() {
                TextView textView = this.LIZ.f5838m;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView);
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
        AnimatorBuilder animatorBuilderLIZ2 = LiveAnimator.LIZ(this.i);
        animatorBuilderLIZ2.LIZ.interpolator(C0Q5Y.LIZIZ);
        animatorBuilderLIZ2.LJFF(getMSingingTextWidth(), C0Q5Y.LIZ(this.l, String.valueOf(C0Q5Y.LIZIZ(this.u))));
        animatorBuilderLIZ2.LIZ.LIZIZ = 500L;
        animatorBuilderLIZ2.LJ();
    }

    public final void LJIJ(int i) {
        if (i > 0) {
            View view = this.i;
            if (view != null) {
                view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0864ce));
            }
            View view2 = this.h;
            if (view2 != null) {
                view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086caf));
            }
            TextView textView = this.l;
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06222d));
            }
            TextView textView2 = this.f5838m;
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06222d));
                return;
            }
            return;
        }
        View view3 = this.i;
        if (view3 != null) {
            view3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0864d1));
        }
        View view4 = this.h;
        if (view4 != null) {
            view4.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086cb0));
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06222e));
        }
        TextView textView4 = this.f5838m;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06222e));
    }

    public final void setState(RequestSongGoldMicrophoneState requestSongGoldMicrophoneState) {
        ConcurrentHashMap concurrentHashMap;
        this.b = requestSongGoldMicrophoneState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getCurrentUserId());
        sb.append('&');
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (concurrentHashMap = (ConcurrentHashMap) interactiveSongContextLIZIZ.p.getValue()) != null) {
            concurrentHashMap.put(strRelease, requestSongGoldMicrophoneState);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setState ;; ");
        sb2.append(this.u);
        sb2.append(" ;; oldState:");
        sb2.append(this.c);
        sb2.append(" ;; newState:");
        sb2.append(getMicState());
        sb2.append(" ;; sing:");
        sb2.append(getSingState());
        C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
        this.c = this.b;
    }

    public static void LJII(RequestSongMicSeatView requestSongMicSeatView) {
        if (requestSongMicSeatView.j != null) {
            TextView textView = requestSongMicSeatView.l;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
            TextView textView2 = requestSongMicSeatView.l;
            if (textView2 != null) {
                textView2.setScaleX(0.0f);
            }
            TextView textView3 = requestSongMicSeatView.l;
            if (textView3 != null) {
                textView3.setScaleY(0.0f);
            }
            AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(requestSongMicSeatView.i);
            animatorBuilderLIZ.LIZ.interpolator(C0Q5Y.LIZIZ);
            animatorBuilderLIZ.LJFF(requestSongMicSeatView.getMSingingTextWidth(), C0Q5Y.LIZ(requestSongMicSeatView.l, String.valueOf(C0Q5Y.LIZIZ(requestSongMicSeatView.u))));
            animatorBuilderLIZ.LIZ.LIZIZ = 500L;
            animatorBuilderLIZ.LJ();
            AnimatorBuilder animatorBuilderLIZ2 = LiveAnimator.LIZ(requestSongMicSeatView.l);
            Interpolator interpolator = C0Q5Y.LIZ;
            animatorBuilderLIZ2.LIZ.interpolator(interpolator);
            animatorBuilderLIZ2.LIZLLL(0.0f, 1.15f, 1.0f);
            animatorBuilderLIZ2.LIZ.LIZIZ = 500L;
            final Function0 function0 = null;
            animatorBuilderLIZ2.LJ().LJIIIIZZ = new C0QBB() { // from class: X.0QB7
                @Override // X.C0QBB
                public final void onStop() {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            };
            AnimatorBuilder animatorBuilderLIZ3 = LiveAnimator.LIZ(requestSongMicSeatView.f5838m);
            animatorBuilderLIZ3.LIZ.interpolator(interpolator);
            animatorBuilderLIZ3.LIZLLL(1.0f, 1.15f, 0.0f);
            animatorBuilderLIZ3.LIZ.LIZIZ = 500L;
            animatorBuilderLIZ3.LJ();
        }
    }

    public final C0QBD LIZ(RequestSongMicSeatView requestSongMicSeatView) {
        boolean z;
        String currentUserId = getCurrentUserId();
        if (currentUserId != null && currentUserId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            final Handler mHandler = this.d;
            Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
            return new C0QBD(mHandler) { // from class: X.0QB2
                @Override // X.C0QBD
                public final void LIZ() {
                }

                @Override // X.C0QBD
                public final void LIZIZ(AbstractC670310QAw task, long j, boolean z2) {
                    Intrinsics.checkNotNullParameter(task, "task");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(mHandler);
                    Intrinsics.checkNotNullParameter(mHandler, "handler");
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getCurrentUserId());
        sb.append('&');
        sb.append(requestSongMicSeatView.hashCode());
        String strRelease = StringBuilderCache.release(sb);
        InteractiveSongContext.x.getClass();
        Iterator<Map.Entry<String, C0QBD>> it = InteractiveSongContext.z.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, C0QBD> next = it.next();
            if (!Intrinsics.areEqual(next.getKey(), strRelease) && IsNotNullOrEmptyKt.isNotNullOrEmpty(getCurrentUserId())) {
                String key = next.getKey();
                String currentUserId2 = getCurrentUserId();
                currentUserId2.toString();
                if (StringsKt__StringsJVMKt.startsWith$default(key, currentUserId2, false, 2, null)) {
                    it.remove();
                    break;
                }
            }
        }
        InteractiveSongContext.x.getClass();
        ConcurrentHashMap<String, C0QBD> concurrentHashMap = InteractiveSongContext.z;
        C0QBD c0qbd = concurrentHashMap.get(strRelease);
        if (c0qbd == null) {
            Handler mHandler2 = this.d;
            Intrinsics.checkNotNullExpressionValue(mHandler2, "mHandler");
            C0QBD c0qbd2 = new C0QBD(mHandler2);
            concurrentHashMap.put(strRelease, c0qbd2);
            return c0qbd2;
        }
        return c0qbd;
    }

    public final void LJIIIIZZ(final Function0<Unit> function0) {
        if (this.j == null) {
            return;
        }
        TextView textView = this.f5838m;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        TextView textView2 = this.f5838m;
        if (textView2 != null) {
            textView2.setScaleX(0.0f);
        }
        TextView textView3 = this.f5838m;
        if (textView3 != null) {
            textView3.setScaleY(0.0f);
        }
        AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(this.h, this.l);
        Interpolator interpolator = C0Q5Y.LIZ;
        animatorBuilderLIZ.LIZ.interpolator(interpolator);
        animatorBuilderLIZ.LIZLLL(1.0f, 1.15f, 0.0f);
        animatorBuilderLIZ.LIZ.LIZIZ = 500L;
        animatorBuilderLIZ.LJ();
        AnimatorBuilder animatorBuilderLIZ2 = LiveAnimator.LIZ(this.f5838m);
        animatorBuilderLIZ2.LIZ.interpolator(interpolator);
        animatorBuilderLIZ2.LIZLLL(0.0f, 1.15f, 0.85f, 1.08f, 1.0f);
        LiveAnimator liveAnimator = animatorBuilderLIZ2.LIZ;
        liveAnimator.LIZIZ = 500L;
        View[] viewArr = {this.i};
        liveAnimator.getClass();
        AnimatorBuilder animatorBuilder = new AnimatorBuilder(liveAnimator, viewArr);
        ((ArrayList) liveAnimator.LIZ).add(animatorBuilder);
        animatorBuilder.LIZ.interpolator(C0Q5Y.LIZIZ);
        animatorBuilder.LJFF(C0Q5Y.LIZ(this.l, String.valueOf(C0Q5Y.LIZIZ(this.u))), getMSingingTextWidth());
        animatorBuilder.LIZ.LIZIZ = 250L;
        animatorBuilder.LJ();
        AnimatorBuilder animatorBuilderLIZ3 = LiveAnimator.LIZ(this.h);
        animatorBuilderLIZ3.LIZ.interpolator(interpolator);
        animatorBuilderLIZ3.startDelay(PageSessionHandleDelay.DEFAULT);
        animatorBuilderLIZ3.LIZLLL(0.0f, 1.15f, 1.0f);
        animatorBuilderLIZ3.LIZ.LIZIZ = 500L;
        animatorBuilderLIZ3.LJ().LJIIIIZZ = new C0QBB() { // from class: X.0QB5
            @Override // X.C0QBB
            public final void onStop() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
    }

    public final void LJIIIZ(final Function0<Unit> function0) {
        if (!LIZJ() && this.j != null) {
            View view = this.h;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            TextView textView = this.f5838m;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
            AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(this.l);
            Interpolator interpolator = C0Q5Y.LIZ;
            animatorBuilderLIZ.LIZ.interpolator(interpolator);
            animatorBuilderLIZ.LIZLLL(1.0f, 1.15f, 0.0f);
            animatorBuilderLIZ.LIZ.LIZIZ = 500L;
            animatorBuilderLIZ.LJ();
            AnimatorBuilder animatorBuilderLIZ2 = LiveAnimator.LIZ(this.h, this.f5838m);
            animatorBuilderLIZ2.LIZ.interpolator(interpolator);
            animatorBuilderLIZ2.LIZLLL(0.0f, 1.15f, 1.0f);
            animatorBuilderLIZ2.LIZ.LIZIZ = 500L;
            animatorBuilderLIZ2.LJ();
            AnimatorBuilder animatorBuilderLIZ3 = LiveAnimator.LIZ(this.i);
            animatorBuilderLIZ3.LIZ.interpolator(C0Q5Y.LIZIZ);
            animatorBuilderLIZ3.LJFF(C0Q5Y.LIZ(this.l, String.valueOf(C0Q5Y.LIZIZ(this.u))), getMSingingTextWidth());
            animatorBuilderLIZ3.LIZ.LIZIZ = 500L;
            animatorBuilderLIZ3.LJ().LJIIIIZZ = new C0QBB() { // from class: X.0QB6
                @Override // X.C0QBB
                public final void onStop() {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            };
        }
    }

    public final void LJIJI(boolean z) {
        IBaseUser user;
        String idString;
        Integer numValueOf;
        int value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRequestSongLabelStatus ;; ");
        sb.append(this.u);
        sb.append(", show:");
        sb.append(z);
        C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
        LJIJ(C0Q5Y.LIZIZ(this.u));
        LIZ(this).LIZ();
        if (LJIIL()) {
            LIZIZ(new ALambdaS846S0100000_15(this, 157));
            return;
        }
        if (!z) {
            LIZIZ(new ALambdaS846S0100000_15(this, 158));
            return;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.u;
        if (iLinkPlayerInfoBridge == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
            return;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.u;
        Intrinsics.checkNotNull(iLinkPlayerInfoBridge2);
        LJIILIIL(iLinkPlayerInfoBridge2, false, false);
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            numValueOf = Integer.valueOf(interactiveSongContextLIZIZ.gl1(idString));
        } else {
            numValueOf = null;
        }
        RequestSongGoldMicrophoneState micState = getMicState();
        if (numValueOf != null) {
            value = numValueOf.intValue();
        } else {
            value = RequestSongSingState.STATE_NOSING.getValue();
        }
        if (value == RequestSongSingState.STATE_NOSING.getValue()) {
            LJIILLIIL();
            return;
        }
        if (value == RequestSongSingState.STATE_SINGING.getValue()) {
            if (micState == RequestSongGoldMicrophoneState.SINGING || micState == RequestSongGoldMicrophoneState.DIGITAL) {
                return;
            }
            LIZ(this).LIZ();
            LIZ(this).LIZIZ(new ShowSingLabelTask(this, idString, this), 0L, false);
            return;
        }
        if (value == RequestSongSingState.STATE_START_SING.getValue()) {
            if (micState == RequestSongGoldMicrophoneState.START_ANIM) {
                return;
            }
            LIZ(this).LIZ();
            LIZ(this).LIZIZ(new ShowStartSingTask(this, idString, this), 0L, false);
            return;
        }
        LJIILLIIL();
    }

    public final void LJIJJ(C0CIO info) {
        IBaseUser user;
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRequestSongMicInfo:");
        sb.append(info);
        C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
        if (!getShowAnchorLabel()) {
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF()) {
                TeamFightContext.j.getClass();
                if (!C306630BtK.LJIIIIZZ() || C308510BwM.LJI(null)) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.u;
                    if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                        Integer num = info.LIZJ;
                        OrderSingItemAction orderSingItemAction = OrderSingItemAction.ORDER_SING_START_ITEM;
                        int value = orderSingItemAction.getValue();
                        if (num != null && num.intValue() == value && !Intrinsics.areEqual(info.LIZ, user.getIdString())) {
                            LIZ(this).LIZ();
                            if (LJIILIIL(this.u, false, false)) {
                                LIZ(this).LIZIZ(new ShowAnchorTask(this, user.getIdString()), 0L, false);
                                return;
                            } else {
                                LIZ(this).LIZIZ(new EndSingTask(), 0L, false);
                                return;
                            }
                        }
                        Integer num2 = info.LIZJ;
                        int value2 = OrderSingItemAction.ORDER_SING_DEL_ALL_ITEM.getValue();
                        if (num2 != null && num2.intValue() == value2) {
                            LIZ(this).LIZ();
                            LIZ(this).LIZIZ(new EndSingTask(), 0L, false);
                        }
                        if (!Intrinsics.areEqual(info.LIZ, user.getIdString())) {
                            return;
                        }
                        LJIJ(C0Q5Y.LIZIZ(this.u));
                        Integer num3 = info.LIZJ;
                        int value3 = OrderSingItemAction.ORDER_SING_ACTION_UNKNOWN.getValue();
                        if (num3 != null && num3.intValue() == value3) {
                            Integer num4 = info.LIZLLL;
                            if ((num4 == null || num4.intValue() <= 0) && getMicState() == RequestSongGoldMicrophoneState.NOSING) {
                                LJIILLIIL();
                                return;
                            }
                            Integer num5 = info.LIZLLL;
                            if (num5 != null && num5.intValue() > 0) {
                                LIZ(this).LIZIZ(new UpdateScoreTask(info), 0L, true);
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("updateRequestSongMicInfo ;;  micState == ");
                            sb2.append(getMicState());
                            sb2.append(" ;; singState == ");
                            sb2.append(getSingState());
                            C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
                            return;
                        }
                        Integer num6 = info.LIZJ;
                        int value4 = orderSingItemAction.getValue();
                        if (num6 != null && num6.intValue() == value4) {
                            LIZ(this).LIZIZ(new ShowStartSingTask(this, getCurrentUserId(), this), 0L, false);
                            return;
                        }
                        Integer num7 = info.LIZJ;
                        int value5 = OrderSingItemAction.ORDER_SING_END_ITEM.getValue();
                        if (num7 != null && num7.intValue() == value5) {
                            LIZ(this).LIZ();
                            LIZ(this).LIZIZ(new EndSingTask(), 0L, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        LIZIZ(new ALambdaS846S0100000_15(this, 159));
    }

    public final void LJIIJJI(int i, boolean z) {
        String strValueOf;
        TextView textView;
        UtilityKotlinExtentionsKt.LJIL(this);
        View view = this.i;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        if (z && (textView = this.l) != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        if (i > 999) {
            strValueOf = "999";
        } else {
            strValueOf = String.valueOf(i);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setText(strValueOf);
        }
        this.f = i;
    }

    public final void LJI(C0CIO c0cio, final Function0<Unit> function0) {
        int iIntValue;
        int i;
        CharSequence text;
        Integer num;
        if (this.j == null) {
            return;
        }
        TextView textView = this.k;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        TextView textView2 = this.f5838m;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView2);
        }
        if (c0cio != null && (num = c0cio.LIZLLL) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        setPlusN(iIntValue);
        if (c0cio != null) {
            i = c0cio.LIZIZ;
        } else {
            i = 0;
        }
        LJIIJJI(i, false);
        View view = this.i;
        if (view != null) {
            TextView textView3 = this.k;
            if (textView3 != null) {
                text = textView3.getText();
            } else {
                text = null;
            }
            C653730Pdo.LIZ(view, (int) C0Q5Y.LIZ(textView3, String.valueOf(text)));
        }
        AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(this.k);
        Interpolator interpolator = C0Q5Y.LIZ;
        animatorBuilderLIZ.LIZ.interpolator(interpolator);
        animatorBuilderLIZ.LIZLLL(0.0f, 1.15f, 1.0f);
        animatorBuilderLIZ.LIZ.LIZIZ = 500L;
        animatorBuilderLIZ.LJ();
        AnimatorBuilder animatorBuilderLIZ2 = LiveAnimator.LIZ(this.k);
        animatorBuilderLIZ2.startDelay(PageSessionHandleDelay.DEFAULT);
        animatorBuilderLIZ2.LIZ.interpolator(interpolator);
        animatorBuilderLIZ2.LIZLLL(1.0f, 1.15f, 0.0f);
        animatorBuilderLIZ2.LIZ.LIZIZ = 500L;
        animatorBuilderLIZ2.LJ().LJIIIIZZ = new C0QBB() { // from class: X.0QAu
            @Override // X.C0QBB
            public final void onStop() {
                CharSequence text2;
                TextView textView4 = this.LIZ.l;
                if (textView4 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView4);
                }
                RequestSongMicSeatView requestSongMicSeatView = this.LIZ;
                View view2 = requestSongMicSeatView.i;
                if (view2 != null) {
                    TextView textView5 = requestSongMicSeatView.l;
                    if (textView5 != null) {
                        text2 = textView5.getText();
                    } else {
                        text2 = null;
                    }
                    C653730Pdo.LIZ(view2, (int) C0Q5Y.LIZ(textView5, String.valueOf(text2)));
                }
                RequestSongMicSeatView requestSongMicSeatView2 = this.LIZ;
                AnimatorBuilder animatorBuilderLIZ3 = LiveAnimator.LIZ(requestSongMicSeatView2.l, requestSongMicSeatView2.h);
                animatorBuilderLIZ3.LIZ.interpolator(C0Q5Y.LIZ);
                animatorBuilderLIZ3.LIZLLL(0.0f, 1.15f, 1.0f);
                animatorBuilderLIZ3.LIZ.LIZIZ = 500L;
                LiveAnimator liveAnimatorLJ = animatorBuilderLIZ3.LJ();
                final Function0<Unit> function02 = function0;
                liveAnimatorLJ.LJIIIIZZ = new C0QBB() { // from class: X.0QB4
                    @Override // X.C0QBB
                    public final void onStop() {
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                        }
                    }
                };
            }
        };
    }

    public final void LIZLLL(int i, ILinkPlayerInfoBridge info) {
        String idString;
        int value;
        Intrinsics.checkNotNullParameter(info, "info");
        IBaseUser user = info.getUser();
        Integer numValueOf = null;
        if (user != null && (idString = user.getIdString()) != null && idString.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBind ;; position:");
            sb.append(info);
            sb.append(",lastPosition:");
            sb.append(this.u);
            sb.append(",state:");
            sb.append(getMicState());
            sb.append(",sing:");
            sb.append(getSingState());
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb));
            setMCurPositionInfo(info);
            if (LJIIL()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onBind ;; position:");
                sb2.append(i);
                sb2.append(",RequestSong Off,hide");
                C0Q5Y.LIZLLL(StringBuilderCache.release(sb2));
                LIZIZ(new ALambdaS846S0100000_15(this, 153));
                return;
            }
            LJIIJ();
            LJIJ(C0Q5Y.LIZIZ(this.u));
            LJIILIIL(info, false, false);
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ != null) {
                numValueOf = Integer.valueOf(interactiveSongContextLIZIZ.gl1(idString));
            }
            RequestSongGoldMicrophoneState micState = getMicState();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initState.state:");
            sb3.append(micState);
            sb3.append(",singState:");
            sb3.append(numValueOf);
            C0Q5Y.LIZLLL(StringBuilderCache.release(sb3));
            if (numValueOf != null) {
                value = numValueOf.intValue();
            } else {
                value = RequestSongSingState.STATE_NOSING.getValue();
            }
            if (value == RequestSongSingState.STATE_SINGING.getValue()) {
                if (!getShowAnchorLabel()) {
                    if (micState == RequestSongGoldMicrophoneState.NOSING) {
                        LIZ(this).LIZIZ(new ShowStartSingTask(this, idString, this), 0L, false);
                    } else {
                        LIZ(this).LIZIZ(new ShowSingLabelTask(this, idString, this), 0L, false);
                    }
                } else {
                    LIZIZ(new ALambdaS846S0100000_15(this, 150));
                }
            } else if (value == RequestSongSingState.STATE_START_SING.getValue()) {
                if (micState != RequestSongGoldMicrophoneState.START_ANIM) {
                    LIZ(this).LIZIZ(new ShowStartSingTask(this, idString, this), 0L, false);
                }
            } else if (!getShowAnchorLabel()) {
                LJIILLIIL();
            } else {
                LIZIZ(new ALambdaS846S0100000_15(this, 151));
            }
            if (this.g == MicSeatScene.AUDIO_LINK_DYNAMIC_ISLAND) {
                View view = this.j;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view);
                }
                View view2 = this.i;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view2);
                }
                View view3 = this.i;
                if (view3 != null) {
                    view3.setAlpha(0.0f);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v3__res_0x7f0a9093);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v3__res_0x7f0a9093);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    return;
                }
                return;
            }
            return;
        }
        LIZIZ(new ALambdaS846S0100000_15(this, 152));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        if (r8.isEnlarged() != false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r8, boolean r9, boolean r10) {
        /*
            r7 = this;
            r2 = 1
            if (r8 == 0) goto L14
            com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo r0 = r8.getMicPosTagInfo()
            if (r0 == 0) goto L14
            long r5 = r0.getTagType()
            r3 = 3
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L14
        L13:
            return r2
        L14:
            java.lang.String r1 = r7.getMAnchorId()
            r3 = 0
            if (r8 == 0) goto L97
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r8.getUser()
            if (r0 == 0) goto L97
            java.lang.String r0 = r0.getIdString()
        L25:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5d
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto L5d
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            if (r0 == 0) goto L5d
            java.util.List r0 = r0.getOnlineUserList()
            if (r0 == 0) goto L5d
            java.util.Iterator r1 = r0.iterator()
        L45:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r1.next()
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            boolean r0 = r0.isEnlarged()
            if (r0 == 0) goto L45
            boolean r0 = r8.isEnlarged()
            if (r0 == 0) goto L13
        L5d:
            java.lang.String r1 = r7.getMAnchorId()
            if (r8 == 0) goto L6d
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r8.getUser()
            if (r0 == 0) goto L6d
            java.lang.String r3 = r0.getIdString()
        L6d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L99
            boolean r0 = r8.isEnlarged()
            if (r0 != 0) goto L99
            X.0Bxd r0 = X.C300510BjS.d
            r0.getClass()
            X.0BjS r0 = X.C309300Bxd.LIZLLL()
            if (r0 == 0) goto L99
            X.04Zt r0 = r0.al1()
            if (r0 == 0) goto L99
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto L99
            return r2
        L97:
            r0 = r3
            goto L25
        L99:
            if (r9 == 0) goto La6
            if (r8 == 0) goto La6
            boolean r0 = r8.isEnlarged()
            if (r0 != 0) goto La6
            if (r10 == 0) goto La6
            return r2
        La6:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView.LJIILIIL(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, boolean, boolean):boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RequestSongMicSeatView(Context context, AttributeSet attributeSet, boolean z, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = z;
        RequestSongGoldMicrophoneState requestSongGoldMicrophoneState = RequestSongGoldMicrophoneState.HIDDEN;
        this.b = requestSongGoldMicrophoneState;
        this.c = requestSongGoldMicrophoneState;
        this.d = GlobalHandler.LIZIZ();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(35));
        this.f = -1;
        this.g = MicSeatScene.AUDIO_LINK;
        this.v = C1621630sBy.LIZJ(53.0f);
    }

    public final void LJIILJJIL(int i, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, boolean z, boolean z2) {
        if (LJIILIIL(iLinkPlayerInfoBridge, z, z2)) {
            LIZIZ(new ALambdaS846S0100000_15(this, 155));
            return;
        }
        LJIILL();
        LJIIJJI(i, true);
        View view = this.i;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        View view2 = this.i;
        if (view2 != null) {
            C653730Pdo.LIZ(view2, (int) C0Q5Y.LIZ(this.l, String.valueOf(i)));
        }
        TextView textView = this.l;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        View view3 = this.h;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIL(view3);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView2.setAlpha(1.0f);
        }
        View view4 = this.h;
        if (view4 != null) {
            view4.setScaleX(1.0f);
            view4.setScaleY(1.0f);
            view4.setAlpha(1.0f);
        }
        TextView textView3 = this.f5838m;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView3);
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView4);
        }
        LJIJ(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView r4, android.content.Context r5, com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene r6, com.bytedance.android.live.liveinteract.view.PositionNameTv r7, com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView r8, boolean r9, boolean r10, boolean r11, boolean r12, boolean r13, X.InterfaceC664060PuT r14, int r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView.LJ(com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView, android.content.Context, com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene, com.bytedance.android.live.liveinteract.view.PositionNameTv, com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView, boolean, boolean, boolean, boolean, boolean, X.0PuT, int):void");
    }
}
