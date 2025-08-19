package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuLimit;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348470Dec extends LinearLayoutCompat {
    public final InterfaceC349030DfW a;
    public Context b;
    public C348490Dee c;
    public String[] d;
    public final List<C348480Ded> e;
    public final List<View> f;
    public InterfaceC349260Dft g;
    public List<String> h;
    public List<String> i;
    public List<String> j;
    public List<String> k;
    public InterfaceC349280Dfv l;

    public final String[] getCheckedIdArray() {
        return this.d;
    }

    public final List<String> getFirstIdList() {
        return this.k;
    }

    public final List<String> getNameList() {
        return this.j;
    }

    public final CarAdaptComponent getCheckSkuCarAdapt() {
        C348490Dee c348490Dee;
        String[] strArr = this.d;
        if (strArr == null || (c348490Dee = this.c) == null) {
            return null;
        }
        return c348490Dee.LJ(strArr);
    }

    public final List<String> getImageUrlList() {
        List<String> list = this.i;
        if (!(!list.isEmpty())) {
            return this.h;
        }
        return list;
    }

    public final Long getRealStock() {
        C348490Dee c348490Dee;
        String[] strArr = this.d;
        if (strArr == null || (c348490Dee = this.c) == null) {
            return null;
        }
        return c348490Dee.LJFF(strArr);
    }

    public final List<PromotionBenefitLabel> getSkuBenefitLabel() {
        C348490Dee c348490Dee = this.c;
        if (c348490Dee != null) {
            String[] strArr = this.d;
            Intrinsics.checkNotNull(strArr);
            return c348490Dee.LJI(strArr);
        }
        return null;
    }

    public final String getCheckSkuBigImageUrl() {
        C348490Dee c348490Dee;
        String[] strArr = this.d;
        if (strArr == null || (c348490Dee = this.c) == null) {
            return null;
        }
        Intrinsics.checkNotNull(strArr);
        return c348490Dee.LJII(strArr);
    }

    public final String getCheckSkuImageUrl() {
        C348490Dee c348490Dee;
        String[] strArr = this.d;
        if (strArr == null || (c348490Dee = this.c) == null) {
            return null;
        }
        Intrinsics.checkNotNull(strArr);
        return c348490Dee.LJIIIZ(strArr);
    }

    public final Long getCheckSkuPrice() {
        String[] strArr = this.d;
        if (strArr != null) {
            C348490Dee c348490Dee = this.c;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                return c348490Dee.LJIIJ(strArr);
            }
            return null;
        }
        return 0L;
    }

    public final Integer getCheckSkuPriceHedaerStyle() {
        String[] strArr = this.d;
        if (strArr != null) {
            C348490Dee c348490Dee = this.c;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                return c348490Dee.LIZLLL(strArr);
            }
            return null;
        }
        return -1;
    }

    public final String getCheckedId() {
        String[] strArr = this.d;
        if (strArr != null && this.c != null) {
            Intrinsics.checkNotNull(strArr);
            return C348490Dee.LIZIZ(strArr);
        }
        return null;
    }

    public final String getCheckSkuCampaignPriceHeader() {
        String[] strArr = this.d;
        if (strArr != null) {
            C348490Dee c348490Dee = this.c;
            if (c348490Dee == null) {
                return null;
            }
            Intrinsics.checkNotNull(strArr);
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
            if (skuItemInfoVO == null) {
                return null;
            }
            return skuItemInfoVO.getCampaignPriceHeader();
        }
        return "";
    }

    public final Long getCheckSkuDiscountPrice() {
        String[] strArr = this.d;
        if (strArr != null) {
            C348490Dee c348490Dee = this.c;
            if (c348490Dee == null) {
                return null;
            }
            Intrinsics.checkNotNull(strArr);
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
            if (skuItemInfoVO == null) {
                return null;
            }
            return skuItemInfoVO.getDiscountPrice();
        }
        return 0L;
    }

    public final String getCheckSkuDiscountPriceText() {
        String[] strArr = this.d;
        if (strArr != null) {
            C348490Dee c348490Dee = this.c;
            if (c348490Dee == null) {
                return null;
            }
            Intrinsics.checkNotNull(strArr);
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
            if (skuItemInfoVO == null) {
                return null;
            }
            return skuItemInfoVO.getDiscountPriceText();
        }
        return "";
    }

    public final SkuLimit getCheckSkuLeastPurchaseCount() {
        String[] strArr;
        C348490Dee c348490Dee = this.c;
        if (c348490Dee != null && (strArr = this.d) != null && 1 != 0) {
            Intrinsics.checkNotNull(strArr);
            SkuLimit skuLimitLIZJ = c348490Dee.LIZJ(strArr);
            if (skuLimitLIZJ != null && skuLimitLIZJ.getCount() >= 1) {
                return skuLimitLIZJ;
            }
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new SkuLimit(1L, PluginResourcesKt.string(context, R.string.__res_0x7f118315, 1));
    }

    public final SkuLimit getCheckSkuMaxPurchaseCount() {
        String[] strArr;
        C348490Dee c348490Dee = this.c;
        if (c348490Dee != null && (strArr = this.d) != null) {
            Intrinsics.checkNotNull(strArr);
            SkuLimit skuLimitLJIIJJI = c348490Dee.LJIIJJI(strArr);
            if (skuLimitLJIIJJI != null) {
                return skuLimitLJIIJJI;
            }
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new SkuLimit(Long.MAX_VALUE, PluginResourcesKt.string(context, R.string.__res_0x7f118314, Long.MAX_VALUE));
    }

    public final Long getCheckSkuOriginPrice() {
        String[] strArr = this.d;
        if (strArr != null) {
            C348490Dee c348490Dee = this.c;
            if (c348490Dee == null) {
                return null;
            }
            Intrinsics.checkNotNull(strArr);
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
            if (skuItemInfoVO == null) {
                return null;
            }
            return skuItemInfoVO.getMarketPrice();
        }
        return 0L;
    }

    public final String getCheckedSkuId() {
        String[] idArray;
        String id;
        C348490Dee c348490Dee = this.c;
        if (c348490Dee != null && (idArray = this.d) != null) {
            Intrinsics.checkNotNull(idArray);
            Intrinsics.checkNotNullParameter(idArray, "idArray");
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(idArray));
            if (skuItemInfoVO != null && (id = skuItemInfoVO.getId()) != null) {
                return id;
            }
        }
        return "";
    }

    public final int getCurrentPosition() {
        String[] strArr = this.d;
        if (strArr != null) {
            if (strArr[0] == null) {
                return 0;
            }
            List<String> list = this.k;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (TextUtils.equals(strArr[0], list.get(i))) {
                        return i + 1;
                    }
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public final String getLimitText() {
        String[] idArray;
        String limitText;
        C348490Dee c348490Dee = this.c;
        if (c348490Dee != null && (idArray = this.d) != null) {
            Intrinsics.checkNotNull(idArray);
            Intrinsics.checkNotNullParameter(idArray, "idArray");
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(idArray));
            if (skuItemInfoVO != null && (limitText = skuItemInfoVO.getLimitText()) != null && limitText.length() > 0) {
                return limitText;
            }
        }
        C348490Dee c348490Dee2 = this.c;
        if (c348490Dee2 == null) {
            return null;
        }
        return c348490Dee2.LIZIZ;
    }

    public final String getNewBonusText() {
        String[] strArr = this.d;
        if (strArr != null) {
            C348490Dee c348490Dee = this.c;
            if (c348490Dee == null) {
                return null;
            }
            Intrinsics.checkNotNull(strArr);
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
            if (skuItemInfoVO == null) {
                return null;
            }
            return skuItemInfoVO.getNewBonusText();
        }
        return "";
    }

    public final Object getSelectEPInfo() {
        String[] strArr = this.d;
        if (strArr != null) {
            C348490Dee c348490Dee = this.c;
            if (c348490Dee == null) {
                return null;
            }
            Intrinsics.checkNotNull(strArr);
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
            if (skuItemInfoVO == null) {
                return null;
            }
            return skuItemInfoVO.getEpInfo();
        }
        return "";
    }

    public final void setCheckedChangeListener(InterfaceC349260Dft checkChangeListener) {
        Intrinsics.checkNotNullParameter(checkChangeListener, "checkChangeListener");
        this.g = checkChangeListener;
    }

    public final void setSpecGroupLogEventLogger(InterfaceC349280Dfv logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.l = logger;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SpecItemGroupLayout", "com_bytedance_android_ec_common_impl_sku_view_SpecItemGroupLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348470Dec(Context context, C349040DfX mSkuStockData) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mSkuStockData, "mSkuStockData");
        this.a = mSkuStockData;
        this.b = context;
        setOrientation(1);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0405  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO r29, java.lang.String[] r30, int r31, java.lang.String r32, java.lang.Integer r33) {
        /*
            Method dump skipped, instructions count: 1129
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348470Dec.LIZIZ(com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO, java.lang.String[], int, java.lang.String, java.lang.Integer):void");
    }
}
