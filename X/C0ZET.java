package X;

import android.content.Context;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZET, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZET {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final C8359038g LIZIZ;
    public final C8358038f LIZJ;
    public C0ZFW LIZLLL;

    public C0ZET(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.LIZ = businessName;
        this.LIZIZ = new C8359038g(businessName);
        this.LIZJ = new C8358038f(businessName);
    }

    public final CachalotContext LIZJ(Context context, String containerName) {
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        Intrinsics.checkNotNullParameter(context, "context");
        return new CachalotContext(this, containerName, context);
    }

    public final ContainerCore LIZ(CachalotContext cachalotContext, Integer num, String containerType) {
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return this.LIZIZ.LIZ(cachalotContext, num, containerType);
    }

    public static ContainerCore LIZIZ(C0ZET c0zet, String containerName, String containerType, Context context) {
        c0zet.getClass();
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(context, "context");
        return c0zet.LIZIZ.LIZ(new CachalotContext(c0zet, containerName, context), null, containerType);
    }
}
