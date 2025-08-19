package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0D, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0D implements C0O0E {
    public static final /* synthetic */ int LIZJ = 0;
    public final Map<AbstractC616440Nzr, String> LIZ;
    public Map<AbstractC616440Nzr, ? extends C0O0F<? extends C0O0J>> LIZIZ = null;

    public C0O0D(Map map) {
        this.LIZ = map;
    }

    @Override // X.C0O0E
    public final <VO extends C0O0J> C0O0F<VO> LIZ(Class<VO> clazz, AbstractC616440Nzr uniqueId) {
        C0O0F<VO> c0o0f;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Map<AbstractC616440Nzr, ? extends C0O0F<? extends C0O0J>> map = this.LIZIZ;
        if (map == null || (c0o0f = (C0O0F) map.get(uniqueId)) == null) {
            return null;
        }
        if (!Intrinsics.areEqual(c0o0f.LIZ, clazz)) {
            boolean z = C0O03.LIZ;
            if (!C0O03.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getViewObject: type mismatch, voClazz is ");
                sb.append(c0o0f.LIZ);
                sb.append(", expected is ");
                sb.append(clazz);
                StringBuilderCache.release(sb);
            }
            return null;
        }
        return c0o0f;
    }
}
