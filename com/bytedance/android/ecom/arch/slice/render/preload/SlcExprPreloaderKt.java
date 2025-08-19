package com.bytedance.android.ecom.arch.slice.render.preload;

import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprErrorInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindForConfig;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public final class SlcExprPreloaderKt {
    public static final void LIZIZ(SlcExprContext slcExprContext, SlcElement slcElement, SlcExprCacheManager slcExprCacheManager, Function1<? super SlcExprErrorInfo, Unit> function1) {
        try {
            SlcBindInfo slcBindInfo = slcElement.bindInfo;
            if (slcBindInfo != null) {
                LIZ(slcExprContext, slcBindInfo, slcExprCacheManager, function1);
            }
            Map<String, Object> props = slcElement.getProps();
            if (props != null) {
                for (Map.Entry<String, Object> entry : props.entrySet()) {
                    JsonTemplate.Companion companion = JsonTemplate.Companion;
                    String key = entry.getKey();
                    companion.getClass();
                    if (JsonTemplate.Companion.LIZIZ(key)) {
                        Object value = entry.getValue();
                        if (!(value instanceof String)) {
                            value = null;
                        }
                        String str = (String) value;
                        if (str != null) {
                            slcExprContext.preExecute(str, slcExprCacheManager, function1);
                        }
                    }
                }
            }
            List<SlcElement> elements = slcElement.getElements();
            if (elements != null) {
                Iterator<T> it = elements.iterator();
                while (it.hasNext()) {
                    LIZIZ(slcExprContext, (SlcElement) it.next(), slcExprCacheManager, function1);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.pre1.SlcExprPreloaderKt", "preExecuteTemplate", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th, null);
        }
    }

    public static final void LIZ(SlcExprContext slcExprContext, SlcBindInfo slcBindInfo, SlcExprCacheManager slcExprCacheManager, Function1<? super SlcExprErrorInfo, Unit> function1) {
        Map<String, String> map = slcBindInfo.LIZ;
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                slcExprContext.preExecute(it.next().getValue(), slcExprCacheManager, function1);
            }
        }
        Map<String, String> map2 = slcBindInfo.LIZIZ;
        if (map2 != null) {
            Iterator<Map.Entry<String, String>> it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                slcExprContext.preExecute(it2.next().getValue(), slcExprCacheManager, function1);
            }
        }
        String str = slcBindInfo.LJ;
        if (str != null) {
            slcExprContext.preExecute(str, slcExprCacheManager, function1);
        }
        String str2 = slcBindInfo.LJFF;
        if (str2 != null) {
            slcExprContext.preExecute(str2, slcExprCacheManager, function1);
        }
        Map<String, String> map3 = slcBindInfo.LJI;
        if (map3 != null) {
            Iterator<Map.Entry<String, String>> it3 = map3.entrySet().iterator();
            while (it3.hasNext()) {
                slcExprContext.preExecute(it3.next().getValue(), slcExprCacheManager, function1);
            }
        }
        Map<String, String> map4 = slcBindInfo.LIZJ;
        if (map4 != null) {
            Iterator<Map.Entry<String, String>> it4 = map4.entrySet().iterator();
            while (it4.hasNext()) {
                slcExprContext.preExecute(it4.next().getValue(), slcExprCacheManager, function1);
            }
        }
        Map<String, String> map5 = slcBindInfo.LJIIJJI;
        if (map5 != null) {
            Iterator<Map.Entry<String, String>> it5 = map5.entrySet().iterator();
            while (it5.hasNext()) {
                slcExprContext.preExecute(it5.next().getValue(), slcExprCacheManager, function1);
            }
        }
        Map<String, String> map6 = slcBindInfo.LJII;
        if (map6 != null) {
            Iterator<Map.Entry<String, String>> it6 = map6.entrySet().iterator();
            while (it6.hasNext()) {
                slcExprContext.preExecute(it6.next().getValue(), slcExprCacheManager, function1);
            }
        }
        SlcBindForConfig slcBindForConfig = slcBindInfo.LIZLLL;
        if (slcBindForConfig != null) {
            slcExprContext.preExecute(slcBindForConfig.LIZLLL, slcExprCacheManager, function1);
            slcExprContext.preExecute(slcBindForConfig.LJ, slcExprCacheManager, function1);
            slcExprContext.preExecute(slcBindForConfig.LIZJ, slcExprCacheManager, function1);
        }
        String str3 = slcBindInfo.LJIIJ;
        if (str3 != null && str3.length() != 0) {
            slcExprContext.preExecute(slcBindInfo.LJIIJ, slcExprCacheManager, function1);
        }
        String str4 = slcBindInfo.LJIIIIZZ;
        if (str4 != null && str4.length() != 0) {
            slcExprContext.preExecute(slcBindInfo.LJIIIIZZ, slcExprCacheManager, function1);
        }
    }
}
