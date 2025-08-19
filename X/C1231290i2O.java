package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.assemble.IC2ComposerService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231290i2O {
    public static final InterfaceC1231300i2P LIZ(C2Scene scene, Function3<? super C2FeedArguments.Builder, ? super C0ME3, ? super InterfaceC2205021BBp, Unit> argumentsBuilder) {
        IC2ComposerService iC2ComposerServiceLIZLLL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(argumentsBuilder, "argumentsBuilder");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2ComposerService.class, false);
        if (serviceFromMap != null) {
            iC2ComposerServiceLIZLLL = (IC2ComposerService) serviceFromMap;
        } else {
            iC2ComposerServiceLIZLLL = C2ComposerServiceImpl.LIZLLL();
        }
        return iC2ComposerServiceLIZLLL.LIZJ(scene, argumentsBuilder);
    }

    public static final InterfaceC1231300i2P LIZIZ(C2Scene scene, Function3<? super C2FeedArguments.Builder, ? super C0ME3, ? super InterfaceC2205021BBp, Unit> argumentsBuilder) {
        IC2ComposerService iC2ComposerServiceLIZLLL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(argumentsBuilder, "argumentsBuilder");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2ComposerService.class, false);
        if (serviceFromMap != null) {
            iC2ComposerServiceLIZLLL = (IC2ComposerService) serviceFromMap;
        } else {
            iC2ComposerServiceLIZLLL = C2ComposerServiceImpl.LIZLLL();
        }
        return iC2ComposerServiceLIZLLL.LIZ(scene, argumentsBuilder);
    }
}
