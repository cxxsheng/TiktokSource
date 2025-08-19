package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17VL, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VL<T> {
    public static volatile InterfaceC912890Zkq LJ;
    public final String LIZ;
    public final T LIZIZ;
    public final boolean LIZJ;
    public final Type LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C17VL(Object obj, Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = "gamecp_team_play_kmp_enable";
        this.LIZIZ = obj;
        this.LIZJ = false;
        this.LIZLLL = type;
        ConcurrentHashMap<String, C669110Q6g> concurrentHashMap = UltraSettingsManager.LIZ;
        UltraSettingsManager.LIZIZ("gamecp_team_play_kmp_enable", new C669110Q6g("gamecp_team_play_kmp_enable", Reflection.getOrCreateKotlinClass(Object.class), "一键上车kmp开关", ""));
    }
}
