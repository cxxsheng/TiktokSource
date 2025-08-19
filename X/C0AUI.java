package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleShellConfigExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBattleShellConfigBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AUI {
    public static final /* synthetic */ C0AUI LIZ = new C0AUI();
    public static final C21247817yj LIZIZ;

    public static C21247817yj LIZ() {
        return LIZIZ;
    }

    static {
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleShellConfigExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleShellConfig");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBattleShellConfigBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        LIZIZ = new C21247817yj(IBattleShellConfigExtensionImpl.class, c21247617yh, arrayList, new ArrayList(), aObjectS332S0100000_43LIZIZ);
    }
}
