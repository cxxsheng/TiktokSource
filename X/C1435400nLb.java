package X;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import java.util.EnumMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435400nLb {
    @JvmStatic
    public static LiveEffectContext LIZ(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EnumMap enumMap = (EnumMap) C1435420nLd.LIZ;
        if (!enumMap.containsKey(type) || enumMap.get(type) == null) {
            enumMap.put((EnumMap) type, (LiveEffectContextFactoryDelegate$Type) new LiveEffectContext(type));
        }
        Object obj = enumMap.get(type);
        Intrinsics.checkNotNull(obj);
        return (LiveEffectContext) obj;
    }
}
