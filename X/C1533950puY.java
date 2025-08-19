package X;

import android.app.Activity;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.experiments.CubeSettings;
import com.bytedance.locallife.cube.impl.CubeInstance;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS30S0000100_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0puY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533950puY {
    public static CubeInstance LIZ(CubeConfig config) {
        LynxKitService lynxKitService;
        CopyOnWriteArrayList<C1533880puR> copyOnWriteArrayList = CubeInstance.LJJII;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(config, "config");
        AtomicBoolean atomicBoolean = C1533970pua.LIZ;
        InterfaceC1533850puO interfaceC1533850puOLIZ = C1533980pub.LIZ();
        boolean z = false;
        if (interfaceC1533850puOLIZ == null || ((C1534030pug) interfaceC1533850puOLIZ).LIZ("poi_cube_native_module_opt", 0) != 1 || !C1533970pua.LIZ.get()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C2333271GEw.LIZLLL("cube instance register POINativeModule init lynx env start");
            C1533980pub.LIZLLL().LJIIIIZZ();
            C2329281Fzn.LIZ.LIZJ(new C1533940puX(jCurrentTimeMillis2));
        }
        Activity activity = config.getActivity();
        C1533980pub.LJFF();
        C1533960puZ.LIZ.LIZJ();
        BaseServiceContext baseServiceContext = new BaseServiceContext(activity, false);
        String cubeBid = CubeSettings.LIZ().getCubeBid();
        if (cubeBid == null) {
            cubeBid = "bid_poi";
        }
        C1521720pap c1521720pap = new C1521720pap(baseServiceContext, cubeBid);
        IBulletService service = IServiceToken.DefaultImpls.getService(c1521720pap, ILynxKitService.class);
        if (service instanceof LynxKitService) {
            lynxKitService = (LynxKitService) service;
        } else {
            lynxKitService = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create cube instance, is bullet service null = ");
        if (lynxKitService == null) {
            z = true;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (lynxKitService == null) {
            return null;
        }
        CubeInstance cubeInstance = new CubeInstance(config, baseServiceContext, lynxKitService, c1521720pap);
        C1534120pup.LIZ(cubeInstance, new ALambdaS30S0000100_31(jCurrentTimeMillis, 1));
        return cubeInstance;
    }
}
