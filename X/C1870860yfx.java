package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaNodeFactory;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaUnit;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870860yfx {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Object LIZJ(List<?> list) {
        if (list != null && !list.isEmpty()) {
            if (list.size() != 1) {
                return list.get(1);
            }
            return list.get(0);
        }
        return Float.valueOf(0.0f);
    }

    @JvmStatic
    public static final Object LIZIZ(List<?> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            if (size != 1) {
                if (size != 2) {
                    if (size != 3) {
                        return list.get(3);
                    }
                    return list.get(1);
                }
                return list.get(1);
            }
            return list.get(0);
        }
        return Float.valueOf(0.0f);
    }

    @JvmStatic
    public static final void LJII(YogaNode yogaNode) {
        int childCount = yogaNode.getChildCount();
        for (int i = 0; i < childCount; i++) {
            YogaNode childAt = yogaNode.getChildAt(i);
            if (childAt != null) {
                if (childAt.isMeasureDefined() && childAt.getChildCount() == 0) {
                    Object data = childAt.getData();
                    if (!(data instanceof ISlcViewManager)) {
                        data = null;
                    }
                    ISlcViewManager iSlcViewManager = (ISlcViewManager) data;
                    if (iSlcViewManager == null || iSlcViewManager.getView().isLayoutRequested()) {
                        childAt.dirty();
                    }
                }
                LJII(childAt);
            }
        }
    }

    @JvmStatic
    public static final void LIZ(YogaNode yogaNode) {
        int childCount = yogaNode.getChildCount();
        for (int i = 0; i < childCount; i++) {
            Object data = yogaNode.getChildAt(i).getData();
            if (data != null) {
                BaseSlcViewManager baseSlcViewManager = (BaseSlcViewManager) data;
                int iRound = Math.round(baseSlcViewManager.f.getLayoutX());
                int iRound2 = Math.round(baseSlcViewManager.f.getLayoutY());
                baseSlcViewManager.applyLayout(iRound, iRound2, Math.round(baseSlcViewManager.f.getLayoutWidth()) + iRound, Math.round(baseSlcViewManager.f.getLayoutHeight()) + iRound2);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<*>");
            }
        }
    }

    @JvmStatic
    public static final YogaNode LJ(Object obj, boolean z) {
        YogaNode yogaNodeCreate = YogaNodeFactory.create();
        yogaNodeCreate.setFlexDirection(YogaFlexDirection.ROW);
        yogaNodeCreate.setAlignContent(YogaAlign.FLEX_START);
        yogaNodeCreate.setFlexShrink(1.0f);
        yogaNodeCreate.setPositionType(YogaPositionType.RELATIVE);
        yogaNodeCreate.setData(obj);
        if (z) {
            yogaNodeCreate.setMeasureFunction(new YogaMeasureFunction() { // from class: X.0yfy
                @Override // com.facebook.yoga.YogaMeasureFunction
                public final long measure(YogaNode yogaNode, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
                    Object data = yogaNode.getData();
                    if (data != null) {
                        return ((BaseSlcViewManager) data).measure(f, yogaMeasureMode, f2, yogaMeasureMode2);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager<*>");
                }
            });
        }
        return yogaNodeCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJJI(com.facebook.yoga.YogaNode r2, java.lang.String r3) {
        /*
            if (r3 == 0) goto L39
            int r1 = r3.hashCode()
            r0 = -1039592053(0xffffffffc209158b, float:-34.271038)
            if (r1 == r0) goto L2e
            r0 = -749527969(0xffffffffd3531c5f, float:-9.0671409E11)
            if (r1 == r0) goto L23
            r0 = 3657802(0x37d04a, float:5.125672E-39)
            if (r1 != r0) goto L39
            java.lang.String r0 = "wrap"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L39
            com.facebook.yoga.YogaWrap r0 = com.facebook.yoga.YogaWrap.WRAP
        L1f:
            r2.setWrap(r0)
            return
        L23:
            java.lang.String r0 = "wrap-reverse"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L39
            com.facebook.yoga.YogaWrap r0 = com.facebook.yoga.YogaWrap.WRAP_REVERSE
            goto L1f
        L2e:
            java.lang.String r0 = "nowrap"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L39
            com.facebook.yoga.YogaWrap r0 = com.facebook.yoga.YogaWrap.NO_WRAP
            goto L1f
        L39:
            com.facebook.yoga.YogaWrap r0 = com.facebook.yoga.YogaWrap.NO_WRAP
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1870860yfx.LJIIJJI(com.facebook.yoga.YogaNode, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILLIIL(com.facebook.yoga.YogaNode r2, java.lang.String r3) {
        /*
            if (r3 == 0) goto L29
            int r1 = r3.hashCode()
            r0 = -554435892(0xffffffffdef3facc, float:-8.7902942E18)
            if (r1 == r0) goto L1e
            r0 = 1728122231(0x67010d77, float:6.0943366E23)
            if (r1 != r0) goto L29
            java.lang.String r0 = "absolute"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L29
            com.facebook.yoga.YogaPositionType r0 = com.facebook.yoga.YogaPositionType.ABSOLUTE
        L1a:
            r2.setPositionType(r0)
            return
        L1e:
            java.lang.String r0 = "relative"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L29
            com.facebook.yoga.YogaPositionType r0 = com.facebook.yoga.YogaPositionType.RELATIVE
            goto L1a
        L29:
            com.facebook.yoga.YogaPositionType r0 = com.facebook.yoga.YogaPositionType.RELATIVE
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1870860yfx.LJIILLIIL(com.facebook.yoga.YogaNode, java.lang.String):void");
    }

    @JvmStatic
    public static final YogaAlign LJFF(String str, YogaAlign yogaAlign) {
        if (str != null && str.length() != 0) {
            char cCharAt = str.charAt(0);
            if (cCharAt != 'b') {
                if (cCharAt != 'c') {
                    if (cCharAt != 's') {
                        if ("flex-start".equals(str)) {
                            return YogaAlign.FLEX_START;
                        }
                        if ("flex-end".equals(str)) {
                            return YogaAlign.FLEX_END;
                        }
                    } else if ("stretch".equals(str)) {
                        return YogaAlign.STRETCH;
                    }
                } else if ("center".equals(str)) {
                    return YogaAlign.CENTER;
                }
            } else if ("baseline".equals(str)) {
                return YogaAlign.BASELINE;
            }
            return yogaAlign;
        }
        return yogaAlign;
    }

    @JvmStatic
    public static final C1870910yg2 LJI(SlcDisplayMetrics slcDisplayMetrics, Object obj) throws NumberFormatException {
        YogaUnit yogaUnit;
        float fSlcDp = 0.0f;
        try {
            if (obj == null) {
                yogaUnit = YogaUnit.POINT;
            } else if (obj instanceof Number) {
                float fSlcDp2 = SlcDimensExtensionsKt.slcDp((Number) obj, slcDisplayMetrics);
                yogaUnit = YogaUnit.POINT;
                fSlcDp = fSlcDp2;
            } else if (obj instanceof String) {
                if ("auto".equals(obj)) {
                    yogaUnit = YogaUnit.AUTO;
                } else {
                    int length = ((String) obj).length();
                    if (length > 0 && ((String) obj).charAt(length - 1) == '%') {
                        yogaUnit = YogaUnit.PERCENT;
                        fSlcDp = Float.parseFloat(((String) obj).substring(0, ((String) obj).length() - 1));
                    } else {
                        yogaUnit = YogaUnit.POINT;
                        fSlcDp = SlcDimensExtensionsKt.slcDp(Float.valueOf(Float.parseFloat((String) obj)), slcDisplayMetrics);
                    }
                }
            } else {
                yogaUnit = YogaUnit.POINT;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "getYogaMarginValue", "java/lang/Exception", ProfileManager.VERSION);
            yogaUnit = YogaUnit.POINT;
        }
        return new C1870910yg2(fSlcDp, yogaUnit);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIIZZ(com.facebook.yoga.YogaNode r1, java.lang.String r2) {
        /*
            if (r2 == 0) goto L9
            int r0 = r2.hashCode()
            switch(r0) {
                case -1881872635: goto Lf;
                case -1364013995: goto L1a;
                case -46581362: goto L25;
                case 441309761: goto L30;
                case 1742952711: goto L3b;
                case 1937124468: goto L46;
                default: goto L9;
            }
        L9:
            com.facebook.yoga.YogaAlign r0 = com.facebook.yoga.YogaAlign.FLEX_START
        Lb:
            r1.setAlignContent(r0)
            return
        Lf:
            java.lang.String r0 = "stretch"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaAlign r0 = com.facebook.yoga.YogaAlign.STRETCH
            goto Lb
        L1a:
            java.lang.String r0 = "center"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaAlign r0 = com.facebook.yoga.YogaAlign.CENTER
            goto Lb
        L25:
            java.lang.String r0 = "flex-start"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaAlign r0 = com.facebook.yoga.YogaAlign.FLEX_START
            goto Lb
        L30:
            java.lang.String r0 = "space-between"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaAlign r0 = com.facebook.yoga.YogaAlign.SPACE_BETWEEN
            goto Lb
        L3b:
            java.lang.String r0 = "flex-end"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaAlign r0 = com.facebook.yoga.YogaAlign.FLEX_END
            goto Lb
        L46:
            java.lang.String r0 = "space-around"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaAlign r0 = com.facebook.yoga.YogaAlign.SPACE_AROUND
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1870860yfx.LJIIIIZZ(com.facebook.yoga.YogaNode, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJ(com.facebook.yoga.YogaNode r1, java.lang.String r2) {
        /*
            if (r2 == 0) goto L9
            int r0 = r2.hashCode()
            switch(r0) {
                case -1448970769: goto Lf;
                case -1354837162: goto L1a;
                case 113114: goto L25;
                case 1272730475: goto L30;
                default: goto L9;
            }
        L9:
            com.facebook.yoga.YogaFlexDirection r0 = com.facebook.yoga.YogaFlexDirection.ROW
        Lb:
            r1.setFlexDirection(r0)
            return
        Lf:
            java.lang.String r0 = "row-reverse"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaFlexDirection r0 = com.facebook.yoga.YogaFlexDirection.ROW_REVERSE
            goto Lb
        L1a:
            java.lang.String r0 = "column"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaFlexDirection r0 = com.facebook.yoga.YogaFlexDirection.COLUMN
            goto Lb
        L25:
            java.lang.String r0 = "row"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaFlexDirection r0 = com.facebook.yoga.YogaFlexDirection.ROW
            goto Lb
        L30:
            java.lang.String r0 = "column-reverse"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            com.facebook.yoga.YogaFlexDirection r0 = com.facebook.yoga.YogaFlexDirection.COLUMN_REVERSE
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1870860yfx.LJIIJ(com.facebook.yoga.YogaNode, java.lang.String):void");
    }

    @JvmStatic
    public static final void LJIIZILJ(YogaNode yogaNode, YogaEdge yogaEdge, C1870910yg2 c1870910yg2) {
        YogaUnit yogaUnit = c1870910yg2.LIZIZ;
        if (yogaUnit != null) {
            int i = C1870880yfz.LIZ[yogaUnit.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        yogaNode.setMarginPercent(yogaEdge, c1870910yg2.LIZ);
                        return;
                    }
                } else {
                    yogaNode.setMargin(yogaEdge, c1870910yg2.LIZ);
                    return;
                }
            } else {
                yogaNode.setMarginAuto(yogaEdge);
                return;
            }
        }
        yogaNode.setMargin(yogaEdge, 0.0f);
    }

    @JvmStatic
    public static final void LIZLLL(int i, int i2, YogaNode yogaNode) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        LJII(yogaNode);
        yogaNode.setHeightAuto();
        yogaNode.setWidthAuto();
        yogaNode.setMaxWidth(Float.NaN);
        yogaNode.setMaxHeight(Float.NaN);
        if (mode2 == 1073741824) {
            yogaNode.setHeight(size2);
        }
        if (mode == 1073741824) {
            yogaNode.setWidth(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            yogaNode.setMaxHeight(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            yogaNode.setMaxWidth(size);
        }
        yogaNode.calculateLayout(Float.NaN, Float.NaN);
    }

    @JvmStatic
    public static final void LJIIIZ(YogaNode yogaNode, SlcDisplayMetrics slcDisplayMetrics, Object obj) {
        try {
            if (obj == null) {
                yogaNode.setFlexBasisAuto();
                return;
            }
            if (obj instanceof Number) {
                yogaNode.setFlexBasis(SlcDimensExtensionsKt.slcDp((Number) obj, slcDisplayMetrics));
                return;
            }
            if (obj instanceof String) {
                if (Intrinsics.areEqual(obj, "auto")) {
                    yogaNode.setFlexBasisAuto();
                    return;
                }
                int length = ((String) obj).length();
                if (length > 0 && ((String) obj).charAt(length - 1) == '%') {
                    yogaNode.setFlexBasisPercent(Float.parseFloat(((String) obj).substring(0, ((String) obj).length() - 1)));
                    return;
                } else {
                    yogaNode.setFlexBasis(SlcDimensExtensionsKt.slcDp(Float.valueOf(Float.parseFloat((String) obj)), slcDisplayMetrics));
                    return;
                }
            }
            yogaNode.setFlexBasisAuto();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "setSlcFlexBasis$slice_render_release", "java/lang/Exception", ProfileManager.VERSION);
            yogaNode.setFlexBasisAuto();
        }
    }

    @JvmStatic
    public static final void LJIIL(YogaNode yogaNode, SlcDisplayMetrics slcDisplayMetrics, Object obj) {
        try {
            if (obj == null) {
                yogaNode.setMaxHeight(Float.NaN);
                return;
            }
            if (obj instanceof Number) {
                yogaNode.setMaxHeight(SlcDimensExtensionsKt.slcDp((Number) obj, slcDisplayMetrics));
                return;
            }
            if (obj instanceof String) {
                int length = ((String) obj).length();
                if (length > 0 && ((String) obj).charAt(length - 1) == '%') {
                    yogaNode.setMaxHeightPercent(Float.parseFloat(((String) obj).substring(0, ((String) obj).length() - 1)));
                    return;
                } else {
                    yogaNode.setMaxHeight(SlcDimensExtensionsKt.slcDp(Float.valueOf(Float.parseFloat((String) obj)), slcDisplayMetrics));
                    return;
                }
            }
            yogaNode.setMaxHeight(Float.NaN);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "setSlcMaxHeight$slice_render_release", "java/lang/Throwable", ProfileManager.VERSION);
            yogaNode.setMaxHeight(Float.NaN);
        }
    }

    @JvmStatic
    public static final void LJIILIIL(YogaNode yogaNode, SlcDisplayMetrics slcDisplayMetrics, Object obj) {
        try {
            if (obj == null) {
                yogaNode.setMaxWidth(Float.NaN);
                return;
            }
            if (obj instanceof Number) {
                yogaNode.setMaxWidth(SlcDimensExtensionsKt.slcDp((Number) obj, slcDisplayMetrics));
                return;
            }
            if (obj instanceof String) {
                int length = ((String) obj).length();
                if (length > 0 && ((String) obj).charAt(length - 1) == '%') {
                    yogaNode.setMaxWidthPercent(Float.parseFloat(((String) obj).substring(0, ((String) obj).length() - 1)));
                    return;
                } else {
                    yogaNode.setMaxWidth(SlcDimensExtensionsKt.slcDp(Float.valueOf(Float.parseFloat((String) obj)), slcDisplayMetrics));
                    return;
                }
            }
            yogaNode.setMaxWidth(Float.NaN);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "setSlcMaxWidth$slice_render_release", "java/lang/Throwable", ProfileManager.VERSION);
            yogaNode.setMaxWidth(Float.NaN);
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(YogaNode yogaNode, SlcDisplayMetrics slcDisplayMetrics, Object obj) {
        try {
            if (obj == null) {
                yogaNode.setMinWidth(Float.NaN);
                return;
            }
            if (obj instanceof Number) {
                yogaNode.setMinWidth(SlcDimensExtensionsKt.slcDp((Number) obj, slcDisplayMetrics));
                return;
            }
            if (obj instanceof String) {
                int length = ((String) obj).length();
                if (length > 0 && ((String) obj).charAt(length - 1) == '%') {
                    yogaNode.setMinWidthPercent(Float.parseFloat(((String) obj).substring(0, ((String) obj).length() - 1)));
                    return;
                } else {
                    yogaNode.setMinWidth(SlcDimensExtensionsKt.slcDp(Float.valueOf(Float.parseFloat((String) obj)), slcDisplayMetrics));
                    return;
                }
            }
            yogaNode.setMinWidth(Float.NaN);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "setSlcMinWidth$slice_render_release", "java/lang/Throwable", ProfileManager.VERSION);
            yogaNode.setMinWidth(Float.NaN);
        }
    }

    @JvmStatic
    public static final void LJIILL(YogaNode yogaNode, SlcDisplayMetrics slcDisplayMetrics, YogaEdge yogaEdge, Object obj) {
        try {
            if (obj == null) {
                yogaNode.setPosition(yogaEdge, Float.NaN);
                return;
            }
            if (obj instanceof Number) {
                yogaNode.setPosition(yogaEdge, SlcDimensExtensionsKt.slcDpFloat(Float.valueOf(((Number) obj).floatValue()), slcDisplayMetrics));
                return;
            }
            if (obj instanceof String) {
                int length = ((String) obj).length();
                if (length > 0 && ((String) obj).charAt(length - 1) == '%') {
                    yogaNode.setPositionPercent(yogaEdge, Float.parseFloat(((String) obj).substring(0, ((String) obj).length() - 1)));
                    return;
                } else {
                    yogaNode.setPosition(yogaEdge, SlcDimensExtensionsKt.slcDpFloat(Float.valueOf(Float.parseFloat((String) obj)), slcDisplayMetrics));
                    return;
                }
            }
            yogaNode.setPosition(yogaEdge, Float.NaN);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "setSlcPosition", "java/lang/Exception", ProfileManager.VERSION);
            yogaNode.setPosition(yogaEdge, Float.NaN);
        }
    }
}
