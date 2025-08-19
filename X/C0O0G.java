package X;

import X.C0O0J;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0G, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0O0G<V extends View, VO extends C0O0J> {
    public final Class<V> LIZ;
    public final Class<VO> LIZIZ;
    public final String LIZJ;

    public abstract void LIZIZ(V v, VO vo);

    public abstract void LIZJ(V v);

    public abstract VO LIZLLL(String str);

    public final VO LIZ(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        return (VO) C0O0Z.LIZIZ(this.LIZIZ, jsonString);
    }

    public C0O0G(Class<V> viewClazz, Class<VO> clazz, String renderTargetType) {
        Intrinsics.checkNotNullParameter(viewClazz, "viewClazz");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(renderTargetType, "renderTargetType");
        this.LIZ = viewClazz;
        this.LIZIZ = clazz;
        this.LIZJ = renderTargetType;
    }
}
