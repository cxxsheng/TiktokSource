package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList_IBizExtraExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IBizExtraBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260430A2k {
    public static final /* synthetic */ C260430A2k LIZ = new C260430A2k();
    public static final C21247817yj LIZIZ;

    public static C21247817yj LIZ() {
        return LIZIZ;
    }

    static {
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAnchorLinkUserList_IBizExtraExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.ListBizExtra");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBizExtraBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        LIZIZ = new C21247817yj(IAnchorLinkUserList_IBizExtraExtensionImpl.class, c21247617yh, arrayList, new ArrayList(), aObjectS332S0100000_43LIZIZ);
    }
}
