package X;

import com.ss.android.ugc.aweme.download.component_api.listener.IAutoUnzipListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750110vXC implements IAutoUnzipListener, InterfaceC1737520vCt {
    public final InterfaceC1737520vCt LIZ;

    @Override // com.ss.android.ugc.aweme.download.component_api.listener.IAutoUnzipListener, X.InterfaceC1737520vCt
    public final void unZipFailed() {
        this.LIZ.unZipFailed();
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.listener.IAutoUnzipListener, X.InterfaceC1737520vCt
    public final void unZipSucceed(String str) {
        this.LIZ.unZipSucceed(str);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsDownloadTaskProxyKt$unwrap$Internal:%s", this.LIZ);
    }

    public C1750110vXC(InterfaceC1737520vCt real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1750110vXC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1750110vXC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
