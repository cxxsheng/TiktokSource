package X;

import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Trh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764260Trh {
    public final UnifyEditorApi.UIVisibilityEventScene LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C764260Trh) {
            return CheckNpe.checkEqual(((C764260Trh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorApi$VisibilityEvent:%s,%s,%s", LIZ());
    }

    public C764260Trh(UnifyEditorApi.UIVisibilityEventScene scene, boolean z, long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = z;
        this.LIZJ = j;
    }
}
