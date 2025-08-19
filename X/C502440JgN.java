package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502440JgN {
    public final Context LIZ;
    public final CreationData LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C502440JgN) {
            return CheckNpe.checkEqual(((C502440JgN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ADVEditorContext:%s,%s", LIZ());
    }

    public C502440JgN(CreationData creationData, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = context;
        this.LIZIZ = creationData;
    }
}
