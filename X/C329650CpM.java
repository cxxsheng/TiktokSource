package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.response.ECPDPBaseVideo;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.legacy.DragRelativeLayout;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0CpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329650CpM {
    public final AnchorV4VM LIZ;
    public final C329320Cop LIZIZ;
    public C329680CpP LIZJ;
    public ViewGroup LIZLLL;
    public final C329740CpV LJ;

    public C329650CpM(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = anchorV4VM;
        this.LIZIZ = anchorV4VM.tl1();
        this.LJ = new C329740CpV(anchorV4VM);
    }

    public final C329680CpP LIZIZ(final C329710CpS c329710CpS) {
        View viewLJ;
        final View viewLJI;
        int iIntValue;
        Integer numValueOf;
        InterfaceC329750CpW interfaceC329750CpW;
        final View viewInvoke = null;
        if (c329710CpS == null) {
            return null;
        }
        C329840Cpf c329840Cpf = c329710CpS.LIZLLL;
        if (c329840Cpf.LJI != null) {
            PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
            PlayerViewScene playerViewScene = c329840Cpf.LJ.LIZJ;
            playAbilityUtil.getClass();
            if (!PlayAbilityUtil.LIZLLL(playerViewScene, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("只有新播放器允许使用共享播放器. playerViewScene=");
                sb.append(c329710CpS.LIZLLL.LJ.LIZJ);
                C0D4C.LIZ(StringBuilderCache.release(sb));
                return null;
            }
        }
        C329680CpP c329680CpP = this.LIZJ;
        if (c329680CpP != null) {
            C329710CpS c329710CpS2 = c329680CpP.LIZIZ;
            if (c329710CpS2 != null && (interfaceC329750CpW = c329710CpS2.LJFF) != null) {
                interfaceC329750CpW.LIZIZ(c329710CpS);
            } else {
                C0D4C.LIZ("禁止展示两个及以上的视频小窗");
                return null;
            }
        }
        final InterfaceC329750CpW interfaceC329750CpW2 = c329710CpS.LJFF;
        if (interfaceC329750CpW2 == null) {
            InterfaceC329750CpW.LIZ.getClass();
            interfaceC329750CpW2 = C329770CpY.LIZIZ;
        }
        c329710CpS.LJFF = new InterfaceC329750CpW(this) { // from class: X.0CpN
            public final /* synthetic */ InterfaceC329750CpW LIZIZ;
            public final /* synthetic */ C329650CpM LIZLLL;

            @Override // X.InterfaceC329750CpW
            public final void LIZ() {
                this.LIZIZ.LIZ();
            }

            @Override // X.InterfaceC329750CpW
            public final void onShow() {
                this.LIZIZ.onShow();
            }

            @Override // X.InterfaceC329750CpW
            public final void LIZIZ(C329710CpS other) {
                Intrinsics.checkNotNullParameter(other, "other");
            }

            @Override // X.InterfaceC329750CpW
            public final void onClose(boolean z) {
                this.LIZLLL.LIZJ = null;
                this.LIZJ.onClose(z);
            }

            @Override // X.InterfaceC329750CpW
            public final void LIZJ(C329880Cpj floatVideo) {
                Intrinsics.checkNotNullParameter(floatVideo, "floatVideo");
                C329740CpV c329740CpV = this.LIZLLL.LJ;
                c329740CpV.getClass();
                DragRelativeLayout dragRelativeLayout = floatVideo.LIZIZ;
                if (floatVideo.LIZ.LIZ() && dragRelativeLayout != null) {
                    boolean z = false;
                    View viewLIZJ = C363000E4x.LIZJ(0, dragRelativeLayout);
                    if (viewLIZJ != null) {
                        Integer numValueOf2 = Integer.valueOf(viewLIZJ.getTop());
                        if (viewLIZJ.getLeft() > dragRelativeLayout.getWidth() / 2.0f) {
                            z = true;
                        }
                        c329740CpV.LIZIZ = new Pair<>(numValueOf2, Boolean.valueOf(z));
                    }
                }
            }

            {
                this.LIZLLL = this;
                this.LIZIZ = this.LIZJ;
            }
        };
        C329680CpP c329680CpP2 = new C329680CpP(this, new C329880Cpj(c329710CpS));
        this.LIZJ = c329680CpP2;
        C329740CpV c329740CpV = this.LJ;
        boolean zLIZ = c329710CpS.LIZ();
        final ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(c329710CpS, c329680CpP2, 68);
        c329740CpV.getClass();
        Function0<? extends View> function0 = c329740CpV.LIZJ;
        if (function0 != null) {
            viewInvoke = function0.invoke();
        }
        if (zLIZ) {
            Pair<Integer, Boolean> pair = c329740CpV.LIZIZ;
            if (pair != null) {
                aLambdaS480S0200000_7.invoke(Integer.valueOf(pair.getFirst().intValue()));
            } else {
                if (viewInvoke != null) {
                    if (ViewCompat.isLaidOut(viewInvoke) && !viewInvoke.isLayoutRequested()) {
                        aLambdaS480S0200000_7.invoke(Integer.valueOf(viewInvoke.getBottom() + C357840Dtj.LIZ(2)));
                        return c329680CpP2;
                    }
                    viewInvoke.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.08ct
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            view.removeOnLayoutChangeListener(this);
                            aLambdaS480S0200000_7.invoke(Integer.valueOf(viewInvoke.getBottom() + C357840Dtj.LIZ(2)));
                        }
                    });
                    return c329680CpP2;
                }
                aLambdaS480S0200000_7.invoke(0);
                return c329680CpP2;
            }
        } else {
            C326560CkN c326560CkN = c329710CpS.LJII;
            if (c326560CkN != null && c326560CkN.LIZIZ) {
                InterfaceC328280Cn9 interfaceC328280Cn9 = c329740CpV.LIZ.L1;
                if (interfaceC328280Cn9 != null && (viewLJI = interfaceC328280Cn9.LJI()) != null) {
                    if (!ViewCompat.isAttachedToWindow(viewLJI)) {
                        if (viewInvoke != null) {
                            if (ViewCompat.isLaidOut(viewInvoke) && !viewInvoke.isLayoutRequested()) {
                                aLambdaS480S0200000_7.invoke(Integer.valueOf(viewInvoke.getBottom() + C357840Dtj.LIZ(2)));
                                return c329680CpP2;
                            }
                            viewInvoke.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.08cu
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                    view.removeOnLayoutChangeListener(this);
                                    aLambdaS480S0200000_7.invoke(Integer.valueOf(viewInvoke.getBottom() + C357840Dtj.LIZ(2)));
                                }
                            });
                            return c329680CpP2;
                        }
                    } else {
                        if (ViewCompat.isLaidOut(viewLJI) && !viewLJI.isLayoutRequested()) {
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJI, iArr);
                            int i = iArr[1];
                            int height = viewLJI.getHeight();
                            Pair<Integer, Integer> pair2 = c329710CpS.LJ.LJI;
                            if (pair2 != null && (numValueOf = Integer.valueOf(C357840Dtj.LIZ(pair2.getSecond()) + (C329870Cpi.k * 2))) != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = C329870Cpi.l;
                            }
                            aLambdaS480S0200000_7.invoke(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(i + ((height - iIntValue) / 2), 0)));
                            return c329680CpP2;
                        }
                        viewLJI.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0CkT
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                int iIntValue2;
                                Integer numValueOf2;
                                view.removeOnLayoutChangeListener(this);
                                int[] iArr2 = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJI, iArr2);
                                Function1 function1 = aLambdaS480S0200000_7;
                                int i10 = iArr2[1];
                                int height2 = viewLJI.getHeight();
                                Pair<Integer, Integer> pair3 = c329710CpS.LJ.LJI;
                                if (pair3 != null && (numValueOf2 = Integer.valueOf(C357840Dtj.LIZ(pair3.getSecond()) + (C329870Cpi.k * 2))) != null) {
                                    iIntValue2 = numValueOf2.intValue();
                                } else {
                                    iIntValue2 = C329870Cpi.l;
                                }
                                function1.invoke(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(i10 + ((height2 - iIntValue2) / 2), 0)));
                            }
                        });
                        return c329680CpP2;
                    }
                } else {
                    aLambdaS480S0200000_7.invoke(0);
                    return c329680CpP2;
                }
            } else {
                InterfaceC328280Cn9 interfaceC328280Cn92 = c329740CpV.LIZ.L1;
                if (interfaceC328280Cn92 != null && (viewLJ = interfaceC328280Cn92.LJ()) != null) {
                    if (!ViewCompat.isAttachedToWindow(viewLJ)) {
                        if (viewInvoke != null) {
                            if (ViewCompat.isLaidOut(viewInvoke) && !viewInvoke.isLayoutRequested()) {
                                aLambdaS480S0200000_7.invoke(Integer.valueOf(viewInvoke.getBottom() + C357840Dtj.LIZ(2)));
                                return c329680CpP2;
                            }
                            viewInvoke.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.08cv
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                    view.removeOnLayoutChangeListener(this);
                                    aLambdaS480S0200000_7.invoke(Integer.valueOf(viewInvoke.getBottom() + C357840Dtj.LIZ(2)));
                                }
                            });
                            return c329680CpP2;
                        }
                    } else {
                        if (ViewCompat.isLaidOut(viewLJ) && !viewLJ.isLayoutRequested()) {
                            int[] iArr2 = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJ, iArr2);
                            aLambdaS480S0200000_7.invoke(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((iArr2[1] - C329870Cpi.l) - C357840Dtj.LIZ(4), 0)));
                            return c329680CpP2;
                        }
                        viewLJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0CkS
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                view.removeOnLayoutChangeListener(this);
                                int[] iArr3 = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr3);
                                Function1 function1 = aLambdaS480S0200000_7;
                                int i10 = iArr3[1];
                                int i11 = C329870Cpi.f;
                                function1.invoke(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast((i10 - C329870Cpi.l) - C357840Dtj.LIZ(4), 0)));
                            }
                        });
                        return c329680CpP2;
                    }
                } else {
                    aLambdaS480S0200000_7.invoke(0);
                    return c329680CpP2;
                }
            }
        }
        return c329680CpP2;
    }

    public static C329710CpS LIZ(C329650CpM c329650CpM, PlayInfo playInfo, ECPDPBaseVideo eCPDPBaseVideo, Boolean bool, Boolean bool2, boolean z, InterfaceC329750CpW interfaceC329750CpW, Map map, String str, C326560CkN c326560CkN, int i) {
        boolean z2;
        boolean z3;
        AVScene aVScene;
        PlayerViewScene playerViewScene;
        String str2;
        InterfaceC329720CpT interfaceC329720CpT;
        C326560CkN c326560CkN2 = c326560CkN;
        String str3 = str;
        Map map2 = map;
        InterfaceC329750CpW interfaceC329750CpW2 = interfaceC329750CpW;
        Boolean bool3 = bool2;
        Pair<Integer, Integer> pair = null;
        if ((i & 8) != 0) {
            bool3 = null;
        }
        if ((i & 32) != 0) {
            interfaceC329750CpW2 = null;
        }
        if ((i & 64) != 0) {
            map2 = null;
        }
        if ((i & 128) != 0) {
            str3 = null;
        }
        boolean z4 = false;
        if ((i & 256) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 512) != 0) {
            c326560CkN2 = null;
        }
        c329650CpM.getClass();
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        ViewGroup viewGroup = c329650CpM.LIZLLL;
        if (viewGroup == null) {
            return null;
        }
        if (z2 && (interfaceC329720CpT = c329650CpM.LIZ.y2.h) != null && interfaceC329720CpT.isPlaying()) {
            z3 = false;
        } else {
            z3 = true;
        }
        AnchorV4VM anchorV4VM = c329650CpM.LIZ;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C329320Cop c329320Cop = c329650CpM.LIZIZ;
        if (z) {
            aVScene = AVScene.CONTENT_PD_LIVE_REPLAY_WINDOW;
        } else if (eCPDPBaseVideo != null) {
            aVScene = AVScene.CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW_OPT;
        } else {
            aVScene = AVScene.CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW;
        }
        PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
        if (z) {
            playerViewScene = PlayerViewScene.SCENE_PLAY_BACK_VIDEO;
        } else {
            playerViewScene = PlayerViewScene.SCENE_FLOAT_WINDOW_VIDEO;
        }
        playAbilityUtil.getClass();
        if (playerViewScene == null) {
            playerViewScene = PlayerViewScene.SCENE_OTHERS;
        }
        C329840Cpf c329840Cpf = new C329840Cpf(c329320Cop, bool, bool3, aVScene, new C329630CpK(playInfo, eCPDPBaseVideo, playerViewScene), z3, null, null);
        c329650CpM.LJ.getClass();
        if (z) {
            str2 = "讲解";
        } else {
            str2 = null;
        }
        if (c326560CkN2 == null || c326560CkN2.LIZ == null) {
            z4 = true;
        }
        if (c326560CkN2 != null) {
            pair = c326560CkN2.LIZ;
        }
        return new C329710CpS(anchorV4VM, context, viewGroup, c329840Cpf, new C329850Cpg(true, z4, str2, str3, z, pair, 1), interfaceC329750CpW2, map2, c326560CkN2);
    }
}
