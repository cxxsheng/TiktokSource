package X;

import Y.AObjectS189S0200000_17;
import Y.AObjectS308S0100000_17;
import Y.AObjectS41S0110000_17;
import Y.AUListenerS0S0200008_17;
import Y.AUListenerS217S0200000_17;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import java.util.ArrayList;
import java.util.Iterator;
import t.TimonTransmit;

/* renamed from: X.0SVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726550SVe implements InterfaceC726580SVh {
    public final /* synthetic */ C0SWH LIZ;

    @Override // X.InterfaceC726580SVh
    public final void LJIJ() {
        InterfaceC726580SVh interfaceC726580SVh = this.LIZ.M;
        if (interfaceC726580SVh != null) {
            interfaceC726580SVh.LJIJ();
        }
    }

    public C726550SVe(C0SWH c0swh) {
        this.LIZ = c0swh;
    }

    @Override // X.InterfaceC726580SVh
    public final void LJ(C0SVY c0svy) {
        InterfaceC726580SVh interfaceC726580SVh = this.LIZ.M;
        if (interfaceC726580SVh != null) {
            interfaceC726580SVh.LJ(c0svy);
        }
    }

    @Override // X.InterfaceC726580SVh
    public final Float LIZ(float f) {
        C0SXG c0sxg = this.LIZ.K;
        if (c0sxg != null) {
            return Float.valueOf(c0sxg.LIZ(f));
        }
        return Float.valueOf(f);
    }

    @Override // X.InterfaceC726580SVh
    public final PointF LIZIZ(C0SVY c0svy, float f, float f2) {
        if (this.LIZ.K != null && c0svy != null) {
            PointF[] pointFArrLIZ = c0svy.LIZ(r1.H);
            for (PointF pointF : pointFArrLIZ) {
                pointF.x += f;
                pointF.y += f2;
            }
            return this.LIZ.K.LJIIJ(pointFArrLIZ, f, f2, false);
        }
        return new PointF(0.0f, 0.0f);
    }

    @Override // X.InterfaceC726580SVh
    public final int LIZLLL(C0SVY c0svy, boolean z, boolean z2) {
        C0SWH c0swh = this.LIZ;
        C0SXG c0sxg = c0swh.K;
        if (c0sxg == null) {
            return -1;
        }
        if (z) {
            c0sxg.LIZIZ();
        } else if (c0svy != null && !c0swh.LJ()) {
            this.LIZ.w.getClass();
            return this.LIZ.K.LJII(c0svy.LIZ(r0.H), z2, false, true);
        }
        return -1;
    }

    @Override // X.InterfaceC726580SVh
    public final void LIZJ(C0SVY c0svy, int i, int i2, boolean z, C726610SVk c726610SVk) {
        boolean z2;
        boolean z3;
        int i3 = -this.LIZ.V.LIZLLL();
        float f = i3;
        boolean zLIZIZ = C726660SVp.LIZIZ(this.LIZ.L, c0svy.LJIIIZ(r0.H, f));
        if (z) {
            C0SWH c0swh = this.LIZ;
            int i4 = c0swh.c.n;
            if (i4 != 1 ? !(i4 != 2 || !c0svy.q) : !c0svy.q) {
                C715310Ruw.LIZLLL("InfoStickerHelper#move", c0swh.u, new AObjectS308S0100000_17(c0svy, 9));
            }
        }
        MutableLiveData<Boolean> mutableLiveData = this.LIZ.w.c;
        if (mutableLiveData != null && mutableLiveData.getValue().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LIZ.w.getClass();
        this.LIZ.getClass();
        boolean z4 = c0svy.c.deletable;
        C0SWH c0swh2 = this.LIZ;
        if (c0swh2.w != null && (z2 || !z4)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            boolean zLIZ = C726660SVp.LIZ(c0swh2.f2200J, c0svy.LJIIIZ(c0swh2.H, f));
            C0SEV c0sev = this.LIZ.F;
            if (c0sev != null) {
                int iLIZ = c0sev.LIZ(i, i2 - i3, z, zLIZ);
                C0SWH c0swh3 = this.LIZ;
                if (iLIZ == 1) {
                    C0S1H c0s1h = c0swh3.u;
                    if (c0s1h != null) {
                        C715310Ruw.LIZLLL("InfoStickerHelper#processDeleteStatusA", c0s1h, new AObjectS308S0100000_17(c0svy, 16));
                    }
                } else if (iLIZ == 3) {
                    InfoStickerEditView infoStickerEditView = c0swh3.c;
                    if (infoStickerEditView != null) {
                        C726730SVw c726730SVw = infoStickerEditView.o;
                        if (c726730SVw != null) {
                            c726730SVw.LIZ = null;
                        }
                        C718760S1f c718760S1f = infoStickerEditView.i;
                        if (c718760S1f != null) {
                            if (c0svy.q) {
                                if (!c0svy.c.isSubtitleRule() && !C410370FwG.LIZ(c718760S1f.LIZ)) {
                                    Iterator it = ((ArrayList) c718760S1f.LIZ).iterator();
                                    ArrayList arrayList = new ArrayList();
                                    while (it.hasNext()) {
                                        C0SVY c0svy2 = (C0SVY) it.next();
                                        if (c0svy2.q) {
                                            C715310Ruw.LIZLLL("infosep#clearAllSubtitle", c718760S1f.LJ, new AObjectS189S0200000_17(c0svy2, arrayList, 13));
                                            it.remove();
                                            InterfaceC718740S1d interfaceC718740S1d = c718760S1f.LJFF;
                                            if (interfaceC718740S1d != null) {
                                                ((C718730S1c) interfaceC718740S1d).LIZ.LIZLLL.infoStickerModel.removeSticker(c0svy2.c);
                                            }
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        C715310Ruw.LIZLLL("infosep#clearAllSubtitle2", c718760S1f.LJ, new AObjectS189S0200000_17(c0svy, arrayList, 14));
                                    }
                                    c718760S1f.LIZIZ = null;
                                }
                            } else {
                                c718760S1f.LIZ();
                                C715310Ruw.LIZLLL("infosep#onStickerDeleteClick", c718760S1f.LJ, new AObjectS308S0100000_17(c0svy, 15));
                                ((ArrayList) c718760S1f.LIZ).remove(c0svy);
                                c718760S1f.LIZLLL.invalidate();
                                InterfaceC718740S1d interfaceC718740S1d2 = c718760S1f.LJFF;
                                if (interfaceC718740S1d2 != null) {
                                    ((C718730S1c) interfaceC718740S1d2).LIZ.LIZLLL.infoStickerModel.removeSticker(c0svy.c);
                                }
                            }
                            InterfaceC726580SVh interfaceC726580SVh = c0swh3.M;
                            if (interfaceC726580SVh != null) {
                                interfaceC726580SVh.LJ(c0svy);
                            }
                            StickerItemModel stickerItemModel = c0svy.c;
                            if (stickerItemModel != null) {
                                EditInfoStickerConfigure editInfoStickerConfigure = c0swh3.x;
                                editInfoStickerConfigure.LJII = "drag";
                                MobClickBus.LIZ(new C727290SYa(editInfoStickerConfigure, c0swh3.a, stickerItemModel.stickerId, stickerItemModel.stickerMobParams));
                            }
                            c0swh3.c.q = true;
                            if (c0svy.q) {
                                MobClickBus.LIZ(new C726560SVf(c0swh3.x));
                            }
                        }
                    }
                } else if (iLIZ == 4) {
                    C0S1H c0s1h2 = c0swh3.u;
                    if (c0s1h2 != null) {
                        C715310Ruw.LIZLLL("InfoStickerHelper#processDeleteStatusB", c0s1h2, new AObjectS308S0100000_17(c0svy, 17));
                    }
                } else {
                    c0swh3.getClass();
                }
            }
        }
        C0SEV c0sev2 = this.LIZ.F;
        if (c0sev2 != null) {
            c0sev2.LIZIZ(i, i2, z, zLIZIZ);
            C0S1H c0s1h3 = this.LIZ.u;
            if (c0s1h3 != null) {
                C715310Ruw.LIZLLL("InfoStickerHelper#move#livewater", c0s1h3, new AObjectS41S0110000_17(c0svy, zLIZIZ, 0));
            }
        }
        if (z && zLIZIZ) {
            if (c726610SVk == null) {
                this.LIZ.c.H = null;
            } else {
                StickerItemModel stickerItemModel2 = c0svy.c;
                float f2 = stickerItemModel2.currentOffsetX - c726610SVk.LIZJ;
                InfoStickerEditView infoStickerEditView2 = this.LIZ.c;
                float f3 = f2 * infoStickerEditView2.c;
                float f4 = infoStickerEditView2.d * (stickerItemModel2.currentOffsetY - c726610SVk.LIZLLL);
                float f5 = c726610SVk.LIZ - stickerItemModel2.rotateAngle;
                float f6 = c726610SVk.LIZIZ / stickerItemModel2.scale;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(300L).setInterpolator(new InterpolatorC729390ScY(1.8f));
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0200008_17(this, f3, f4, c0svy, f5, f6, 0));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0SVg
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        this.a.LIZ.c.H = null;
                    }
                });
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.3137255f, 1.0f);
                valueAnimatorOfFloat2.setDuration(150L).setInterpolator(new InterpolatorC729390ScY(1.8f));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS217S0200000_17(this, c0svy, 2));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                animatorSet.start();
            }
        }
        InterfaceC726580SVh interfaceC726580SVh2 = this.LIZ.M;
        if (interfaceC726580SVh2 != null) {
            interfaceC726580SVh2.LIZJ(c0svy, i, i2, z, null);
        }
        if (!this.LIZ.LJ()) {
            this.LIZ.w.getClass();
            return;
        }
        C0S1H c0s1h4 = this.LIZ.u;
        if (c0s1h4 == null) {
            return;
        }
        c0s1h4.LLIL();
    }
}
