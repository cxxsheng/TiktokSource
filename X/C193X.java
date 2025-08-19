package X;

import android.animation.Animator;
import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import com.ss.android.ugc.aweme.feed.model.BoxData;
import com.ss.android.ugc.aweme.feed.model.Coordinate;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193X, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C193X extends C215186193d {
    public PointF LIZLLL;
    public final List<C215192193j> LJ;
    public float LJFF;
    public final TransmitHandler LJI;
    public int LJII;

    @Override // X.C193Z
    public final void LIZJ() {
        LIZ();
    }

    @Override // X.C215186193d, X.C193Z
    public void LJFF() {
        super.LJFF();
        this.LJII = 0;
        ((ArrayList) this.LJ).clear();
        QmiHandler.removeCallbacksAndMessages2(this.LJI, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C193X(AdIndicationStateContext stateContext) {
        super(stateContext);
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        this.LJ = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "AbsTrackState_<init>_handler");
        this.LJI = transmitHandler;
    }

    public final C215192193j LJI(BoxData boxData) {
        int timestampMS;
        Coordinate box;
        Float centerX;
        Float centerY;
        if (boxData != null) {
            timestampMS = boxData.getTimestampMS();
        } else {
            timestampMS = 0;
        }
        C215192193j c215192193j = new C215192193j(0, timestampMS, null);
        if (boxData != null && (box = boxData.getBox()) != null && (centerX = box.getCenterX()) != null) {
            float fFloatValue = centerX.floatValue();
            Coordinate box2 = boxData.getBox();
            if (box2 != null && (centerY = box2.getCenterY()) != null) {
                float fFloatValue2 = centerY.floatValue();
                if (fFloatValue != 0.0f && fFloatValue2 != 0.0f && boxData.getTimestampMS() != 0) {
                    float f = (((PointF) this.LIZ.LIZIZ.getValue()).x * fFloatValue) - ((PointF) this.LIZ.LIZJ.getValue()).x;
                    float f2 = (((PointF) this.LIZ.LIZIZ.getValue()).y * fFloatValue2) - ((PointF) this.LIZ.LIZJ.getValue()).y;
                    float f3 = ((PointF) this.LIZ.LIZJ.getValue()).x + this.LJFF;
                    this.LIZ.getClass();
                    if (f < f3 + AdIndicationStateContext.LIZIZ(110.5f)) {
                        c215192193j.LIZIZ = 2;
                    }
                    float f4 = (((PointF) this.LIZ.LIZIZ.getValue()).x - (2 * ((PointF) this.LIZ.LIZJ.getValue()).x)) - this.LJFF;
                    this.LIZ.getClass();
                    if (f > f4 - AdIndicationStateContext.LIZIZ(110.5f)) {
                        c215192193j.LIZIZ = 1;
                    }
                    PointF pointF = this.LIZLLL;
                    if (pointF != null) {
                        c215192193j.LIZ = new PointF(f - pointF.x, f2 - pointF.y);
                    }
                }
            }
        }
        return c215192193j;
    }

    @Override // X.C215186193d, X.C193Z
    public final void LIZLLL(C215196193n trackTimeInfo) {
        int i;
        Intrinsics.checkNotNullParameter(trackTimeInfo, "trackTimeInfo");
        if (this.LJII > ((ArrayList) this.LJ).size() - 1) {
            return;
        }
        int i2 = this.LJII;
        int size = ((ArrayList) this.LJ).size();
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (((C215192193j) ((ArrayList) this.LJ).get(i2)).LIZJ >= trackTimeInfo.LIZ) {
                this.LJII = i2;
                break;
            }
            i2++;
        }
        if (this.LJII == 0) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJI, null);
        long jAbs = Math.abs(((C215192193j) ((ArrayList) this.LJ).get(this.LJII - 1)).LIZJ - trackTimeInfo.LIZ);
        long jAbs2 = Math.abs(((C215192193j) ((ArrayList) this.LJ).get(this.LJII)).LIZJ - trackTimeInfo.LIZ);
        if (jAbs <= 40 && jAbs < jAbs2) {
            i = this.LJII - 1;
        } else {
            i = this.LJII;
        }
        this.LJII = i;
        C215192193j c215192193j = (C215192193j) ((ArrayList) this.LJ).get(i);
        if (c215192193j != null) {
            C193P c193p = this.LIZ.LIZ;
            PointF pointF = c215192193j.LIZ;
            if (pointF != null) {
                c193p.setX(pointF.x);
                C193P c193p2 = this.LIZ.LIZ;
                PointF pointF2 = c215192193j.LIZ;
                if (pointF2 != null) {
                    c193p2.setY(pointF2.y);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("linkState: ");
                    sb.append(c215192193j.LIZIZ);
                    sb.append(", timestampMS: ");
                    sb.append(c215192193j.LIZJ);
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i3 = c215192193j.LIZIZ;
                    if (i3 != 0 && i3 != this.LIZ.LIZ.getLinkState()) {
                        this.LIZ.LIZ.setLinkState(c215192193j.LIZIZ);
                        int i4 = c215192193j.LIZIZ;
                        C193W c193w = (C193W) this;
                        if (i4 != 1) {
                            if (i4 == 2) {
                                Animator animator = c193w.LJIIJ;
                                if (animator != null) {
                                    animator.cancel();
                                }
                                Animator animator2 = c193w.LJIIL;
                                if (animator2 != null) {
                                    animator2.cancel();
                                }
                                Animator animator3 = c193w.LJIIL;
                                if (animator3 != null) {
                                    animator3.cancel();
                                }
                                c193w.LJIJI = C193V.LJIIJ(c193w.LIZ.LJIJ);
                                c193w.LJIJJ = C193V.LJIIJ(c193w.LIZ.LJIJJLI);
                                c193w.LJIJJLI = C193V.LJIIJ(c193w.LIZ.LJIJJ);
                                Animator animator4 = c193w.LJIIJ;
                                if (animator4 != null) {
                                    animator4.cancel();
                                }
                                Animator animator5 = c193w.LJIIL;
                                if (animator5 != null) {
                                    animator5.cancel();
                                }
                                Animator animator6 = c193w.LJIIJJI;
                                if (animator6 != null) {
                                    animator6.cancel();
                                }
                                int linkState = c193w.LIZ.LIZ.getLinkState();
                                c193w.LJIIJ = C193V.LJIIIIZZ(c193w.LIZ.LJIILJJIL, c193w.LJIJ, linkState);
                                c193w.LJIIJJI = C193V.LIZJ(c193w.LIZ.LJIILLIIL, c193w.LJIIZILJ, linkState);
                                c193w.LJIIL = C193V.LJFF(c193w.LIZ.LJIIZILJ, c193w.LJIILLIIL, linkState);
                                c193w.LJII();
                            }
                        } else {
                            Animator animator7 = c193w.LJIIJ;
                            if (animator7 != null) {
                                animator7.cancel();
                            }
                            Animator animator8 = c193w.LJIIL;
                            if (animator8 != null) {
                                animator8.cancel();
                            }
                            Animator animator9 = c193w.LJIIL;
                            if (animator9 != null) {
                                animator9.cancel();
                            }
                            c193w.LJIJI = C193V.LJIIJ(c193w.LIZ.LJIILJJIL);
                            c193w.LJIJJ = C193V.LJIIJ(c193w.LIZ.LJIIZILJ);
                            c193w.LJIJJLI = C193V.LJIIJ(c193w.LIZ.LJIILLIIL);
                            Animator animator10 = c193w.LJIIJ;
                            if (animator10 != null) {
                                animator10.cancel();
                            }
                            Animator animator11 = c193w.LJIIL;
                            if (animator11 != null) {
                                animator11.cancel();
                            }
                            Animator animator12 = c193w.LJIIJJI;
                            if (animator12 != null) {
                                animator12.cancel();
                            }
                            int linkState2 = c193w.LIZ.LIZ.getLinkState();
                            c193w.LJIIJ = C193V.LJIIIIZZ(c193w.LIZ.LJIJ, c193w.LJIILL, linkState2);
                            c193w.LJIIJJI = C193V.LIZJ(c193w.LIZ.LJIJJ, c193w.LJIILJJIL, linkState2);
                            c193w.LJIIL = C193V.LJFF(c193w.LIZ.LJIJJLI, c193w.LJIILIIL, linkState2);
                            c193w.LJII();
                        }
                    }
                }
            }
        }
        if (trackTimeInfo.LIZIZ) {
            LIZ();
        }
    }
}
