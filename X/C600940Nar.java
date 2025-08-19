package X;

import android.view.KeyCharacterMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0Nar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600940Nar implements C0NZ1 {
    public final ConcurrentHashMap<KClass<?>, C0NZ1> LIZ = new ConcurrentHashMap<>();

    public final <T extends C0NZ1> void LIZLLL(KClass<?> className, T instance) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!this.LIZ.containsKey(Reflection.getOrCreateKotlinClass(className.getClass()))) {
            this.LIZ.put(className, instance);
            return;
        }
        throw new KeyCharacterMap.UnavailableException("重复设置function");
    }
}
