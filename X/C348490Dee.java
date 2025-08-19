package X;

import android.text.TextUtils;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuLimit;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.ec.model.sku.SkuStatusDetail;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0Dee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348490Dee {
    public final SkuLimit LIZ;
    public final String LIZIZ;
    public final Map<String, SkuItemInfoVO> LIZJ;

    public final boolean LIZ(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(LJIIIIZZ(idArray));
        if (skuItemInfoVO != null) {
            return skuItemInfoVO.getCanSelect();
        }
        return false;
    }

    public final Integer LIZLLL(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(LJIIIIZZ(idArray));
        if (skuItemInfoVO != null) {
            return Integer.valueOf(skuItemInfoVO.getPriceHeaderStyle());
        }
        return null;
    }

    public final CarAdaptComponent LJ(String[] idArray) {
        SkuItemInfoVO skuItemInfoVO;
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        String strLJIIIIZZ = LJIIIIZZ(idArray);
        if (strLJIIIIZZ != null && (skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(strLJIIIIZZ)) != null) {
            return skuItemInfoVO.getCarAdaptComponent();
        }
        return null;
    }

    public final Long LJFF(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(LJIIIIZZ(idArray));
        if (skuItemInfoVO != null) {
            return Long.valueOf(skuItemInfoVO.getStockNum());
        }
        return null;
    }

    public final String LJII(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(LJIIIIZZ(idArray));
        if (skuItemInfoVO != null) {
            return skuItemInfoVO.getBigImageUrl();
        }
        return null;
    }

    public final String LJIIIZ(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(LJIIIIZZ(idArray));
        if (skuItemInfoVO != null) {
            return skuItemInfoVO.getImageUrl();
        }
        return null;
    }

    public final Long LJIIJ(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(LJIIIIZZ(idArray));
        if (skuItemInfoVO != null) {
            return Long.valueOf(skuItemInfoVO.getPrice());
        }
        return null;
    }

    public static String LIZIZ(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        StringBuilder sb = new StringBuilder();
        for (String str : idArray) {
            if (str == null) {
                return null;
            }
            sb.append(str);
            sb.append("_");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static String LJIIIIZZ(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        StringBuilder sb = new StringBuilder();
        for (String str : idArray) {
            if (str == null) {
                sb.append("0");
            } else {
                sb.append(str);
            }
            sb.append("_");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final List<PromotionBenefitLabel> LJI(String[] idArray) {
        List<PromotionBenefitLabel> benefitLabels;
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        String strLJIIIIZZ = LJIIIIZZ(idArray);
        if (Intrinsics.areEqual(strLJIIIIZZ, "0")) {
            return null;
        }
        SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(strLJIIIIZZ);
        if (skuItemInfoVO == null || (benefitLabels = skuItemInfoVO.getBenefitLabels()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return benefitLabels;
    }

    public final SkuLimit LIZJ(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        String strLJIIIIZZ = LJIIIIZZ(idArray);
        if (ECExperiments.LJJIJL()) {
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(strLJIIIIZZ);
            if (skuItemInfoVO != null) {
                return new SkuLimit(skuItemInfoVO.getLowerLimit(), skuItemInfoVO.getLowerLimitToast());
            }
            return null;
        }
        SkuItemInfoVO skuItemInfoVO2 = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(strLJIIIIZZ);
        if (skuItemInfoVO2 == null) {
            return this.LIZ;
        }
        return new SkuLimit(skuItemInfoVO2.getLowerLimit(), skuItemInfoVO2.getLowerLimitToast());
    }

    public final SkuLimit LJIIJJI(String[] idArray) {
        Intrinsics.checkNotNullParameter(idArray, "idArray");
        String strLJIIIIZZ = LJIIIIZZ(idArray);
        long jLongValue = Long.MAX_VALUE;
        if (ECExperiments.LJJIJL()) {
            SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(strLJIIIIZZ);
            if (skuItemInfoVO != null) {
                Long userLimit = skuItemInfoVO.getUserLimit();
                if (userLimit != null) {
                    jLongValue = userLimit.longValue();
                }
                return new SkuLimit(jLongValue, skuItemInfoVO.getUpperLimitToast());
            }
            return null;
        }
        SkuItemInfoVO skuItemInfoVO2 = (SkuItemInfoVO) ((LinkedHashMap) this.LIZJ).get(strLJIIIIZZ);
        if (skuItemInfoVO2 == null) {
            return this.LIZ;
        }
        Long userLimit2 = skuItemInfoVO2.getUserLimit();
        if (userLimit2 != null) {
            jLongValue = userLimit2.longValue();
        }
        return new SkuLimit(jLongValue, skuItemInfoVO2.getUpperLimitToast());
    }

    public C348490Dee(Map skuInfoMap, Map skuImageMap, Map map, SkuLimit noSelectedSkuUpperLimit, SkuLimit noSelectedSkuLowerLimit, String str) {
        List listEmptyList;
        SkuItemInfoVO skuItemInfoVO;
        Intrinsics.checkNotNullParameter(skuInfoMap, "skuInfoMap");
        Intrinsics.checkNotNullParameter(skuImageMap, "skuImageMap");
        Intrinsics.checkNotNullParameter(noSelectedSkuUpperLimit, "noSelectedSkuUpperLimit");
        Intrinsics.checkNotNullParameter(noSelectedSkuLowerLimit, "noSelectedSkuLowerLimit");
        this.LIZ = noSelectedSkuLowerLimit;
        this.LIZIZ = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : skuInfoMap.entrySet()) {
            String str2 = (String) entry.getKey();
            SkuItemInfoVO skuItemInfoVO2 = (SkuItemInfoVO) entry.getValue();
            List<String> listSplit = new Regex("_").split(str2, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            int length = strArr.length;
            int i = 1 << length;
            for (int i2 = 0; i2 < i; i2++) {
                skuStatusDetail = null;
                SkuStatusDetail skuStatusDetail = null;
                String strRelease = "";
                int i3 = 0;
                String str3 = null;
                while (i3 < length) {
                    if (((i2 >> i3) & 1) == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append("0");
                        sb.append("_");
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        str3 = i3 == 0 ? strArr[0] : str3;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(strArr[i3]);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease2);
                        sb3.append("_");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    i3++;
                }
                String strSubstring = strRelease.substring(0, strRelease.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                SkuItemInfoVO skuItemInfoVO3 = (SkuItemInfoVO) linkedHashMap.get(strSubstring);
                if (skuItemInfoVO3 != null) {
                    skuItemInfoVO3.setStockNum(skuItemInfoVO3.getStockNum() + skuItemInfoVO2.getStockNum());
                    if (!skuItemInfoVO3.getCanSelect()) {
                        skuItemInfoVO3.setCanSelect(skuItemInfoVO2.getCanSelect());
                    }
                    SkuStatusDetail skuStatusDetail2 = skuItemInfoVO3.getSkuStatusDetail();
                    if (skuStatusDetail2 != null && skuStatusDetail2.equals(skuItemInfoVO2.getSkuStatusDetail())) {
                        skuStatusDetail = skuItemInfoVO3.getSkuStatusDetail();
                    }
                    skuItemInfoVO3.setSkuStatusDetail(skuStatusDetail);
                } else {
                    if (TextUtils.equals(strSubstring, str2)) {
                        skuItemInfoVO = skuItemInfoVO2;
                    } else {
                        skuItemInfoVO = new SkuItemInfoVO("", skuItemInfoVO2.getStockNum(), null, -1L, -1L, null, "", Long.valueOf(noSelectedSkuUpperLimit.getCount()), noSelectedSkuLowerLimit.getCount(), noSelectedSkuUpperLimit.getToast(), noSelectedSkuLowerLimit.getToast(), null, -1, null, null, "", -1, null, null, null, null, null, null, null, null, 0L, 0L, null, null, null, 0L, null, 0L, null, false, false, null, -1L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, Boolean.FALSE, null);
                        skuItemInfoVO.setStockNum(skuItemInfoVO2.getStockNum());
                        skuItemInfoVO.setCanSelect(skuItemInfoVO2.getCanSelect());
                        skuItemInfoVO.setSkuStatusDetail(skuItemInfoVO2.getSkuStatusDetail());
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        skuItemInfoVO.setImageUrl((String) skuImageMap.get(str3));
                        skuItemInfoVO.setBigImageUrl(map != null ? (String) map.get(str3) : null);
                    }
                    linkedHashMap.put(strSubstring, skuItemInfoVO);
                }
            }
        }
        this.LIZJ = linkedHashMap;
    }
}
