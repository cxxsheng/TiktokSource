package com.bytedance.android.ecom.arch.slice.render.elements.text;

import X.C0DZ4;
import X.C0E3J;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.SlcBasicTypesKt;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.yoga.YogaBaselineFunction;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public class SlcTextElementViewManager extends BaseSlcViewManager<SlcTextElementView> {
    public boolean H4;
    public PipelineDraweeControllerBuilder I4;
    public Object J4;
    public List<C0E3J> K4;
    public List<C0E3J> L4;
    public Object M4;
    public Object N4;
    public Object O4;
    public Object P4;
    public Object Q4;
    public Object R4;
    public Object S4;
    public Object T4;
    public Object U4;
    public Object V4;
    public Object W4;
    public Object X4;
    public Object Y4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final String LJI() {
        return "android.widget.TextView";
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void setSlcAlignItems$slice_render_release(String str) {
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void setSlcJustifyContent$slice_render_release(String str) {
    }

    static {
        new Object() { // from class: X.0CQL
        };
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final YogaNode onCreateYogaNode() {
        YogaNode yogaNodeOnCreateYogaNode = super.onCreateYogaNode();
        yogaNodeOnCreateYogaNode.setBaselineFunction(new YogaBaselineFunction(this) { // from class: X.0E3L
            public final SlcTextElementViewManager LIZ;

            {
                this.LIZ = this;
            }

            @Override // com.facebook.yoga.YogaBaselineFunction
            public final float baseline(YogaNode yogaNode, float f, float f2) {
                return this.LIZ.getView().getBaseline();
            }
        });
        return yogaNodeOnCreateYogaNode;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final String LJ() {
        String strLJ = super.LJ();
        if (strLJ.length() == 0) {
            return getView().getTextForAccessibility$slice_render_release().toString();
        }
        return strLJ;
    }

    public SlcTextElementViewManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        return new SlcTextElementView(context, null, 0, 6, null);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void onAfterCreateView(SlcTextElementView slcTextElementView) {
        super.onAfterCreateView((SlcTextElementViewManager) slcTextElementView);
        slcTextElementView.setMaxLine(1);
        slcTextElementView.setSlcFontColor(-15329245);
        slcTextElementView.setSlcFontSize(SlcDimensExtensionsKt.slcSpFloat(Float.valueOf(14.0f), getTemplateContext().getTemplateDisplayMetrics()));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void onUpdateProp(Map<String, ? extends Object> map) {
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            if (key.hashCode() == 3556653 && key.equals("text") && (!Intrinsics.areEqual(this.J4, value))) {
                this.J4 = value;
                this.H4 = true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x02ad, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "ifneeded") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "ifneeded") != false) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAfterBindSelf(java.util.Map<java.lang.String, ? extends java.lang.Object> r27) {
        /*
            Method dump skipped, instructions count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager.onAfterBindSelf(java.util.Map):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateStyle(Map<String, ? extends Object> map) {
        boolean z;
        super.onUpdateStyle(map);
        Iterator<Map.Entry<String, ? extends Object>> it = map.entrySet().iterator();
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            Object obj = null;
            if (it.hasNext()) {
                Map.Entry<String, ? extends Object> next = it.next();
                String key = next.getKey();
                Object value = next.getValue();
                switch (key.hashCode()) {
                    case -2117277325:
                        if (!key.equals("text_align") || !(!Intrinsics.areEqual(this.X4, value))) {
                            break;
                        } else {
                            this.X4 = value;
                            z3 = true;
                            break;
                        }
                        break;
                    case -1539906063:
                        if (!key.equals("font_size") || !(!Intrinsics.areEqual(this.P4, value))) {
                            break;
                        } else {
                            this.P4 = value;
                            this.H4 = true;
                            float f = 14.0f;
                            float fLIZJ = C0DZ4.LIZJ(14.0f, value);
                            if (fLIZJ > 0) {
                                f = fLIZJ;
                            }
                            getView().setSlcFontSize(SlcDimensExtensionsKt.slcSpFloat(Float.valueOf(f), getTemplateContext().getTemplateDisplayMetrics()));
                            break;
                        }
                    case -900185990:
                        if (!key.equals("end_ellipse") || !(!Intrinsics.areEqual(this.W4, value))) {
                            break;
                        } else {
                            this.W4 = value;
                            getView().setSlcEndEllipse(C0DZ4.LIZ(value));
                            break;
                        }
                    case -507058317:
                        if (!key.equals("font_color") || !(true ^ Intrinsics.areEqual(this.O4, value))) {
                            break;
                        } else {
                            this.O4 = value;
                            SlcTextElementView view = getView();
                            if (value instanceof String) {
                                obj = value;
                            }
                            view.setSlcFontColor(C0DZ4.LJI((String) obj));
                            break;
                        }
                        break;
                    case -492120639:
                        if (!key.equals("font_style") || !(!Intrinsics.areEqual(this.S4, value))) {
                            break;
                        } else {
                            this.S4 = value;
                            if (!getTemplateContext().getRenderContext().getEnableLynxTypeface()) {
                                z5 = true;
                            }
                            this.H4 = true;
                            break;
                        }
                        break;
                    case -77379516:
                        if (!key.equals("min_font_size") || !(!Intrinsics.areEqual(this.Q4, value))) {
                            break;
                        } else {
                            this.Q4 = value;
                            getView().setMinFontSize(SlcDimensExtensionsKt.slcSpFloat(Float.valueOf(C0DZ4.LIZJ(0.0f, this.Q4)), getTemplateContext().getTemplateDisplayMetrics()));
                            break;
                        }
                        break;
                    case 3321844:
                        if (!key.equals("line") || !(!Intrinsics.areEqual(this.U4, value))) {
                            break;
                        } else {
                            this.U4 = value;
                            int iLJFF = C0DZ4.LJFF(value, 1);
                            if (iLJFF <= 0) {
                                iLJFF = UserPublishActiveness.INVALID_VALUE;
                            }
                            getView().setMaxLine(iLJFF);
                            break;
                        }
                    case 209830866:
                        if (!key.equals("line_height") || !(!Intrinsics.areEqual(this.V4, value))) {
                            break;
                        } else {
                            this.V4 = value;
                            this.H4 = true;
                            break;
                        }
                    case 1363260874:
                        if (!key.equals("justify_content") || !(!Intrinsics.areEqual(this.N4, value))) {
                            break;
                        } else {
                            this.N4 = value;
                            z4 = true;
                            break;
                        }
                        break;
                    case 1534043476:
                        if (!key.equals("font_family") || !(!Intrinsics.areEqual(this.T4, value))) {
                            break;
                        } else {
                            this.T4 = value;
                            z5 = true;
                            break;
                        }
                    case 1807455114:
                        if (!key.equals("word_break") || !(!Intrinsics.areEqual(this.Y4, value))) {
                            break;
                        } else {
                            this.Y4 = value;
                            this.H4 = true;
                            break;
                        }
                        break;
                    case 2018888198:
                        if (!key.equals("align_items") || !(true ^ Intrinsics.areEqual(this.M4, value))) {
                            break;
                        } else {
                            this.M4 = value;
                            SlcTextElementView view2 = getView();
                            if (value instanceof String) {
                                obj = value;
                            }
                            view2.setSlcAlignItems((String) obj);
                            break;
                        }
                        break;
                    case 2024311912:
                        if (!key.equals("font_weight") || !(!Intrinsics.areEqual(this.R4, value))) {
                            break;
                        } else {
                            this.R4 = value;
                            if (!getTemplateContext().getRenderContext().getEnableLynxTypeface()) {
                                z5 = true;
                            }
                            this.H4 = true;
                            break;
                        }
                }
            } else {
                if (z3) {
                    SlcTextElementView view3 = getView();
                    Object obj2 = this.X4;
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    view3.setSlcTextAlign((String) obj2);
                } else if (z4) {
                    SlcTextElementView view4 = getView();
                    Object obj3 = this.N4;
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    view4.setSlcJustifyContent((String) obj3);
                }
                if (z5 && !getTemplateContext().getRenderContext().getEnableLynxTypeface()) {
                    Object obj4 = this.T4;
                    if (!(obj4 instanceof String)) {
                        obj4 = null;
                    }
                    String str = (String) obj4;
                    int iLJFF2 = C0DZ4.LJFF(this.R4, 400);
                    Object obj5 = this.S4;
                    if (obj5 != null && "italic".equals(obj5)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int iLIZJ = SlcTextUtilKt.LIZJ(SlcBasicTypesKt.isFontBold(Integer.valueOf(iLJFF2)), z);
                    Typeface typefaceLIZLLL = SlcTextUtilKt.LIZLLL(null, iLJFF2, iLIZJ, str);
                    getView().setTypeface(typefaceLIZLLL);
                    TextPaint textPaint = getView().k.LIZIZ;
                    if (str == null || StringsKt__StringsKt.isBlank(str)) {
                        z2 = true;
                    }
                    SlcTextUtilKt.LIZ(textPaint, z2, iLIZJ);
                    if (typefaceLIZLLL == null) {
                        SlcLogUtil slcLogUtil = SlcLogUtil.INSTANCE;
                        AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(39);
                        slcLogUtil.getClass();
                        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
                        if (config != null) {
                            config.log(4, aFLambdaS359S0000000_7);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050 A[PHI: r10
      0x0050: PHI (r10v4 long) = (r10v2 long), (r10v6 long) binds: [B:18:0x0037, B:20:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJIIZILJ(java.util.List r13, java.util.Map r14, java.util.List r15) {
        /*
            r12 = this;
            r4 = 0
            if (r15 == 0) goto L78
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto L78
            r0 = 0
        La:
            r10 = 0
            if (r0 != 0) goto L7a
            int r3 = r15.size()
        L12:
            if (r4 >= r3) goto L7a
            java.lang.Object r7 = r15.get(r4)
            com.bytedance.android.ecom.arch.slice.render.SlcElement r7 = (com.bytedance.android.ecom.arch.slice.render.SlcElement) r7
            com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo r1 = r7.bindInfo
            java.lang.String r8 = r7.getType()
            r6 = 0
            if (r1 == 0) goto L76
            com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindForConfig r0 = r1.LIZLLL
            if (r0 == 0) goto L76
            com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindForConfig r2 = r1.LIZLLL
            X.0CbS r0 = r7.forConfigValue
            java.util.Map r5 = com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfoKt.LIZJ(r14, r2, r0)
        L2f:
            java.lang.String r0 = "InlineBlock"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L6a
            if (r1 == 0) goto L50
            long r8 = android.os.SystemClock.elapsedRealtime()
            com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext r0 = r12.getTemplateContext()
            boolean r2 = r1.LIZ(r0, r5)
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 - r8
            long r10 = r10 + r0
            if (r2 != 0) goto L50
        L4d:
            int r4 = r4 + 1
            goto L12
        L50:
            java.util.List r1 = r7.getElements()
            boolean r0 = r7.childrenHasFor
            if (r0 == 0) goto L68
            if (r1 == 0) goto L62
            com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext r0 = r12.getTemplateContext()
            java.util.List r6 = com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfoKt.LIZIZ(r1, r0, r5)
        L62:
            long r0 = r12.LJIIZILJ(r13, r5, r6)
            long r10 = r10 + r0
            goto L4d
        L68:
            r6 = r1
            goto L62
        L6a:
            X.0E3J r1 = new X.0E3J
            r1.<init>(r7, r5)
            r0 = r13
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            goto L4d
        L76:
            r5 = r14
            goto L2f
        L78:
            r0 = 1
            goto La
        L7a:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager.LJIIZILJ(java.util.List, java.util.Map, java.util.List):long");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0E3I LJIILLIIL(X.C1885880z4B r44, java.util.List<X.C0E3J> r45, float r46) {
        /*
            Method dump skipped, instructions count: 1524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager.LJIILLIIL(X.0z4B, java.util.List, float):X.0E3I");
    }
}
