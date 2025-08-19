package X;

import O.O;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tsj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686580tsj extends PlayableVideoCardHolder {
    public final Fragment D;
    public final C0M4N E;

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder
    public final void w2() {
        MLChannelPlayableCardModel mLChannelPlayableCardModel;
        InterfaceC1684230tow interfaceC1684230towLIZIZ;
        C09DR player;
        MLChannelPlayableCardModel mLChannelPlayableCardModel2;
        Aweme aweme;
        super.w2();
        InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.k);
        String aid = null;
        if (interfaceC1684230towLIZIZ2 != null) {
            C2Model mCurrentData = getMCurrentData();
            if (mCurrentData instanceof MLChannelPlayableCardModel) {
                mLChannelPlayableCardModel2 = (MLChannelPlayableCardModel) mCurrentData;
            } else {
                mLChannelPlayableCardModel2 = null;
            }
            C1689490txQ playInfo = interfaceC1684230towLIZIZ2.getPlayer().getPlayInfo();
            if (playInfo != null) {
                if (mLChannelPlayableCardModel2 != null && (aweme = mLChannelPlayableCardModel2.a) != null) {
                    aid = aweme.getAid();
                }
                if (playInfo.LLIZLLLIL(aid) && mLChannelPlayableCardModel2 != null) {
                    if (mLChannelPlayableCardModel2.b) {
                        interfaceC1684230towLIZIZ2.getPlayer().mute();
                    } else {
                        C19442510vE.LIZIZ.LIZ("homepage_mediumvideo");
                        interfaceC1684230towLIZIZ2.getPlayer().unMute();
                    }
                }
            }
        }
        C2Model mCurrentData2 = getMCurrentData();
        if ((mCurrentData2 instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) mCurrentData2) != null && mLChannelPlayableCardModel.d && (interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k)) != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.pause();
        }
    }

    public final void A2(View view) {
        C09DR player;
        if (view == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rgc) == null) {
            return;
        }
        C21331418Td.LIZIZ("removeDeletedMaskLayer");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rgc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k);
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            if (C880300YYn.LIZ[player.getPlayerState().ordinal()] == 1) {
                player.resume();
            } else {
                w2();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder
    public final void t2(MotionEvent event) {
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        MLChannelPlayableCardModel value;
        C1685160tqR c1685160tqRQ2;
        Intrinsics.checkNotNullParameter(event, "event");
        C0YXE c0yxeP2 = p2();
        if (c0yxeP2 == null || (qArchLiveData = c0yxeP2.d) == null || (value = qArchLiveData.getValue()) == null || value.d) {
            return;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if ((actionMasked != 1 && actionMasked != 3 && actionMasked != 4) || (c1685160tqRQ2 = q2()) == null) {
                return;
            }
            c1685160tqRQ2.Yk1(false);
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.itemView, iArr);
        r2().x = ((int) event.getX()) + iArr[0];
        r2().y = ((int) event.getY()) + iArr[1];
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder
    public final void k2(MLChannelPlayableCardModel data, C2FeedPayloads payloads) {
        QArchLiveData<MLChannelPlayableCardModel> qArchLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.k2(data, payloads);
        C0YXE c0yxeP2 = p2();
        if (c0yxeP2 != null && (qArchLiveData = c0yxeP2.d) != null) {
            qArchLiveData.setValue(data);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder, X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        KeepSurfaceTextureView keepSurfaceTextureView;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        try {
            InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k);
            View renderView = null;
            if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
                renderView = interfaceC1684120tolLIZJ.getRenderView();
            }
            if ((renderView instanceof KeepSurfaceTextureView) && (keepSurfaceTextureView = (KeepSurfaceTextureView) renderView) != null && keepSurfaceTextureView.isDirty()) {
                keepSurfaceTextureView.LJJI("pad_refresh");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.pad1.v1.car.hol.pad48", "refsur", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "PadPlayableVideoViewHolder", O.C("reset surface error: ", e.getMessage()));
        }
        super.LLZZLLIL(contextState, actionCallback);
    }

    public final void x2(View view, MLChannelPlayableCardModel mLChannelPlayableCardModel) {
        C09DR player;
        ViewGroup viewGroup;
        if (view == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rgc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C10731041m c10731041m = new C10731041m(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10731041m, R.id.cm9), new ACListenerS26S0200000_13(mLChannelPlayableCardModel, this, 74));
        C21331418Td.LIZIZ("addDeletedMaskLayer");
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            viewGroup.addView(c10731041m, new ViewGroup.LayoutParams(-1, -1));
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.k);
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null && player.getPlayerState() == DPlayerState.STATE_PLAYING) {
            player.pause();
        }
    }

    public final void z2(MLChannelPlayableCardModel model, View itemView, C2FeedPayloads c2FeedPayloads) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (c2FeedPayloads != null) {
            c2FeedPayloads.LIZ(C1686700tsv.LIZ, new ALambdaS256S0300000_33(model, this, itemView, 21));
        } else if (model.d) {
            x2(itemView, model);
        } else {
            A2(itemView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1686580tsj(View itemView, IC2DisplayListener mDisplayListener, Fragment fragment, C0M4N c0m4n, InterfaceC1686590tsk focusScroller) {
        super(itemView, mDisplayListener, fragment, c0m4n, focusScroller);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(focusScroller, "focusScroller");
        this.D = fragment;
        this.E = c0m4n;
    }
}
