package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.TopRightRow4thWidget;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Ggb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342861Ggb {
    public final C2342161GfT LIZ;
    public C953040anb LIZIZ;
    public C953050anc LIZJ;
    public C953050anc LIZLLL;
    public C953050anc LJ;
    public final TransmitHandler LJFF;
    public final RunnableC2343521Ghf LJI;
    public InterfaceC2342201GfX LJII;
    public C2342891Gge LJIIIIZZ;
    public C2343271GhG LJIIIZ;
    public C2343291GhI LJIIJ;
    public C2343311GhK LJIIJJI;
    public final C2343651Ghs LJIIL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Gge] */
    public final C2342891Gge LIZ() {
        C2342891Gge c2342891Gge = this.LJIIIIZZ;
        if (c2342891Gge == null) {
            ?? r0 = new InterfaceC2342201GfX(this) { // from class: X.1Gge
                public final C2342861Ggb LIZ;
                public C2341321Ge7 LIZIZ;
                public boolean LIZJ;

                @Override // X.InterfaceC2342201GfX
                public final void LIZ() {
                    this.LIZJ = true;
                    LIZJ();
                }

                /* JADX WARN: Type inference failed for: r0v20, types: [X.1GhG] */
                public final void LIZJ() {
                    C2341321Ge7 c2341321Ge7;
                    List<C953080anf> listLIZ;
                    FrameLayout frameLayout;
                    int iIntValue;
                    int iIntValue2;
                    int iIntValue3;
                    C2335211GMi c2335211GMiLJJJIL;
                    Integer numLIZJ;
                    C2335211GMi c2335211GMiLJJJIL2;
                    Integer numLIZIZ;
                    C2335211GMi c2335211GMiLJJJIL3;
                    Integer numLIZ;
                    if (this.LIZJ && (c2341321Ge7 = this.LIZIZ) != null) {
                        C2343441GhX c2343441GhXLIZIZ = c2341321Ge7.LIZIZ();
                        if (c2343441GhXLIZIZ != null && Intrinsics.areEqual(c2343441GhXLIZIZ.LIZIZ(), Boolean.TRUE) && c2341321Ge7.LIZJ() != null && (listLIZ = c2341321Ge7.LIZJ().LIZ()) != null && !listLIZ.isEmpty()) {
                            C2342861Ggb c2342861Ggb = this.LIZ;
                            C953050anc stickerData = c2341321Ge7.LIZJ();
                            c2342861Ggb.getClass();
                            Intrinsics.checkNotNullParameter(stickerData, "stickerData");
                            C2342161GfT c2342161GfT = c2342861Ggb.LIZ;
                            c2342161GfT.getClass();
                            C2342861Ggb c2342861Ggb2 = c2342161GfT.g;
                            c2342861Ggb2.getClass();
                            C953040anb c953040anb = c2342861Ggb2.LIZIZ;
                            if (c953040anb != null) {
                                c953040anb.LIZ(stickerData, 0);
                            } else {
                                C2342161GfT c2342161GfT2 = c2342861Ggb2.LIZ;
                                c2342861Ggb2.LIZIZ = new C953040anb(c2342161GfT2.b, stickerData, c2342161GfT2.d.getValue());
                            }
                            if (!c2342161GfT.e) {
                                c2342161GfT.c.LIZIZ(c2342161GfT, TopRightRow4thWidget.INSTANCE);
                            }
                            c2342161GfT.c.requestShow(c2342161GfT);
                            C953040anb c953040anb2 = c2342861Ggb.LIZIZ;
                            if (c953040anb2 != null && (frameLayout = c953040anb2.e) != null) {
                                C2343651Ghs c2343651Ghs = c2342861Ggb.LJIIL;
                                final ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(c2342861Ggb, BuildConfig.VERSION_CODE);
                                c2343651Ghs.getClass();
                                C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
                                if (c2343681GhvLJFF != null && (c2335211GMiLJJJIL3 = c2343681GhvLJFF.LJJJIL()) != null && (numLIZ = c2335211GMiLJJJIL3.LIZ()) != null) {
                                    iIntValue = numLIZ.intValue();
                                } else {
                                    iIntValue = 80;
                                }
                                C2343681Ghv c2343681GhvLJFF2 = C2342301Gfh.LJFF();
                                if (c2343681GhvLJFF2 != null && (c2335211GMiLJJJIL2 = c2343681GhvLJFF2.LJJJIL()) != null && (numLIZIZ = c2335211GMiLJJJIL2.LIZIZ()) != null) {
                                    iIntValue2 = numLIZIZ.intValue();
                                } else {
                                    iIntValue2 = 26;
                                }
                                C2343681Ghv c2343681GhvLJFF3 = C2342301Gfh.LJFF();
                                if (c2343681GhvLJFF3 != null && (c2335211GMiLJJJIL = c2343681GhvLJFF3.LJJJIL()) != null && (numLIZJ = c2335211GMiLJJJIL.LIZJ()) != null) {
                                    iIntValue3 = numLIZJ.intValue();
                                } else {
                                    iIntValue3 = 480;
                                }
                                ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f).setDuration(iIntValue);
                                Intrinsics.checkNotNullExpressionValue(duration, "ofFloat(view, \"alpha\", 0…n(alphaDuration.toLong())");
                                ObjectAnimator duration2 = ObjectAnimator.ofFloat(frameLayout, "translationY", 0.0f, C2321321Fmx.LIZIZ(-iIntValue2)).setDuration(iIntValue3);
                                Intrinsics.checkNotNullExpressionValue(duration2, "ofFloat(view, \"translati…anslateDuration.toLong())");
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.playTogether(duration, duration2);
                                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03Zd
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        Function0<Unit> function0 = aLambdaS882S0100000_51;
                                        if (function0 != null) {
                                            function0.invoke();
                                        }
                                    }
                                });
                                animatorSet.start();
                            }
                            final C2342861Ggb c2342861Ggb3 = this.LIZ;
                            C2343271GhG c2343271GhG = c2342861Ggb3.LJIIIZ;
                            C2343271GhG c2343271GhG2 = c2343271GhG;
                            if (c2343271GhG == null) {
                                ?? r02 = new InterfaceC2342201GfX(c2342861Ggb3) { // from class: X.1GhG
                                    public final C2342861Ggb LIZ;

                                    @Override // X.InterfaceC2342201GfX
                                    public final void LIZ() {
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(c2342861Ggb3, "stickerViewManager");
                                        this.LIZ = c2342861Ggb3;
                                    }

                                    @Override // X.InterfaceC2342201GfX
                                    public final void LIZIZ(C2341321Ge7 c2341321Ge72) {
                                        boolean zAreEqual;
                                        List<C953080anf> listLIZ2;
                                        int iIntValue4;
                                        Integer numLIZ2;
                                        if (c2341321Ge72 != null) {
                                            C2343441GhX c2343441GhXLIZIZ2 = c2341321Ge72.LIZIZ();
                                            if (c2343441GhXLIZIZ2 != null) {
                                                zAreEqual = Intrinsics.areEqual(c2343441GhXLIZIZ2.LIZIZ(), Boolean.TRUE);
                                            } else {
                                                zAreEqual = false;
                                            }
                                            if (!zAreEqual) {
                                                C2342861Ggb c2342861Ggb4 = this.LIZ;
                                                c2342861Ggb4.LJ = null;
                                                C2343441GhX c2343441GhXLIZIZ3 = c2341321Ge72.LIZIZ();
                                                if (c2343441GhXLIZIZ3 != null && (numLIZ2 = c2343441GhXLIZIZ3.LIZ()) != null) {
                                                    iIntValue4 = numLIZ2.intValue();
                                                } else {
                                                    iIntValue4 = 3;
                                                }
                                                c2342861Ggb4.LJFF.postDelayed(c2342861Ggb4.LJI, iIntValue4 * 1000);
                                                C2342861Ggb c2342861Ggb5 = this.LIZ;
                                                C2343311GhK c2343311GhK = c2342861Ggb5.LJIIJJI;
                                                if (c2343311GhK == null) {
                                                    c2343311GhK = new C2343311GhK(c2342861Ggb5);
                                                    c2342861Ggb5.LJIIJJI = c2343311GhK;
                                                }
                                                c2342861Ggb5.LJII = c2343311GhK;
                                                return;
                                            }
                                            if (c2341321Ge72.LIZJ() != null && (listLIZ2 = c2341321Ge72.LIZJ().LIZ()) != null && !listLIZ2.isEmpty()) {
                                                if (this.LIZ.LIZIZ(c2341321Ge72.LIZJ())) {
                                                    this.LIZ.LIZLLL(c2341321Ge72.LIZJ(), 2);
                                                    return;
                                                }
                                                C2342861Ggb c2342861Ggb6 = this.LIZ;
                                                C953050anc stickerData2 = c2341321Ge72.LIZJ();
                                                c2342861Ggb6.getClass();
                                                Intrinsics.checkNotNullParameter(stickerData2, "stickerData");
                                                c2342861Ggb6.LJ = stickerData2;
                                                return;
                                            }
                                            C2342861Ggb c2342861Ggb7 = this.LIZ;
                                            c2342861Ggb7.LJ = null;
                                            C2342161GfT c2342161GfT3 = c2342861Ggb7.LIZ;
                                            c2342161GfT3.c.requestDismiss(c2342161GfT3);
                                            C2342861Ggb c2342861Ggb8 = this.LIZ;
                                            C2342891Gge stickerViewState = c2342861Ggb8.LIZ();
                                            Intrinsics.checkNotNullParameter(stickerViewState, "stickerViewState");
                                            c2342861Ggb8.LJII = stickerViewState;
                                        }
                                    }
                                };
                                c2342861Ggb3.LJIIIZ = r02;
                                c2343271GhG2 = r02;
                            }
                            c2342861Ggb3.LJII = c2343271GhG2;
                        }
                        this.LIZIZ = null;
                        this.LIZJ = false;
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "stickerViewManager");
                    this.LIZ = this;
                }

                @Override // X.InterfaceC2342201GfX
                public final void LIZIZ(C2341321Ge7 c2341321Ge7) {
                    Boolean bool;
                    this.LIZIZ = c2341321Ge7;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("data_name", "CardHasShow");
                    Object obj = null;
                    C2236851Ca0 c2236851Ca0 = new C2236851Ca0("live_life_get_data", null, linkedHashMap, 2);
                    MsgCenter.a.LJFF(c2236851Ca0);
                    HashMap<String, Object> map = c2236851Ca0.LIZLLL;
                    if (map != null) {
                        obj = map.get("data_name");
                    }
                    if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                        this.LIZJ = bool.booleanValue();
                    }
                    LIZJ();
                }
            };
            this.LJIIIIZZ = r0;
            return r0;
        }
        return c2342891Gge;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Ghf] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Ghs] */
    public C2342861Ggb(C2342161GfT stickerWidget) {
        Intrinsics.checkNotNullParameter(stickerWidget, "stickerWidget");
        this.LIZ = stickerWidget;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StickerViewManager_<init>_uiHandler");
        this.LJFF = transmitHandler;
        this.LJI = new Runnable() { // from class: X.1Ghf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2342161GfT c2342161GfT = this.a.LIZ;
                c2342161GfT.c.requestDismiss(c2342161GfT);
                C2342861Ggb c2342861Ggb = this.a;
                C2342891Gge stickerViewState = c2342861Ggb.LIZ();
                Intrinsics.checkNotNullParameter(stickerViewState, "stickerViewState");
                c2342861Ggb.LJII = stickerViewState;
            }
        };
        this.LJIIL = new Object() { // from class: X.1Ghs
        };
    }

    public final boolean LIZIZ(C953050anc stickerData) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        if (!Intrinsics.areEqual(this.LIZJ, stickerData)) {
            C953050anc c953050anc = this.LIZJ;
            if (c953050anc != null) {
                strLIZJ = c953050anc.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (!Intrinsics.areEqual(strLIZJ, stickerData.LIZJ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL(C953050anc stickerData, int i) {
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        C953040anb c953040anb = this.LIZIZ;
        if (c953040anb != null) {
            c953040anb.LIZ(stickerData, i);
        }
    }

    public final void LIZJ(C2341321Ge7 c2341321Ge7, boolean z) {
        C953050anc c953050ancLIZJ;
        this.LIZJ = this.LIZLLL;
        if (c2341321Ge7 != null) {
            c953050ancLIZJ = c2341321Ge7.LIZJ();
        } else {
            c953050ancLIZJ = null;
        }
        this.LIZLLL = c953050ancLIZJ;
        if (this.LJII == null) {
            this.LJII = LIZ();
        }
        if (!z && !(this.LJII instanceof C2342891Gge)) {
            C2342161GfT c2342161GfT = this.LIZ;
            c2342161GfT.c.requestDismiss(c2342161GfT);
            this.LJII = LIZ();
        }
        InterfaceC2342201GfX interfaceC2342201GfX = this.LJII;
        if (interfaceC2342201GfX != null) {
            interfaceC2342201GfX.LIZIZ(c2341321Ge7);
        }
    }
}
