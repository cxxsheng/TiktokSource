package X;

import android.view.KeyCharacterMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0NhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604940NhJ implements InterfaceC605890Niq {
    public final ConcurrentHashMap<KClass<?>, InterfaceC605890Niq> LIZ = new ConcurrentHashMap<>();

    public final <T extends InterfaceC605890Niq> void LIZJ(KClass<?> className, T instance) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!this.LIZ.containsKey(Reflection.getOrCreateKotlinClass(className.getClass()))) {
            this.LIZ.put(className, instance);
            return;
        }
        throw new KeyCharacterMap.UnavailableException("商品卡重复设置function");
    }
}
