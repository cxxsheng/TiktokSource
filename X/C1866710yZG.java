package X;

import com.im.platform.PlatformAbility;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0yZG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866710yZG {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final ExecutorService LIZ() {
        return PlatformAbility.LIZIZ.getMobEvent().LIZ();
    }

    @JvmStatic
    public static final InterfaceC1834650xjY LIZJ() {
        return PlatformAbility.LIZIZ.getMobEvent().LJIILIIL();
    }

    @JvmStatic
    public static final InterfaceC559030LpS LIZLLL() {
        return PlatformAbility.LIZIZ.getMobEvent().LJI();
    }

    @JvmStatic
    public static final InterfaceC1754020vdV LJ() {
        return PlatformAbility.LIZIZ.getMobEvent().LJIIJJI();
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        return PlatformAbility.LIZIZ.getMobEvent().needDropEventBySampling(str);
    }

    @JvmStatic
    public static final void onEvent(InterfaceC1754020vdV mobClick) {
        Intrinsics.checkNotNullParameter(mobClick, "mobClick");
        PlatformAbility.LIZIZ.getMobEvent().onEvent(mobClick);
    }

    @JvmStatic
    public static final void onEventV3(String str) {
        PlatformAbility.LIZIZ.getMobEvent().onEventV3(str);
    }

    @JvmStatic
    public static final void LJFF(String str, Map<String, String> map) {
        PlatformAbility.LIZIZ.getMobEvent().onEventV3(str, map);
    }

    @JvmStatic
    public static final void LJI(String str, JSONObject jSONObject) {
        PlatformAbility.LIZIZ.getMobEvent().onEventV3(str, jSONObject);
    }

    @JvmStatic
    public static final void onEvent(String str, String str2, String str3, long j) {
        PlatformAbility.LIZIZ.getMobEvent().onEvent(str, str2, str3, j);
    }
}
