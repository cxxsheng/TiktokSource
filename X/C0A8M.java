package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList_IOpenGameInfoExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A8M, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A8M {
    public static final /* synthetic */ C0A8M LIZ = new C0A8M();
    public static final C21247817yj LIZIZ;

    public static C21247817yj LIZ() {
        return LIZIZ;
    }

    static {
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorLinkUserList_IOpenGameInfoExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.OpenGameInfo");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IOpenGameInfoBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        LIZIZ = new C21247817yj(IAnchorLinkUserList_IOpenGameInfoExtensionImpl.class, c21247617yh, arrayList, new ArrayList(), aObjectS332S0100000_43LIZIZ);
    }
}
