package X;

import android.content.res.Resources;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Yuy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC893690Yuy<Data> extends CachalotCard<Data> {
    public Boolean a;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onAttachedToWindow() {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams2 = getView().getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null && Intrinsics.areEqual(this.a, Boolean.TRUE)) {
            layoutParams.setFullSpan(true);
        }
    }

    public final void LJJLIIIJ() {
        InterfaceC887470Ykw interfaceC887470Ykw;
        UiInfo uiInfoLIZLLL;
        ViewGroup.LayoutParams layoutParams;
        RenderInfoItem renderInfoItem = getModel().getRenderInfoItem();
        if (renderInfoItem != null && (uiInfoLIZLLL = renderInfoItem.LIZLLL()) != null) {
            LJJLIIIIJ(uiInfoLIZLLL);
            Integer numLJIIJ = uiInfoLIZLLL.LJIIJ();
            if (numLJIIJ != null) {
                View view = getView();
                final int iIntValue = numLJIIJ.intValue();
                final boolean zLJIIL = uiInfoLIZLLL.LJIIL();
                final boolean zLJIIL2 = uiInfoLIZLLL.LJIIL();
                final boolean zLJ = uiInfoLIZLLL.LJ();
                final boolean zLJ2 = uiInfoLIZLLL.LJ();
                view.setOutlineProvider(new ViewOutlineProvider(this) { // from class: X.0Y29
                    public final /* synthetic */ AbstractC893690Yuy<Object> LIZ;

                    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[PHI: r4
                      0x0055: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:25:0x0052, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // android.view.ViewOutlineProvider
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void getOutline(android.view.View r10, android.graphics.Outline r11) {
                        /*
                            r9 = this;
                            java.lang.String r0 = "view"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            java.lang.String r0 = "outline"
                            r3 = r11
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            X.0Yuy<java.lang.Object> r0 = r9.LIZ
                            com.ss.ugc.android.cachalot.core.CachalotContext r0 = r0.getContext()
                            android.content.Context r1 = r0.LIZJ
                            int r0 = r2
                            float r0 = (float) r0
                            float r8 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r2 = (int) r8
                            boolean r1 = r3
                            if (r1 != 0) goto L51
                            boolean r0 = r4
                            if (r0 != 0) goto L51
                            int r4 = -r2
                        L24:
                            boolean r0 = r5
                            if (r0 != 0) goto L55
                            int r5 = -r2
                        L29:
                            boolean r0 = r5
                            if (r0 != 0) goto L4c
                            boolean r0 = r6
                            if (r0 != 0) goto L4c
                            int r6 = r10.getWidth()
                            int r6 = r6 + r2
                        L36:
                            boolean r0 = r4
                            if (r0 != 0) goto L47
                            boolean r0 = r6
                            if (r0 != 0) goto L47
                            int r7 = r10.getHeight()
                            int r7 = r7 + r2
                        L43:
                            r3.setRoundRect(r4, r5, r6, r7, r8)
                            return
                        L47:
                            int r7 = r10.getHeight()
                            goto L43
                        L4c:
                            int r6 = r10.getWidth()
                            goto L36
                        L51:
                            r4 = 0
                            if (r1 != 0) goto L55
                            goto L24
                        L55:
                            r5 = 0
                            goto L29
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0Y29.getOutline(android.view.View, android.graphics.Outline):void");
                    }

                    {
                        this.LIZ = this;
                    }
                });
                view.setClipToOutline(true);
            }
            Integer numLJIIJJI = uiInfoLIZLLL.LJIIJJI();
            if (numLJIIJJI != null) {
                int iIntValue2 = numLJIIJJI.intValue();
                View view2 = getView();
                final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                final boolean zLJIIL3 = uiInfoLIZLLL.LJIIL();
                final boolean zLJIIL4 = uiInfoLIZLLL.LJIIL();
                final boolean zLJ3 = uiInfoLIZLLL.LJ();
                final boolean zLJ4 = uiInfoLIZLLL.LJ();
                view2.setOutlineProvider(new ViewOutlineProvider(this) { // from class: X.0Y29
                    public final /* synthetic */ AbstractC893690Yuy<Object> LIZ;

                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View v, Outline v2) {
                        /*
                            this = this;
                            java.lang.String r0 = "view"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            java.lang.String r0 = "outline"
                            r3 = r11
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            X.0Yuy<java.lang.Object> r0 = r9.LIZ
                            com.ss.ugc.android.cachalot.core.CachalotContext r0 = r0.getContext()
                            android.content.Context r1 = r0.LIZJ
                            int r0 = r2
                            float r0 = (float) r0
                            float r8 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r2 = (int) r8
                            boolean r1 = r3
                            if (r1 != 0) goto L51
                            boolean r0 = r4
                            if (r0 != 0) goto L51
                            int r4 = -r2
                        L24:
                            boolean r0 = r5
                            if (r0 != 0) goto L55
                            int r5 = -r2
                        L29:
                            boolean r0 = r5
                            if (r0 != 0) goto L4c
                            boolean r0 = r6
                            if (r0 != 0) goto L4c
                            int r6 = r10.getWidth()
                            int r6 = r6 + r2
                        L36:
                            boolean r0 = r4
                            if (r0 != 0) goto L47
                            boolean r0 = r6
                            if (r0 != 0) goto L47
                            int r7 = r10.getHeight()
                            int r7 = r7 + r2
                        L43:
                            r3.setRoundRect(r4, r5, r6, r7, r8)
                            return
                        L47:
                            int r7 = r10.getHeight()
                            goto L43
                        L4c:
                            int r6 = r10.getWidth()
                            goto L36
                        L51:
                            r4 = 0
                            if (r1 != 0) goto L55
                            goto L24
                        L55:
                            r5 = 0
                            goto L29
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0Y29.getOutline(android.view.View, android.graphics.Outline):void");
                    }

                    {
                        this.LIZ = this;
                    }
                });
                view2.setClipToOutline(true);
            }
            if ((uiInfoLIZLLL.LJI() != null || uiInfoLIZLLL.LJIIIZ() != null || uiInfoLIZLLL.LJIIIIZZ() != null || uiInfoLIZLLL.LJII() != null) && (layoutParams = getView().getLayoutParams()) != null) {
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    layoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int marginStart = marginLayoutParams.getMarginStart();
                    int iRoundToInt2 = marginLayoutParams.topMargin;
                    int marginEnd = marginLayoutParams.getMarginEnd();
                    int iRoundToInt3 = marginLayoutParams.bottomMargin;
                    Integer numLJIIIIZZ = uiInfoLIZLLL.LJIIIIZZ();
                    if (numLJIIIIZZ != null) {
                        marginStart = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJIIIIZZ.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    Integer numLJIIIZ = uiInfoLIZLLL.LJIIIZ();
                    if (numLJIIIZ != null) {
                        iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJIIIZ.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    Integer numLJII = uiInfoLIZLLL.LJII();
                    if (numLJII != null) {
                        marginEnd = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJII.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    Integer numLJI = uiInfoLIZLLL.LJI();
                    if (numLJI != null) {
                        iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLJI.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    marginLayoutParams.setMargins(marginStart, iRoundToInt2, marginEnd, iRoundToInt3);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), layoutParams);
            }
        }
        Integer layoutType = getModel().getLayoutType();
        if (layoutType != null && layoutType.intValue() == 1) {
            this.a = Boolean.TRUE;
        }
        Object objLJFF = getContext().LJFF("KEY_CARD_SELECTED_SERVICE");
        if ((objLJFF instanceof InterfaceC887470Ykw) && (interfaceC887470Ykw = (InterfaceC887470Ykw) objLJFF) != null) {
            interfaceC887470Ykw.LIZIZ(getView(), getModel());
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onBindUi(Data data) {
        super.onBindUi(data);
        LJJLIIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC893690Yuy(CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LJJLIIIIJ(UiInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZJ = it.LIZJ();
        if (strLIZJ != null) {
            try {
                getView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.a.cac.com.car.cac10", "seba", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (it.LIZLLL() != null) {
            try {
                View view = getView();
                Resources resources = getContext().LIZJ.getResources();
                Integer numLIZLLL = it.LIZLLL();
                Intrinsics.checkNotNull(numLIZLLL);
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, numLIZLLL.intValue()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.car.cac10", "seba", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
