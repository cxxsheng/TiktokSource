package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.lynx.tasm.behavior.Behavior;
import java.util.List;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329281Fzn {
    public static final C2329281Fzn LIZ = new C2329281Fzn();

    public final List<Behavior> LIZ() {
        return HostServiceUtilsKt.LJJIJIIJIL().getBehaviorList();
    }

    public final List<AbstractC1559250qZM> LIZIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return HostServiceUtilsKt.LJJIJIIJIL().LIZJ(contextProviderFactory);
    }

    public final void LIZJ(C1533940puX initCallback) {
        Application application;
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        if (HostServiceUtilsKt.LJJIJIIJIL().LIZ()) {
            initCallback.onSuccess();
        }
        Context applicationContext = HostServiceUtilsKt.LJJII().getApplicationContext();
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            HostServiceUtilsKt.LJJIJIIJIL().LJ(application, new ALambdaS934S0100000_50(initCallback, 95), new ALambdaS881S0100000_50((InterfaceC2329301Fzp) initCallback, 108));
        } else {
            initCallback.onError(new Throwable("Application is null"));
        }
    }

    public final C1526580pif LIZLLL(CubeConfig cubeConfig, C1526580pif lynxKitInitParams) {
        Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
        Intrinsics.checkNotNullParameter(lynxKitInitParams, "lynxKitInitParams");
        HostServiceUtilsKt.LJJIJIIJIL().LIZLLL(cubeConfig, lynxKitInitParams);
        return lynxKitInitParams;
    }
}
