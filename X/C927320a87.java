package X;

import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a87, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927320a87 {
    @JvmStatic
    public static C927310a86 LIZ(int i, C778450UYu initParamsBuilder) {
        C927310a86 c927310a86;
        Intrinsics.checkNotNullParameter(initParamsBuilder, "initParamsBuilder");
        if (C927380a8D.LIZJ()) {
            Map<Integer, C927310a86> map = C927310a86.LJ;
            c927310a86 = (C927310a86) ((LinkedHashMap) map).get(Integer.valueOf(i));
            if (c927310a86 == null) {
                c927310a86 = new C927310a86(initParamsBuilder);
                c927310a86.LIZLLL = true;
                c927310a86.LIZJ = i;
                map.put(Integer.valueOf(i), c927310a86);
                InterfaceC927350a8A interfaceC927350a8ACreateLiveDistributionController = LiveOuterService.LLLLLLIL().getLive().createLiveDistributionController(c927310a86.LIZLLL, c927310a86.LIZ);
                c927310a86.LIZIZ = interfaceC927350a8ACreateLiveDistributionController;
                if (interfaceC927350a8ACreateLiveDistributionController != null) {
                    interfaceC927350a8ACreateLiveDistributionController.init();
                }
            }
        } else {
            c927310a86 = new C927310a86(initParamsBuilder);
            c927310a86.LIZLLL = false;
            InterfaceC927350a8A interfaceC927350a8ACreateLiveDistributionController2 = LiveOuterService.LLLLLLIL().getLive().createLiveDistributionController(c927310a86.LIZLLL, c927310a86.LIZ);
            c927310a86.LIZIZ = interfaceC927350a8ACreateLiveDistributionController2;
            if (interfaceC927350a8ACreateLiveDistributionController2 != null) {
                interfaceC927350a8ACreateLiveDistributionController2.init();
                return c927310a86;
            }
        }
        return c927310a86;
    }
}
