package X;

import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.ModulePreferenceExp;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.SlidePhase;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t42, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655150t42 {
    public final C780160UcF LIZ;
    public final int LIZIZ;
    public final ConcurrentHashMap<SlidePhase, C1655160t43> LIZJ;
    public C962470b2o LIZLLL;

    public final boolean LJ() {
        C962470b2o c962470b2o = this.LIZLLL;
        if (c962470b2o != null) {
            if (c962470b2o.LIZIZ == 1 || c962470b2o.LIZIZ % this.LIZIZ == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Map<String, Object> LIZ() {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C780160UcF c780160UcF = this.LIZ;
        String str2 = null;
        if (c780160UcF != null) {
            str = c780160UcF.LIZIZ;
        } else {
            str = null;
        }
        linkedHashMap.put("event_type", str);
        C962470b2o c962470b2o = this.LIZLLL;
        if (c962470b2o != null) {
            numValueOf = Integer.valueOf(c962470b2o.LIZ);
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("position", numValueOf);
        C962470b2o c962470b2o2 = this.LIZLLL;
        if (c962470b2o2 != null) {
            numValueOf2 = Integer.valueOf(c962470b2o2.LIZIZ);
        } else {
            numValueOf2 = null;
        }
        linkedHashMap.put("bind_count", numValueOf2);
        C962470b2o c962470b2o3 = this.LIZLLL;
        if (c962470b2o3 != null) {
            str2 = c962470b2o3.LIZJ;
        }
        linkedHashMap.put("config_type", str2);
        return linkedHashMap;
    }

    public C1655150t42(C780160UcF pageParams) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.LIZ = pageParams;
        this.LIZIZ = ((Number) ModulePreferenceExp.LIZLLL.getValue()).intValue();
        this.LIZJ = new ConcurrentHashMap<>();
    }

    public final void LIZJ(SlidePhase slidePhase) {
        Intrinsics.checkNotNullParameter(slidePhase, "slidePhase");
        C780160UcF c780160UcF = this.LIZ;
        if (c780160UcF == null || c780160UcF.LIZIZ == null || !LJ()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        C1655160t43 c1655160t43 = this.LIZJ.get(slidePhase);
        if (c1655160t43 == null) {
            return;
        }
        this.LIZJ.put(slidePhase, new C1655160t43(c1655160t43.LIZ, Long.valueOf(jNanoTime)));
    }

    public final void LIZLLL(SlidePhase... slidePhase) {
        Intrinsics.checkNotNullParameter(slidePhase, "slidePhase");
        C780160UcF c780160UcF = this.LIZ;
        if (c780160UcF == null || c780160UcF.LIZIZ == null || !LJ()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        for (SlidePhase slidePhase2 : slidePhase) {
            this.LIZJ.put(slidePhase2, new C1655160t43(Long.valueOf(jNanoTime), 0L));
        }
    }

    public final void LIZIZ(SlidePhase slidePhase, long j) {
        Intrinsics.checkNotNullParameter(slidePhase, "slidePhase");
        C780160UcF c780160UcF = this.LIZ;
        if (c780160UcF != null && c780160UcF.LIZIZ != null) {
            this.LIZJ.put(slidePhase, new C1655160t43(0L, Long.valueOf(j)));
        }
    }
}
