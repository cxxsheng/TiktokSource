package X;

import android.util.TypedValue;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10Aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19244210Aj {

    @SerializedName("ui")
    public final C19244110Ai LIZ;

    @SerializedName("action")
    public final C19243810Af LIZIZ;
    public ConstraintLayout LIZJ;
    public DuxImageView LIZLLL;
    public DuxTextView LJ;
    public DuxImageView LJFF;
    public DuxButton LJI;
    public C109C LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19244210Aj)) {
            return false;
        }
        C19244210Aj c19244210Aj = (C19244210Aj) obj;
        return Intrinsics.areEqual(this.LIZ, c19244210Aj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19244210Aj.LIZIZ);
    }

    public final int hashCode() {
        C19244110Ai c19244110Ai = this.LIZ;
        int iHashCode = (c19244110Ai == null ? 0 : c19244110Ai.hashCode()) * 31;
        C19243810Af c19243810Af = this.LIZIZ;
        return iHashCode + (c19243810Af != null ? c19243810Af.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalButton(ui=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19243810Af LIZIZ() {
        return this.LIZIZ;
    }

    public final C19244110Ai LIZJ() {
        return this.LIZ;
    }

    public C19244210Aj() {
        this(null, null);
    }

    public final void LIZLLL() {
        Integer numLJIIIZ;
        C109C c109c;
        Float fLJIIJJI;
        Integer numLJIIJ;
        String strLJIIIIZZ;
        C19244110Ai c19244110Ai = this.LIZ;
        if (c19244110Ai != null && (strLJIIIIZZ = c19244110Ai.LJIIIIZZ()) != null) {
            if (strLJIIIIZZ.length() > 0) {
                DuxTextView duxTextView = this.LJ;
                if (duxTextView != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView);
                }
                DuxTextView duxTextView2 = this.LJ;
                if (duxTextView2 != null) {
                    duxTextView2.setText(strLJIIIIZZ);
                }
            } else {
                DuxTextView duxTextView3 = this.LJ;
                if (duxTextView3 != null) {
                    ViewExtensionsKt.makeGone(duxTextView3);
                }
            }
        }
        if (TiktokSkinHelper.isNightMode()) {
            C19244110Ai c19244110Ai2 = this.LIZ;
            if (c19244110Ai2 != null && (numLJIIJ = c19244110Ai2.LJIIJ()) != null) {
                int iIntValue = numLJIIJ.intValue();
                DuxTextView duxTextView4 = this.LJ;
                if (duxTextView4 != null) {
                    duxTextView4.setTextColor(iIntValue);
                }
            }
        } else {
            C19244110Ai c19244110Ai3 = this.LIZ;
            if (c19244110Ai3 != null && (numLJIIIZ = c19244110Ai3.LJIIIZ()) != null) {
                int iIntValue2 = numLJIIIZ.intValue();
                DuxTextView duxTextView5 = this.LJ;
                if (duxTextView5 != null) {
                    duxTextView5.setTextColor(iIntValue2);
                }
            }
        }
        C19244110Ai c19244110Ai4 = this.LIZ;
        if (c19244110Ai4 != null && (fLJIIJJI = c19244110Ai4.LJIIJJI()) != null) {
            float fFloatValue = fLJIIJJI.floatValue();
            if (fFloatValue < 0.0f) {
                DuxTextView duxTextView6 = this.LJ;
                if (duxTextView6 != null) {
                    ViewExtensionsKt.makeGone(duxTextView6);
                }
                ConstraintLayout constraintLayout = this.LIZJ;
                if (constraintLayout != null) {
                    float f = 2;
                    constraintLayout.setPadding(constraintLayout.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), constraintLayout.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                DuxTextView duxTextView7 = this.LJ;
                if (duxTextView7 != null) {
                    duxTextView7.setTextSize(fFloatValue);
                }
                ConstraintLayout constraintLayout2 = this.LIZJ;
                if (constraintLayout2 != null) {
                    constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), 0, constraintLayout2.getPaddingRight(), 0);
                }
            }
        }
        C19244110Ai c19244110Ai5 = this.LIZ;
        if ((c19244110Ai5 == null || c19244110Ai5.LJIIIZ() == null) && (c109c = this.LJII) != null) {
            int i = c109c.LIZ;
            DuxTextView duxTextView8 = this.LJ;
            if (duxTextView8 != null) {
                duxTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView8.getContext(), i));
            }
        }
    }

    public C19244210Aj(C19244110Ai c19244110Ai, C19243810Af c19243810Af) {
        this.LIZ = c19244110Ai;
        this.LIZIZ = c19243810Af;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZ(int r8, android.content.Context r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19244210Aj.LIZ(int, android.content.Context, boolean):android.view.View");
    }
}
