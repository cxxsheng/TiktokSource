package X;

import com.bytedance.timon.douyin.fuseInvoker.DouyinReadPhoneStateFuseSystem;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonkit.Timon;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833810Wga implements TimonSystem {
    public static final C833810Wga LIZ = new C833810Wga();
    public static volatile List<? extends TimonSystem> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ReadPhoneStateWrapperSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    public static void LIZ(C352701Ik setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        ArrayList arrayList = new ArrayList();
        if (setting.LIZJ()) {
            boolean z = Timon.LIZ;
            TMEnv.LJIL = true;
            arrayList.add(new DouyinReadPhoneStateFuseSystem(TMEnv.LJ, setting.LIZ()));
        }
        LIZIZ = arrayList;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        while (true) {
            boolean z = true;
            for (TimonSystem timonSystem : LIZIZ) {
                if (!z || !timonSystem.preInvoke(entity)) {
                    z = false;
                }
            }
            return z;
        }
    }
}
