package X;

import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectBaseContext;
import com.bytedance.android.live.effect.api.LiveEffectBaseService;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.composer.LiveComposerManagerB;
import java.util.EnumMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435430nLe {
    public static final Map<LiveEffectContextFactoryDelegate$Type, InterfaceC1435410nLc> LIZ = new EnumMap(LiveEffectContextFactoryDelegate$Type.class);
    public static final Map<LiveEffectContextFactoryDelegate$Type, ILiveEffectComposerManager> LIZIZ = new EnumMap(LiveEffectContextFactoryDelegate$Type.class);
    public static final Map<LiveEffectContextFactoryDelegate$Type, InterfaceC1433810nJ2> LIZJ = new EnumMap(LiveEffectContextFactoryDelegate$Type.class);

    public static InterfaceC1435410nLc LIZ(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EnumMap enumMap = (EnumMap) LIZ;
        if (!enumMap.containsKey(type) || enumMap.get(type) == null) {
            enumMap.put((EnumMap) type, (LiveEffectContextFactoryDelegate$Type) new LiveEffectBaseContext(type));
        }
        Object obj = enumMap.get(type);
        Intrinsics.checkNotNull(obj);
        return (InterfaceC1435410nLc) obj;
    }

    public static InterfaceC1433810nJ2 LIZIZ(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EnumMap enumMap = (EnumMap) LIZJ;
        if (!enumMap.containsKey(type) || enumMap.get(type) == null) {
            enumMap.put((EnumMap) type, (LiveEffectContextFactoryDelegate$Type) new LiveEffectBaseService(type));
        }
        Object obj = enumMap.get(type);
        Intrinsics.checkNotNull(obj);
        return (InterfaceC1433810nJ2) obj;
    }

    public static ILiveEffectComposerManager LIZJ(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EnumMap enumMap = (EnumMap) LIZIZ;
        if (!enumMap.containsKey(type) || enumMap.get(type) == null) {
            enumMap.put((EnumMap) type, (LiveEffectContextFactoryDelegate$Type) new LiveComposerManagerB(type));
        }
        Object obj = enumMap.get(type);
        Intrinsics.checkNotNull(obj);
        return (ILiveEffectComposerManager) obj;
    }
}
