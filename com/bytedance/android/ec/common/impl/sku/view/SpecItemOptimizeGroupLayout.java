package com.bytedance.android.ec.common.impl.sku.view;

import X.C0XNL;
import X.C348490Dee;
import X.C348520Deh;
import X.C349420Dg9;
import X.InterfaceC2262408mx;
import X.InterfaceC349240Dfr;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuLimit;
import com.bytedance.android.ec.core.abtest.ECExperiments;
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
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SpecItemOptimizeGroupLayout extends LinearLayoutCompat {
    public Context a;
    public C348490Dee b;
    public String[] c;
    public boolean d;
    public final List<C348520Deh> e;
    public final List<LinearLayout> f;
    public InterfaceC349240Dfr g;
    public final List<String> h;
    public final List<String> i;
    public final List<String> j;
    public final List<String> k;
    public InterfaceC2262408mx l;

    public final String[] getCheckedIdArray() {
        return this.c;
    }

    public final List<String> getFirstIdList() {
        return this.k;
    }

    public final List<String> getNameList() {
        return this.j;
    }

    public final CarAdaptComponent getCheckSkuCarAdapt() {
        C348490Dee c348490Dee;
        String[] strArr = this.c;
        if (strArr == null || (c348490Dee = this.b) == null) {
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
        String[] strArr = this.c;
        if (strArr == null || (c348490Dee = this.b) == null) {
            return null;
        }
        return c348490Dee.LJFF(strArr);
    }

    public final List<PromotionBenefitLabel> getSkuBenefitLabel() {
        C348490Dee c348490Dee = this.b;
        if (c348490Dee != null) {
            String[] strArr = this.c;
            Intrinsics.checkNotNull(strArr);
            return c348490Dee.LJI(strArr);
        }
        return null;
    }

    public final String getCheckSkuBigImageUrl() {
        C348490Dee c348490Dee;
        String[] strArr = this.c;
        if (strArr == null || (c348490Dee = this.b) == null) {
            return null;
        }
        Intrinsics.checkNotNull(strArr);
        return c348490Dee.LJII(strArr);
    }

    public final String getCheckSkuImageUrl() {
        C348490Dee c348490Dee;
        String[] strArr = this.c;
        if (strArr == null || (c348490Dee = this.b) == null) {
            return null;
        }
        Intrinsics.checkNotNull(strArr);
        return c348490Dee.LJIIIZ(strArr);
    }

    public final Long getCheckSkuPrice() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                return c348490Dee.LJIIJ(strArr);
            }
            return null;
        }
        return 0L;
    }

    public final Integer getCheckSkuPriceHedaerStyle() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                return c348490Dee.LIZLLL(strArr);
            }
            return null;
        }
        return -1;
    }

    public final String getCheckedId() {
        String[] strArr = this.c;
        if (strArr != null && this.b != null) {
            Intrinsics.checkNotNull(strArr);
            return C348490Dee.LIZIZ(strArr);
        }
        return null;
    }

    public final Boolean getCanAddCart() {
        C348490Dee c348490Dee;
        String[] strArr = this.c;
        if (strArr != null && (c348490Dee = this.b) != null) {
            Intrinsics.checkNotNull(strArr);
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
            if (skuItemInfoVO != null) {
                return skuItemInfoVO.getCanAddCart();
            }
            return null;
        }
        return null;
    }

    public final Integer getCheckSkuAtmosphereStyle() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getAtmosphereStyle();
                }
                return null;
            }
            return null;
        }
        return 0;
    }

    public final String getCheckSkuCampaignPriceHeader() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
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
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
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
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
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

    public final Long getCheckSkuFirstPrice() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getFirstPrice();
                }
                return null;
            }
            return null;
        }
        return 0L;
    }

    public final Boolean getCheckSkuFirstPriceIsUnderline() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getFirstPriceIsUnderline();
                }
                return null;
            }
            return null;
        }
        return Boolean.FALSE;
    }

    public final String getCheckSkuFirstPricePrefix() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getFirstPricePrefix();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final String getCheckSkuFirstPriceSpecDesc() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getFirstPriceSupplement();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final String getCheckSkuFirstPriceSuffix() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getFirstPriceSuffix();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final Long getCheckSkuHotMaxPrice() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getHotMaxPrice();
                }
                return null;
            }
            return null;
        }
        return 0L;
    }

    public final Long getCheckSkuHotMinPrice() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getHotMinPrice();
                }
                return null;
            }
            return null;
        }
        return 0L;
    }

    public final Long getCheckSkuOriginPrice() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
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

    public final Long getCheckSkuPriceType() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getPriceType();
                }
                return null;
            }
            return null;
        }
        return -1L;
    }

    public final Long getCheckSkuRegularPrice() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getRegularPrice();
                }
                return null;
            }
            return null;
        }
        return 0L;
    }

    public final Boolean getCheckSkuRegularPriceIsUnderline() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getRegularPriceIsUnderline();
                }
                return null;
            }
            return null;
        }
        return Boolean.FALSE;
    }

    public final String getCheckSkuRegularPricePrefix() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getRegularPricePrefix();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final String getCheckSkuRegularPriceSpecDesc() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getRegularPriceSupplement();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final String getCheckSkuRegularPriceSuffix() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getRegularPriceSuffix();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final Long getCheckSkuSecondPrice() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getSecondPrice();
                }
                return null;
            }
            return null;
        }
        return 0L;
    }

    public final Boolean getCheckSkuSecondPriceIsReducePrice() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getSecondPriceIsReducePrice();
                }
                return null;
            }
            return null;
        }
        return Boolean.FALSE;
    }

    public final Boolean getCheckSkuSecondPriceIsUnderline() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getSecondPriceIsUnderline();
                }
                return null;
            }
            return null;
        }
        return Boolean.FALSE;
    }

    public final String getCheckSkuSecondPricePrefix() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getSecondPricePrefix();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final String getCheckSkuSecondPriceSpecDesc() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getSecondPriceSupplement();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final String getCheckSkuSecondPriceSuffix() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee != null) {
                Intrinsics.checkNotNull(strArr);
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(strArr));
                if (skuItemInfoVO != null) {
                    return skuItemInfoVO.getSecondPriceSuffix();
                }
                return null;
            }
            return null;
        }
        return "";
    }

    public final String getCheckedSkuId() {
        String[] idArray;
        String id;
        C348490Dee c348490Dee = this.b;
        if (c348490Dee != null && (idArray = this.c) != null) {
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
        String[] strArr = this.c;
        if (strArr != null) {
            if (strArr[0] == null) {
                return 0;
            }
            List<String> list = this.k;
            if (list != null) {
                ArrayList arrayList = (ArrayList) list;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (TextUtils.equals(strArr[0], (CharSequence) arrayList.get(i))) {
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
        C348490Dee c348490Dee = this.b;
        if (c348490Dee != null && (idArray = this.c) != null && 1 != 0) {
            Intrinsics.checkNotNull(idArray);
            Intrinsics.checkNotNullParameter(idArray, "idArray");
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(idArray));
            if (skuItemInfoVO != null && (limitText = skuItemInfoVO.getLimitText()) != null && limitText.length() > 0) {
                return limitText;
            }
            return "";
        }
        return "";
    }

    public final String getNewBonusText() {
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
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
        String[] strArr = this.c;
        if (strArr != null) {
            C348490Dee c348490Dee = this.b;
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

    public final String getStockDesc() {
        String[] idArray;
        String stockDesc;
        C348490Dee c348490Dee = this.b;
        if (c348490Dee != null && (idArray = this.c) != null && 1 != 0) {
            Intrinsics.checkNotNull(idArray);
            Intrinsics.checkNotNullParameter(idArray, "idArray");
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) c348490Dee.LIZJ).get(C348490Dee.LJIIIIZZ(idArray));
            if (skuItemInfoVO != null && (stockDesc = skuItemInfoVO.getStockDesc()) != null) {
                return stockDesc;
            }
        }
        return "";
    }

    public final int getUncheckSpecOffset() {
        int i;
        String[] strArr = this.c;
        if (strArr != null) {
            int length = strArr.length;
            i = 0;
            while (true) {
                if (i < length) {
                    String str = strArr[i];
                    if (str == null || str.length() == 0) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
        } else {
            i = 0;
        }
        View view = (View) CollectionsKt___CollectionsKt.getOrNull(this.f, i);
        if (view == null) {
            return 0;
        }
        return view.getTop();
    }

    public final SkuLimit getCheckSkuLeastPurchaseCount() {
        String[] strArr;
        String[] strArr2;
        if (ECExperiments.LJJIJL()) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee == null || (strArr2 = this.c) == null) {
                return null;
            }
            Intrinsics.checkNotNull(strArr2);
            return c348490Dee.LIZJ(strArr2);
        }
        C348490Dee c348490Dee2 = this.b;
        if (c348490Dee2 != null && (strArr = this.c) != null) {
            Intrinsics.checkNotNull(strArr);
            SkuLimit skuLimitLIZJ = c348490Dee2.LIZJ(strArr);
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
        String[] strArr2;
        if (ECExperiments.LJJIJL()) {
            C348490Dee c348490Dee = this.b;
            if (c348490Dee == null || (strArr2 = this.c) == null) {
                return null;
            }
            Intrinsics.checkNotNull(strArr2);
            return c348490Dee.LJIIJJI(strArr2);
        }
        C348490Dee c348490Dee2 = this.b;
        if (c348490Dee2 != null && (strArr = this.c) != null) {
            Intrinsics.checkNotNull(strArr);
            SkuLimit skuLimitLJIIJJI = c348490Dee2.LJIIJJI(strArr);
            if (skuLimitLJIIJJI != null) {
                return skuLimitLJIIJJI;
            }
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new SkuLimit(Long.MAX_VALUE, PluginResourcesKt.string(context, R.string.__res_0x7f118314, Long.MAX_VALUE));
    }

    public final void setCheckedChangeListener(InterfaceC349240Dfr checkChangeListener) {
        Intrinsics.checkNotNullParameter(checkChangeListener, "checkChangeListener");
        this.g = checkChangeListener;
    }

    public final void setSpecGroupLogEventLogger(InterfaceC2262408mx logger) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SpecItemOptimizeGroupLayout", "com_bytedance_android_ec_common_impl_sku_view_SpecItemOptimizeGroupLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecItemOptimizeGroupLayout(Context context, C349420Dg9 mSkuStockData) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mSkuStockData, "mSkuStockData");
        this.a = context;
        setOrientation(1);
        this.e = new ArrayList();
        this.f = new ArrayList();
        new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01eb  */
    /* JADX WARN: Type inference failed for: r3v37, types: [X.0Df5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO r33, java.lang.String[] r34, int r35, java.lang.String r36, final com.bytedance.android.ec.common.impl.sku.SkuViewModel r37, java.lang.Integer r38) {
        /*
            Method dump skipped, instructions count: 1900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.view.SpecItemOptimizeGroupLayout.LIZIZ(com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO, java.lang.String[], int, java.lang.String, com.bytedance.android.ec.common.impl.sku.SkuViewModel, java.lang.Integer):void");
    }
}
