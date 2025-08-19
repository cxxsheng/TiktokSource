package X;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764750vuo extends AbstractC1757240vih {
    public final InterfaceC1764770vuq LJI;

    @Override // X.AbstractC1757240vih
    public final String LIZJ() {
        String absolutePath = this.LJI.LIZJ().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // X.AbstractC1757240vih
    public final String LIZLLL() {
        String absolutePath = this.LJI.LIZIZ().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // X.AbstractC1757240vih
    public final String LJ() {
        String absolutePath = this.LJI.LIZ().getAbsolutePath();
        new File(absolutePath).mkdirs();
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1764750vuo(InterfaceC1764770vuq workspaceProvider) {
        super(workspaceProvider.getWorkspace().getAbsolutePath());
        Intrinsics.checkNotNullParameter(workspaceProvider, "workspaceProvider");
        this.LJI = workspaceProvider;
    }
}
