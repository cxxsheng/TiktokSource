package X;

import Y.ACListenerS15S0301000_44;
import Y.ACListenerS1S0301000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.ChapterReplayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.19Uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21590719Uw extends AbstractC21590819Ux<C19UQ> {
    public final C19V1 e;
    public final ViewGroup f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final LinearLayout i;
    public final ImageView j;
    public final DuxImageView k;
    public final LottieAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public final RelativeLayout f4510m;
    public final DuxTextView n;
    public final DuxImageView o;
    public final View p;
    public int q;

    public final boolean o2() {
        if (this.e.getItemViewType(0) != 2) {
            return false;
        }
        return true;
    }

    public final void q2() {
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            ViewExtensionsKt.LJIIIIZZ(linearLayout);
        }
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setRotation(180.0f);
        }
    }

    public final void r2(DuxImageView duxImageView) {
        int i;
        if (duxImageView == null) {
            return;
        }
        if (duxImageView.isSelected()) {
            duxImageView.setImageResource(R.drawable.__res_0x7f0832cc);
            return;
        }
        if (!j2() && !TiktokSkinHelper.isNightMode()) {
            i = R.drawable.__res_0x7f0832ca;
        } else {
            i = R.drawable.__res_0x7f0832cb;
        }
        duxImageView.setImageResource(i);
    }

    public final void s2(boolean z) {
        AppCompatImageView appCompatImageView;
        View view = this.p;
        if ((view instanceof DuxImageView) && (appCompatImageView = (AppCompatImageView) view) != null) {
            if (z) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f0832c7);
            } else if (!j2() && !TiktokSkinHelper.isNightMode()) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f0832c5);
            } else {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f0832c6);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21590719Uw(View itemView, C19V1 chapterListAdapter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(chapterListAdapter, "chapterListAdapter");
        this.e = chapterListAdapter;
        this.q = -1;
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.elh);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ers);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.err);
        this.f4510m = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ddl);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pew);
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ddk);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ddm);
        this.l = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.epj);
        this.k = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_play);
        this.o = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mp_);
        if (ChapterReplayExp.LIZ()) {
            this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mp__res_0x7f0a55b8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004c A[PHI: r15
      0x004c: PHI (r15v3 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String) binds: [B:31:0x004a, B:29:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0050 A[PHI: r15
      0x0050: PHI (r15v2 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String) binds: [B:31:0x004a, B:33:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2(int r24, java.lang.String r25) {
        /*
            r23 = this;
            r1 = r23
            T extends X.19UR r0 = r1.b
            r4 = 0
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r0.LIZ
        L9:
            X.19Tv r6 = X.C21588019Tv.LIZ
            X.19Uv r2 = r1.a
            if (r2 == 0) goto L99
            java.lang.String r7 = r2.LIZIZ
        L11:
            int r0 = r1.q
            r3 = 1
            int r9 = r0 + 1
            if (r2 == 0) goto L97
            java.lang.String r10 = r2.LIZJ
        L1a:
            boolean r11 = r1.o2()
            T extends X.19UR r0 = r1.b
            X.19UQ r0 = (X.C19UQ) r0
            if (r0 == 0) goto L26
            java.lang.String r4 = r0.LJIIIIZZ
        L26:
            r5 = 0
            if (r4 == 0) goto L95
            int r0 = r4.length()
            if (r0 == 0) goto L95
            X.19Uv r0 = r1.a
            if (r0 == 0) goto L95
            boolean r0 = r0.LIZLLL
            if (r0 != r3) goto L95
            r12 = 1
        L38:
            X.19Uv r0 = r1.a
            if (r0 == 0) goto L93
            boolean r13 = r0.LIZ()
        L40:
            X.19Uv r0 = r1.a
            if (r0 == 0) goto L48
            java.lang.String r15 = r0.LJ
            if (r15 != 0) goto L4c
        L48:
            java.lang.String r15 = "normal"
            if (r0 == 0) goto L50
        L4c:
            java.lang.String r0 = r0.LJI
            if (r0 != 0) goto L52
        L50:
            java.lang.String r0 = ""
        L52:
            java.lang.String r18 = "chapter_play"
            r19 = 0
            T extends X.19UR r1 = r1.b
            X.19UQ r1 = (X.C19UQ) r1
            if (r1 == 0) goto L91
            java.util.List<com.ss.ugc.aweme.ChapterPoint> r1 = r1.LJIIIZ
            if (r1 == 0) goto L91
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L91
            r1 = 0
        L67:
            r20 = r1 ^ 1
            r1 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            java.lang.String r1 = "button_name"
            r4 = r25
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r4)
            r2[r5] = r1
            java.lang.String r4 = "knowledge_index_click"
            java.lang.String r1 = java.lang.String.valueOf(r24)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r4, r1)
            r2[r3] = r1
            java.util.HashMap r21 = kotlin.collections.MapsKt.hashMapOf(r2)
            r22 = 4736(0x1280, float:6.637E-42)
            r14 = 0
            r16 = r14
            r17 = r0
            X.C21588019Tv.LJIIIZ(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        L91:
            r1 = 1
            goto L67
        L93:
            r13 = 0
            goto L40
        L95:
            r12 = 0
            goto L38
        L97:
            r10 = r4
            goto L1a
        L99:
            r7 = r4
            goto L11
        L9c:
            r8 = r4
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21590719Uw.p2(int, java.lang.String):void");
    }

    @Override // X.AbstractC21590819Ux
    public final void m2(C19UR c19ur, C21590619Uv c21590619Uv, int i) {
        C19UQ chapterItemBean = (C19UQ) c19ur;
        Intrinsics.checkNotNullParameter(chapterItemBean, "chapterItemBean");
        ViewGroup viewGroup = this.f;
        if (viewGroup != null && viewGroup.isSelected()) {
            t2(i, chapterItemBean, c21590619Uv);
        }
    }

    public final void t2(int i, C19UQ c19uq, C21590619Uv c21590619Uv) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        boolean z2;
        ConstraintLayout constraintLayout;
        Integer numValueOf;
        ConstraintLayout constraintLayout2;
        Integer numValueOf2;
        String aid;
        if (l2(c21590619Uv)) {
            DuxImageView duxImageView = this.o;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            if (!j2() && !TiktokSkinHelper.isNightMode()) {
                DuxImageView duxImageView2 = this.o;
                if (duxImageView2 != null) {
                    duxImageView2.setImageResource(R.drawable.__res_0x7f0832c8);
                }
            } else {
                DuxImageView duxImageView3 = this.o;
                if (duxImageView3 != null) {
                    duxImageView3.setImageResource(R.drawable.__res_0x7f0832c9);
                }
            }
            C1065250dia.LIZ(this.o, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DuxImageView duxImageView4 = this.o;
            if (duxImageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView4, new ACListenerS1S0301000_2(i, c19uq, this, c21590619Uv, 9));
            }
        }
        ConstraintLayout constraintLayout3 = null;
        if (ChapterReplayExp.LIZ()) {
            ChapterService chapterService = ChapterService.Companion.get();
            Aweme aweme = c19uq.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (chapterService.LJFF(c19uq.LJFF, aid)) {
                s2(true);
            } else {
                s2(false);
            }
            View view = this.p;
            if (view != null) {
                view.setVisibility(0);
            }
            C1065250dia.LIZ(this.p, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View view2 = this.p;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS15S0301000_44(i, c19uq, this, c21590619Uv, 0));
            }
        }
        DuxImageView duxImageView5 = this.o;
        if (duxImageView5 != null) {
            layoutParams = duxImageView5.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            DuxImageView duxImageView6 = this.o;
            if (duxImageView6 != null) {
                layoutParams2 = duxImageView6.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams = null;
            }
            View view3 = this.p;
            if (view3 != null && view3.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                ImageView imageView = this.j;
                if (imageView != null && imageView.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ConstraintSet constraintSet = new ConstraintSet();
                    ViewGroup viewGroup = this.f;
                    if (viewGroup instanceof ConstraintLayout) {
                        constraintLayout2 = (ConstraintLayout) viewGroup;
                    } else {
                        constraintLayout2 = null;
                    }
                    constraintSet.clone(constraintLayout2);
                    DuxImageView duxImageView7 = this.o;
                    if (duxImageView7 != null) {
                        numValueOf2 = Integer.valueOf(duxImageView7.getId());
                    } else {
                        numValueOf2 = null;
                    }
                    Intrinsics.checkNotNull(numValueOf2);
                    constraintSet.setGoneMargin(numValueOf2.intValue(), 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    View view4 = this.itemView;
                    if (view4 instanceof ConstraintLayout) {
                        constraintLayout3 = (ConstraintLayout) view4;
                    }
                    constraintSet.applyTo(constraintLayout3);
                } else {
                    ConstraintSet constraintSet2 = new ConstraintSet();
                    ViewGroup viewGroup2 = this.f;
                    if (viewGroup2 instanceof ConstraintLayout) {
                        constraintLayout = (ConstraintLayout) viewGroup2;
                    } else {
                        constraintLayout = null;
                    }
                    constraintSet2.clone(constraintLayout);
                    DuxImageView duxImageView8 = this.o;
                    if (duxImageView8 != null) {
                        numValueOf = Integer.valueOf(duxImageView8.getId());
                    } else {
                        numValueOf = null;
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    constraintSet2.setGoneMargin(numValueOf.intValue(), 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    ViewGroup viewGroup3 = this.f;
                    if (viewGroup3 instanceof ConstraintLayout) {
                        constraintLayout3 = (ConstraintLayout) viewGroup3;
                    }
                    constraintSet2.applyTo(constraintLayout3);
                }
            }
            DuxImageView duxImageView9 = this.o;
            if (duxImageView9 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView9, marginLayoutParams);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:326:0x0670, code lost:
    
        if (r2 != false) goto L300;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ba  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T extends X.19UR, X.19UR] */
    /* JADX WARN: Type inference failed for: r0v64, types: [T extends X.19UR, X.19UR] */
    /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, android.widget.TextView, androidx.appcompat.widget.AppCompatTextView] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    @Override // X.AbstractC21590819Ux
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C19UR r29, X.C21590619Uv r30, int r31, X.C05GK r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21590719Uw.h2(X.19UR, X.19Uv, int, X.05GK, boolean):void");
    }
}
