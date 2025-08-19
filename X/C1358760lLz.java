package X;

import com.bytedance.keva.Keva;
import com.ss.android.ad.splash.core.version.kv.VersionConvertBusinessFactory;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS124S1000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1358760lLz<T> {
    public final InterfaceC1358770lM0<T> LIZ;
    public final Lazy LIZIZ;

    public final Map<String, T> LIZIZ() {
        String str;
        C21331918Ti c21331918TiLIZ;
        HashMap map = new HashMap();
        Map<String, ?> all = ((Keva) this.LIZIZ.getValue()).getAll();
        Intrinsics.checkNotNullExpressionValue(all, "businessRepo.all");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && (value instanceof String) && (str = (String) value) != null && (c21331918TiLIZ = this.LIZ.LIZ(str)) != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                map.put(key, c21331918TiLIZ);
            }
        }
        return map;
    }

    public C1358760lLz(VersionConvertBusinessFactory convertBusinessFactory) {
        Intrinsics.checkNotNullParameter(convertBusinessFactory, "convertBusinessFactory");
        this.LIZ = convertBusinessFactory;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS124S1000000_29("splash_ad_version_model", 2));
    }

    public final void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ((Keva) this.LIZIZ.getValue()).erase(id);
    }
}
