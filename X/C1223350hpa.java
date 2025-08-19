package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagOptimizeAB;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagRightAreaExp;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0hpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223350hpa {
    public PointF LIZ;
    public RectF LIZIZ;
    public final Map<String, RectF> LIZJ = new LinkedHashMap();
    public int LIZLLL = DimensUtilKt.LIZIZ(0);

    public final boolean LIZIZ(PointF pointF) {
        RectF rectF;
        if (pointF == null || (rectF = this.LIZIZ) == null || !rectF.contains(pointF.x, pointF.y)) {
            return false;
        }
        Iterator it = ((LinkedHashMap) this.LIZJ).entrySet().iterator();
        while (it.hasNext()) {
            if (((RectF) ((Map.Entry) it.next()).getValue()).contains(pointF.x, pointF.y)) {
                return false;
            }
        }
        return true;
    }

    public final boolean LIZJ(RectF rectF) {
        RectF rectF2;
        if (rectF == null || (rectF2 = this.LIZIZ) == null || !rectF2.contains(rectF)) {
            return false;
        }
        Iterator it = ((LinkedHashMap) this.LIZJ).entrySet().iterator();
        while (it.hasNext()) {
            if (RectF.intersects((RectF) ((Map.Entry) it.next()).getValue(), rectF)) {
                return false;
            }
        }
        return true;
    }

    public final RectF LJ(RectF rectF) {
        PointF pointF = this.LIZ;
        if (pointF != null) {
            float f = rectF.left;
            float f2 = pointF.x;
            float f3 = rectF.top;
            float f4 = pointF.y;
            return new RectF(f + f2, f3 + f4, rectF.right + f2, rectF.bottom + f4);
        }
        return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1223370hpc LIZ(int r10, int r11, android.graphics.PointF r12) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1223350hpa.LIZ(int, int, android.graphics.PointF):X.0hpc");
    }

    public static void LIZLLL(C1223350hpa c1223350hpa, View view, View view2, Context context, boolean z, boolean z2, int i) {
        float f;
        boolean z3;
        float fDip2Px;
        float f2;
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        c1223350hpa.getClass();
        if (view != null && view2 != null && context != null) {
            c1223350hpa.LIZIZ = null;
            ((LinkedHashMap) c1223350hpa.LIZJ).clear();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            c1223350hpa.LIZ = new PointF(-r5[0], -r5[1]);
            float screenWidth = UIUtils.getScreenWidth(context);
            float screenHeight = UIUtils.getScreenHeight(context);
            int statusBarHeight = UIUtils.getStatusBarHeight(context);
            RectF rectFLJ = c1223350hpa.LJ(new RectF(0.0f, 0.0f, screenWidth, screenHeight));
            RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
            c1223350hpa.LIZIZ = rectF;
            rectF.intersect(rectFLJ);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ig__res_0x7f0a3aac);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new int[2]);
                c1223350hpa.LIZJ.put("feed_item_left", c1223350hpa.LJ(new RectF(0.0f, r0[1], screenWidth, screenHeight)));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v_3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iArr);
                int iIntValue = ((Number) SearchVisionTagRightAreaExp.LIZ.getValue()).intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2 || FeedRightMenuEnlargeHelper.LIZIZ()) {
                        int i2 = iArr[0];
                        f2 = i2;
                        c1223350hpa.LIZJ.put("feed_item_right", c1223350hpa.LJ(new RectF(f2, iArr[1], screenWidth, screenHeight)));
                    } else {
                        fDip2Px = UIUtils.dip2Px(context, 60.0f);
                    }
                } else {
                    fDip2Px = UIUtils.dip2Px(context, 60.0f);
                }
                f2 = screenWidth - fDip2Px;
                c1223350hpa.LIZJ.put("feed_item_right", c1223350hpa.LJ(new RectF(f2, iArr[1], screenWidth, screenHeight)));
            }
            if (!z) {
                float f3 = 2;
                float f4 = screenWidth / f3;
                float f5 = statusBarHeight;
                float f6 = (screenHeight - f5) / f3;
                c1223350hpa.LIZJ.put("pause_button", c1223350hpa.LJ(new RectF(f4 - (UIUtils.dip2Px(context, 53.0f) / f3), (f6 - (UIUtils.dip2Px(context, 62.0f) / f3)) + f5, f4 + (UIUtils.dip2Px(context, 53.0f) / f3), f6 + (UIUtils.dip2Px(context, 62.0f) / f3) + f5)));
            }
            Map<String, RectF> map = c1223350hpa.LIZJ;
            if (((Boolean) SearchVisionTagOptimizeAB.LIZ.getValue()).booleanValue()) {
                f = 100.0f;
            } else {
                f = 119.0f;
            }
            map.put("top_item", c1223350hpa.LJ(new RectF(0.0f, 0.0f, screenWidth, UIUtils.dip2Px(context, f))));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ikp);
            if (z2 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.l3n);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.j24);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    int i3 = 0;
                    for (Object obj : ViewKt.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view3 = (View) obj;
                        if (ViewExtensionsKt.isVisibile(view3)) {
                            int[] iArr2 = new int[12];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr2);
                            Map<String, RectF> map2 = c1223350hpa.LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sticker_");
                            sb.append(i3);
                            String strRelease = StringBuilderCache.release(sb);
                            float f7 = iArr2[0];
                            map2.put(strRelease, c1223350hpa.LJ(new RectF(f7, iArr2[1], (view3.getWidth() * view3.getScaleX()) + f7, iArr2[1] + (view3.getHeight() * view3.getScaleY()))));
                        }
                        i3 = i4;
                    }
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5)) {
                    int i5 = 0;
                    for (Object obj2 : ViewKt.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5)) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view4 = (View) obj2;
                        if (ViewExtensionsKt.isVisibile(view4)) {
                            int[] iArr3 = new int[12];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view4, iArr3);
                            Map<String, RectF> map3 = c1223350hpa.LIZJ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("global_sticker_");
                            sb2.append(i5);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            float f8 = iArr3[0];
                            map3.put(strRelease2, c1223350hpa.LJ(new RectF(f8, iArr3[1], (view4.getWidth() * view4.getScaleX()) + f8, iArr3[1] + (view4.getHeight() * view4.getScaleY()))));
                        }
                        i5 = i6;
                    }
                }
            }
        }
    }
}
