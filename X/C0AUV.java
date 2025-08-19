package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AUV {
    public static final /* synthetic */ C0AUV LIZ = new C0AUV();
    public static final C21247817yj LIZIZ;

    public static C21247817yj LIZ() {
        return LIZIZ;
    }

    static {
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorLinkUserExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUser");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IAnchorLinkUserBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        LIZIZ = new C21247817yj(IAnchorLinkUserExtensionImpl.class, c21247617yh, arrayList, new ArrayList(), aObjectS332S0100000_43LIZIZ);
    }
}
