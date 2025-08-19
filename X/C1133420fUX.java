package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedExtendComponent;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fUX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133420fUX extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public volatile boolean c;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final C1126400fJD b = new C1126400fJD();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c = true;
    }

    public final NormalizedExtendData Zk1() {
        InterfaceC1133860fVF interfaceC1133860fVF = (InterfaceC1133860fVF) this.b.query(InterfaceC1133860fVF.class);
        if (interfaceC1133860fVF != null) {
            return interfaceC1133860fVF.LLZLL();
        }
        return null;
    }

    public final void bl1() {
        int i;
        InterfaceC1128180fM5 interfaceC1128180fM5 = (InterfaceC1128180fM5) this.b.query(InterfaceC1128180fM5.class);
        if (interfaceC1128180fM5 != null && interfaceC1128180fM5.getRealStayOnRight()) {
            i = 8388613;
        } else {
            i = 8388611;
        }
        InterfaceC1133860fVF interfaceC1133860fVF = (InterfaceC1133860fVF) this.b.query(InterfaceC1133860fVF.class);
        if (interfaceC1133860fVF != null) {
            interfaceC1133860fVF.LIZIZ(i);
        }
        InterfaceC1133570fUm interfaceC1133570fUm = (InterfaceC1133570fUm) this.b.LJJ(InterfaceC1133570fUm.class);
        if (interfaceC1133570fUm != null) {
            interfaceC1133570fUm.LIZIZ(i);
        }
    }

    public final void al1(FragmentActivity fragmentActivity) {
        if (!this.c) {
            this.c = true;
            C1128160fM3 c1128160fM3 = new C1128160fM3(fragmentActivity);
            this.b.LJJIJL(InterfaceC1128180fM5.class, c1128160fM3);
            this.b.LJJIJL(InterfaceC1126420fJF.class, c1128160fM3);
            this.b.LJJIJL(InterfaceC1133860fVF.class, new NormalizedExtendComponent(this.b, "playlet_pendant_extend"));
            C1126400fJD c1126400fJD = this.b;
            c1126400fJD.LJJIJL(InterfaceC1133990fVS.class, new C1132840fTb(c1126400fJD, "playlet_pendant_capsule"));
            C1126400fJD c1126400fJD2 = this.b;
            c1126400fJD2.LJJIJL(InterfaceC1133300fUL.class, new C1135020fX7(c1126400fJD2));
            InterfaceC1133860fVF interfaceC1133860fVF = (InterfaceC1133860fVF) this.b.query(InterfaceC1133860fVF.class);
            if (interfaceC1133860fVF != null) {
                interfaceC1133860fVF.enable();
            }
            InterfaceC1133990fVS interfaceC1133990fVS = (InterfaceC1133990fVS) this.b.query(InterfaceC1133990fVS.class);
            if (interfaceC1133990fVS != null) {
                interfaceC1133990fVS.enable();
            }
        }
    }

    public final void Yk1(NormalizedExtendData normalizedExtendData, final C1133220fUD c1133220fUD, final C1136530fZY c1136530fZY) {
        if (normalizedExtendData != null && normalizedExtendData.LIZIZ() && c1133220fUD != null) {
            bl1();
            InterfaceC1133860fVF interfaceC1133860fVF = (InterfaceC1133860fVF) this.b.query(InterfaceC1133860fVF.class);
            if (interfaceC1133860fVF != null) {
                interfaceC1133860fVF.LLLLZLLLI(normalizedExtendData, new C1126450fJI(c1133220fUD, c1136530fZY) { // from class: X.0fUj
                    public final C1133520fUh LIZ;
                    public final C1133530fUi LIZIZ;
                    public final /* synthetic */ InterfaceC1133320fUN LIZLLL;

                    @Override // X.C1126450fJI, X.InterfaceC1133380fUT
                    public final InterfaceC1133320fUN LIZLLL() {
                        return this.LIZIZ;
                    }

                    @Override // X.C1126450fJI, X.InterfaceC1133380fUT
                    public final InterfaceC1133320fUN LJ() {
                        return this.LIZ;
                    }

                    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                    public final void onFailed() {
                        this.LIZJ.bl1();
                        InterfaceC1133320fUN interfaceC1133320fUN = this.LIZLLL;
                        if (interfaceC1133320fUN != null) {
                            interfaceC1133320fUN.onFailed();
                        }
                    }

                    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                    public final void LIZIZ(boolean z) {
                        this.LIZJ.bl1();
                        InterfaceC1133320fUN interfaceC1133320fUN = this.LIZLLL;
                        if (interfaceC1133320fUN != null) {
                            interfaceC1133320fUN.LIZIZ(z);
                        }
                    }

                    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
                    public final void LIZJ(boolean z) {
                        this.LIZJ.bl1();
                        InterfaceC1133320fUN interfaceC1133320fUN = this.LIZLLL;
                        if (interfaceC1133320fUN != null) {
                            interfaceC1133320fUN.LIZJ(z);
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0fUh] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0fUi] */
                    {
                        this.LIZLLL = c1136530fZY;
                        this.LIZ = new C1010403qV() { // from class: X.0fUh
                            @Override // X.C1010403qV, X.InterfaceC1133320fUN
                            public final void LIZIZ(boolean z) {
                                InterfaceC1133300fUL interfaceC1133300fUL = (InterfaceC1133300fUL) c1133420fUX.b.query(InterfaceC1133300fUL.class);
                                if (interfaceC1133300fUL != null) {
                                    interfaceC1133300fUL.LLLLLLLZIL(c1133220fUD, true, true);
                                }
                                InterfaceC1133570fUm interfaceC1133570fUm = (InterfaceC1133570fUm) c1133420fUX.b.LJJ(InterfaceC1133570fUm.class);
                                if (interfaceC1133570fUm != null) {
                                    interfaceC1133570fUm.LJLJJLL();
                                }
                            }
                        };
                        this.LIZIZ = new C1010403qV() { // from class: X.0fUi
                            @Override // X.C1010403qV, X.InterfaceC1133320fUN
                            public final void LIZIZ(boolean z) {
                                InterfaceC1133300fUL interfaceC1133300fUL = (InterfaceC1133300fUL) c1133420fUX.b.query(InterfaceC1133300fUL.class);
                                if (interfaceC1133300fUL != null) {
                                    interfaceC1133300fUL.LJIJ(true, true);
                                }
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                final C1133420fUX c1133420fUX = c1133420fUX;
                                valueAnimatorOfFloat.setDuration(133L);
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0fUk
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        InterfaceC1133570fUm interfaceC1133570fUm = (InterfaceC1133570fUm) c1133420fUX.b.LJJ(InterfaceC1133570fUm.class);
                                        if (interfaceC1133570fUm != null) {
                                            interfaceC1133570fUm.LJJIJIIJIL();
                                        }
                                    }
                                });
                                valueAnimatorOfFloat.start();
                            }
                        };
                    }
                });
                return;
            }
            return;
        }
        if (c1136530fZY == null) {
            return;
        }
        c1136530fZY.onFailed();
    }
}
