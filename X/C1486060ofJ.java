package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.base.FlexModelDecoderImpl;
import com.bytedance.android.livesdk.livecommerce.base.ModelXDecoderImpl;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ofJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486060ofJ {
    public static volatile boolean LIZJ;
    public static final C1486060ofJ LIZ = new C1486060ofJ();
    public static final List<C09UP> LIZIZ = new ArrayList();
    public static final Map<String, Class<?>> LIZLLL = new LinkedHashMap();
    public static final ConcurrentHashMap<Class<?>, IProtoDecoder<?>> LJ = new ConcurrentHashMap<>();

    public static IProtoDecoder LIZIZ(Class cls) throws NoSuchMethodException, SecurityException {
        if (C07WH.class.isAssignableFrom(cls)) {
            try {
                Constructor constructor = cls.getConstructor(ProtoReader.class);
                Intrinsics.checkNotNull(constructor);
                ModelXDecoderImpl modelXDecoderImpl = new ModelXDecoderImpl(constructor);
                LJ.put(cls, modelXDecoderImpl);
                return modelXDecoderImpl;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ba.mes19", "trlomodxpro15con32", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return null;
            }
        }
        return null;
    }

    public final synchronized IProtoDecoder<?> LIZ(Class<?> cls) {
        ConcurrentHashMap<Class<?>, IProtoDecoder<?>> concurrentHashMap = LJ;
        IProtoDecoder<?> iProtoDecoder = concurrentHashMap.get(cls);
        if (iProtoDecoder != null) {
            return iProtoDecoder;
        }
        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
        if (C21248617yr.LIZ(cls)) {
            FlexModelDecoderImpl flexModelDecoderImpl = new FlexModelDecoderImpl(cls);
            concurrentHashMap.put(cls, flexModelDecoderImpl);
            return flexModelDecoderImpl;
        }
        IProtoDecoder<?> iProtoDecoderLIZIZ = LIZIZ(cls);
        if (iProtoDecoderLIZIZ != null) {
            return iProtoDecoderLIZIZ;
        }
        return null;
    }
}
