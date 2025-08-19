package X;

import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.104y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192301104y {
    public final Map<Integer, Class<? extends AbstractC192292104p<?, ?>>> LIZ = new LinkedHashMap();
    public final Map<Type, Integer> LIZIZ = new LinkedHashMap();
    public final Map<Integer, Class<? extends AbsRecUserItemView<?>>> LIZJ = new LinkedHashMap();
    public int LIZLLL = 1000;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Class<? extends AbstractC192292104p<?, ?>> cellType) {
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        Map<Integer, Class<? extends AbstractC192292104p<?, ?>>> map = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), cellType)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!linkedHashMap.isEmpty()) {
            return;
        }
        Type genericSuperclass = cellType.getGenericSuperclass();
        Intrinsics.checkNotNull(genericSuperclass, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        Intrinsics.checkNotNull(actualTypeArguments);
        Object objFirst = ArraysKt___ArraysKt.first(actualTypeArguments);
        Type type = actualTypeArguments[1];
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView<*>>");
        this.LIZ.put(Integer.valueOf(this.LIZLLL), cellType);
        this.LIZIZ.put(objFirst, Integer.valueOf(this.LIZLLL));
        this.LIZJ.put(Integer.valueOf(this.LIZLLL), type);
        this.LIZLLL++;
    }
}
