package X;

import Y.AObserverS237S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.context.VideoContext;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.07PJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07PJ extends LiveRecyclableWidget implements InterfaceC1912107Ue {
    public final String a;
    public ViewGroup b;
    public VideoContext c;
    public final LinkedHashMap<PaidSceneEnum, C07PL> d;
    public C07PL e;
    public PaidSceneEnum f;

    @Override // X.InterfaceC1912107Ue
    public final String Q4(String targetResolutionName, boolean z) {
        Intrinsics.checkNotNullParameter(targetResolutionName, "targetResolutionName");
        return null;
    }

    @Override // X.InterfaceC1912107Ue
    public final IQuality h1(String sdkKey) {
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        return null;
    }

    @Override // X.InterfaceC1912107Ue
    public final void n4() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public final C07PA Ig() {
        return C07NN.LIZLLL(this.dataCenter);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        if (Ig().getPaidSceneViewEntry().isInRoom()) {
            Ig().Lg(InterfaceC1912107Ue.class, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy register null, paidManageService:");
            sb.append(Ig());
            Jg(StringBuilderCache.release(sb));
        } else {
            ALogger.e(this.a, "wtf!!! onDestroy register in preview,skip register null");
        }
        this.e = null;
        this.f = null;
    }

    public final void Kg() {
        int iIntValue;
        Integer num;
        int i;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Object videoViewParams = dataCenter.get("live_render_view_params");
            if (videoViewParams == null) {
                int iLJFF = (int) ((C847640X6x.LJFF() / 16.0f) * 9);
                if (PadConfigUtils.LIZJ()) {
                    i = 90;
                } else {
                    i = 94;
                }
                videoViewParams = new VideoViewParams(-1, iLJFF, UtilityKotlinExtentionsKt.LIZJ(i), 0.0f);
            }
            VideoViewParams videoViewParams2 = (VideoViewParams) videoViewParams;
            DataCenter dataCenter2 = this.dataCenter;
            int iLIZ = 0;
            if (dataCenter2 != null && (num = (Integer) dataCenter2.get("interaction_layer_margin_top", (String) 0)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (C1503405np.LIZIZ && C1503405np.LIZJ) {
                if (C1503405np.LIZJ()) {
                    iLIZ = C1503405np.LIZ(getContext());
                }
                iIntValue = iLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adjustLayoutParams width : ");
            sb.append(videoViewParams2.a);
            sb.append(" , height : ");
            sb.append(videoViewParams2.b);
            sb.append(" , topMargin : ");
            sb.append(videoViewParams2.c + iIntValue);
            Jg(StringBuilderCache.release(sb));
            C07PL c07pl = this.e;
            if (c07pl != null) {
                c07pl.ya(videoViewParams2.a, videoViewParams2.b, videoViewParams2.c + iIntValue);
            }
        }
    }

    public final void Jg(String str) {
        ALogger.i(this.a, str);
    }

    public C07PJ(Episode episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayContainerWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.a = StringBuilderCache.release(sb);
        this.d = new LinkedHashMap<>();
    }

    @Override // X.InterfaceC1912107Ue
    public final boolean La(PaidSceneEnum paidScene) {
        C07PL c07pl;
        ViewParent parent;
        C07PL c07pl2;
        View view;
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        if ((paidScene != PaidSceneEnum.ALL && this.f != paidScene) || (c07pl = this.e) == null) {
            return false;
        }
        View view2 = c07pl.getView();
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if (!Intrinsics.areEqual(parent, this.b) || (c07pl2 = this.e) == null || (view = c07pl2.getView()) == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        if (Ig().getPaidSceneViewEntry().isInRoom()) {
            Ig().Lg(InterfaceC1912107Ue.class, this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStart register instance:");
            sb.append(this);
            sb.append(", paidManageService:");
            sb.append(Ig());
            Jg(StringBuilderCache.release(sb));
        } else {
            ALogger.e(this.a, "wtf!!! onStart register in preview,skip register");
        }
        this.c = VideoContext.getVideoContext(this.context);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("live_render_view_params", new AObserverS237S0100000_3(this, 16));
        }
    }

    @Override // X.InterfaceC1912107Ue
    public final void c3(PaidSceneEnum paidScene) {
        Sequence<View> sequenceLJII;
        Object objFirstOrNull;
        ViewGroup viewGroup;
        Integer numValueOf;
        Sequence<View> sequenceLJII2;
        Object objFirstOrNull2;
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(">> removePaidFloatingLayer [");
        sb.append(paidScene);
        sb.append(']');
        Jg(StringBuilderCache.release(sb));
        C07PL c07pl = this.d.get(paidScene);
        Integer numValueOf2 = null;
        if (c07pl != null) {
            if (Intrinsics.areEqual(this.e, c07pl)) {
                this.e = null;
                if (this.f == paidScene) {
                    this.f = null;
                }
                Jg("set currentLayerEndView null");
            }
            this.d.remove(paidScene);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removePaidFloatingLayer after remove from map, floatingLayerMap: ");
            sb2.append(this.d.size());
            Jg(StringBuilderCache.release(sb2));
            ViewParent parent = c07pl.getView().getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c07pl.getView());
                Jg("removePaidFloatingLayer after remove view");
                c07pl.uM();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("removePaidFloatingLayer after remove: androidView.parent: ");
                ViewParent parent2 = c07pl.getView().getParent();
                if (parent2 != null) {
                    numValueOf = Integer.valueOf(parent2.hashCode());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                sb3.append(", playerContainer.child ");
                ViewGroup viewGroup2 = this.b;
                if (viewGroup2 != null && (sequenceLJII2 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJII(viewGroup2)) != null && (objFirstOrNull2 = SequencesKt___SequencesKt.firstOrNull(sequenceLJII2)) != null) {
                    numValueOf2 = Integer.valueOf(objFirstOrNull2.hashCode());
                }
                sb3.append(numValueOf2);
                Jg(StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("removePaidFloatingLayer fail, floatingLayerMap[");
        sb4.append(paidScene);
        sb4.append("] is null, playerContainer.child ");
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 != null && (sequenceLJII = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJII(viewGroup3)) != null && (objFirstOrNull = SequencesKt___SequencesKt.firstOrNull(sequenceLJII)) != null) {
            numValueOf2 = Integer.valueOf(objFirstOrNull.hashCode());
        }
        sb4.append(numValueOf2);
        Jg(StringBuilderCache.release(sb4));
    }

    @Override // X.InterfaceC1912107Ue
    public final void R9(PaidSceneEnum paidScene, C07PL c07pl, boolean z) {
        VideoContext videoContext;
        View view;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        Sequence<View> sequenceLJII;
        Object objFirstOrNull;
        ViewGroup viewGroup;
        Sequence<View> sequenceLJII2;
        Object objFirstOrNull2;
        Activity activity;
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        Context context = this.context;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (activity.isFinishing() || activity.isDestroyed())) {
            return;
        }
        VideoContext videoContext2 = this.c;
        if ((videoContext2 != null && videoContext2.isStarted()) || ((videoContext = this.c) != null && videoContext.isPlayCompleted())) {
            if (this.b == null) {
                Jg("addPaidFloatingLayer failed! playerContainer is null!");
                return;
            }
            if (c07pl != null && (view = c07pl.getView()) != null) {
                this.e = c07pl;
                this.f = paidScene;
                if (view.getParent() != null && Intrinsics.areEqual(view.getParent(), this.b)) {
                    if (Intrinsics.areEqual(view.getParent(), this.b)) {
                        Jg("addPaidFloatingLayer: already add, refresh param");
                        Kg();
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(">> addPaidFloatingLayer androidView: ");
                    sb.append(view.hashCode());
                    sb.append(", androidView.parent: ");
                    ViewParent parent = view.getParent();
                    if (parent != null) {
                        numValueOf = Integer.valueOf(parent.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", playerContainer: ");
                    ViewGroup viewGroup2 = this.b;
                    if (viewGroup2 != null) {
                        numValueOf2 = Integer.valueOf(viewGroup2.hashCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb.append(numValueOf2);
                    sb.append(", playerContainer.child ");
                    ViewGroup viewGroup3 = this.b;
                    if (viewGroup3 != null && (sequenceLJII2 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJII(viewGroup3)) != null && (objFirstOrNull2 = SequencesKt___SequencesKt.firstOrNull(sequenceLJII2)) != null) {
                        numValueOf3 = Integer.valueOf(objFirstOrNull2.hashCode());
                    } else {
                        numValueOf3 = null;
                    }
                    sb.append(numValueOf3);
                    Jg(StringBuilderCache.release(sb));
                    try {
                        ViewParent parent2 = view.getParent();
                        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.com.con.pai17", "apai1flolay1", "java/lang/Exception", ProfileManager.VERSION);
                        Jg("addPaidFloatingLayer: remove view error");
                    }
                    Jg("start paid floating layer");
                    ViewGroup viewGroup4 = this.b;
                    if (viewGroup4 != null) {
                        viewGroup4.addView(view);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addPaidFloatingLayer after add view: androidView.parent: ");
                    ViewParent parent3 = view.getParent();
                    if (parent3 != null) {
                        numValueOf4 = Integer.valueOf(parent3.hashCode());
                    } else {
                        numValueOf4 = null;
                    }
                    sb2.append(numValueOf4);
                    sb2.append(", playerContainer.child ");
                    ViewGroup viewGroup5 = this.b;
                    if (viewGroup5 != null && (sequenceLJII = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJII(viewGroup5)) != null && (objFirstOrNull = SequencesKt___SequencesKt.firstOrNull(sequenceLJII)) != null) {
                        numValueOf5 = Integer.valueOf(objFirstOrNull.hashCode());
                    } else {
                        numValueOf5 = null;
                    }
                    sb2.append(numValueOf5);
                    Jg(StringBuilderCache.release(sb2));
                    Kg();
                    this.d.put(paidScene, c07pl);
                }
                c07pl.aL0(null, z);
                ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
                AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class);
                if (abstractC1711206gFLIZ.LJI() && abstractC1711206gFLIZ.LJ()) {
                    MatchRoomLandScapeAnimUtil.addOtherContainer$default(MatchRoomLandScapeAnimUtil.LIZ, "PaidReplayContainerWidget", view, false, false, false, 24, null);
                    return;
                }
                return;
            }
            Jg("addPaidFloatingLayer failed! androidView is null!");
            return;
        }
        Jg("addPaidFloatingLayer failed! firstFrame is false!");
    }
}
