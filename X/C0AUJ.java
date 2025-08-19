package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBanUser;
import com.bytedance.android.livesdk.link.model.main.IMainBanUserExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AUJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AUJ {
    public static final /* synthetic */ C0AUJ LIZ = new C0AUJ();
    public static final C21247817yj LIZIZ;

    public static C21247817yj LIZ() {
        return LIZIZ;
    }

    static {
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainBanUserExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BanUser");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IBanUser.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        LIZIZ = new C21247817yj(IMainBanUserExtensionImpl.class, c21247617yh, arrayList, new ArrayList(), aObjectS332S0100000_43LIZIZ);
    }
}
