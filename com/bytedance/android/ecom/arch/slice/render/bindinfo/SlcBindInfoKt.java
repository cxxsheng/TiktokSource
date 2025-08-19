package com.bytedance.android.ecom.arch.slice.render.bindinfo;

import X.C02B1;
import X.C321030CbS;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class SlcBindInfoKt {
    public static final List<SlcElement> LIZIZ(List<SlcElement> list, SlcTemplateContext slcTemplateContext, Map<String, ? extends Object> map) {
        SlcBindForConfig slcBindForConfig;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                SlcElement slcElement = list.get(i);
                SlcBindInfo slcBindInfo = slcElement.bindInfo;
                if (slcBindInfo != null && (slcBindForConfig = slcBindInfo.LIZLLL) != null) {
                    arrayList.addAll(LIZ(slcElement, slcTemplateContext, slcBindForConfig, map));
                } else {
                    arrayList.add(slcElement);
                }
            }
        }
        return arrayList;
    }

    public static final Map<String, Object> LIZJ(Map<String, ? extends Object> map, SlcBindForConfig slcBindForConfig, C321030CbS c321030CbS) {
        if (c321030CbS == null) {
            SlcDebug.assertNotPossible(null, AFLambdaS303S0000000_7.get$arr$(235));
            return map;
        }
        HashMap map2 = new HashMap((int) (((map.size() + 2) / 0.75f) + 1.0f));
        map2.putAll(map);
        map2.put(slcBindForConfig.LIZ, Integer.valueOf(c321030CbS.LIZ));
        map2.put(slcBindForConfig.LIZIZ, c321030CbS.LIZIZ);
        return map2;
    }

    public static final List<SlcElement> LIZ(SlcElement slcElement, SlcTemplateContext slcTemplateContext, final SlcBindForConfig slcBindForConfig, Map<String, ? extends Object> map) {
        boolean z;
        final Object objEvaluate;
        final Object objEvaluate2;
        final Object objEvaluate3;
        int iIntValue;
        int iIntValue2;
        List list;
        Object orNull;
        int i = 0;
        if (slcBindForConfig.LIZJ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            objEvaluate = null;
        } else {
            objEvaluate = slcTemplateContext.getRenderContext().getExprContext().evaluate(slcBindForConfig.LIZJ, map, slcTemplateContext.exprFailCallback);
        }
        if (slcBindForConfig.LIZLLL.length() == 0) {
            objEvaluate2 = 0;
        } else {
            objEvaluate2 = slcTemplateContext.getRenderContext().getExprContext().evaluate(slcBindForConfig.LIZLLL, map, slcTemplateContext.exprFailCallback);
        }
        if (slcBindForConfig.LJ.length() == 0) {
            objEvaluate3 = Integer.valueOf(C02B1.LIZIZ(objEvaluate));
        } else {
            objEvaluate3 = slcTemplateContext.getRenderContext().getExprContext().evaluate(slcBindForConfig.LJ, map, slcTemplateContext.exprFailCallback);
        }
        if (objEvaluate2 instanceof Number) {
            iIntValue = ((Number) objEvaluate2).intValue();
        } else {
            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfoKt$expandForElements$startInt$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SlcFlexElementView:exec for: start not a valid Number: ");
                    sb.append(objEvaluate2);
                    sb.append(", expr:");
                    sb.append(slcBindForConfig.LIZLLL);
                    return StringBuilderCache.release(sb);
                }
            });
            iIntValue = 0;
        }
        if (objEvaluate3 instanceof Number) {
            iIntValue2 = ((Number) objEvaluate3).intValue();
        } else {
            SlcLogUtil.INSTANCE.e(new Function1<SlcLogBuilder, Unit>() { // from class: com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfoKt$expandForElements$endInt$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SlcLogBuilder slcLogBuilder) {
                    SlcLogBuilder slcLogBuilder2 = slcLogBuilder;
                    slcLogBuilder2.setTag("SlcBindInfo");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SlcFlexElementView:exec for: end not a valid Number: ");
                    sb.append(objEvaluate3);
                    sb.append(", expr:");
                    sb.append(slcBindForConfig.LJ);
                    slcLogBuilder2.setMsg(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            });
            iIntValue2 = 0;
        }
        if (objEvaluate != null && !(objEvaluate instanceof List)) {
            SlcLogUtil.INSTANCE.e(new Function1<SlcLogBuilder, Unit>() { // from class: com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfoKt$expandForElements$targetList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SlcLogBuilder slcLogBuilder) {
                    SlcLogBuilder slcLogBuilder2 = slcLogBuilder;
                    slcLogBuilder2.setTag("SlcBindInfo");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SlcFlexElementView:exec for: items not a valid List: ");
                    sb.append(objEvaluate);
                    sb.append(", expr:");
                    sb.append(slcBindForConfig.LIZJ);
                    slcLogBuilder2.setMsg(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            });
            list = null;
        } else {
            if (!(objEvaluate instanceof List)) {
                objEvaluate = null;
            }
            list = (List) objEvaluate;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = iIntValue; i2 < iIntValue2; i2++) {
            if (list != null) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(list, i2);
            } else {
                orNull = null;
            }
            SlcElement slcElementDeepClone = slcElement.deepClone();
            long j = slcElement.itemKey;
            if (i2 != iIntValue) {
                j = ((j + 100) * 10) + i;
            }
            i++;
            slcElementDeepClone.itemKey = j;
            slcElementDeepClone.forConfigValue = new C321030CbS(i2, orNull);
            arrayList.add(slcElementDeepClone);
        }
        return arrayList;
    }
}
