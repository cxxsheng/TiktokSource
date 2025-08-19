package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorEffectLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRR, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRR {
    public final InfiniWindowsPreviewApi LIZ;
    public final LifecycleOwner LIZIZ;
    public boolean LIZJ;
    public Pair<Long, Long> LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;

    public C0SRR(InfiniWindowsPreviewApi windowsPreviewApi, ADVEditorEffectLogicComponent component) {
        Intrinsics.checkNotNullParameter(windowsPreviewApi, "windowsPreviewApi");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = windowsPreviewApi;
        this.LIZIZ = component;
        this.LIZLLL = new Pair<>(0L, -1L);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 406));
    }
}
