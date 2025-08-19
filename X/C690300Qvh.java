package X;

import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.als.dsl.AlsVMContainer;
import com.bytedance.scene.Scene;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690300Qvh {
    public static final void LIZ(AppCompatActivity appCompatActivity, Function1<? super C2274301DtJ, Unit> configInit) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(configInit, "configInit");
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269461DlV.LIZ(appCompatActivity, AlsVMContainer.class);
        C2274301DtJ c2274301DtJ = new C2274301DtJ(0);
        configInit.invoke(c2274301DtJ);
        alsVMContainer.getClass();
        alsVMContainer.a = c2274301DtJ;
    }

    public static final void LIZIZ(Scene scene, Function1<? super C2274301DtJ, Unit> configInit) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        Intrinsics.checkNotNullParameter(configInit, "configInit");
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(scene, AlsVMContainer.class);
        C2274301DtJ c2274301DtJ = new C2274301DtJ(0);
        configInit.invoke(c2274301DtJ);
        alsVMContainer.getClass();
        alsVMContainer.a = c2274301DtJ;
    }
}
