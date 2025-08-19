package X;

import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CuH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249421CuH {
    public static final void LIZIZ(C0MYQ c0myq, IMMsgTextView iMMsgTextView, boolean z) {
        ConstraintLayout constraintLayout;
        float f;
        Intrinsics.checkNotNullParameter(c0myq, "<this>");
        ViewParent parent = null;
        if (iMMsgTextView != null) {
            parent = iMMsgTextView.getParent();
        }
        if ((parent instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) parent) != null && iMMsgTextView != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            constraintSet.setHorizontalBias(iMMsgTextView.getId(), f);
            constraintSet.setHorizontalBias(c0myq.LIZ.getId(), f);
            constraintSet.applyTo(constraintLayout);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.view.View r2, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView r3, X.C1722340uoP r4, boolean r5, boolean r6, boolean r7, boolean r8, android.view.View r9, android.view.View r10) {
        /*
            if (r2 == 0) goto L2b
            if (r3 == 0) goto L2b
            if (r4 == 0) goto L2b
            if (r10 == 0) goto Ld
            r0 = 8
            r10.setVisibility(r0)
        Ld:
            r1 = 0
            if (r8 == 0) goto L3e
            if (r5 == 0) goto L44
            if (r9 == 0) goto L17
            X.C1707880uR5.LIZLLL(r9)
        L17:
            r0 = 2131244695(0x7f083697, float:1.8105845E38)
            r3.setBackgroundResource(r0)
        L1d:
            X.0MYS r0 = com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper.LIZ(r6)
            if (r5 == 0) goto L4d
            r2.setBackgroundColor(r1)
            if (r6 == 0) goto L2c
            r3.setTextBackgroundDrawable(r4)
        L2b:
            return
        L2c:
            if (r7 == 0) goto L3b
            int r0 = r0.LJJIIJ
        L30:
            r3.setTextBackgroundResource(r0)
            if (r8 == 0) goto L2b
            if (r10 == 0) goto L2b
            r10.setVisibility(r1)
            return
        L3b:
            int r0 = r0.LIZ
            goto L30
        L3e:
            if (r9 == 0) goto L49
            X.C1707880uR5.LIZLLL(r9)
            goto L49
        L44:
            if (r9 == 0) goto L49
            X.C1707880uR5.LJFF(r9)
        L49:
            r3.setBackgroundColor(r1)
            goto L1d
        L4d:
            r3.setTextBackgroundResource(r1)
            if (r6 == 0) goto L56
            r2.setBackground(r4)
            return
        L56:
            if (r7 == 0) goto L5e
            int r0 = r0.LJJIIJ
        L5a:
            r2.setBackgroundResource(r0)
            return
        L5e:
            int r0 = r0.LIZ
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249421CuH.LIZ(android.view.View, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView, X.0uoP, boolean, boolean, boolean, boolean, android.view.View, android.view.View):void");
    }
}
