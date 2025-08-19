package X;

import android.animation.ArgbEvaluator;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.abtest.BubbleColorSettings;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722340uoP extends GradientDrawable {
    public static final boolean LJII = IMExperienceOpt.LIZ(11);
    public View LIZ;
    public View LIZIZ;
    public final RecyclerView LIZJ;
    public int LIZLLL;
    public int LJ;
    public final ArgbEvaluator LJFF = new ArgbEvaluator();
    public View LJI;

    public final void LIZIZ() {
        View view;
        ViewParent parent;
        Object parent2;
        if (!LJII) {
            view = this.LIZ;
        } else {
            view = this.LJI;
            if (view == null && (view = this.LIZ) != null) {
                while (true) {
                    if (view != null && view.getParent() != null) {
                        if (view != null) {
                            parent = view.getParent();
                        } else {
                            parent = null;
                        }
                        if (!(parent instanceof RecyclerView)) {
                            if (view != null) {
                                parent2 = view.getParent();
                            } else {
                                parent2 = null;
                            }
                            if (parent2 instanceof View) {
                                view = (View) parent2;
                            } else {
                                view = null;
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                this.LJI = view;
            }
        }
        View view2 = this.LIZIZ;
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView != null && view != null && view2 != null) {
            int height = recyclerView.getHeight();
            int iMax = Math.max(view.getTop(), view2.getTop());
            int iMin = Math.min(view2.getHeight() + iMax, height);
            int iMax2 = Math.max(iMax, 0);
            if (iMin < 0) {
                return;
            }
            float f = height;
            Object objEvaluate = this.LJFF.evaluate(iMax2 / f, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ));
            Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objEvaluate).intValue();
            Object objEvaluate2 = this.LJFF.evaluate(iMin / f, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ));
            Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
            setColors(new int[]{iIntValue, ((Integer) objEvaluate2).intValue()});
            return;
        }
        int i = this.LIZLLL;
        setColors(new int[]{i, i});
    }

    public final void LIZ(Pair<Integer, Integer> pair) {
        int iLIZIZ;
        int iLIZ;
        if (pair != null) {
            iLIZIZ = pair.getFirst().intValue();
        } else {
            iLIZIZ = BubbleColorSettings.LIZIZ();
        }
        this.LIZLLL = iLIZIZ;
        if (pair != null) {
            iLIZ = pair.getSecond().intValue();
        } else {
            iLIZ = BubbleColorSettings.LIZ();
        }
        this.LJ = iLIZ;
        LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4 A[PHI: r1
      0x00a4: PHI (r1v1 X.0uoS) = (r1v0 X.0uoS), (r1v0 X.0uoS), (r1v0 X.0uoS), (r1v0 X.0uoS), (r1v0 X.0uoS), (r1v8 X.0uoS), (r1v8 X.0uoS) binds: [B:3:0x0015, B:5:0x001b, B:7:0x001f, B:9:0x0025, B:11:0x002d, B:13:0x0037, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1722340uoP(androidx.recyclerview.widget.RecyclerView r5, android.view.View r6, android.view.View r7) {
        /*
            r4 = this;
            r4.<init>()
            r4.LIZ = r6
            r4.LIZIZ = r7
            r4.LIZJ = r5
            android.animation.ArgbEvaluator r0 = new android.animation.ArgbEvaluator
            r0.<init>()
            r4.LJFF = r0
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMEnableCFGradientColorExp.LIZ()
            r1 = 0
            if (r0 == 0) goto La4
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings.LIZ()
            if (r0 != 0) goto La4
            android.view.View r0 = r4.LIZ
            if (r0 == 0) goto La4
            android.content.Context r2 = r0.getContext()
            if (r2 == 0) goto La4
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            com.ss.android.ugc.aweme.rips.InjectionAware r2 = com.ss.android.ugc.aweme.rips.RipsDslKt.closestInjectionAware(r2, r0)
            if (r2 == 0) goto La4
            java.lang.Class<X.0uoS> r0 = X.C1722370uoS.class
            java.lang.Object r1 = r2.get(r0, r1)
            X.0uoS r1 = (X.C1722370uoS) r1
            if (r1 == 0) goto La4
            java.util.List<X.0uoP> r0 = r1.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r4)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r1.LIZIZ
            if (r0 == 0) goto La4
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L4e:
            r4.LIZLLL = r0
            if (r1 == 0) goto L9f
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r1.LIZIZ
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L60:
            r4.LJ = r0
            r0 = 0
            r4.setShape(r0)
            r4.setGradientType(r0)
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            r4.setOrientation(r0)
            android.view.View r0 = r4.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 11
            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
            float r0 = (float) r0
            r4.setCornerRadius(r0)
            int r0 = r4.LIZLLL
            r4.setColor(r0)
            android.view.View r3 = r4.LIZ
            android.view.View r2 = r4.LIZIZ
            if (r3 == 0) goto La9
            if (r5 == 0) goto La9
            if (r2 == 0) goto La9
            Y.ASListenerS6S0100000_13 r1 = new Y.ASListenerS6S0100000_13
            r0 = 4
            r1.<init>(r4, r0)
            r5.addOnScrollListener(r1)
            return
        L9f:
            int r0 = com.ss.android.ugc.aweme.im.abtest.BubbleColorSettings.LIZ()
            goto L60
        La4:
            int r0 = com.ss.android.ugc.aweme.im.abtest.BubbleColorSettings.LIZIZ()
            goto L4e
        La9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "constructor illegal itemView:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " recyclerView:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " targetView:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DynamicGradientDrawable"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1722340uoP.<init>(androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.View):void");
    }
}
