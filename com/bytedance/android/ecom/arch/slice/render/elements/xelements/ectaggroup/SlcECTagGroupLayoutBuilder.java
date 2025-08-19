package com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup;

import X.C0DZ4;
import X.C1870860yfx;
import X.C283290Awm;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class SlcECTagGroupLayoutBuilder {
    public static final SlcElement LJJIIZ = new SlcElement("ECTag", null, null, null, null, null, MapsKt__MapsKt.hashMapOf(TuplesKt.to("flex_shrink", 0), TuplesKt.to("height", Float.valueOf(14.0f))), null, null, null, null, null, null, new SlcBindInfo(MapsKt__MapsKt.hashMapOf(TuplesKt.to("data", "data")), null, 4094));
    public boolean LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public float LJIIIZ;
    public boolean LJIIJJI;
    public SlcElement LJIIL;
    public boolean LJIILIIL;
    public List<? extends Map<String, ? extends Object>> LJIILJJIL;
    public Integer LJIILL;
    public Integer LJIILLIIL;
    public Map<String, ? extends Object> LJIIZILJ;
    public Long LJIJJLI;
    public int LJIL;
    public ArrayList<Integer> LJJ;
    public List<? extends Map<String, ? extends Object>> LJJI;
    public int LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public final SlcTemplateContext LJJIIJ;
    public final SlcECTagGroupElementView LJJIIJZLJL;
    public float LJFF = 2.0f;
    public float LJI = 6.0f;
    public int LJII = 1;
    public float LJIIIIZZ = 14.0f;
    public float LJIIJ = 1.0f;
    public String LJIJ = "";
    public String LJIJI = "";
    public final ArrayList<YogaNode> LJIJJ = new ArrayList<>();

    public final void LIZIZ() {
        this.LJIJJLI = null;
        this.LJIL = 0;
    }

    public final Float LIZLLL() {
        Map<String, Object> style;
        Object obj;
        SlcElement slcElement = this.LJIIL;
        if (slcElement != null && (style = slcElement.getStyle()) != null && (obj = style.get("height")) != null) {
            return C0DZ4.LJ(obj);
        }
        return null;
    }

    public final void LJI() {
        for (int childCount = this.LJJIIJZLJL.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.LJJIIJZLJL.getChildAt(childCount);
            if (childAt != null && !(childAt instanceof C283290Awm)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LJJIIJZLJL, childCount);
                this.LJIJJ.remove(childCount);
            }
        }
    }

    public final BaseSlcViewManager<?> LIZ() {
        BaseSlcViewManager<?> baseSlcViewManagerCreateByType = this.LJJIIJ.createByType(LJJIIZ.getType(), true);
        baseSlcViewManagerCreateByType.initView$slice_render_release(LJJIIZ);
        baseSlcViewManagerCreateByType.getView().setPivotX(0.0f);
        baseSlcViewManagerCreateByType.getView().setPivotY(0.0f);
        if (baseSlcViewManagerCreateByType instanceof SlcECTagElementViewManager) {
            SlcECTagElementViewManager slcECTagElementViewManager = (SlcECTagElementViewManager) baseSlcViewManagerCreateByType;
            slcECTagElementViewManager.M4 = true;
            slcECTagElementViewManager.O4 = this.LJIJ;
            slcECTagElementViewManager.P4 = this.LJIJI;
            slcECTagElementViewManager.N4 = this.LJIIZILJ;
            return baseSlcViewManagerCreateByType;
        }
        SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(41));
        return baseSlcViewManagerCreateByType;
    }

    public final void LJFF() {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int i;
        float fFloatValue;
        ArrayList<Integer> arrayList = this.LJJ;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            if (this.LJIIL != null) {
                z = true;
            } else {
                z = false;
            }
            int i2 = this.LJJIII;
            Integer numLIZJ = LIZJ("width");
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(this, 21));
                iIntValue = 0;
            }
            int iRound = Math.round(((iIntValue / this.LJIIJ) - this.LIZJ) - this.LIZIZ);
            int iSlcDp = this.LJIL;
            if (iSlcDp <= 0) {
                Float fLIZLLL = LIZLLL();
                if (fLIZLLL != null) {
                    fFloatValue = fLIZLLL.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                iSlcDp = SlcDimensExtensionsKt.slcDp(Float.valueOf(Math.max(fFloatValue, 14.0f)), this.LJJIIJ.getTemplateDisplayMetrics());
                this.LJIL = iSlcDp;
            }
            int i3 = Integer.MIN_VALUE;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iSlcDp, Integer.MIN_VALUE);
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, i5);
                if (num != null && (iIntValue2 = num.intValue()) > 0) {
                    int i6 = iIntValue2 + (z ? iIntValue2 - 1 : 0);
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < i6) {
                        YogaNode yogaNode = this.LJIJJ.get(i4);
                        View childAt = this.LJJIIJZLJL.getChildAt(i4);
                        C1870860yfx.LIZLLL(View.MeasureSpec.makeMeasureSpec(iRound - i8, i3), iMakeMeasureSpec, yogaNode);
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.round(yogaNode.getLayoutWidth()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(yogaNode.getLayoutHeight()), 1073741824));
                        int measuredWidth = i8 + childAt.getMeasuredWidth();
                        if (i7 > 0) {
                            i = i2;
                        } else {
                            i = 0;
                        }
                        i8 = measuredWidth + i;
                        i4++;
                        i7++;
                        i3 = Integer.MIN_VALUE;
                    }
                }
            }
        }
    }

    public final Integer LIZJ(String str) {
        Long l = this.LJIJJLI;
        if (l != null) {
            if (Intrinsics.areEqual(str, "width")) {
                return Integer.valueOf(Math.round(Float.intBitsToFloat((int) ((l.longValue() >> 32) & (-1)))));
            }
            return Integer.valueOf(Math.round(Float.intBitsToFloat((int) (l.longValue() & (-1)))));
        }
        return null;
    }

    public final YogaNode LJIIIZ(BaseSlcViewManager<?> baseSlcViewManager) {
        YogaNode yogaNode = baseSlcViewManager.f;
        YogaNode owner = yogaNode.getOwner();
        if (owner == null) {
            owner = C1870860yfx.LJ(this, false);
            owner.setFlexDirection(YogaFlexDirection.COLUMN);
            owner.setAlignItems(YogaAlign.STRETCH);
            owner.setMeasureFunction(null);
            if (baseSlcViewManager instanceof SlcECTagElementViewManager) {
                owner.setData(1);
            } else {
                owner.setData(0);
            }
            owner.addChildAt(yogaNode, 0);
        }
        return owner;
    }

    public final void LJ(BaseSlcViewManager<?> baseSlcViewManager, int i) {
        if (i < 0) {
            i = this.LJJIIJZLJL.getChildCount();
        }
        this.LJIJJ.add(i, LJIIIZ(baseSlcViewManager));
        this.LJJIIJZLJL.addView(baseSlcViewManager.getView(), i);
    }

    public final void LJII(int i, String str) {
        if (Intrinsics.areEqual(str, "width")) {
            this.LJIILL = Integer.valueOf(i);
        } else {
            this.LJIILLIIL = Integer.valueOf(i);
        }
    }

    public SlcECTagGroupLayoutBuilder(SlcTemplateContext slcTemplateContext, SlcECTagGroupElementView slcECTagGroupElementView) {
        this.LJJIIJ = slcTemplateContext;
        this.LJJIIJZLJL = slcECTagGroupElementView;
        this.LJIIIZ = SlcDimensExtensionsKt.slcDpFloat(Float.valueOf(14.0f), slcTemplateContext.getTemplateDisplayMetrics());
    }

    public final void LJIIIIZZ(int i, String str) {
        Integer num;
        if (Intrinsics.areEqual(str, "width")) {
            num = this.LJIILL;
        } else {
            num = this.LJIILLIIL;
        }
        if (num == null) {
            LJII(i, str);
            LIZIZ();
            return;
        }
        if (i == num.intValue()) {
            return;
        }
        if (this.LJIJJLI != null) {
            Integer numLIZJ = LIZJ(str);
            if (numLIZJ != null && numLIZJ.intValue() >= 0) {
                int size = View.MeasureSpec.getSize(i);
                int mode = View.MeasureSpec.getMode(i);
                if (mode != Integer.MIN_VALUE) {
                    if (mode != 0) {
                        if (mode != 1073741824) {
                            return;
                        }
                    } else {
                        if (View.MeasureSpec.getMode(num.intValue()) == 0) {
                            return;
                        }
                        LJII(i, str);
                        LIZIZ();
                        return;
                    }
                }
                if (size == numLIZJ.intValue()) {
                    return;
                }
                LJII(i, str);
                LIZIZ();
                return;
            }
            LJII(i, str);
            LIZIZ();
            return;
        }
        LJII(i, str);
        LIZIZ();
    }
}
