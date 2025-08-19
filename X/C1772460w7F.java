package X;

import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w7F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772460w7F {
    public final List<InterfaceC1772680w7b> LIZ = new ArrayList();
    public Function0<? extends NowSourceType> LIZIZ;

    public final void LIZ(Function0 componentCreate, boolean z) {
        Intrinsics.checkNotNullParameter(componentCreate, "componentCreate");
        if (z) {
            ((ArrayList) this.LIZ).add(componentCreate.invoke());
        }
    }
}
