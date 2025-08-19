package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PS3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PS3 {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public MusicPanel LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PS3) {
            return CheckNpe.checkEqual(((C0PS3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenOpusPreviewEvent:%s,%s,%s,%s", LIZ());
    }

    public C0PS3(long j, String singerId, boolean z, String requestPage) {
        Intrinsics.checkNotNullParameter(singerId, "singerId");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.LIZ = j;
        this.LIZIZ = singerId;
        this.LIZJ = z;
        this.LIZLLL = requestPage;
        if (!z) {
            PluginProperty<Long> pluginProperty = C0C07.LJJJIL;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, -1L);
        }
    }
}
