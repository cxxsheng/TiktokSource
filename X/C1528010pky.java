package X;

import com.bytedance.android.anniex.lite.flow.base.model.AnnieXModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528010pky {
    public final C1528000pkx LIZ;
    public final InterfaceC1528020pkz LIZIZ;

    public final <T extends AnnieXModel> T LIZ(Class<T> modelClass) throws IOException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnnieXModelProvider.DefaultKey");
            sb.append(':');
            sb.append(canonicalName);
            String key = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(key, "key");
            C1528000pkx c1528000pkx = this.LIZ;
            c1528000pkx.getClass();
            T t2 = (T) c1528000pkx.LIZ.get(key);
            if (t2 != null && modelClass.isInstance(t2)) {
                return t2;
            }
            T AnnieXModel = (T) this.LIZIZ.create(modelClass);
            C1528000pkx c1528000pkx2 = this.LIZ;
            c1528000pkx2.getClass();
            Intrinsics.checkNotNullParameter(AnnieXModel, "AnnieXModel");
            AnnieXModel annieXModelPut = c1528000pkx2.LIZ.put(key, AnnieXModel);
            if (annieXModelPut != null) {
                annieXModelPut.LIZ();
            }
            Intrinsics.checkNotNull(AnnieXModel, "null cannot be cast to non-null type T of com.bytedance.android.anniex.lite.flow.base.model.AnnieXModelProvider.get");
            return AnnieXModel;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public C1528010pky(C1528000pkx owner, C1528060pl3 factory) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = owner;
        this.LIZIZ = factory;
    }
}
