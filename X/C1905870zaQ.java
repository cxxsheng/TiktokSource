package X;

import android.content.Context;
import android.util.AttributeSet;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.newdetail.component.AssignComponentByGecko;
import com.ss.android.ugc.aweme.newdetail.component.AssignSubComponentByParam;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailUgcEmptyTempoView;
import com.ss.android.ugc.aweme.newdetail.component.PoiTempoView;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0zaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905870zaQ {
    public final Map<String, Class<? extends PoiTempoView>> LIZ = new LinkedHashMap();
    public final Map<String, Class<? extends C1905800zaJ>> LIZIZ = new LinkedHashMap();

    public C1905870zaQ() {
        LIZJ(C1905950zaY.class, C1905830zaM.class);
        LIZJ(PoiDetailUgcEmptyTempoView.class, C1905840zaN.class);
        LIZJ(C1905940zaX.class, C1905820zaL.class);
    }

    public final PoiTempoView LIZIZ(Context context, String str) {
        PoiTempoView poiTempoView;
        Class cls = (Class) ((LinkedHashMap) this.LIZ).get(str);
        if (cls == null || (poiTempoView = (PoiTempoView) cls.getDeclaredConstructor(Context.class, AttributeSet.class, Integer.TYPE).newInstance(context, null, 0)) == null) {
            return null;
        }
        return poiTempoView;
    }

    public final void LIZJ(Class<? extends PoiTempoView> cls, Class<? extends C1905800zaJ> cls2) {
        AssignComponentByGecko assignComponentByGecko = (AssignComponentByGecko) cls.getAnnotation(AssignComponentByGecko.class);
        if (assignComponentByGecko != null) {
            Map<String, Class<? extends PoiTempoView>> map = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(assignComponentByGecko.channel());
            sb.append('/');
            sb.append(assignComponentByGecko.bundle());
            map.put(StringBuilderCache.release(sb), cls);
            Map<String, Class<? extends C1905800zaJ>> map2 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(assignComponentByGecko.channel());
            sb2.append('/');
            sb2.append(assignComponentByGecko.bundle());
            map2.put(StringBuilderCache.release(sb2), cls2);
        }
        AssignSubComponentByParam assignSubComponentByParam = (AssignSubComponentByParam) cls.getAnnotation(AssignSubComponentByParam.class);
        if (assignSubComponentByParam != null) {
            this.LIZ.put(assignSubComponentByParam.containerType(), cls);
            this.LIZIZ.put(assignSubComponentByParam.containerType(), cls2);
        }
    }

    public final C1905800zaJ LIZ(String str, DitoViewModel ditoViewModel, C1910320zhb c1910320zhb) {
        C1905800zaJ c1905800zaJ;
        Class cls = (Class) ((LinkedHashMap) this.LIZIZ).get(str);
        if (cls != null && (c1905800zaJ = (C1905800zaJ) cls.getDeclaredConstructor(DitoViewModel.class, C1910320zhb.class).newInstance(ditoViewModel, c1910320zhb)) != null) {
            return c1905800zaJ;
        }
        return null;
    }
}
