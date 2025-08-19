package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1421770mzc implements IService {
    public void provideStatefulMethods(Map<String, BaseStatefulMethod.Provider> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public final BaseStatefulMethod.Provider createProvider(final Class<? extends BaseStatefulMethod<?, ?>> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return new BaseStatefulMethod.Provider(clazz) { // from class: X.0mzd
            public final Class<? extends BaseStatefulMethod<?, ?>> a;

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod<?, ?> provideMethod() throws IllegalAccessException, InstantiationException {
                BaseStatefulMethod<?, ?> baseStatefulMethodNewInstance = this.a.newInstance();
                Intrinsics.checkNotNullExpressionValue(baseStatefulMethodNewInstance, "newInstance(...)");
                return baseStatefulMethodNewInstance;
            }

            {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                this.a = clazz;
            }
        };
    }
}
