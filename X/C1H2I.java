package X;

import android.app.Activity;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1H2I, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H2I implements C1H2H {
    public C1H2K LIZ;
    public final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public float LIZLLL;
    public float LJ;
    public final /* synthetic */ NleImagePreview LJFF;

    @Override // X.C1H2H
    public final void LIZIZ(MotionEvent downEvent, MotionEvent moveEvent) {
        Intrinsics.checkNotNullParameter(downEvent, "downEvent");
        Intrinsics.checkNotNullParameter(moveEvent, "moveEvent");
    }

    public C1H2I(NleImagePreview nleImagePreview) {
        this.LJFF = nleImagePreview;
    }

    @Override // X.C1H2H
    public final void LIZLLL(MotionEvent motionEvent) {
        AbstractC1371610lgi abstractC1371610lgiLIZIZ;
        C0U1U c0u1u;
        AbstractC1371610lgi abstractC1371610lgiLJIIIIZZ;
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        C0U1U c0u1u2 = this.LJFF.j;
        if (c0u1u2 != null && (abstractC1371610lgiLIZIZ = c0u1u2.LIZIZ()) != null && (c0u1u = this.LJFF.j) != null && (abstractC1371610lgiLJIIIIZZ = c0u1u.LJIIIIZZ(abstractC1371610lgiLIZIZ.LIZ)) != null) {
            this.LIZ = new C1H2K(abstractC1371610lgiLJIIIIZZ.LIZ, abstractC1371610lgiLJIIIIZZ.LIZJ, abstractC1371610lgiLJIIIIZZ.LIZLLL, abstractC1371610lgiLJIIIIZZ.LJFF, abstractC1371610lgiLJIIIIZZ.LJI, abstractC1371610lgiLJIIIIZZ.LJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    @Override // X.C1H2H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSingleTapUp(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "motionEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview r0 = r5.LJFF
            X.0U1U r0 = r0.j
            r4 = 0
            if (r0 == 0) goto L53
            X.0lgi r3 = r0.LIZIZ()
        L10:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview r0 = r5.LJFF
            X.0U1U r2 = r0.j
            if (r2 == 0) goto L4d
            float r1 = r6.getX()
            float r0 = r6.getY()
            X.0lgi r2 = r2.LJIILJJIL(r1, r0)
            if (r2 == 0) goto L4e
            java.lang.String r0 = r2.LIZ
        L26:
            if (r3 == 0) goto L2a
            java.lang.String r4 = r3.LIZ
        L2a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L55
            boolean r0 = com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment.LIZ()
            if (r0 == 0) goto L4c
            if (r2 == 0) goto L4c
            boolean r1 = r2 instanceof X.AbstractC714320RtL
            r0 = 1
            if (r1 != r0) goto L4c
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview r0 = r5.LJFF
            kotlin.Lazy r0 = r0.u
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel r0 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel) r0
            if (r0 == 0) goto L4c
            r0.showDialog()
        L4c:
            return
        L4d:
            r2 = r4
        L4e:
            if (r3 != 0) goto L51
            return
        L51:
            r0 = r4
            goto L26
        L53:
            r3 = r4
            goto L10
        L55:
            if (r2 == 0) goto L63
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview r0 = r5.LJFF
            X.0U1U r1 = r0.j
            if (r1 == 0) goto L62
            java.lang.String r0 = r2.LIZ
            r1.LJIILL(r0)
        L62:
            return
        L63:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview r0 = r5.LJFF
            X.0U1U r0 = r0.j
            if (r0 == 0) goto L62
            r0.LJI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H2I.onSingleTapUp(android.view.MotionEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x030d  */
    @Override // X.C1H2H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1H27 r25) {
        /*
            Method dump skipped, instructions count: 1180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H2I.LIZJ(X.1H27):void");
    }

    @Override // X.C1H2H
    public final void LIZ(boolean z, boolean z2, boolean z3) {
        boolean z4;
        InterfaceC769530U0m interfaceC769530U0m;
        NewCoverMob newCoverMob;
        AbstractC1371610lgi abstractC1371610lgiLIZIZ;
        C1371670lgo c1371670lgo;
        AbstractC1371610lgi abstractC1371610lgiLIZIZ2;
        C765610Tts.LIZ("PreviewScene", "onGestureEnd release ");
        C0U1U c0u1u = this.LJFF.j;
        boolean z5 = false;
        if (c0u1u != null && (abstractC1371610lgiLIZIZ2 = c0u1u.LIZIZ()) != null && C1384460m1R.LIZIZ(abstractC1371610lgiLIZIZ2)) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            C0U1U c0u1u2 = this.LJFF.j;
            if (c0u1u2 != null) {
                abstractC1371610lgiLIZIZ = c0u1u2.LIZIZ();
            } else {
                abstractC1371610lgiLIZIZ = null;
            }
            if ((abstractC1371610lgiLIZIZ instanceof C1371670lgo) && (c1371670lgo = (C1371670lgo) abstractC1371610lgiLIZIZ) != null && c1371670lgo.LJIIIIZZ) {
                z5 = true;
            }
        }
        if (z) {
            if (z5) {
                Activity activityLIZJ = C703150RbK.LIZJ(this.LJFF.a);
                Intrinsics.checkNotNull(activityLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ObjectContainer objectContainerLJFF = AlsDSLKt.LIZJ((FragmentActivity) activityLIZJ).LJFF();
                if (objectContainerLJFF != null && (newCoverMob = (NewCoverMob) objectContainerLJFF.LJIILIIL(null, NewCoverMob.class)) != null) {
                    newCoverMob.LJJIJIL();
                }
                this.LJFF.r = true;
            }
        } else if (!z2 && !z3) {
            return;
        }
        C1H2K c1h2k = this.LIZ;
        if (c1h2k != null && (interfaceC769530U0m = this.LJFF.k) != null) {
            interfaceC769530U0m.LJIILLIIL(c1h2k);
        }
    }
}
