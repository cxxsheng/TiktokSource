package X;

import X.C1FDP;
import android.util.Pair;
import com.bytedance.ies.effecteditor.swig.UIAnnotationBase;
import com.bytedance.ies.effecteditor.swig.UIAnnotationCategory;
import com.bytedance.ies.effecteditor.swig.UIAnnotationChangedType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.1FDZ, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FDZ<T extends C1FDP<?>, U extends UIAnnotationBase> {
    public T LIZ;
    public final U LIZIZ;

    public abstract Pair<UIAnnotationChangedType, Object> LIZ();

    public abstract Pair<UIAnnotationChangedType, Object> LIZIZ();

    public abstract Pair<UIAnnotationChangedType, Object> LIZJ();

    public abstract UIAnnotationErrorCode LIZLLL();

    public C1FDZ(U u, C2307341FDd c2307341FDd) {
        UIAnnotationCategory category;
        Map<String, C2307511FDu> map;
        this.LIZIZ = u;
        new WeakReference(c2307341FDd);
        this.LIZ = null;
        if (u == null || (category = u.getCategory()) == null || (map = c2307341FDd.LJIIIIZZ) == null) {
            return;
        }
        map.get(category.getName());
    }
}
