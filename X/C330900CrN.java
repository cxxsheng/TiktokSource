package X;

import Y.AUListenerS194S0100000_7;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0CrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330900CrN {
    public static final int LJIIJ = C357840Dtj.LIZ(16);
    public static final int LJIIJJI = C357840Dtj.LIZ(6);
    public static Integer LJIIL;
    public final Context LIZ;
    public final InterfaceC330420Cqb LIZIZ;
    public final boolean LIZJ;
    public C330920CrP LIZLLL;
    public Integer LJ;
    public int LJFF;
    public float LJI;
    public View LJII;
    public ValueAnimator LJIIIIZZ;
    public Integer LJIIIZ;

    public final int LIZJ() {
        return this.LIZIZ.me();
    }

    public final int LJIILIIL() {
        return UIUtils.getScreenWidth(this.LIZ);
    }

    public final int LJIIL() {
        RecyclerView recyclerView = this.LIZIZ.getRecyclerView();
        if (recyclerView != null) {
            Integer numValueOf = Integer.valueOf(recyclerView.getWidth());
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        return LJIILIIL();
    }

    public final int LJIILJJIL() {
        IECPadSplitService padSplitService = ECBaseHostService.INSTANCE.getPadSplitService();
        if (padSplitService != null) {
            return padSplitService.LIZ();
        }
        return LJIILIIL();
    }

    public final void LJIILLIIL() {
        final RecyclerView recyclerView = this.LIZIZ.getRecyclerView();
        if (recyclerView != null) {
            if (recyclerView.isInLayout()) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Crd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recyclerView.requestLayout();
                    }
                });
            } else {
                recyclerView.requestLayout();
            }
        }
    }

    public final boolean LJIILL() {
        Integer numZf;
        if (!this.LIZJ || this.LIZIZ.LQ() || (numZf = this.LIZIZ.zf()) == null || numZf.intValue() != 0 || this.LIZIZ.me() > 0) {
            return false;
        }
        return true;
    }

    public final float LIZIZ(int i) {
        C331010CrY cellStyle;
        Float fLIZ;
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZIZ.rS();
        if (anchorV4HeadV2VORS != null && (cellStyle = anchorV4HeadV2VORS.getCellStyle(i)) != null && (fLIZ = cellStyle.LIZ()) != null) {
            return fLIZ.floatValue();
        }
        return 1.0f;
    }

    public C330900CrN(Context context, InterfaceC330420Cqb headAbility) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.LIZ = context;
        this.LIZIZ = headAbility;
        Device.LIZ.getClass();
        this.LIZJ = Device.LIZ();
        this.LJFF = headAbility.getCurrentPosition();
    }

    public final int LJI(int i, boolean z) {
        if (this.LIZIZ.L9(null, Integer.valueOf(i))) {
            if (i == 0) {
                return C357840Dtj.LIZ(12);
            }
            return C357840Dtj.LIZ(6);
        }
        if (z && LJIILL()) {
            if (i == 0) {
                return LJIIJ;
            }
            return LJIIJJI;
        }
        return 0;
    }

    public final int LJIIIIZZ(int i, boolean z) {
        if (this.LIZIZ.L9(null, Integer.valueOf(i))) {
            return C357840Dtj.LIZ(12);
        }
        if (z && LJIILL()) {
            return C357840Dtj.LIZ(8);
        }
        return 0;
    }

    public final int LJ(int i, boolean z) {
        if (this.LIZIZ.L9(null, Integer.valueOf(i))) {
            return (int) (LIZIZ(i) * LJIILIIL());
        }
        if (!C335350CyY.LIZ() && this.LIZJ) {
            if (z) {
                return C330990CrW.LIZIZ(this.LIZ);
            }
            if (this.LIZIZ.getAnchorV4VM().H3) {
                return LJIILJJIL();
            }
            return LJIILIIL();
        }
        return -1;
    }

    public final int LJII(int i, boolean z) {
        AnchorV4HeadV2VO anchorV4HeadV2VORS;
        List<HeaderContentModel> cells;
        if (this.LIZIZ.L9(null, Integer.valueOf(i))) {
            AnchorV4HeadV2VO anchorV4HeadV2VORS2 = this.LIZIZ.rS();
            if (anchorV4HeadV2VORS2 == null || anchorV4HeadV2VORS2.getLastScaleIndex() != i) {
                return 0;
            }
            return C357840Dtj.LIZ(12);
        }
        if (!z || !LJIILL() || (anchorV4HeadV2VORS = this.LIZIZ.rS()) == null || (cells = anchorV4HeadV2VORS.getCells()) == null || i != cells.size() - 1) {
            return 0;
        }
        return LJIIJ;
    }

    public final int LJIIJJI(int i, boolean z) {
        if (this.LIZIZ.me() > 0) {
            if (z) {
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf != null && numValueOf.intValue() >= this.LIZIZ.me()) {
                    return LJIILIIL();
                }
                if (this.LIZIZ.me() == 1 && numValueOf != null && numValueOf.intValue() == 0) {
                    return LJIILIIL();
                }
                return C330990CrW.LIZ(this.LIZ);
            }
            if (this.LIZIZ.getAnchorV4VM().H3) {
                return LJIILJJIL();
            }
            return LJIILIIL();
        }
        if (this.LIZIZ.L9(null, Integer.valueOf(i))) {
            return (int) (LIZIZ(i) * LJIILIIL());
        }
        if (LJIILL()) {
            if (z) {
                return C330990CrW.LIZIZ(this.LIZ);
            }
            if (this.LIZIZ.getAnchorV4VM().H3) {
                return LJIILJJIL();
            }
            return LJIILIIL();
        }
        return -1;
    }

    public final int LIZLLL(int i, Boolean bool, boolean z) {
        if (this.LIZIZ.L9(bool, Integer.valueOf(i))) {
            if (z) {
                return C357840Dtj.LIZ(12);
            }
            return C357840Dtj.LIZ(48);
        }
        if (z && LJIILL()) {
            return LJIIJ;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LJFF(int r4, boolean r5, java.lang.Integer r6) {
        /*
            r3 = this;
            X.0Cqb r0 = r3.LIZIZ
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO r0 = r0.rS()
            if (r0 == 0) goto L56
            java.util.List r0 = r0.getCells()
            if (r0 == 0) goto L56
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel r2 = (com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel) r2
            if (r2 == 0) goto L56
            X.0CrX r0 = r2.getMultiPreview()
            if (r0 == 0) goto L4b
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L4b
            r0 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            X.0CrT r0 = (X.C330960CrT) r0
            if (r0 == 0) goto L4b
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel r0 = r0.LIZ()
            if (r0 == 0) goto L49
            java.lang.Float r0 = r0.getWHScale(r5)
            if (r0 == 0) goto L49
            float r1 = r0.floatValue()
        L3b:
            if (r6 == 0) goto L44
            int r0 = r6.intValue()
        L41:
            float r0 = (float) r0
            float r0 = r0 / r1
            return r0
        L44:
            int r0 = r3.LJIIL()
            goto L41
        L49:
            if (r2 == 0) goto L56
        L4b:
            java.lang.Float r0 = r2.getWHScale(r5)
            if (r0 == 0) goto L56
            float r1 = r0.floatValue()
            goto L3b
        L56:
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C330900CrN.LJFF(int, boolean, java.lang.Integer):float");
    }

    public final int LIZ(float f, int i, Integer num) {
        int iLJIIL;
        C330910CrO c330910CrO;
        float fLJIIL;
        C330910CrO c330910CrO2;
        int i2 = i;
        if (!this.LIZIZ.isExpanded() && LIZJ() != 1 && (i2 == LIZJ() - 1 || i2 == LIZJ())) {
            RecyclerView recyclerView = this.LIZIZ.getRecyclerView();
            if ((recyclerView instanceof C330910CrO) && (c330910CrO2 = (C330910CrO) recyclerView) != null && c330910CrO2.LJJ(false)) {
                fLJIIL = LJIIJ(this, i2 - 1, num, null, null, 12);
            } else {
                float fLJIIJ = LJIIJ(this, i2, num, null, null, 12);
                int iLIZ = C330990CrW.LIZ(this.LIZ);
                if (i2 == LIZJ() - 1) {
                    float f2 = iLIZ / 2;
                    if (f < f2 && f < f2) {
                        fLJIIJ += (LJIIJ(this, i2 + 1, num, null, null, 12) - fLJIIJ) * ((f2 - f) / LJIIL());
                    }
                } else if (i2 == LIZJ()) {
                    float fLJIIJ2 = LJIIJ(this, i2 - 1, num, null, null, 12);
                    fLJIIL = fLJIIJ2 + ((fLJIIJ - fLJIIJ2) * (((iLIZ / 2) + (iLIZ - f)) / LJIIL()));
                }
                return (int) fLJIIJ;
            }
            return (int) fLJIIL;
        }
        float fLJIIJ3 = LJIIJ(this, i2, num, null, null, 12);
        do {
            i2--;
            if (i2 <= 0) {
                break;
            }
        } while (this.LIZIZ.CM(i2));
        float fLJIIJ4 = LJIIJ(this, RangesKt___RangesKt.coerceAtLeast(i2, 0), num, null, null, 12);
        RecyclerView recyclerView2 = this.LIZIZ.getRecyclerView();
        if ((recyclerView2 instanceof C330910CrO) && (c330910CrO = (C330910CrO) recyclerView2) != null && c330910CrO.LJJ(false)) {
            return (int) fLJIIJ4;
        }
        if (num != null) {
            iLJIIL = num.intValue();
        } else {
            iLJIIL = LJIIL();
        }
        return (int) (fLJIIJ3 + ((f / iLJIIL) * (fLJIIJ4 - fLJIIJ3)));
    }

    public final int LJIIIZ(int i, Boolean bool, boolean z) {
        HeaderContentModel headerContentModel;
        Float topPaddingHalf;
        int iLIZ;
        Float topPadding;
        List<HeaderContentModel> cells;
        if (this.LIZIZ.L9(bool, Integer.valueOf(i))) {
            if (z) {
                return C357840Dtj.LIZ(12);
            }
            return C357840Dtj.LIZ(44);
        }
        if (z && LJIILL()) {
            return LJIIJ;
        }
        int iLIZJ = 0;
        if (!C335350CyY.LIZ()) {
            return 0;
        }
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZIZ.rS();
        if (anchorV4HeadV2VORS != null && (cells = anchorV4HeadV2VORS.getCells()) != null) {
            headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i);
        } else {
            headerContentModel = null;
        }
        if (!z) {
            if (headerContentModel != null && (topPadding = headerContentModel.getTopPadding()) != null) {
                iLIZ = C357840Dtj.LIZ(topPadding);
            } else {
                iLIZ = 0;
                if (headerContentModel != null) {
                }
                return iLIZJ + iLIZ;
            }
            if (headerContentModel.getNeedShowBar()) {
                iLIZJ = C331160Crn.LIZLLL ? C330990CrW.LIZJ(this.LIZ) - C332600Cu7.LIZ() : C330990CrW.LIZJ(this.LIZ);
            }
            return iLIZJ + iLIZ;
        }
        if (headerContentModel == null || (topPaddingHalf = headerContentModel.getTopPaddingHalf()) == null) {
            return 0;
        }
        return C357840Dtj.LIZ(topPaddingHalf);
    }

    public final void LJIIZILJ(int i, View child, Integer num) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (C335350CyY.LIZ() && i >= 0 && child.getX() >= 0.0f) {
            ValueAnimator valueAnimator = this.LJIIIIZZ;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.LJIIIIZZ = null;
            if (this.LJ != null && this.LJFF != i && ((this.LJI == 0.0f && child.getX() == 0.0f) || (num != null && num.intValue() == 0))) {
                float fLJIIJ = LJIIJ(this, this.LJFF, null, null, null, 14);
                float fLJIIJ2 = LJIIJ(this, i, null, null, null, 14);
                if (fLJIIJ != fLJIIJ2) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fLJIIJ, fLJIIJ2);
                    valueAnimatorOfFloat.setDuration(350L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS194S0100000_7(this, 3));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Crb
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.LJIILLIIL();
                        }
                    });
                    valueAnimatorOfFloat.start();
                    this.LJIIIIZZ = valueAnimatorOfFloat;
                }
            } else {
                int iLIZ = LIZ(child.getX(), i, null);
                Integer num2 = this.LJ;
                if (num2 == null || num2.intValue() != iLIZ) {
                    this.LJ = Integer.valueOf(iLIZ);
                    LJIILLIIL();
                }
            }
            this.LJFF = i;
            this.LJI = child.getX();
            this.LJII = child;
        }
    }

    public static float LJIIJ(C330900CrN c330900CrN, int i, Integer num, Boolean bool, Boolean bool2, int i2) {
        boolean zIsExpanded;
        int iLIZIZ;
        float fLJFF;
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            bool = null;
        }
        if ((i2 & 8) != 0) {
            bool2 = null;
        }
        if (bool != null) {
            c330900CrN.getClass();
            zIsExpanded = bool.booleanValue();
        } else {
            zIsExpanded = c330900CrN.LIZIZ.isExpanded();
        }
        boolean z = !zIsExpanded;
        if (c330900CrN.LIZIZ.L9(bool2, Integer.valueOf(i))) {
            fLJFF = c330900CrN.LIZIZ(i) * c330900CrN.LJIILIIL();
        } else if (z) {
            if (c330900CrN.LIZIZ.Cm(null, Integer.valueOf(i))) {
                iLIZIZ = C330360CqV.LIZIZ(false, C330360CqV.LIZ(c330900CrN.LIZIZ.RP(), 0), c330900CrN.LIZ);
            } else if (c330900CrN.LIZIZ.me() > 0) {
                if (i < c330900CrN.LIZIZ.me()) {
                    iLIZIZ = C330990CrW.LIZ(c330900CrN.LIZ);
                } else {
                    fLJFF = c330900CrN.LJFF(i, z, num);
                }
            } else {
                if (c330900CrN.LJIILL()) {
                    iLIZIZ = C330990CrW.LIZIZ(c330900CrN.LIZ);
                }
                fLJFF = c330900CrN.LJFF(i, z, num);
            }
            fLJFF = iLIZIZ;
        } else {
            if (c330900CrN.LIZIZ.Cm(null, Integer.valueOf(i))) {
                iLIZIZ = C330360CqV.LIZIZ(true, C330360CqV.LIZ(c330900CrN.LIZIZ.RP(), 0), c330900CrN.LIZ);
                fLJFF = iLIZIZ;
            }
            fLJFF = c330900CrN.LJFF(i, z, num);
        }
        return fLJFF + c330900CrN.LJIIIZ(i, bool2, z) + c330900CrN.LIZLLL(i, bool2, z);
    }
}
