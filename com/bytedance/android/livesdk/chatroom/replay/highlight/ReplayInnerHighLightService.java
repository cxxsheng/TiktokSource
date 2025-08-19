package com.bytedance.android.livesdk.chatroom.replay.highlight;

import X.C06YB;
import X.C06YM;
import X.C07VH;
import X.C1718006hL;
import X.C1743606lT;
import X.C1743706lU;
import X.C1819006xd;
import X.C1827406yz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1669606Yx;
import X.InterfaceC1716706h8;
import X.InterfaceC1718806hT;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.VSSeekBarMarkRepelStack;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayInnerHighLightService implements InterfaceC1718806hT, C07VH {
    public final ReplayFragmentScope a;
    public final ReplayInteractionFragmentScope b;
    public final C1819006xd c;
    public final InterfaceC1669606Yx d;
    public final DataCenter e;
    public final FragmentActivity f;
    public final Lazy g;
    public C1743606lT h;
    public final Lazy i;
    public final List<EpisodeHighLight> j;
    public Function0<Pair<Integer, Integer>> k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public final C1743706lU f6297m;

    public final void LIZIZ() {
        Widget widget = (Widget) this.i.getValue();
        View view = widget.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
        View view2 = widget.contentView;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
        }
        this.l = null;
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable;
        VideoContext.getVideoContext(this.f).unregisterVideoPlayListener(this.h);
        IReplayInnerProgressService iReplayInnerProgressService = (IReplayInnerProgressService) this.g.getValue();
        if (iReplayInnerProgressService != null) {
            iReplayInnerProgressService.removeProgressChangeListener(this.f6297m);
        }
        Disposable disposable2 = this.l;
        if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = this.l) != null) {
            disposable.dispose();
        }
        this.l = null;
    }

    @Override // X.C07VH
    public final void onStart() {
        C1718006hL c1718006hLProvideContext;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Observable<Boolean> observableOnValueChanged;
        Pair<String, List<C1827406yz>> pairLIZJ;
        boolean z;
        String first;
        VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack;
        IReplayInnerProgressService iReplayInnerProgressService = (IReplayInnerProgressService) this.g.getValue();
        Disposable disposableSubscribe = null;
        if (iReplayInnerProgressService != null) {
            c1718006hLProvideContext = iReplayInnerProgressService.provideContext(this.e);
        } else {
            c1718006hLProvideContext = null;
        }
        VideoContext videoContext = VideoContext.getVideoContext(this.f);
        Episode episode = this.c.a;
        if (episode != null) {
            if (episode.highlights != null) {
                ((ArrayList) this.j).clear();
                List<EpisodeHighLight> list = this.j;
                List<EpisodeHighLight> highlights = episode.highlights;
                Intrinsics.checkNotNullExpressionValue(highlights, "highlights");
                ((ArrayList) list).addAll(highlights);
                if (c1718006hLProvideContext != null && (vSSeekBarMarkRepelStack = c1718006hLProvideContext.z) != null) {
                    pairLIZJ = vSSeekBarMarkRepelStack.LIZJ();
                } else {
                    pairLIZJ = null;
                }
                if (pairLIZJ != null && !Intrinsics.areEqual(pairLIZJ.getFirst(), "VS_HIGH_LIGHT")) {
                    z = false;
                } else {
                    z = true;
                }
                if ((true ^ ((ArrayList) this.j).isEmpty()) && z) {
                    C1743606lT c1743606lT = new C1743606lT(this.e, new ALambdaS476S0200000_3(c1718006hLProvideContext, this, 44));
                    this.h = c1743606lT;
                    videoContext.registerVideoPlayListener(c1743606lT);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCreate:fail to add HighLight size=[");
                    sb.append(((ArrayList) this.j).size());
                    sb.append("], stackState = ");
                    sb.append(z);
                    sb.append(",stackFirst = ");
                    if (pairLIZJ != null) {
                        first = pairLIZJ.getFirst();
                    } else {
                        first = null;
                    }
                    sb.append(first);
                    ALogger.e("ReplayInnerHighLightService", StringBuilderCache.release(sb));
                }
                IReplayInnerProgressService iReplayInnerProgressService2 = (IReplayInnerProgressService) this.g.getValue();
                if (iReplayInnerProgressService2 != null) {
                    iReplayInnerProgressService2.addProgressChangeListener(this.f6297m);
                }
            } else {
                return;
            }
        }
        ALogger.e("ReplayInnerHighLightService", "onCreate:null vsDataContext");
        C06YM c06ymProvideVSPlayerViewControlService = this.d.provideVSPlayerViewControlService(this.e);
        if (c06ymProvideVSPlayerViewControlService != null && (c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 290), 162));
        }
        this.l = disposableSubscribe;
    }

    @Override // X.InterfaceC1718806hT
    public final void LIZ(Function0<Pair<Integer, Integer>> info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.k = info;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.06lU] */
    public ReplayInnerHighLightService(ReplayFragmentScope replayFragmentScope, ReplayInteractionFragmentScope replayInteractionFragmentScope, C1819006xd episodeHelper, InterfaceC1669606Yx playerService) {
        Intrinsics.checkNotNullParameter(replayFragmentScope, "replayFragmentScope");
        Intrinsics.checkNotNullParameter(replayInteractionFragmentScope, "replayInteractionFragmentScope");
        Intrinsics.checkNotNullParameter(episodeHelper, "episodeHelper");
        Intrinsics.checkNotNullParameter(playerService, "playerService");
        this.a = replayFragmentScope;
        this.b = replayInteractionFragmentScope;
        this.c = episodeHelper;
        this.d = playerService;
        this.e = replayInteractionFragmentScope.getDataCenter();
        this.f = replayFragmentScope.getActivityContext();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 136));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(59));
        this.j = new ArrayList();
        this.f6297m = new InterfaceC1716706h8() { // from class: X.06lU
            @Override // X.InterfaceC1716706h8
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1716706h8
            public final void LJJIJL() {
            }

            @Override // X.InterfaceC1716706h8
            public final void LLIILZL() {
            }

            @Override // X.InterfaceC1716706h8
            public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
            }

            @Override // X.InterfaceC1716706h8
            public final void N9(boolean z) {
            }

            @Override // X.InterfaceC1716706h8
            public final void S() {
            }

            @Override // X.InterfaceC1716706h8
            public final void onPlayPause() {
            }

            @Override // X.InterfaceC1716706h8
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC1716706h8
            public final void onSeekStart() {
            }

            @Override // X.InterfaceC1716706h8
            public final void ye(float f, long j, boolean z) {
                if (z) {
                    this.a.LIZIZ();
                }
            }
        };
    }
}
