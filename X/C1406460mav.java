package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayController;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.AudioPlayerState;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mute.api.IVoiceSceneService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406460mav implements InterfaceC1406930mbg, ByteXGenericLifecycleObserver {
    public final Context a;
    public final View b;
    public C1406500maz c;
    public C1399130mP6 d;
    public AudioPlayController e;
    public final MutableLiveData<Aweme> f;
    public C1406650mbE g;
    public boolean h;
    public final Lazy i;
    public C1406480max j;
    public final C1405250mYy k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        IAudioPlayerContext iAudioPlayerContext;
        C1399130mP6 c1399130mP6 = this.d;
        if (c1399130mP6 != null && (iAudioPlayerContext = c1399130mP6.b) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Lifecycle onResume: needContinueAudioPlay: ");
            sb.append(this.h);
            sb.append(",playerStatus: ");
            sb.append(iAudioPlayerContext.getState());
            ALog.d("MomentAudioBubbleWidget", StringBuilderCache.release(sb));
            if (this.h && iAudioPlayerContext.getState() == AudioPlayerState.STATE_PAUSED) {
                this.h = false;
                iAudioPlayerContext.LIZIZ();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        IAudioPlayerContext iAudioPlayerContext;
        AudioPlayerState state;
        IAudioPlayerContext iAudioPlayerContext2;
        C1399130mP6 c1399130mP6 = this.d;
        if (c1399130mP6 != null && (iAudioPlayerContext = c1399130mP6.b) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Lifecycle onStop: playerStatus: ");
            sb.append(iAudioPlayerContext.getState());
            ALog.d("MomentAudioBubbleWidget", StringBuilderCache.release(sb));
            C1399130mP6 c1399130mP62 = this.d;
            if (c1399130mP62 != null && (iAudioPlayerContext2 = c1399130mP62.b) != null) {
                state = iAudioPlayerContext2.getState();
            } else {
                state = null;
            }
            if (state == AudioPlayerState.STATE_PLAYING) {
                this.h = true;
                iAudioPlayerContext.tryPause();
            }
        }
    }

    @Override // X.InterfaceC1406930mbg
    public final void unBind() {
        ComponentActivity componentActivity;
        Activity activityLIZ = ContextExtKt.LIZ(this.a);
        if ((activityLIZ instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityLIZ) != null) {
            componentActivity.getLifecycle().removeObserver(this);
            AudioPlayController audioPlayController = this.e;
            if (audioPlayController != null) {
                audioPlayController.tryStop();
            }
            AudioPlayController audioPlayController2 = this.e;
            if (audioPlayController2 != null) {
                audioPlayController2.LJ(this.k);
            }
            AudioPlayController audioPlayController3 = this.e;
            if (audioPlayController3 != null) {
                audioPlayController3.unbind();
            }
            IVoiceSceneService iVoiceSceneService = (IVoiceSceneService) this.i.getValue();
            if (iVoiceSceneService != null) {
                iVoiceSceneService.LIZIZ(this.j);
            }
            this.e = null;
            this.c = null;
        }
    }

    public final C1406470maw LIZIZ(InterfaceC1400810mRo momentAweme) {
        IAudioViewContext iAudioViewContextBindUI;
        C1406500maz c1406500maz = this.c;
        if (c1406500maz != null) {
            C1400830mRq c1400830mRq = new C1400830mRq(momentAweme);
            C1406510mb0 c1406510mb0 = new C1406510mb0(this.a);
            Intrinsics.checkNotNullParameter(momentAweme, "momentAweme");
            c1406510mb0.LIZJ = momentAweme;
            iAudioViewContextBindUI = c1406500maz.bindUI(c1400830mRq, c1406510mb0);
        } else {
            iAudioViewContextBindUI = null;
        }
        return (C1406470maw) iAudioViewContextBindUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01d4  */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0max] */
    @Override // X.InterfaceC1406930mbg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.closefriends.notes.NotesInfo r10) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1406460mav.LIZ(com.ss.android.ugc.aweme.closefriends.notes.NotesInfo):void");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0mYy] */
    public C1406460mav(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.f = new MutableLiveData<>();
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(77));
        final ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 197);
        this.k = new InterfaceC1685030tqE(aLambdaS860S0100000_29) { // from class: X.0mYy
            public final Function0<InterfaceC1400690mRc> LIZ;
            public long LIZIZ;
            public int LIZJ;
            public boolean LIZLLL;
            public String LJ;

            @Override // X.InterfaceC1685030tqE
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void LJIJI() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void X0() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void j1() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void onBuffering(boolean z) {
            }

            @Override // X.InterfaceC1685030tqE
            public final void onPlayStop() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void onReplay() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void onSeekStart() {
            }

            @Override // X.InterfaceC1685030tqE
            public final void onPause() {
                if (this.LIZIZ == -1) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
                this.LIZIZ = -1L;
                this.LIZLLL = false;
                C1406280mad.LIZJ(this.LIZ.invoke(), jCurrentTimeMillis, this.LIZLLL, "from_beginning", this.LIZJ);
            }

            @Override // X.InterfaceC1685030tqE
            public final void onRenderFirstFrame() {
                Aweme awemeLJII;
                ALog.d("MomentAudioPlayListener", "onRenderFirstFrame");
                this.LIZLLL = true;
                C1406280mad.LIZIZ(this.LIZ.invoke(), this.LIZLLL, this.LJ);
                C1407050mbs c1407050mbs = C1407050mbs.LIZIZ;
                InterfaceC1400690mRc interfaceC1400690mRcInvoke = this.LIZ.invoke();
                if (interfaceC1400690mRcInvoke != null) {
                    awemeLJII = interfaceC1400690mRcInvoke.LJII();
                } else {
                    awemeLJII = null;
                }
                c1407050mbs.Rc(awemeLJII);
                this.LIZIZ = System.currentTimeMillis();
            }

            @Override // X.InterfaceC1685030tqE
            public final void onResume() {
                ALog.d("MomentAudioPlayListener", "onResume");
                this.LJ = "continue";
                C1406280mad.LIZIZ(this.LIZ.invoke(), this.LIZLLL, this.LJ);
                this.LIZIZ = System.currentTimeMillis();
            }

            @Override // X.InterfaceC1685030tqE
            public final void onPlayCompleted() {
                InterfaceC1400690mRc interfaceC1400690mRcInvoke;
                Aweme awemeLJII;
                Integer num;
                String authorUid;
                String str;
                String strLJIIJJI;
                int awemeType;
                String str2;
                Aweme awemeLJII2;
                Aweme awemeLJII3;
                Aweme awemeLJII4;
                Aweme awemeLJII5;
                ALog.d("MomentAudioPlayListener", "onPlayCompleted");
                if (this.LIZIZ != -1 && (interfaceC1400690mRcInvoke = this.LIZ.invoke()) != null && (awemeLJII = interfaceC1400690mRcInvoke.LJII()) != null && (num = awemeLJII.duration) != null) {
                    int iIntValue = num.intValue();
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
                    this.LIZIZ = -1L;
                    long j = iIntValue;
                    if (jCurrentTimeMillis <= j) {
                        j = jCurrentTimeMillis;
                    }
                    C1406280mad.LIZJ(this.LIZ.invoke(), j, this.LIZLLL, this.LJ, 100);
                    InterfaceC1400690mRc interfaceC1400690mRcInvoke2 = this.LIZ.invoke();
                    boolean z = this.LIZLLL;
                    String playType = this.LJ;
                    Intrinsics.checkNotNullParameter(playType, "playType");
                    Integer num2 = null;
                    if (interfaceC1400690mRcInvoke2 != null && (awemeLJII5 = interfaceC1400690mRcInvoke2.LJII()) != null) {
                        authorUid = awemeLJII5.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (zAreEqual) {
                        str = "my_notes_cell";
                    } else {
                        str = "notes_cell";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    if (interfaceC1400690mRcInvoke2 != null) {
                        strLJIIJJI = interfaceC1400690mRcInvoke2.LJIIJJI();
                    } else {
                        strLJIIJJI = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", strLJIIJJI);
                    eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid);
                    if (interfaceC1400690mRcInvoke2 != null && (awemeLJII4 = interfaceC1400690mRcInvoke2.LJII()) != null) {
                        awemeType = awemeLJII4.getAwemeType();
                    } else {
                        awemeType = 122;
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                    String str3 = ProfileManager.VERSION;
                    if (!zAreEqual) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_host", str2);
                    if (interfaceC1400690mRcInvoke2 != null) {
                        awemeLJII2 = interfaceC1400690mRcInvoke2.LJII();
                    } else {
                        awemeLJII2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("privacy_status", C1402410mUO.LIZLLL(awemeLJII2));
                    if (interfaceC1400690mRcInvoke2 != null && (awemeLJII3 = interfaceC1400690mRcInvoke2.LJII()) != null) {
                        num2 = awemeLJII3.duration;
                    }
                    eventMapBuilderNewBuilder.appendParam("voice_duration", num2);
                    eventMapBuilderNewBuilder.appendParam("is_autoplay", 1);
                    if (!z) {
                        str3 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_autoplay", str3);
                    eventMapBuilderNewBuilder.appendParam("play_type", playType);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_moment_play_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "mobVoiceMomentPlayFinish", "(Lcom/ss/android/ugc/aweme/closefriends/moment3/feed/model/aweme/MomentAweme;ZLjava/lang/String;)V", "0");
                }
            }

            @Override // X.InterfaceC1685030tqE
            public final void k1(AudioPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS860S0100000_29, "momentAweme");
                this.LIZ = aLambdaS860S0100000_29;
                this.LIZIZ = -1L;
                this.LIZJ = -1;
                this.LIZLLL = true;
                this.LJ = "from_beginning";
            }

            @Override // X.InterfaceC1685030tqE
            public final void LLILZ(long j, long j2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayProgressChange position = ");
                sb.append(j);
                sb.append(", duration = ");
                sb.append(j2);
                ALog.d("MomentAudioPlayListener", StringBuilderCache.release(sb));
                this.LIZJ = (int) ((j / j2) * 100);
            }
        };
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d108a);
            View viewInflate = viewStub.inflate();
            if (viewInflate != null) {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a_c_res_0x7f0a0c4c);
                if (viewGroup != null) {
                    this.c = new C1406500maz(viewGroup);
                } else {
                    viewGroup = null;
                }
                this.b = viewGroup;
                Context context2 = viewInflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1399120mP5 c1399120mP5 = new C1399120mP5(context2, viewInflate);
                C1406500maz c1406500maz = this.c;
                if (c1406500maz != null) {
                    c1406500maz.bindPlayControlView(c1399120mP5);
                }
            }
        }
    }
}
