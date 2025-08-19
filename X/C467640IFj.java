package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467640IFj {
    public final ArrayList<String> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C467640IFj) {
            return CheckNpe.checkEqual(((C467640IFj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QqShareModel:%s,%s,%s,%s", LIZ());
    }

    public C467640IFj(String title, String desc, String url, ArrayList imageCover) {
        Intrinsics.checkNotNullParameter(imageCover, "imageCover");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = imageCover;
        this.LIZIZ = title;
        this.LIZJ = desc;
        this.LIZLLL = url;
    }
}
