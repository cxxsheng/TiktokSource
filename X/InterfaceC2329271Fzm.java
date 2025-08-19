package X;

import android.app.Application;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.lynx.tasm.behavior.Behavior;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1Fzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public interface InterfaceC2329271Fzm {
    boolean LIZ();

    void LIZIZ(ContextProviderFactory contextProviderFactory);

    List<AbstractC1559250qZM> LIZJ(ContextProviderFactory contextProviderFactory);

    C1526580pif LIZLLL(CubeConfig cubeConfig, C1526580pif c1526580pif);

    void LJ(Application application, Function1<? super Throwable, Unit> function1, Function0<Unit> function0);

    ILynxKitService LJFF();

    List<Behavior> getBehaviorList();
}
