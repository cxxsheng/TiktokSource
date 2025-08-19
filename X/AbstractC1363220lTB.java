package X;

import Y.ACListenerS66S0100000_29;
import Y.AConsumerS116S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.rlv.MDLyricsSentenceItemView;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.widget.InterceptorRecyclerView;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.widget.MDLyricsSeekIndicatorView;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.widget.SmoothScrollLayoutManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S1201000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lTB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1363220lTB extends FrameLayout implements InterfaceC1362530lS4, InterfaceC2199061AvF, IMusicQueueListener {
    public int a;
    public C1363190lT8 b;
    public C2194581Ao1 c;
    public InterfaceC2193541AmL d;
    public C1362470lRy e;
    public boolean f;
    public Integer g;
    public Integer h;
    public MDLyricsSentenceItemView i;
    public long j;
    public View k;
    public MDLyricsSeekIndicatorView l;

    /* renamed from: m, reason: collision with root package name */
    public InterceptorRecyclerView f3267m;
    public SmoothScrollLayoutManager n;
    public C1362500lS1 o;
    public View.OnClickListener p;
    public final Lazy q;
    public final Lazy r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final HandlerC1363280lTH f3268t;

    public abstract Integer LJ(int i);

    public Integer getFadingEdgeLength() {
        return null;
    }

    public abstract Class<? extends C1363190lT8> getViewModelClass();

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public void setPageIndex(int i) {
    }

    public final C1362500lS1 getMAdapter() {
        return this.o;
    }

    public final C1362470lRy getMConfig() {
        return this.e;
    }

    public final Integer getMCurIndicateIndex() {
        return this.h;
    }

    public final InterceptorRecyclerView getMLyricsRlv() {
        return this.f3267m;
    }

    private final InterfaceC10770042z getMOnDispatchTouchEventListener() {
        return (InterfaceC10770042z) this.q.getValue();
    }

    public final Observer<C1234800i83> getMReqLyricsObserver() {
        return (Observer) this.r.getValue();
    }

    public final void LIZJ() {
        if (!this.f) {
            return;
        }
        if (QmiHandler.hasMessages2(this.f3268t, this.s)) {
            QmiHandler.removeMessages2(this.f3268t, this.s);
        }
        sendEmptyMessageDelayed(this.s, PageSessionHandleDelay.DEFAULT);
    }

    public final void LJFF() {
        this.f = false;
        MDLyricsSeekIndicatorView mDLyricsSeekIndicatorView = this.l;
        if (mDLyricsSeekIndicatorView != null) {
            mDLyricsSeekIndicatorView.setVisibility(8);
        }
        MDLyricsSentenceItemView mDLyricsSentenceItemView = this.i;
        if (mDLyricsSentenceItemView != null) {
            mDLyricsSentenceItemView.LIZJ(false);
        }
    }

    public final void LJI() {
        Integer indicatorLyricViewIndex;
        InterceptorRecyclerView interceptorRecyclerView = this.f3267m;
        if (interceptorRecyclerView != null && interceptorRecyclerView.getScrollState() == 0 && (indicatorLyricViewIndex = getIndicatorLyricViewIndex()) != null) {
            LJIIIZ(Integer.valueOf(indicatorLyricViewIndex.intValue()), false);
        }
    }

    public final void LJII() {
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        InterfaceC2193541AmL interfaceC2193541AmL = this.d;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL2.LJII(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.d;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.removeMusicQueueListener(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        MutableLiveData<C1234800i83> mutableLiveData;
        LJII();
        QmiHandler.removeCallbacksAndMessages2(this.f3268t, null);
        C1363190lT8 c1363190lT8 = this.b;
        if (c1363190lT8 != null && (mutableLiveData = c1363190lT8.e) != null) {
            mutableLiveData.removeObserver(getMReqLyricsObserver());
        }
        super.onDetachedFromWindow();
    }

    public final void LJIIJ() {
        InterceptorRecyclerView interceptorRecyclerView = this.f3267m;
        if (interceptorRecyclerView != null) {
            if (interceptorRecyclerView.getScrollState() == 0) {
                LIZJ();
                return;
            }
            C1362470lRy c1362470lRy = this.e;
            c1362470lRy.getClass();
            if (c1362470lRy instanceof C1362620lSD) {
                this.f = true;
                MDLyricsSeekIndicatorView mDLyricsSeekIndicatorView = this.l;
                if (mDLyricsSeekIndicatorView != null) {
                    mDLyricsSeekIndicatorView.setVisibility(0);
                }
                MDLyricsSentenceItemView mDLyricsSentenceItemView = this.i;
                if (mDLyricsSentenceItemView != null) {
                    mDLyricsSentenceItemView.LIZJ(true);
                }
            }
            LJIIJJI();
        }
    }

    private final Integer getIndicatorLyricViewIndex() {
        ArrayList<C1362540lS5> arrayList;
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int i;
        int iLJ = this.e.LJ();
        C1362500lS1 c1362500lS1 = this.o;
        if (c1362500lS1 != null && (arrayList = c1362500lS1.c) != null) {
            InterceptorRecyclerView interceptorRecyclerView = this.f3267m;
            if (interceptorRecyclerView != null) {
                layoutManager = interceptorRecyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
                return null;
            }
            int iLIZLLL = (int) (iLJ + (this.e.LIZLLL() * 0.5f));
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition == null) {
                return null;
            }
            int iAbs = Math.abs(viewFindViewByPosition.getTop());
            Iterator<C1362540lS5> it = arrayList.iterator();
            int i2 = 0;
            int i3 = 0;
            while (it.hasNext()) {
                C1362540lS5 next = it.next();
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1362540lS5 c1362540lS5 = next;
                if (i2 >= iFindFirstVisibleItemPosition) {
                    if (i2 == iFindFirstVisibleItemPosition) {
                        i = c1362540lS5.LIZJ - iAbs;
                    } else {
                        i = c1362540lS5.LIZJ;
                    }
                    i3 += i;
                    if (i3 > iLIZLLL) {
                        return Integer.valueOf(i2);
                    }
                }
                i2 = i4;
            }
        }
        return null;
    }

    public final void LIZ() {
        Integer indicatorLyricViewIndex;
        MDLyricsSentenceItemView mDLyricsSentenceItemView;
        C1362470lRy c1362470lRy = this.e;
        c1362470lRy.getClass();
        if ((c1362470lRy instanceof C1362620lSD) && (indicatorLyricViewIndex = getIndicatorLyricViewIndex()) != null) {
            int iIntValue = indicatorLyricViewIndex.intValue();
            Integer num = this.h;
            if (num != null && num.intValue() == iIntValue) {
                return;
            }
            this.h = Integer.valueOf(iIntValue);
            MDLyricsSentenceItemView mDLyricsSentenceItemView2 = this.i;
            if (mDLyricsSentenceItemView2 != null) {
                mDLyricsSentenceItemView2.LIZJ(false);
            }
            SmoothScrollLayoutManager smoothScrollLayoutManager = this.n;
            View viewFindViewByPosition = null;
            if (smoothScrollLayoutManager != null) {
                viewFindViewByPosition = smoothScrollLayoutManager.findViewByPosition(iIntValue);
            }
            if ((viewFindViewByPosition instanceof MDLyricsSentenceItemView) && (mDLyricsSentenceItemView = (MDLyricsSentenceItemView) viewFindViewByPosition) != null) {
                mDLyricsSentenceItemView.LIZJ(true);
                this.i = mDLyricsSentenceItemView;
            }
        }
    }

    public final void LJIIJJI() {
        Integer indicatorLyricViewIndex;
        C1362540lS5 c1362540lS5;
        ArrayList<C1362540lS5> arrayList;
        C1362470lRy c1362470lRy = this.e;
        c1362470lRy.getClass();
        if ((c1362470lRy instanceof C1362620lSD) && (indicatorLyricViewIndex = getIndicatorLyricViewIndex()) != null) {
            int iIntValue = indicatorLyricViewIndex.intValue();
            C1362500lS1 c1362500lS1 = this.o;
            if (c1362500lS1 != null && (arrayList = c1362500lS1.c) != null) {
                c1362540lS5 = (C1362540lS5) CollectionsKt___CollectionsKt.getOrNull(arrayList, iIntValue);
            } else {
                c1362540lS5 = null;
            }
            Intrinsics.checkNotNull(c1362540lS5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.bean.MDItemViewInfo");
            if (c1362540lS5.LIZ != 3) {
                return;
            }
            long j = c1362540lS5.LIZIZ.LIZIZ;
            MDLyricsSeekIndicatorView mDLyricsSeekIndicatorView = this.l;
            if (mDLyricsSeekIndicatorView != null) {
                mDLyricsSeekIndicatorView.a = j;
                TextView textView = mDLyricsSeekIndicatorView.b;
                if (textView != null) {
                    textView.setText(C1103804Dh.LIZLLL(j));
                }
            }
        }
    }

    public final void LJIIIIZZ() {
        MDMusic music;
        String id;
        C0IID c0iid;
        Long lValueOf;
        String lrcUrl;
        C2194521Anv c2194521Anv;
        MDMediaStruct mDMediaStruct;
        MutableLiveData<C1234800i83> mutableLiveData;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        this.f = false;
        this.g = -1;
        this.h = -1;
        Integer numValueOf = null;
        this.i = null;
        LJII();
        InterfaceC2193541AmL interfaceC2193541AmL = this.d;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL2.LJIJ(this);
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.d;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            abstractC2194381AnhLJLLLL.addMusicQueueListener(this);
        }
        C1363190lT8 c1363190lT8 = this.b;
        if (c1363190lT8 != null && (mutableLiveData = c1363190lT8.e) != null) {
            mutableLiveData.observeForever(getMReqLyricsObserver());
        }
        C1363190lT8 c1363190lT82 = this.b;
        if (c1363190lT82 != null) {
            C2194581Ao1 c2194581Ao1 = this.c;
            if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null && (mDMediaStruct = c2194521Anv.LIZ) != null) {
                music = mDMediaStruct.getMusic();
            } else {
                music = null;
            }
            C2194581Ao1 c2194581Ao12 = this.c;
            if (c2194581Ao12 != null) {
                id = c2194581Ao12.getId();
            } else {
                id = null;
            }
            int iHashCode = hashCode();
            RenamedLruCache<String, C0IID> renamedLruCache = C1375030lmE.LIZ;
            if (music != null && !TextUtils.isEmpty(music.getMid()) && !TextUtils.isEmpty(music.getLrcUrl())) {
                String mid = music.getMid();
                if (mid == null) {
                    mid = "";
                }
                c0iid = C1375030lmE.LIZ.get(mid);
                if (c0iid == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request  ->  mediaStructId is: ");
                    sb.append(id);
                    sb.append(",  musicId is: ");
                    if (music != null) {
                        lValueOf = Long.valueOf(music.getId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(",  Lyric_url is: ");
                    if (music != null) {
                        lrcUrl = music.getLrcUrl();
                    } else {
                        lrcUrl = null;
                    }
                    sb.append(lrcUrl);
                    sb.append(",  Lyric_type is: ");
                    if (music != null) {
                        numValueOf = Integer.valueOf(music.getLrcType());
                    }
                    sb.append(numValueOf);
                    sb.append(",  no lyrics in cache !!  to get from server");
                    Logger.d("MDLyricsViewModel", StringBuilderCache.release(sb));
                    Disposable disposableSubscribe = C1375030lmE.LIZ(music).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS22S1201000_29(c1363190lT82, id, iHashCode, music, 0), 47), new AConsumerS116S0100000_29((Function1) new ALambdaS22S1201000_29(c1363190lT82, id, iHashCode, music, 1), 47));
                    if (disposableSubscribe != null) {
                        C2189431Afi.LIZ(disposableSubscribe, c1363190lT82);
                        return;
                    }
                    return;
                }
            } else {
                c0iid = new C0IID(0);
            }
            c1363190lT82.Zk1(new C1234800i83(id, iHashCode, c1363190lT82.Yk1(c0iid)), music);
        }
    }

    public final void setMAdapter(C1362500lS1 c1362500lS1) {
        this.o = c1362500lS1;
    }

    public final void setMCurIndicateIndex(Integer num) {
        this.h = num;
    }

    public final void setMLyricsRlv(InterceptorRecyclerView interceptorRecyclerView) {
        this.f3267m = interceptorRecyclerView;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    public final void setMConfig(C1362470lRy c1362470lRy) {
        Intrinsics.checkNotNullParameter(c1362470lRy, "<set-?>");
        this.e = c1362470lRy;
    }

    public final void setItemClickListener(View.OnClickListener onClickListener) {
        this.p = onClickListener;
        C1362500lS1 c1362500lS1 = this.o;
        if (c1362500lS1 != null) {
            c1362500lS1.d = onClickListener;
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        if (seekState == SeekState.SEEK_SUCCESS) {
            long j = this.j;
            if (j >= 0) {
                LIZIZ(LIZLLL(j));
            }
        }
    }

    public void setDataSource(C2194581Ao1 c2194581Ao1) {
        this.f = false;
        this.g = -1;
        this.h = -1;
        this.i = null;
        this.c = c2194581Ao1;
    }

    public final void LIZIZ(Integer num) {
        MDLyricsSentenceItemView mDLyricsSentenceItemView;
        MDLyricsSentenceItemView mDLyricsSentenceItemView2;
        if (num != null && !Intrinsics.areEqual(this.g, num)) {
            C1362500lS1 c1362500lS1 = this.o;
            View viewFindViewByPosition = null;
            if (c1362500lS1 != null) {
                mDLyricsSentenceItemView = c1362500lS1.a;
            } else {
                mDLyricsSentenceItemView = null;
            }
            SmoothScrollLayoutManager smoothScrollLayoutManager = this.n;
            if (smoothScrollLayoutManager != null) {
                viewFindViewByPosition = smoothScrollLayoutManager.findViewByPosition(num.intValue());
            }
            if ((viewFindViewByPosition instanceof MDLyricsSentenceItemView) && (mDLyricsSentenceItemView2 = (MDLyricsSentenceItemView) viewFindViewByPosition) != null) {
                this.g = num;
                if (mDLyricsSentenceItemView != null) {
                    mDLyricsSentenceItemView.LIZIZ();
                }
                mDLyricsSentenceItemView2.LIZ();
                C1362500lS1 c1362500lS12 = this.o;
                if (c1362500lS12 != null) {
                    c1362500lS12.a = mDLyricsSentenceItemView2;
                }
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.MDAbsLyricsView", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_MDAbsLyricsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPlayPage(InterfaceC2193541AmL playPage) {
        Fragment fragment;
        MutableLiveData<C1234800i83> mutableLiveData;
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.d = playPage;
        if ((playPage instanceof Fragment) && (fragment = (Fragment) playPage) != null && fragment.getActivity() != null) {
            Object obj = this.d;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            C1363190lT8 c1363190lT8 = (C1363190lT8) ViewModelProviders.of((Fragment) obj).get(getViewModelClass());
            this.b = c1363190lT8;
            if (c1363190lT8 != null && (mutableLiveData = c1363190lT8.e) != null) {
                mutableLiveData.observeForever(getMReqLyricsObserver());
            }
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        String id;
        C1362500lS1 c1362500lS1;
        ArrayList<C1362540lS5> arrayList;
        MDLyricsSentenceItemView mDLyricsSentenceItemView;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        C2194581Ao1 c2194581Ao1 = this.c;
        String id2 = null;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.d;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL.getCurrent()) != null) {
            id2 = current.getId();
        }
        if (Intrinsics.areEqual(id, id2) && currentState == PlaybackState.PLAYBACK_STATE_STOPPED && (c1362500lS1 = this.o) != null && (arrayList = c1362500lS1.c) != null && arrayList.size() > 0) {
            C1362500lS1 c1362500lS12 = this.o;
            if (c1362500lS12 != null && (mDLyricsSentenceItemView = c1362500lS12.a) != null) {
                mDLyricsSentenceItemView.LIZIZ();
            }
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0lTE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jLongValue;
                    MusicPreviewInfoStruct previewInfoStruct;
                    Long startMs;
                    C2194581Ao1 c2194581Ao12 = this.a.c;
                    if (c2194581Ao12 != null && (previewInfoStruct = c2194581Ao12.getPreviewInfoStruct()) != null && (startMs = previewInfoStruct.getStartMs()) != null) {
                        jLongValue = startMs.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    this.a.LJIIIZ(Integer.valueOf((int) jLongValue), false);
                    MDLyricsSentenceItemView mDLyricsSentenceItemView2 = this.a.i;
                    if (mDLyricsSentenceItemView2 != null) {
                        mDLyricsSentenceItemView2.LIZJ(false);
                    }
                }
            }, 300L);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
        C2194581Ao1 c2194581Ao1;
        String id;
        long jLongValue;
        MusicPreviewInfoStruct previewInfoStruct;
        Long startMs;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        C2194581Ao1 current;
        if (getVisibility() != 8 && (c2194581Ao1 = this.c) != null && c2194581Ao1.getId() != null) {
            C2194581Ao1 c2194581Ao12 = this.c;
            String id2 = null;
            if (c2194581Ao12 != null) {
                id = c2194581Ao12.getId();
            } else {
                id = null;
            }
            InterfaceC2193541AmL interfaceC2193541AmL = this.d;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (current = abstractC2194381AnhLJLLLL.getCurrent()) != null) {
                id2 = current.getId();
            }
            if (!Intrinsics.areEqual(id, id2) || this.j > j) {
                return;
            }
            C2194581Ao1 c2194581Ao13 = this.c;
            if (c2194581Ao13 != null && (previewInfoStruct = c2194581Ao13.getPreviewInfoStruct()) != null && (startMs = previewInfoStruct.getStartMs()) != null) {
                jLongValue = startMs.longValue();
            } else {
                jLongValue = 0;
            }
            long j2 = jLongValue + j;
            this.j = -1L;
            if (this.f) {
                LIZIZ(LIZLLL(j2));
            } else {
                LJIIIZ(LIZLLL(j2), true);
            }
        }
    }

    public void setConfig(C1362470lRy config) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        InterfaceC10770042z mOnDispatchTouchEventListener;
        Intrinsics.checkNotNullParameter(config, "config");
        this.e = config;
        C1362500lS1 c1362500lS1 = this.o;
        if (c1362500lS1 != null) {
            c1362500lS1.b = config;
        }
        C1363190lT8 c1363190lT8 = this.b;
        if (c1363190lT8 != null) {
            c1363190lT8.bl1(config);
        }
        InterceptorRecyclerView interceptorRecyclerView = this.f3267m;
        ViewGroup.LayoutParams layoutParams = null;
        if (interceptorRecyclerView != null) {
            interceptorRecyclerView.getLayoutParams().width = this.e.LJIIJ();
            interceptorRecyclerView.setDisableTouchScroll(this.e.LIZIZ());
            C1362470lRy c1362470lRy = this.e;
            c1362470lRy.getClass();
            if (c1362470lRy instanceof C1362620lSD) {
                mOnDispatchTouchEventListener = getMOnDispatchTouchEventListener();
            } else {
                mOnDispatchTouchEventListener = null;
            }
            interceptorRecyclerView.setOnDispatchTouchEventListener(mOnDispatchTouchEventListener);
        }
        MDLyricsSeekIndicatorView mDLyricsSeekIndicatorView = this.l;
        if (mDLyricsSeekIndicatorView != null) {
            layoutParams = mDLyricsSeekIndicatorView.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = this.e.LJ();
        }
    }

    public final void setLyricsInfo(ArrayList<C1362540lS5> arrayList) {
        long jLongValue;
        int iIntValue;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Long lLJIIIIZZ;
        C1362500lS1 c1362500lS1 = this.o;
        if (c1362500lS1 != null) {
            c1362500lS1.c.clear();
            if (arrayList != null && arrayList.size() > 0 && arrayList != null) {
                c1362500lS1.c.addAll(arrayList);
            }
            c1362500lS1.notifyDataSetChanged();
        }
        if (arrayList != null && arrayList.size() > 0) {
            InterfaceC2193541AmL interfaceC2193541AmL = this.d;
            if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (lLJIIIIZZ = abstractC2194381AnhLJLLLL.LJIIIIZZ()) != null) {
                jLongValue = lLJIIIIZZ.longValue();
            } else {
                jLongValue = 0;
            }
            Integer numLIZLLL = LIZLLL(jLongValue);
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numLJ = LJ(iIntValue);
            if (numLJ != null) {
                int iIntValue2 = numLJ.intValue();
                InterceptorRecyclerView interceptorRecyclerView = this.f3267m;
                if (interceptorRecyclerView != null) {
                    interceptorRecyclerView.scrollBy(0, iIntValue2);
                }
                LIZIZ(Integer.valueOf(iIntValue));
            }
        }
    }

    public final Integer LIZLLL(long j) {
        ArrayList<C1362540lS5> arrayList;
        C1362500lS1 c1362500lS1 = this.o;
        C1362540lS5 c1362540lS5 = null;
        if (c1362500lS1 != null && (arrayList = c1362500lS1.c) != null) {
            Iterator<C1362540lS5> it = arrayList.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (it.next().LIZ == 3) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            C1362540lS5 c1362540lS52 = (C1362540lS5) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
            if (c1362540lS52 == null) {
                return null;
            }
            C1362550lS6 c1362550lS6 = c1362540lS52.LIZIZ;
            long j2 = c1362550lS6.LIZIZ;
            if (j < c1362550lS6.LIZJ && j2 <= j) {
                Iterator<C1362540lS5> it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    C1362540lS5 next = it2.next();
                    if (next.LIZLLL) {
                        c1362540lS5 = next;
                        break;
                    }
                }
                C1362540lS5 c1362540lS53 = c1362540lS5;
                if (j <= 500 && j < c1362540lS52.LIZIZ.LIZJ) {
                    if (c1362540lS53 != null) {
                        c1362540lS53.LIZLLL = false;
                    }
                    c1362540lS52.LIZLLL = false;
                    return 0;
                }
                if (c1362540lS53 != null) {
                    c1362540lS53.LIZLLL = false;
                }
                c1362540lS52.LIZLLL = true;
                return Integer.valueOf(i);
            }
            Iterator<C1362540lS5> it3 = arrayList.iterator();
            int i2 = 0;
            while (it3.hasNext()) {
                C1362540lS5 next2 = it3.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1362540lS5 c1362540lS54 = next2;
                if (c1362540lS54.LIZ == 3) {
                    C1362550lS6 c1362550lS62 = c1362540lS54.LIZIZ;
                    long j3 = c1362550lS62.LIZIZ;
                    long j4 = c1362550lS62.LIZJ;
                    if (j3 <= j && j < j4) {
                        Iterator<C1362540lS5> it4 = arrayList.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            C1362540lS5 next3 = it4.next();
                            if (next3.LIZLLL) {
                                c1362540lS5 = next3;
                                break;
                            }
                        }
                        C1362540lS5 c1362540lS55 = c1362540lS5;
                        if (c1362540lS55 != null) {
                            c1362540lS55.LIZLLL = false;
                        }
                        c1362540lS54.LIZLLL = true;
                        return Integer.valueOf(i2);
                    }
                }
                i2 = i3;
            }
        }
        return null;
    }

    public final void LJIIIZ(Integer num, boolean z) {
        if (num != null) {
            num.intValue();
            Integer numLJ = LJ(num.intValue());
            if (numLJ != null) {
                int iIntValue = numLJ.intValue();
                if (z) {
                    LIZIZ(num);
                }
                InterceptorRecyclerView interceptorRecyclerView = this.f3267m;
                if (interceptorRecyclerView != null) {
                    interceptorRecyclerView.smoothScrollBy(0, iIntValue);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1363220lTB(Context context, AttributeSet attributeSet) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new C1362470lRy();
        this.g = -1;
        this.h = -1;
        this.j = -1L;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 249));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 250));
        this.s = 1;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0lTH
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i = msg.what;
                    AbstractC1363220lTB abstractC1363220lTB = this.r;
                    if (i == abstractC1363220lTB.s) {
                        abstractC1363220lTB.LJFF();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "MDAbsLyricsView_<init>");
        this.f3268t = (HandlerC1363280lTH) transmitHandler;
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2459, this, true);
        this.l = (MDLyricsSeekIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xm4);
        this.f3267m = (InterceptorRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qbo);
        Integer fadingEdgeLength = getFadingEdgeLength();
        if (fadingEdgeLength != null) {
            int iIntValue = fadingEdgeLength.intValue();
            InterceptorRecyclerView interceptorRecyclerView = this.f3267m;
            if (interceptorRecyclerView != null) {
                interceptorRecyclerView.setFadingEdgeLength(iIntValue);
            }
        }
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hom);
        MDLyricsSeekIndicatorView mDLyricsSeekIndicatorView = this.l;
        if (mDLyricsSeekIndicatorView != null) {
            layoutParams = mDLyricsSeekIndicatorView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = this.e.LJ();
        }
        MDLyricsSeekIndicatorView mDLyricsSeekIndicatorView2 = this.l;
        if (mDLyricsSeekIndicatorView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mDLyricsSeekIndicatorView2, new ACListenerS66S0100000_29(this, 25));
        }
        this.n = new SmoothScrollLayoutManager(getContext());
        C1362500lS1 c1362500lS1 = new C1362500lS1();
        c1362500lS1.d = this.p;
        this.o = c1362500lS1;
        final InterceptorRecyclerView interceptorRecyclerView2 = this.f3267m;
        if (interceptorRecyclerView2 != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.e.LJIIJ(), -2);
            layoutParams2.gravity = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interceptorRecyclerView2, layoutParams2);
            interceptorRecyclerView2.setLayoutManager(this.n);
            interceptorRecyclerView2.setAdapter(this.o);
            interceptorRecyclerView2.setItemAnimator(null);
            interceptorRecyclerView2.setDisableTouchScroll(this.e.LIZIZ());
            interceptorRecyclerView2.addOnScrollListener(new ASListenerS19S0100000_29(this, 2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(interceptorRecyclerView2.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0lTD
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    long jLongValue;
                    int iIntValue2;
                    AbstractC2194381Anh abstractC2194381AnhLJLLLL;
                    Long lLJIIIIZZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(interceptorRecyclerView2.getViewTreeObserver(), this);
                    AbstractC1363220lTB abstractC1363220lTB = this;
                    InterfaceC2193541AmL interfaceC2193541AmL = abstractC1363220lTB.d;
                    if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (lLJIIIIZZ = abstractC2194381AnhLJLLLL.LJIIIIZZ()) != null) {
                        jLongValue = lLJIIIIZZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Integer numLIZLLL = abstractC1363220lTB.LIZLLL(jLongValue);
                    if (numLIZLLL != null) {
                        iIntValue2 = numLIZLLL.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    Integer numLJ = abstractC1363220lTB.LJ(iIntValue2);
                    if (numLJ != null) {
                        int iIntValue3 = numLJ.intValue();
                        InterceptorRecyclerView interceptorRecyclerView3 = abstractC1363220lTB.f3267m;
                        if (interceptorRecyclerView3 != null) {
                            interceptorRecyclerView3.scrollBy(0, iIntValue3);
                        }
                        abstractC1363220lTB.LIZIZ(Integer.valueOf(iIntValue2));
                    }
                }
            });
        }
    }
}
