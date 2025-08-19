package com.bytedance.android.format.live.feedcard;

import X.AbstractC2278081DzP;
import X.C1319620kKr;
import X.C1637570sbg;
import X.C1681040tjn;
import X.C1E0H;
import X.C20121713hU;
import X.C2202641B2l;
import X.C2202751B2w;
import X.C2271251DoO;
import X.C2277211Dy0;
import X.C2277901Dz7;
import X.C2278251Dzg;
import X.C636390Oqw;
import X.C928390a9q;
import X.C945080aal;
import X.InterfaceC1343810kxs;
import X.InterfaceC1662260tFV;
import X.InterfaceC20076613aD;
import X.InterfaceC20091213cZ;
import X.InterfaceC2202731B2u;
import X.InterfaceC2278471E0c;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.feedcard.FormatLiveSingleFeedCard;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.format.ui.OutlineTextView;
import com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS223S1100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class FormatLiveSingleFeedCard extends AbstractC2278081DzP implements InterfaceC20091213cZ {
    public OutlineTextView D;
    public View E;
    public View F;
    public FrameLayout G;
    public FrameLayout H;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public C2278251Dzg f5357J;
    public InterfaceC1662260tFV M;
    public OpeningChatPopupPresenter N;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC20076613aD f5358O;
    public boolean P;
    public boolean S;
    public boolean T;
    public WeakReference<InterfaceC1662260tFV> V;
    public String K = "";
    public String L = "";
    public String Q = "";
    public int R = FormatLiveRoom.PlayType.Unknown.getType();
    public final FormatLiveSingleFeedCard$subtitleListener$1 U = new InterfaceC2278471E0c() { // from class: com.bytedance.android.format.live.feedcard.FormatLiveSingleFeedCard$subtitleListener$1
        @Override // X.InterfaceC2278471E0c
        public final void LIZ(String subtitle) {
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS223S1100000_49(this.LIZ, subtitle, 1));
        }
    };

    @Override // X.AbstractC2278081DzP
    public final int LJI() {
        return R.layout.__res_0x7f0d3b93;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final boolean isUseTextureViewDirectly() {
        return true;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // X.AbstractC2278081DzP
    public final int LJIIIIZZ() {
        return this.R;
    }

    @Override // X.AbstractC2278081DzP
    public final String LJIIIZ() {
        return String.valueOf(FormatLiveRoomType.SINGLE.getValue());
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        FrameLayout frameLayout = this.H;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            return null;
        }
        return frameLayout;
    }

    @Override // X.InterfaceC928400a9r
    public final void onResume() {
        if (this.T || FormatLiveFragment.e) {
            return;
        }
        this.T = true;
        LJIJJ();
    }

    @Override // X.InterfaceC928400a9r
    public final void onViewHolderUnSelected() {
        if (!this.T) {
            return;
        }
        this.T = false;
        LJIILJJIL("avatar_live_preview_duration", null);
        LJIJI();
    }

    public final void LJIJI() {
        C2278251Dzg c2278251Dzg = this.f5357J;
        if (c2278251Dzg != null && c2278251Dzg.LIZJ) {
            c2278251Dzg.LIZJ = false;
            PthreadTimer pthreadTimer = c2278251Dzg.LJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            c2278251Dzg.LJ = null;
        }
        InterfaceC1662260tFV interfaceC1662260tFV = this.M;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.pause();
        }
        OpeningChatPopupPresenter openingChatPopupPresenter = this.N;
        if (openingChatPopupPresenter != null) {
            openingChatPopupPresenter.LIZJ.LIZIZ();
        }
    }

    public final void LJIJJLI() {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if ((this.R == FormatLiveRoom.PlayType.V2.getType() || this.R == FormatLiveRoom.PlayType.V3.getType()) && (view = this.E) != null) {
            int iLJIIIZ = ((int) UtilityKotlinExtentionsKt.LJIIIZ(80.0f)) + AbstractC2278081DzP.LJIIJ();
            View view2 = this.E;
            ViewGroup.LayoutParams layoutParams = null;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = iLJIIIZ;
            }
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC928400a9r
    public final void onPause() {
        if (!this.T) {
            return;
        }
        this.T = false;
        HashMap<String, String> map = new HashMap<>();
        map.put("room_size", String.valueOf(this.o));
        map.put("slice_item_id", this.p);
        LJIILJJIL("avatar_live_preview_duration", map);
        LJIJI();
    }

    @Override // X.AbstractC2278081DzP
    public final void LJIIJJI() {
        super.LJIIJJI();
        String playId = this.d;
        Intrinsics.checkNotNullParameter(playId, "playId");
        HashMap<String, FormatLivePlayInfo> map = C2277211Dy0.LIZ;
        if (map.containsKey(playId)) {
            map.remove(playId);
        }
        C2278251Dzg c2278251Dzg = this.f5357J;
        if (c2278251Dzg != null) {
            c2278251Dzg.LIZJ(this.U);
        }
        String playerKey = this.Q;
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        if (playerKey.length() != 0) {
            HashMap<String, C2278251Dzg> map2 = C2278251Dzg.LJIIIZ;
            C2278251Dzg c2278251Dzg2 = map2.get(playerKey);
            if (c2278251Dzg2 != null) {
                c2278251Dzg2.LIZIZ();
            }
            try {
                Result.m1866constructorimpl(map2.remove(playerKey));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.forground.sub9.FormatLiveSubtitleManager$Companion", "releaseSubtitleManager", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        String str = this.Q;
        c1681040tjn.getClass();
        C1681040tjn.LIZJ(str);
        OpeningChatPopupPresenter openingChatPopupPresenter = this.N;
        if (openingChatPopupPresenter != null) {
            openingChatPopupPresenter.LIZJ.LIZJ();
        }
        this.N = null;
        this.M = null;
        FrameLayout frameLayout = this.G;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
    }

    public final void LJIJJ() {
        Integer numValueOf;
        FrameLayout frameLayout;
        InterfaceC1662260tFV interfaceC1662260tFV;
        View view;
        this.P = false;
        LJIILLIIL();
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.M;
        FrameLayout frameLayout2 = null;
        if (interfaceC1662260tFV2 == null) {
            this.V = null;
            C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
            String playerKey = this.Q;
            c1681040tjn.getClass();
            Intrinsics.checkNotNullParameter(playerKey, "playerKey");
            if (playerKey.length() != 0 && Intrinsics.areEqual(FormatLiveVideoLogic.innerPlayer, FormatLiveVideoLogic.playerPool.get(playerKey))) {
                interfaceC1662260tFV = FormatLiveVideoLogic.innerPlayer;
            } else {
                interfaceC1662260tFV = null;
            }
            this.M = interfaceC1662260tFV;
            FormatLiveVideoLogic.innerPlayer = null;
            if (interfaceC1662260tFV == null) {
                InterfaceC1662260tFV interfaceC1662260tFVLIZIZ = C1681040tjn.LIZIZ(this.Q);
                this.M = interfaceC1662260tFVLIZIZ;
                if (interfaceC1662260tFVLIZIZ != null) {
                    interfaceC1662260tFVLIZIZ.LIZLLL(this);
                }
                InterfaceC1662260tFV interfaceC1662260tFV3 = this.M;
                if (interfaceC1662260tFV3 != null) {
                    interfaceC1662260tFV3.LJIIIZ(new C1319620kKr(this));
                }
                InterfaceC1662260tFV interfaceC1662260tFV4 = this.M;
                if (interfaceC1662260tFV4 != null) {
                    interfaceC1662260tFV4.LIZ(this.f5358O);
                }
            } else {
                interfaceC1662260tFV.LJ(this);
                InterfaceC1662260tFV interfaceC1662260tFV5 = this.M;
                if (interfaceC1662260tFV5 != null) {
                    interfaceC1662260tFV5.LJIIIZ(new C1319620kKr(this));
                }
                InterfaceC1662260tFV interfaceC1662260tFV6 = this.M;
                if (interfaceC1662260tFV6 != null) {
                    interfaceC1662260tFV6.resume();
                }
            }
            C2278251Dzg c2278251Dzg = this.f5357J;
            if (c2278251Dzg != null) {
                c2278251Dzg.LJII = this.M;
            }
            if (C636390Oqw.LIZ.getValue().booleanValue()) {
                LJIL(true);
            }
            C2278251Dzg c2278251Dzg2 = this.f5357J;
            if (c2278251Dzg2 != null && !c2278251Dzg2.LIZJ) {
                c2278251Dzg2.LIZJ = true;
                c2278251Dzg2.LJFF();
            }
            if (this.K.length() > 0 && (view = this.F) != null) {
                view.setVisibility(0);
            }
            OpeningChatPopupPresenter openingChatPopupPresenter = this.N;
            if (openingChatPopupPresenter != null) {
                openingChatPopupPresenter.LIZJ.LIZLLL();
                return;
            }
            return;
        }
        InterfaceC1343810kxs playState = interfaceC1662260tFV2.getPlayState();
        if (playState != null) {
            numValueOf = Integer.valueOf(playState.getState());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                FrameLayout frameLayout3 = this.G;
                if (frameLayout3 != null) {
                    FrameLayout frameLayout4 = this.H;
                    if (frameLayout4 != null) {
                        frameLayout2 = frameLayout4;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout3, frameLayout2);
                }
                C1681040tjn c1681040tjn2 = FormatLiveVideoLogic.Companion;
                Context context = this.c;
                FrameLayout frameLayout5 = this.G;
                int i = this.w;
                int i2 = this.x;
                int iLJIIJ = AbstractC2278081DzP.LJIIJ();
                c1681040tjn2.getClass();
                FrameLayout frameLayoutLIZ = C1681040tjn.LIZ(context, frameLayout5, i, i2, iLJIIJ);
                Intrinsics.checkNotNullParameter(frameLayoutLIZ, "<set-?>");
                this.H = frameLayoutLIZ;
                InterfaceC1662260tFV interfaceC1662260tFV7 = this.M;
                if (interfaceC1662260tFV7 != null) {
                    interfaceC1662260tFV7.LIZLLL(this);
                }
                InterfaceC1662260tFV interfaceC1662260tFV8 = this.M;
                if (interfaceC1662260tFV8 != null) {
                    interfaceC1662260tFV8.LIZ(this.f5358O);
                }
            } else if (numValueOf.intValue() == 2) {
                InterfaceC1662260tFV interfaceC1662260tFV9 = this.M;
                if (interfaceC1662260tFV9 != null) {
                    interfaceC1662260tFV9.resume();
                }
            } else if (numValueOf.intValue() == 5) {
                FrameLayout frameLayout6 = this.H;
                if (frameLayout6 != null) {
                    frameLayout2 = frameLayout6;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                }
                frameLayout2.setAlpha(1.0f);
                InterfaceC1662260tFV interfaceC1662260tFV10 = this.M;
                if (interfaceC1662260tFV10 != null) {
                    interfaceC1662260tFV10.resume();
                }
                if (this.I != null && (frameLayout = this.G) != null) {
                    TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.1E0G
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FormatLiveSingleFeedCard formatLiveSingleFeedCard = this.a;
                            FrameLayout frameLayout7 = formatLiveSingleFeedCard.G;
                            if (frameLayout7 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout7, formatLiveSingleFeedCard.I);
                            }
                            this.a.I = null;
                        }
                    }, 2000L);
                }
            }
        }
        if (C636390Oqw.LIZ.getValue().booleanValue()) {
            LJIL(true);
        }
        LJIJJLI();
        C2278251Dzg c2278251Dzg3 = this.f5357J;
        if (c2278251Dzg3 != null && !c2278251Dzg3.LIZJ) {
            c2278251Dzg3.LIZJ = true;
            c2278251Dzg3.LJFF();
        }
        OpeningChatPopupPresenter openingChatPopupPresenter2 = this.N;
        if (openingChatPopupPresenter2 != null) {
            openingChatPopupPresenter2.LIZJ.LIZLLL();
        }
    }

    public final void LJIL(boolean z) {
        int i = 8;
        if (!this.S) {
            OutlineTextView outlineTextView = this.D;
            if (outlineTextView != null) {
                outlineTextView.setVisibility(8);
                return;
            }
            return;
        }
        OutlineTextView outlineTextView2 = this.D;
        if (outlineTextView2 != null) {
            if (z) {
                i = 0;
            }
            outlineTextView2.setVisibility(i);
        }
    }

    @Override // X.InterfaceC928400a9r
    public final void LIZ(long j) {
        this.f4761t = j;
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        String str = this.d;
        c1681040tjn.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        FormatLiveVideoLogic.curSelectedPlayId = str;
        String str2 = this.Q;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        FormatLiveVideoLogic.curSelectedPlayKey = str2;
        if (this.T || FormatLiveFragment.e) {
            return;
        }
        this.T = true;
        this.f4761t = j;
        LJIJJ();
    }

    @Override // X.AbstractC2278081DzP
    public final void LIZLLL(final Function2<? super Boolean, ? super String, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        Context context = this.c;
        if (context != null) {
            InterfaceC1662260tFV interfaceC1662260tFV = this.M;
            FrameLayout frameLayout = null;
            if (interfaceC1662260tFV != null) {
                interfaceC1662260tFV.LJIIIZ(null);
            }
            FrameLayout frameLayout2 = this.H;
            if (frameLayout2 != null) {
                frameLayout = frameLayout2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            }
            this.I = frameLayout;
            C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
            Context context2 = this.c;
            FrameLayout frameLayout3 = this.G;
            int i = this.w;
            int i2 = this.x;
            int iLJIIJ = AbstractC2278081DzP.LJIIJ();
            c1681040tjn.getClass();
            FrameLayout frameLayoutLIZ = C1681040tjn.LIZ(context2, frameLayout3, i, i2, iLJIIJ);
            Intrinsics.checkNotNullParameter(frameLayoutLIZ, "<set-?>");
            this.H = frameLayoutLIZ;
            View view = this.F;
            if (view != null) {
                view.setVisibility(8);
            }
            if (iFormatOuterServiceLJIIIIZZ != null) {
                iFormatOuterServiceLJIIIIZZ.LJI();
                C2202641B2l c2202641B2l = C2202641B2l.LIZ;
                C2202751B2w c2202751B2w = new C2202751B2w(context, this.d, this.i, 0);
                Bundle bundle = new Bundle();
                LIZJ(bundle);
                FragmentBundleDataDelegateKt.put(bundle, "player_key", this.Q);
                FragmentBundleDataDelegateKt.put(bundle, "video_url", this.L);
                FragmentBundleDataDelegateKt.put(bundle, "source", "feed");
                FragmentBundleDataDelegateKt.put(bundle, "opening_full_content", this.K);
                c2202751B2w.LJ = bundle;
                Bundle bundle2 = new Bundle();
                FragmentBundleDataDelegateKt.put(bundle2, "enter_from", "homepage_hot");
                FragmentBundleDataDelegateKt.put(bundle2, "enter_method", "live_cell");
                FragmentBundleDataDelegateKt.put(bundle2, "item_id", this.f);
                c2202751B2w.LJFF = bundle2;
                c2202641B2l.LIZIZ(c2202751B2w, new InterfaceC2202731B2u() { // from class: X.1Dzu
                    @Override // X.InterfaceC2202731B2u
                    public final void LIZ(String reason, boolean z) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        resultCallback.invoke(Boolean.valueOf(z), reason);
                        if (z) {
                            FormatLiveSingleFeedCard formatLiveSingleFeedCard = this;
                            if (formatLiveSingleFeedCard.M != null) {
                                formatLiveSingleFeedCard.V = new WeakReference<>(formatLiveSingleFeedCard.M);
                            }
                            FormatLiveSingleFeedCard formatLiveSingleFeedCard2 = this;
                            formatLiveSingleFeedCard2.M = null;
                            formatLiveSingleFeedCard2.LJIL(false);
                            return;
                        }
                        FormatLiveSingleFeedCard formatLiveSingleFeedCard3 = this;
                        InterfaceC1662260tFV interfaceC1662260tFV2 = formatLiveSingleFeedCard3.M;
                        if (interfaceC1662260tFV2 == null) {
                            return;
                        }
                        interfaceC1662260tFV2.LJIIIZ(new C1319620kKr(formatLiveSingleFeedCard3));
                    }
                });
            }
        }
    }

    @Override // X.AbstractC2278081DzP, X.InterfaceC928400a9r
    public final void LIZIZ(FrameLayout view, TextView onlineNumTv, HashMap params, C928390a9q callback, Integer num) {
        FrameLayout frameLayout;
        OutlineTextView outlineTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onlineNumTv, "onlineNumTv");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.LIZIZ(view, onlineNumTv, params, callback, num);
        View view2 = this.b;
        InterfaceC20076613aD interfaceC20076613aDBuildIPlayRequest = null;
        if (view2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.i86);
        } else {
            frameLayout = null;
        }
        this.G = frameLayout;
        View view3 = this.b;
        if (view3 != null) {
            outlineTextView = (OutlineTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1_g_res_0x7f0ab7cc);
        } else {
            outlineTextView = null;
        }
        this.D = outlineTextView;
        View view4 = this.b;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.y1e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view5 = this.b;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.sln);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        onlineNumTv.setVisibility(8);
        if (C636390Oqw.LIZ.getValue().booleanValue()) {
            LJIL(true);
        } else {
            LJIL(false);
        }
        String str = "player_key";
        String str2 = (String) params.get("player_key");
        if (str2 != null) {
            str = str2;
        }
        this.Q = str;
        String str3 = (String) params.get("video_url");
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        this.L = str3;
        String str5 = (String) params.get("video_meta");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = this.f;
        Intrinsics.checkNotNullParameter(str6, "<set-?>");
        this.p = str6;
        String str7 = (String) params.get("avatar_info");
        if (str7 == null) {
            str7 = "";
        }
        this.h = str7;
        InterfaceC1662260tFV interfaceC1662260tFV = this.M;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.release();
        }
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        Context context = this.c;
        FrameLayout frameLayout2 = this.G;
        int i = this.w;
        int i2 = this.x;
        int iLJIIJ = AbstractC2278081DzP.LJIIJ();
        c1681040tjn.getClass();
        FrameLayout frameLayoutLIZ = C1681040tjn.LIZ(context, frameLayout2, i, i2, iLJIIJ);
        Intrinsics.checkNotNullParameter(frameLayoutLIZ, "<set-?>");
        this.H = frameLayoutLIZ;
        InterfaceC1662260tFV interfaceC1662260tFVLIZIZ = C1681040tjn.LIZIZ(this.Q);
        this.M = interfaceC1662260tFVLIZIZ;
        if (interfaceC1662260tFVLIZIZ != null) {
            interfaceC1662260tFVLIZIZ.LIZLLL(this);
        }
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.M;
        if (interfaceC1662260tFV2 != null) {
            interfaceC1662260tFV2.LJIIIZ(new C1319620kKr(this));
        }
        this.P = true;
        String str8 = this.L;
        if (str8.length() != 0) {
            SimDataBuilder simDataBuilder = new SimDataBuilder();
            simDataBuilder.setSourceID(str8);
            C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
            c20121713hUCreatePlayItem.LIZIZ(str8);
            PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
            playerOptionsBuilderPlayerOptions.setMediaType(MediaType.VIDEO);
            playerOptionsBuilderPlayerOptions.setLoop(true);
            playerOptionsBuilderPlayerOptions.setMeta(str5);
            interfaceC20076613aDBuildIPlayRequest = playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildIPlayRequest();
        }
        this.f5358O = interfaceC20076613aDBuildIPlayRequest;
        InterfaceC1662260tFV interfaceC1662260tFV3 = this.M;
        if (interfaceC1662260tFV3 != null) {
            String str9 = this.d;
            ArrayList arrayList = new ArrayList();
            InterfaceC20076613aD interfaceC20076613aD = this.f5358O;
            if (interfaceC20076613aD != null) {
                arrayList.add(interfaceC20076613aD);
            }
            interfaceC1662260tFV3.LJI(str9, arrayList);
        }
        C2278251Dzg c2278251DzgLIZ = C1E0H.LIZ(this.Q);
        this.f5357J = c2278251DzgLIZ;
        if (c2278251DzgLIZ != null && !c2278251DzgLIZ.LIZIZ) {
            c2278251DzgLIZ.LIZIZ = true;
        }
        FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.API_REQUEST;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/get_play_detail");
        LJ(formatLiveMonitorData, linkedHashMap, this.e, "0", 0, "");
        FormatApi formatApi = C2277901Dz7.LIZ;
        String str10 = this.d;
        if (str10 == null) {
            str10 = "";
        }
        String str11 = this.f;
        if (str11 == null) {
            str11 = "";
        }
        String str12 = this.h;
        if (str12 != null) {
            str4 = str12;
        }
        Observable observableLIZJ = C2277901Dz7.LIZJ(new C2271251DoO(str10, "homepage_hot", "live_cell", str11, str4));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLIZJ.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 14), 9), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 15), 9)), this.y);
        EventBusWrapper.register(this);
    }
}
