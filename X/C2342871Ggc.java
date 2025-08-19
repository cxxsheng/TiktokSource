package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.TopRightRow4thWidget;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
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

/* renamed from: X.1Ggc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342871Ggc {
    public final C2342171GfU LIZ;
    public C953070ane LIZIZ;
    public C953060and LIZJ;
    public C953060and LIZLLL;
    public C953060and LJ;
    public final TransmitHandler LJFF;
    public final RunnableC2343531Ghg LJI;
    public InterfaceC2342211GfY LJII;
    public C2342881Ggd LJIIIIZZ;
    public C2343281GhH LJIIIZ;
    public C2343301GhJ LJIIJ;
    public C2343321GhL LJIIJJI;
    public final C2343661Ght LJIIL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Ggd] */
    public final C2342881Ggd LIZ() {
        C2342881Ggd c2342881Ggd = this.LJIIIIZZ;
        if (c2342881Ggd == null) {
            ?? r0 = new InterfaceC2342211GfY(this) { // from class: X.1Ggd
                public final C2342871Ggc LIZ;
                public C2341331Ge8 LIZIZ;
                public boolean LIZJ;

                @Override // X.InterfaceC2342211GfY
                public final void LIZ() {
                    this.LIZJ = true;
                    LIZJ();
                }

                /* JADX WARN: Type inference failed for: r0v19, types: [X.1GhH] */
                public final void LIZJ() {
                    C2341331Ge8 c2341331Ge8;
                    boolean zAreEqual;
                    List<C953090ang> listLIZ;
                    FrameLayout frameLayout;
                    int iIntValue;
                    int iIntValue2;
                    C2335221GMj c2335221GMjLJJJIL;
                    Integer numLIZJ;
                    C2335221GMj c2335221GMjLJJJIL2;
                    Integer numLIZ;
                    if (this.LIZJ && (c2341331Ge8 = this.LIZIZ) != null) {
                        C2343451GhY c2343451GhYLIZIZ = c2341331Ge8.LIZIZ();
                        if (c2343451GhYLIZIZ != null) {
                            zAreEqual = Intrinsics.areEqual(c2343451GhYLIZIZ.LIZIZ(), Boolean.TRUE);
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual && c2341331Ge8.LIZJ() != null && (listLIZ = c2341331Ge8.LIZJ().LIZ()) != null && !listLIZ.isEmpty()) {
                            C2342871Ggc c2342871Ggc = this.LIZ;
                            C953060and stickerData = c2341331Ge8.LIZJ();
                            c2342871Ggc.getClass();
                            Intrinsics.checkNotNullParameter(stickerData, "stickerData");
                            C2342171GfU c2342171GfU = c2342871Ggc.LIZ;
                            c2342171GfU.getClass();
                            C2342871Ggc c2342871Ggc2 = c2342171GfU.g;
                            c2342871Ggc2.getClass();
                            C953070ane c953070ane = c2342871Ggc2.LIZIZ;
                            if (c953070ane != null) {
                                c953070ane.LIZ(stickerData, 0);
                            } else {
                                C2342171GfU c2342171GfU2 = c2342871Ggc2.LIZ;
                                c2342871Ggc2.LIZIZ = new C953070ane(c2342171GfU2.b, stickerData, c2342171GfU2.d.getValue());
                            }
                            if (!c2342171GfU.e) {
                                c2342171GfU.c.LIZIZ(c2342171GfU, TopRightRow4thWidget.INSTANCE);
                            }
                            c2342171GfU.c.requestShow(c2342171GfU);
                            C953070ane c953070ane2 = c2342871Ggc.LIZIZ;
                            if (c953070ane2 != null && (frameLayout = c953070ane2.e) != null) {
                                C2343661Ght c2343661Ght = c2342871Ggc.LJIIL;
                                final ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(c2342871Ggc, 278);
                                c2343661Ght.getClass();
                                C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                                if (c2343671Ghu != null && (c2335221GMjLJJJIL2 = c2343671Ghu.LJJJIL()) != null && (numLIZ = c2335221GMjLJJJIL2.LIZ()) != null) {
                                    iIntValue = numLIZ.intValue();
                                } else {
                                    iIntValue = 80;
                                }
                                int iLJIIJ = C2342311Gfi.LJIIJ();
                                C2343671Ghu c2343671Ghu2 = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                                if (c2343671Ghu2 != null && (c2335221GMjLJJJIL = c2343671Ghu2.LJJJIL()) != null && (numLIZJ = c2335221GMjLJJJIL.LIZJ()) != null) {
                                    iIntValue2 = numLIZJ.intValue();
                                } else {
                                    iIntValue2 = 480;
                                }
                                ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f).setDuration(iIntValue);
                                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                                ObjectAnimator duration2 = ObjectAnimator.ofFloat(frameLayout, "translationY", 0.0f, C1FZO.LIZIZ(-iLJIIJ)).setDuration(iIntValue2);
                                Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.playTogether(duration, duration2);
                                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03Zk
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
                            final C2342871Ggc c2342871Ggc3 = this.LIZ;
                            C2343281GhH c2343281GhH = c2342871Ggc3.LJIIIZ;
                            C2343281GhH c2343281GhH2 = c2343281GhH;
                            if (c2343281GhH == null) {
                                ?? r02 = new InterfaceC2342211GfY(c2342871Ggc3) { // from class: X.1GhH
                                    public final C2342871Ggc LIZ;

                                    @Override // X.InterfaceC2342211GfY
                                    public final void LIZ() {
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(c2342871Ggc3, "stickerViewManager");
                                        this.LIZ = c2342871Ggc3;
                                    }

                                    @Override // X.InterfaceC2342211GfY
                                    public final void LIZIZ(C2341331Ge8 c2341331Ge82) {
                                        boolean zAreEqual2;
                                        List<C953090ang> listLIZ2;
                                        int iIntValue3;
                                        Integer numLIZ2;
                                        if (c2341331Ge82 != null) {
                                            C2343451GhY c2343451GhYLIZIZ2 = c2341331Ge82.LIZIZ();
                                            if (c2343451GhYLIZIZ2 != null) {
                                                zAreEqual2 = Intrinsics.areEqual(c2343451GhYLIZIZ2.LIZIZ(), Boolean.TRUE);
                                            } else {
                                                zAreEqual2 = false;
                                            }
                                            if (!zAreEqual2) {
                                                C2342871Ggc c2342871Ggc4 = this.LIZ;
                                                c2342871Ggc4.LJ = null;
                                                C2343451GhY c2343451GhYLIZIZ3 = c2341331Ge82.LIZIZ();
                                                if (c2343451GhYLIZIZ3 != null && (numLIZ2 = c2343451GhYLIZIZ3.LIZ()) != null) {
                                                    iIntValue3 = numLIZ2.intValue();
                                                } else {
                                                    iIntValue3 = 3;
                                                }
                                                c2342871Ggc4.LJFF.postDelayed(c2342871Ggc4.LJI, iIntValue3 * 1000);
                                                C2342871Ggc c2342871Ggc5 = this.LIZ;
                                                C2343321GhL c2343321GhL = c2342871Ggc5.LJIIJJI;
                                                if (c2343321GhL == null) {
                                                    c2343321GhL = new C2343321GhL(c2342871Ggc5);
                                                    c2342871Ggc5.LJIIJJI = c2343321GhL;
                                                }
                                                c2342871Ggc5.LJII = c2343321GhL;
                                                return;
                                            }
                                            if (c2341331Ge82.LIZJ() != null && (listLIZ2 = c2341331Ge82.LIZJ().LIZ()) != null && !listLIZ2.isEmpty()) {
                                                if (this.LIZ.LIZIZ(c2341331Ge82.LIZJ())) {
                                                    this.LIZ.LIZLLL(c2341331Ge82.LIZJ(), 2);
                                                    return;
                                                }
                                                C2342871Ggc c2342871Ggc6 = this.LIZ;
                                                C953060and stickerData2 = c2341331Ge82.LIZJ();
                                                c2342871Ggc6.getClass();
                                                Intrinsics.checkNotNullParameter(stickerData2, "stickerData");
                                                c2342871Ggc6.LJ = stickerData2;
                                                return;
                                            }
                                            C2342871Ggc c2342871Ggc7 = this.LIZ;
                                            c2342871Ggc7.LJ = null;
                                            C2342171GfU c2342171GfU3 = c2342871Ggc7.LIZ;
                                            c2342171GfU3.c.requestDismiss(c2342171GfU3);
                                            C2342871Ggc c2342871Ggc8 = this.LIZ;
                                            C2342881Ggd stickerViewState = c2342871Ggc8.LIZ();
                                            Intrinsics.checkNotNullParameter(stickerViewState, "stickerViewState");
                                            c2342871Ggc8.LJII = stickerViewState;
                                        }
                                    }
                                };
                                c2342871Ggc3.LJIIIZ = r02;
                                c2343281GhH2 = r02;
                            }
                            c2342871Ggc3.LJII = c2343281GhH2;
                        }
                        this.LIZIZ = null;
                        this.LIZJ = false;
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "stickerViewManager");
                    this.LIZ = this;
                }

                @Override // X.InterfaceC2342211GfY
                public final void LIZIZ(C2341331Ge8 c2341331Ge8) {
                    Boolean bool;
                    this.LIZIZ = c2341331Ge8;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("data_name", "CardHasShow");
                    Object obj = null;
                    C2236861Ca1 c2236861Ca1 = new C2236861Ca1("live_life_get_data", null, linkedHashMap, 2);
                    MsgCenter.a.LJFF(c2236861Ca1);
                    HashMap<String, Object> map = c2236861Ca1.LIZLLL;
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
        return c2342881Ggd;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Ghg] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Ght] */
    public C2342871Ggc(C2342171GfU stickerWidget) {
        Intrinsics.checkNotNullParameter(stickerWidget, "stickerWidget");
        this.LIZ = stickerWidget;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StickerViewManager_<init>_uiHandler");
        this.LJFF = transmitHandler;
        this.LJI = new Runnable() { // from class: X.1Ghg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2342171GfU c2342171GfU = this.a.LIZ;
                c2342171GfU.c.requestDismiss(c2342171GfU);
                C2342871Ggc c2342871Ggc = this.a;
                C2342881Ggd stickerViewState = c2342871Ggc.LIZ();
                Intrinsics.checkNotNullParameter(stickerViewState, "stickerViewState");
                c2342871Ggc.LJII = stickerViewState;
            }
        };
        this.LJIIL = new Object() { // from class: X.1Ght
        };
    }

    public final boolean LIZIZ(C953060and stickerData) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        if (!Intrinsics.areEqual(this.LIZJ, stickerData)) {
            C953060and c953060and = this.LIZJ;
            if (c953060and != null) {
                strLIZJ = c953060and.LIZJ();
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

    public final void LIZLLL(C953060and stickerData, int i) {
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        C953070ane c953070ane = this.LIZIZ;
        if (c953070ane != null) {
            c953070ane.LIZ(stickerData, i);
        }
    }

    public final void LIZJ(C2341331Ge8 c2341331Ge8, boolean z) {
        C953060and c953060andLIZJ;
        this.LIZJ = this.LIZLLL;
        if (c2341331Ge8 != null) {
            c953060andLIZJ = c2341331Ge8.LIZJ();
        } else {
            c953060andLIZJ = null;
        }
        this.LIZLLL = c953060andLIZJ;
        if (this.LJII == null) {
            this.LJII = LIZ();
        }
        if (!z && !(this.LJII instanceof C2342881Ggd)) {
            C2342171GfU c2342171GfU = this.LIZ;
            c2342171GfU.c.requestDismiss(c2342171GfU);
            this.LJII = LIZ();
        }
        InterfaceC2342211GfY interfaceC2342211GfY = this.LJII;
        if (interfaceC2342211GfY != null) {
            interfaceC2342211GfY.LIZIZ(c2341331Ge8);
        }
    }
}
