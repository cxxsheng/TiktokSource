package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wF3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777300wF3 implements InterfaceC1777340wF7 {
    public final InterfaceC1777340wF7 LIZ;

    @Override // X.InterfaceC1777340wF7
    public final C1777350wF8 LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1777340wF7
    public final void LIZIZ(C1777350wF8 project) {
        Intrinsics.checkNotNullParameter(project, "project");
        this.LIZ.LIZIZ(project);
    }

    @Override // X.InterfaceC1777340wF7
    public final C1777350wF8 LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.LIZJ(name);
    }

    public C1777300wF3(Context context, C1777320wF5 cProjectService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cProjectService, "cProjectService");
        this.LIZ = cProjectService;
    }
}
