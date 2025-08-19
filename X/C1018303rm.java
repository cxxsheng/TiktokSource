package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1018303rm {
    public final List<View> LIZ;
    public final List<View> LIZIZ;
    public final Map<View, Float> LIZJ;
    public final Map<View, Object> LIZLLL;
    public final Map<ImageView, Function1<View, Bitmap>> LJ;
    public final Map<String, Integer> LJFF;
    public final Map<String, Integer> LJI;
    public final Map<String, Float> LJII;
    public final Map<String, Drawable> LJIIIIZZ;
    public final Map<String, Bitmap> LJIIIZ;

    public C1018303rm() {
        this(null, null, null, null, null, 31);
    }

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1018303rm) {
            return CheckNpe.checkEqual(((C1018303rm) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewStateChanges:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final void LIZJ() {
        ((LinkedHashMap) this.LJFF).clear();
        ((LinkedHashMap) this.LJI).clear();
        ((LinkedHashMap) this.LJII).clear();
        ((LinkedHashMap) this.LJIIIIZZ).clear();
        ((LinkedHashMap) this.LJIIIZ).clear();
    }

    public final void LIZ() {
        for (View view : this.LIZ) {
            if (view != null) {
                view.setVisibility(0);
            }
        }
        for (View view2 : this.LIZIZ) {
            if (view2 != null) {
                view2.setVisibility(4);
            }
        }
        for (Map.Entry<View, Float> entry : this.LIZJ.entrySet()) {
            View key = entry.getKey();
            float fFloatValue = entry.getValue().floatValue();
            if (key != null) {
                key.setAlpha(fFloatValue);
            }
        }
        for (Map.Entry<View, Object> entry2 : this.LIZLLL.entrySet()) {
            View key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (key2 != null) {
                if (value instanceof Drawable) {
                    key2.setBackground((Drawable) value);
                } else if (value instanceof Integer) {
                    key2.setBackgroundResource(((Number) value).intValue());
                }
            }
        }
        for (Map.Entry<ImageView, Function1<View, Bitmap>> entry3 : this.LJ.entrySet()) {
            ImageView key3 = entry3.getKey();
            Function1<View, Bitmap> value2 = entry3.getValue();
            if (key3 != null) {
                key3.setImageBitmap(value2.invoke(key3));
            }
        }
    }

    public final void LIZIZ() {
        for (View view : CollectionsKt___CollectionsKt.filterNotNull(this.LIZ)) {
            this.LJFF.put(String.valueOf(view.hashCode()), Integer.valueOf(view.getVisibility()));
        }
        for (View view2 : CollectionsKt___CollectionsKt.filterNotNull(this.LIZIZ)) {
            this.LJI.put(String.valueOf(view2.hashCode()), Integer.valueOf(view2.getVisibility()));
        }
        Iterator<Map.Entry<View, Float>> it = this.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            View key = it.next().getKey();
            if (key != null) {
                this.LJII.put(String.valueOf(key.hashCode()), Float.valueOf(key.getAlpha()));
            }
        }
        Iterator<Map.Entry<View, Object>> it2 = this.LIZLLL.entrySet().iterator();
        while (it2.hasNext()) {
            View key2 = it2.next().getKey();
            if (key2 != null) {
                this.LJIIIIZZ.put(String.valueOf(key2.hashCode()), key2.getBackground());
            }
        }
        Iterator<Map.Entry<ImageView, Function1<View, Bitmap>>> it3 = this.LJ.entrySet().iterator();
        while (it3.hasNext()) {
            ImageView key3 = it3.next().getKey();
            if (key3 != null) {
                this.LJIIIZ.put(String.valueOf(key3.hashCode()), null);
            }
        }
    }

    public final void LJ() {
        Object next;
        Integer numValueOf;
        Object next2;
        Integer numValueOf2;
        Object next3;
        Integer numValueOf3;
        Object next4;
        Integer numValueOf4;
        Integer numValueOf5;
        Iterator it = ((LinkedHashMap) this.LJFF).entrySet().iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            Iterator<T> it2 = this.LIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next5 = it2.next();
                if (next5 != null) {
                    numValueOf5 = Integer.valueOf(next5.hashCode());
                } else {
                    numValueOf5 = null;
                }
                if (Intrinsics.areEqual(String.valueOf(numValueOf5), key)) {
                    obj = next5;
                    break;
                }
            }
            View view = (View) obj;
            if (view != null) {
                view.setVisibility(iIntValue);
            }
        }
        for (Map.Entry entry2 : ((LinkedHashMap) this.LJI).entrySet()) {
            Object key2 = entry2.getKey();
            int iIntValue2 = ((Number) entry2.getValue()).intValue();
            Iterator<T> it3 = this.LIZIZ.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next4 = it3.next();
                    if (next4 != null) {
                        numValueOf4 = Integer.valueOf(next4.hashCode());
                    } else {
                        numValueOf4 = null;
                    }
                    if (Intrinsics.areEqual(String.valueOf(numValueOf4), key2)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            View view2 = (View) next4;
            if (view2 != null) {
                view2.setVisibility(iIntValue2);
            }
        }
        for (Map.Entry entry3 : ((LinkedHashMap) this.LJII).entrySet()) {
            Object key3 = entry3.getKey();
            float fFloatValue = ((Number) entry3.getValue()).floatValue();
            Iterator<T> it4 = this.LIZJ.keySet().iterator();
            while (true) {
                if (it4.hasNext()) {
                    next3 = it4.next();
                    if (next3 != null) {
                        numValueOf3 = Integer.valueOf(next3.hashCode());
                    } else {
                        numValueOf3 = null;
                    }
                    if (Intrinsics.areEqual(String.valueOf(numValueOf3), key3)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            View view3 = (View) next3;
            if (view3 != null) {
                view3.setAlpha(fFloatValue);
            }
        }
        for (Map.Entry entry4 : ((LinkedHashMap) this.LJIIIIZZ).entrySet()) {
            Object key4 = entry4.getKey();
            Drawable drawable = (Drawable) entry4.getValue();
            Iterator<T> it5 = this.LIZLLL.keySet().iterator();
            while (true) {
                if (it5.hasNext()) {
                    next2 = it5.next();
                    if (next2 != null) {
                        numValueOf2 = Integer.valueOf(next2.hashCode());
                    } else {
                        numValueOf2 = null;
                    }
                    if (Intrinsics.areEqual(String.valueOf(numValueOf2), key4)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            View view4 = (View) next2;
            if (view4 != null) {
                view4.setBackground(drawable);
            }
        }
        for (Map.Entry entry5 : ((LinkedHashMap) this.LJIIIZ).entrySet()) {
            Object key5 = entry5.getKey();
            Bitmap bitmap = (Bitmap) entry5.getValue();
            Iterator<T> it6 = this.LJ.keySet().iterator();
            while (true) {
                if (it6.hasNext()) {
                    next = it6.next();
                    if (next != null) {
                        numValueOf = Integer.valueOf(next.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    if (Intrinsics.areEqual(String.valueOf(numValueOf), key5)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ImageView imageView = (ImageView) next;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    public C1018303rm(List visibleViews, List inVisibleViews, Map alphaViews, Map backgroundViews, Map imageViews, int i) {
        visibleViews = (i & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : visibleViews;
        inVisibleViews = (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : inVisibleViews;
        alphaViews = (i & 4) != 0 ? MapsKt__MapsKt.emptyMap() : alphaViews;
        backgroundViews = (i & 8) != 0 ? MapsKt__MapsKt.emptyMap() : backgroundViews;
        imageViews = (i & 16) != 0 ? MapsKt__MapsKt.emptyMap() : imageViews;
        Intrinsics.checkNotNullParameter(visibleViews, "visibleViews");
        Intrinsics.checkNotNullParameter(inVisibleViews, "inVisibleViews");
        Intrinsics.checkNotNullParameter(alphaViews, "alphaViews");
        Intrinsics.checkNotNullParameter(backgroundViews, "backgroundViews");
        Intrinsics.checkNotNullParameter(imageViews, "imageViews");
        this.LIZ = visibleViews;
        this.LIZIZ = inVisibleViews;
        this.LIZJ = alphaViews;
        this.LIZLLL = backgroundViews;
        this.LJ = imageViews;
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new LinkedHashMap();
    }
}
