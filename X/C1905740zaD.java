package X;

import android.content.Context;
import android.util.AttributeSet;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.host.tempo.view.AssignComponentByGecko;
import com.bytedance.locallife.host.tempo.view.AssignSubComponentByParam;
import com.bytedance.locallife.host.tempo.view.PoiTempoView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0zaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905740zaD {
    public final Map<String, Class<? extends PoiTempoView>> LIZ;
    public final Map<String, Class<? extends C1905700za9>> LIZIZ;

    public C1905740zaD() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.LIZIZ = linkedHashMap2;
        AssignComponentByGecko assignComponentByGecko = (AssignComponentByGecko) C1905960zaZ.class.getAnnotation(AssignComponentByGecko.class);
        if (assignComponentByGecko != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(assignComponentByGecko.channel());
            sb.append('/');
            sb.append(assignComponentByGecko.bundle());
            linkedHashMap.put(StringBuilderCache.release(sb), C1905960zaZ.class);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(assignComponentByGecko.channel());
            sb2.append('/');
            sb2.append(assignComponentByGecko.bundle());
            linkedHashMap2.put(StringBuilderCache.release(sb2), C1905710zaA.class);
        }
        AssignSubComponentByParam assignSubComponentByParam = (AssignSubComponentByParam) C1905960zaZ.class.getAnnotation(AssignSubComponentByParam.class);
        if (assignSubComponentByParam != null) {
            linkedHashMap.put(assignSubComponentByParam.containerType(), C1905960zaZ.class);
            linkedHashMap2.put(assignSubComponentByParam.containerType(), C1905710zaA.class);
        }
    }

    public final PoiTempoView LIZIZ(Context context, String str) {
        PoiTempoView poiTempoView;
        Class cls = (Class) ((LinkedHashMap) this.LIZ).get(str);
        if (cls == null || (poiTempoView = (PoiTempoView) cls.getDeclaredConstructor(Context.class, AttributeSet.class, Integer.TYPE).newInstance(context, null, 0)) == null) {
            return null;
        }
        return poiTempoView;
    }

    public final C1905700za9 LIZ(String str, DitoViewModel ditoViewModel, C1910330zhc c1910330zhc) {
        C1905700za9 c1905700za9;
        Class cls = (Class) ((LinkedHashMap) this.LIZIZ).get(str);
        if (cls != null && (c1905700za9 = (C1905700za9) cls.getDeclaredConstructor(DitoViewModel.class, C1910330zhc.class).newInstance(ditoViewModel, c1910330zhc)) != null) {
            return c1905700za9;
        }
        return null;
    }
}
