package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.resource.ResourceItem;
import com.ss.ugc.android.editor.components.base.resourceview.DownloadState;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SV0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SV0 {
    public final ResourceItem LIZ;
    public DownloadState LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SV0) {
            return CheckNpe.checkEqual(((C0SV0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceModel:%s,%s,%s,%s", LIZ());
    }

    public C0SV0(ResourceItem resourceItem, int i) {
        DownloadState downloadState;
        if ((i & 2) != 0) {
            downloadState = DownloadState.INIT;
        } else {
            downloadState = null;
        }
        Intrinsics.checkNotNullParameter(resourceItem, "resourceItem");
        Intrinsics.checkNotNullParameter(downloadState, "downloadState");
        this.LIZ = resourceItem;
        this.LIZIZ = downloadState;
        this.LIZJ = false;
        this.LIZLLL = 0;
    }
}
