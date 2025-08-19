package X;

import android.graphics.RectF;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1706, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1706 implements C170K<String> {
    public final Map<String, C170M> LIZ;
    public final Map<String, C170M> LIZIZ;
    public final C0P7E LIZJ;
    public final float LIZLLL;
    public final Map<String, RectF> LJ;
    public final float LJFF;
    public final float LJI;
    public final Lazy LJII;

    @Override // X.C170K
    public final float LIZIZ() {
        return LJI() + LJ() + 0.0f;
    }

    @Override // X.C170K
    public final float LIZJ() {
        return LJFF() + LJII() + 0.0f;
    }

    public final List<RectF> LIZLLL() {
        return (List) this.LJII.getValue();
    }

    public final float LJFF() {
        Iterator<T> it = LIZLLL().iterator();
        if (it.hasNext()) {
            float fMin = ((RectF) it.next()).left;
            while (it.hasNext()) {
                fMin = Math.min(fMin, ((RectF) it.next()).left);
            }
            Float fValueOf = Float.valueOf(fMin);
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float LJI() {
        Iterator<T> it = LIZLLL().iterator();
        if (it.hasNext()) {
            float fMin = ((RectF) it.next()).top;
            while (it.hasNext()) {
                fMin = Math.min(fMin, ((RectF) it.next()).top);
            }
            Float fValueOf = Float.valueOf(fMin);
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final float LJ() {
        if (LIZLLL().isEmpty()) {
            return 0.0f;
        }
        Iterator<T> it = LIZLLL().iterator();
        if (it.hasNext()) {
            float fMax = ((RectF) it.next()).bottom;
            while (it.hasNext()) {
                fMax = Math.max(fMax, ((RectF) it.next()).bottom);
            }
            Iterator<T> it2 = LIZLLL().iterator();
            if (it2.hasNext()) {
                float fMin = ((RectF) it2.next()).top;
                while (it2.hasNext()) {
                    fMin = Math.min(fMin, ((RectF) it2.next()).top);
                }
                return fMax - fMin;
            }
            throw new NoSuchElementException();
        }
        throw new NoSuchElementException();
    }

    public final float LJII() {
        if (LIZLLL().isEmpty()) {
            return 0.0f;
        }
        Iterator<T> it = LIZLLL().iterator();
        if (it.hasNext()) {
            float fMax = ((RectF) it.next()).right;
            while (it.hasNext()) {
                fMax = Math.max(fMax, ((RectF) it.next()).right);
            }
            Iterator<T> it2 = LIZLLL().iterator();
            if (it2.hasNext()) {
                float fMin = ((RectF) it2.next()).left;
                while (it2.hasNext()) {
                    fMin = Math.min(fMin, ((RectF) it2.next()).left);
                }
                return fMax - fMin;
            }
            throw new NoSuchElementException();
        }
        throw new NoSuchElementException();
    }

    @Override // X.C170K
    public final RectF LIZ(String str) {
        return (RectF) ((LinkedHashMap) this.LJ).get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass1706(Map<String, ? extends C170M> mixStreamRegionMap, Map<String, ? extends C170M> audienceMixStreamRegionMap, C0P7E c0p7e, C20993616yp canvasTransform, float f) {
        Intrinsics.checkNotNullParameter(mixStreamRegionMap, "mixStreamRegionMap");
        Intrinsics.checkNotNullParameter(audienceMixStreamRegionMap, "audienceMixStreamRegionMap");
        Intrinsics.checkNotNullParameter(canvasTransform, "canvasTransform");
        this.LIZ = mixStreamRegionMap;
        this.LIZIZ = audienceMixStreamRegionMap;
        this.LIZJ = c0p7e;
        this.LIZLLL = f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mixStreamRegionMap);
        linkedHashMap.putAll(audienceMixStreamRegionMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            C170M c170m = (C170M) entry.getValue();
            linkedHashMap2.put(key, new RectF(c170m.LJFF(), c170m.LJI(), c170m.LJFF() + c170m.LJ(), c170m.LJI() + c170m.LIZ()));
        }
        List list = CollectionsKt___CollectionsKt.toList(linkedHashMap2.values());
        Iterator it = list.iterator();
        if (it.hasNext()) {
            float fMin = ((RectF) it.next()).left;
            while (it.hasNext()) {
                fMin = Math.min(fMin, ((RectF) it.next()).left);
            }
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                float fMin2 = ((RectF) it2.next()).top;
                while (it2.hasNext()) {
                    fMin2 = Math.min(fMin2, ((RectF) it2.next()).top);
                }
                Iterator it3 = list.iterator();
                if (it3.hasNext()) {
                    float fMax = ((RectF) it3.next()).right;
                    while (it3.hasNext()) {
                        fMax = Math.max(fMax, ((RectF) it3.next()).right);
                    }
                    Iterator it4 = list.iterator();
                    if (it4.hasNext()) {
                        float fMax2 = ((RectF) it4.next()).bottom;
                        while (it4.hasNext()) {
                            fMax2 = Math.max(fMax2, ((RectF) it4.next()).bottom);
                        }
                        RectF rectF = new RectF(fMin, fMin2, fMax, fMax2);
                        this.LJFF = fMin2;
                        this.LJI = fMin;
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
                        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                            linkedHashMap3.put(entry2.getKey(), new RectF(((RectF) entry2.getValue()).left - rectF.left, (((RectF) entry2.getValue()).top - rectF.top) / this.LIZLLL, (((RectF) entry2.getValue()).left - rectF.left) + ((RectF) entry2.getValue()).width(), ((((RectF) entry2.getValue()).top - rectF.top) + ((RectF) entry2.getValue()).height()) / this.LIZLLL));
                        }
                        this.LJ = linkedHashMap3;
                        this.LJII = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.170J
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.a.LJ).values());
                            }
                        });
                        return;
                    }
                    throw new NoSuchElementException();
                }
                throw new NoSuchElementException();
            }
            throw new NoSuchElementException();
        }
        throw new NoSuchElementException();
    }
}
