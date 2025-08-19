package X;

import X.C0O0J;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0F, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0F<VO extends C0O0J> {
    public final Class<? extends VO> LIZ;
    public final String LIZIZ;
    public final VO LIZJ;

    public C0O0F(Class<? extends VO> voClazz, String renderTargetType, VO vo) {
        Intrinsics.checkNotNullParameter(voClazz, "voClazz");
        Intrinsics.checkNotNullParameter(renderTargetType, "renderTargetType");
        Intrinsics.checkNotNullParameter(vo, "vo");
        this.LIZ = voClazz;
        this.LIZIZ = renderTargetType;
        this.LIZJ = vo;
    }
}
