package X;

import android.content.Context;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Abm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270270Abm {
    public final Context LIZ;
    public final C652340PbZ LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C270270Abm) {
            return CheckNpe.checkEqual(((C270270Abm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderSongRequest:%s,%s,%s", LIZ());
    }

    public C270270Abm(Context context, AddMusicControlNode node) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LIZ = context;
        this.LIZIZ = node;
        this.LIZJ = true;
    }
}
