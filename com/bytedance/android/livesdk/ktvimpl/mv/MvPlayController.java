package com.bytedance.android.livesdk.ktvimpl.mv;

import X.C0AJX;
import X.C0AJY;
import X.C268820AYr;
import X.C268840AYt;
import X.C652010Pb2;
import X.C657660Pk9;
import X.C657720PkF;
import X.C657910PkY;
import X.InterfaceC657970Pke;
import X.InterfaceC657980Pkf;
import X.InterfaceC657990Pkg;
import android.animation.ValueAnimator;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.android.livesdk.ktvimpl.mv.MvPlayController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public final class MvPlayController {
    public final KtvMvPlayer LIZ;
    public final KtvMvModel LIZIZ;
    public final C657660Pk9 LIZJ;
    public final Integer LIZLLL;
    public final Function0<C268820AYr> LJ;
    public volatile boolean LJFF;
    public int LJI;
    public C268840AYt LJII;
    public Function1<? super Integer, Unit> LJIIIIZZ;
    public Function1<? super KtvMvPlayer, Unit> LJIIIZ;
    public Function1<? super String, Unit> LJIIJ;
    public Function5<? super String, ? super Long, ? super String, ? super String, ? super Integer, Unit> LJIIJJI;
    public Function3<? super String, ? super Long, ? super String, Boolean> LJIIL;
    public Function1<? super C268840AYt, Unit> LJIILIIL;
    public int LJIILJJIL;
    public Function1<? super String, Unit> LJIILL;

    public final void LIZJ() {
        this.LIZ.pause();
        C652010Pb2.LIZLLL("pause play");
        this.LJI = 2;
        this.LJFF = true;
    }

    public final void LJFF() {
        C657660Pk9 c657660Pk9 = this.LIZJ;
        ValueAnimator valueAnimator = c657660Pk9.LIZLLL;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        ValueAnimator valueAnimator2 = c657660Pk9.LJ;
        if (valueAnimator2 != null) {
            valueAnimator2.end();
        }
    }

    public final void LIZLLL() {
        C652010Pb2.LJI("playDefaultMv");
        KtvMvModel ktvMvModel = this.LIZIZ;
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 651);
        ktvMvModel.getClass();
        C268840AYt c268840AYt = ktvMvModel.k;
        if (c268840AYt != null) {
            aLambdaS899S0100000_15.invoke(c268840AYt);
        } else {
            ktvMvModel.LJI(ktvMvModel.g, new ALambdaS478S0200000_5(ktvMvModel, (KtvMvModel) aLambdaS899S0100000_15, (Function1<? super C268840AYt, Unit>) 39));
        }
    }

    public final void LJI(C0AJX colorData) {
        Integer numValueOf;
        final C657660Pk9 c657660Pk9 = this.LIZJ;
        c657660Pk9.getClass();
        Intrinsics.checkNotNullParameter(colorData, "colorData");
        float fLIZIZ = c657660Pk9.LIZ.LIZIZ();
        C0AJY c0ajy = colorData.b;
        Integer numValueOf2 = null;
        if (c0ajy != null) {
            numValueOf = Integer.valueOf(KtvUtilsKt.LJJIJL(c0ajy, fLIZIZ));
        } else {
            numValueOf = null;
        }
        C0AJY c0ajy2 = colorData.c;
        if (c0ajy2 != null) {
            numValueOf2 = Integer.valueOf(KtvUtilsKt.LJJIJL(c0ajy2, fLIZIZ));
        }
        int i = c657660Pk9.LIZIZ;
        if (numValueOf == null || i != numValueOf.intValue()) {
            int i2 = c657660Pk9.LIZJ;
            if (numValueOf2 == null || i2 != numValueOf2.intValue()) {
                final boolean z = true;
                if (numValueOf != null && c657660Pk9.LIZIZ != numValueOf.intValue()) {
                    c657660Pk9.LIZIZ = numValueOf.intValue();
                    Integer numLJ = c657660Pk9.LIZ.LJ();
                    if (numLJ != null) {
                        ValueAnimator valueAnimatorLIZ = c657660Pk9.LIZ(numLJ.intValue(), numValueOf.intValue(), c657660Pk9.LIZLLL);
                        Intrinsics.checkNotNullParameter(valueAnimatorLIZ, "<this>");
                        final Ref.IntRef intRef = new Ref.IntRef();
                        valueAnimatorLIZ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0PkE
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Object animatedValue = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue = ((Integer) animatedValue).intValue();
                                if (intRef.element != iIntValue) {
                                    if (z) {
                                        c657660Pk9.LIZ.LIZ(Integer.valueOf(iIntValue));
                                        Function1<? super Integer, Unit> function1 = c657660Pk9.LJFF;
                                        if (function1 != null) {
                                            function1.invoke(Integer.valueOf(iIntValue));
                                        }
                                    } else {
                                        c657660Pk9.LIZ.LIZJ(Integer.valueOf(iIntValue));
                                    }
                                    intRef.element = iIntValue;
                                    if (z) {
                                        c657660Pk9.LIZ.invalidateSelf();
                                    }
                                }
                            }
                        });
                        c657660Pk9.LIZLLL = valueAnimatorLIZ;
                    }
                }
                if (numValueOf2 != null && c657660Pk9.LIZJ != numValueOf2.intValue()) {
                    c657660Pk9.LIZJ = numValueOf2.intValue();
                    Integer numLIZLLL = c657660Pk9.LIZ.LIZLLL();
                    if (numLIZLLL != null) {
                        ValueAnimator valueAnimatorLIZ2 = c657660Pk9.LIZ(numLIZLLL.intValue(), numValueOf2.intValue(), c657660Pk9.LJ);
                        Intrinsics.checkNotNullParameter(valueAnimatorLIZ2, "<this>");
                        final Ref.IntRef intRef2 = new Ref.IntRef();
                        final boolean z2 = false;
                        valueAnimatorLIZ2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0PkE
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Object animatedValue = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue = ((Integer) animatedValue).intValue();
                                if (intRef2.element != iIntValue) {
                                    if (z2) {
                                        c657660Pk9.LIZ.LIZ(Integer.valueOf(iIntValue));
                                        Function1<? super Integer, Unit> function1 = c657660Pk9.LJFF;
                                        if (function1 != null) {
                                            function1.invoke(Integer.valueOf(iIntValue));
                                        }
                                    } else {
                                        c657660Pk9.LIZ.LIZJ(Integer.valueOf(iIntValue));
                                    }
                                    intRef2.element = iIntValue;
                                    if (z) {
                                        c657660Pk9.LIZ.invalidateSelf();
                                    }
                                }
                            }
                        });
                        c657660Pk9.LJ = valueAnimatorLIZ2;
                    }
                }
            }
        }
    }

    public static boolean LIZ(C268840AYt c268840AYt, C268820AYr c268820AYr) {
        Intrinsics.checkNotNullParameter(c268820AYr, "<this>");
        if (c268840AYt == null) {
            return true;
        }
        if (c268840AYt.LIZJ == c268820AYr.LIZ && Intrinsics.areEqual(c268840AYt.LIZLLL, c268820AYr.LIZJ)) {
            return true;
        }
        return false;
    }

    public final C0AJX LIZIZ(C268840AYt c268840AYt, int i) {
        int duration;
        List<C0AJX> list;
        Integer num = c268840AYt.LJIIJ;
        if (num != null) {
            duration = num.intValue();
        } else {
            duration = this.LIZ.LJIILLIIL().getDuration();
            c268840AYt.LJIIJ = Integer.valueOf(this.LIZ.LJIILLIIL().getDuration());
        }
        this.LJIILJJIL = duration;
        if (duration <= 0 || (list = c268840AYt.LJ) == null || !(!list.isEmpty())) {
            return null;
        }
        int size = (int) ((i / this.LJIILJJIL) * c268840AYt.LJ.size());
        if (size >= c268840AYt.LJ.size()) {
            size = c268840AYt.LJ.size() - 1;
        }
        return c268840AYt.LJ.get(size);
    }

    public MvPlayController(KtvMvPlayer player, KtvMvModel mvModel, C657660Pk9 dynamicBgController, Integer num, Function0<C268820AYr> function0) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(mvModel, "mvModel");
        Intrinsics.checkNotNullParameter(dynamicBgController, "dynamicBgController");
        this.LIZ = player;
        this.LIZIZ = mvModel;
        this.LIZJ = dynamicBgController;
        this.LIZLLL = num;
        this.LJ = function0;
        player.LJIILLIIL().setIsMute(true);
        player.setLooping(true);
        mvModel.h = new ALambdaS1002S0100000_15(this, 14);
        player.k = new ALambdaS899S0100000_15(this, 647);
        mvModel.i = new ALambdaS1002S0100000_15(this, 15);
        player.e = new InterfaceC657970Pke() { // from class: X.0PkB
            @Override // X.InterfaceC657970Pke
            public final void LIZ(int i, int i2, String str, C658060Pkn c658060Pkn) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playError:");
                sb.append(str);
                C652010Pb2.LIZJ(StringBuilderCache.release(sb));
                MvPlayController mvPlayController = this.LIZ;
                Function5<? super String, ? super Long, ? super String, ? super String, ? super Integer, Unit> function5 = mvPlayController.LJIIJJI;
                if (function5 != null) {
                    function5.invoke(mvPlayController.LIZ.LJIILL(), null, null, str, Integer.valueOf(i));
                }
            }
        };
        dynamicBgController.LJFF = new ALambdaS899S0100000_15(this, 648);
        player.f = new InterfaceC657980Pkf() { // from class: X.0Pk8
            @Override // X.InterfaceC657980Pkf
            public final void LIZ(C658060Pkn c658060Pkn) {
                KtvMvPlayer ktvMvPlayer;
                int duration;
                C0AJX c0ajxLIZIZ;
                boolean z = c658060Pkn instanceof KtvMvPlayer;
                C658060Pkn c658060Pkn2 = null;
                if (z) {
                    ktvMvPlayer = (KtvMvPlayer) c658060Pkn;
                } else {
                    ktvMvPlayer = null;
                }
                if (ktvMvPlayer != null) {
                    duration = ktvMvPlayer.LJIILLIIL().getDuration();
                } else {
                    duration = 0;
                }
                C268840AYt c268840AYt = this.LIZ.LJII;
                if (c268840AYt != null) {
                    c268840AYt.LJIIJ = Integer.valueOf(duration);
                }
                MvPlayController mvPlayController = this.LIZ;
                C268840AYt c268840AYt2 = mvPlayController.LJII;
                if (c268840AYt2 != null && (c0ajxLIZIZ = mvPlayController.LIZIZ(c268840AYt2, 0)) != null) {
                    this.LIZ.LJI(c0ajxLIZIZ);
                }
                Function1<? super KtvMvPlayer, Unit> function1 = this.LIZ.LJIIIZ;
                if (function1 != null) {
                    if (z) {
                        c658060Pkn2 = c658060Pkn;
                    }
                    function1.invoke(c658060Pkn2);
                }
                this.LIZ.LJI = 1;
            }
        };
        player.LJIIJ(new ALambdaS899S0100000_15(this, 649));
        player.d = new InterfaceC657990Pkg() { // from class: X.0PkG
            @Override // X.InterfaceC657990Pkg
            public final void LIZ(InterfaceC2354601GzX interfaceC2354601GzX) {
                KtvMvPlayer ktvMvPlayer;
                C658060Pkn c658060Pkn = (C658060Pkn) interfaceC2354601GzX;
                String strLJIILL = null;
                if ((c658060Pkn instanceof KtvMvPlayer) && (ktvMvPlayer = (KtvMvPlayer) c658060Pkn) != null) {
                    strLJIILL = ktvMvPlayer.LJIILL();
                }
                Function1<? super String, Unit> function1 = this.LIZ.LJIIJ;
                if (function1 != null) {
                    function1.invoke(strLJIILL);
                }
            }
        };
    }

    public static boolean LJ(MvPlayController mvPlayController, C268840AYt c268840AYt, boolean z, Integer num, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        mvPlayController.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("播放playInfo：");
        sb.append(c268840AYt);
        C652010Pb2.LJI(StringBuilderCache.release(sb));
        if (num != null && num.intValue() == 2) {
            String str = c268840AYt.LJIIL;
            if (str == null) {
                return false;
            }
            mvPlayController.LIZ.LJIJ(new C657910PkY(str, null, null, 14));
            mvPlayController.LJI = 1;
            Function1<? super C268840AYt, Unit> function1 = mvPlayController.LJIILIIL;
            if (function1 != null) {
                function1.invoke(c268840AYt);
            }
            mvPlayController.LIZIZ.c = c268840AYt.LIZ;
            mvPlayController.LJII = c268840AYt;
            return true;
        }
        final KtvMvPlayer ktvMvPlayer = mvPlayController.LIZ;
        KtvMvModel ktvMvModel = mvPlayController.LIZIZ;
        String vid = c268840AYt.LIZ;
        String str2 = c268840AYt.LIZIZ;
        Long l = c268840AYt.LJIIIZ;
        ktvMvModel.getClass();
        Intrinsics.checkNotNullParameter(vid, "vid");
        final C657720PkF c657720PkF = new C657720PkF(vid, str2, l);
        ktvMvPlayer.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestPlayByVid：");
        sb2.append(c657720PkF.LIZ);
        C652010Pb2.LIZLLL(StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(c657720PkF.LIZ, ktvMvPlayer.LJIILLIIL().getVideoID()) && !z) {
            C652010Pb2.LIZLLL("requestPlay：same vid");
            return false;
        }
        ktvMvPlayer.LJIILLIIL().setVideoID(c657720PkF.LIZ);
        ktvMvPlayer.LJIILLIIL().setPlayAPIVersion(2, null);
        ktvMvPlayer.LJIILLIIL().setDataSource(new DataSource() { // from class: X.0PkH
            @Override // com.ss.ttvideoengine.DataSource
            public final String apiForFetcher(Map<String, String> map, int i2) {
                KtvMvPlayer ktvMvPlayer2 = ktvMvPlayer;
                String str3 = c657720PkF.LIZIZ;
                ktvMvPlayer2.getClass();
                return KtvMvPlayer.LJIILJJIL(str3);
            }
        });
        Long l2 = c657720PkF.LIZJ;
        if (l2 != null && ktvMvPlayer.z) {
            long jLongValue = l2.longValue();
            if (jLongValue > 0) {
                ktvMvPlayer.LJIILLIIL().setStartTime((int) jLongValue);
            }
        }
        ktvMvPlayer.LJIILIIL(c657720PkF.LIZ);
        ktvMvPlayer.LJIILLIIL().configResolution(Resolution.High);
        ktvMvPlayer.n = Long.valueOf(System.currentTimeMillis());
        ktvMvPlayer.LJIILLIIL().play();
        mvPlayController.LJI = 1;
        Function1<? super C268840AYt, Unit> function12 = mvPlayController.LJIILIIL;
        if (function12 != null) {
            function12.invoke(c268840AYt);
        }
        mvPlayController.LIZIZ.c = c268840AYt.LIZ;
        mvPlayController.LJII = c268840AYt;
        return true;
    }
}
