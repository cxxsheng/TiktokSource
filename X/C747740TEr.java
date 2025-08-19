package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747740TEr {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C747740TEr) {
            return CheckNpe.checkEqual(((C747740TEr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoSyncPanelData$VideoSyncApp:%s,%s,%s,%s", LIZ());
    }

    public C747740TEr(String name, String icon, boolean z, String tagName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.LIZ = name;
        this.LIZIZ = icon;
        this.LIZJ = z;
        this.LIZLLL = tagName;
    }
}
