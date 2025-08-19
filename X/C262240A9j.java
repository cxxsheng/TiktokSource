package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IOpenGameConfigExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameConfigBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262240A9j {
    public static final /* synthetic */ C262240A9j LIZ = new C262240A9j();
    public static final C21247817yj LIZIZ;

    public static C21247817yj LIZ() {
        return LIZIZ;
    }

    static {
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IOpenGameConfigExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OpenGameConfig");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IOpenGameConfigBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        LIZIZ = new C21247817yj(IOpenGameConfigExtensionImpl.class, c21247617yh, arrayList, new ArrayList(), aObjectS332S0100000_43LIZIZ);
    }
}
