package X;

import android.os.Bundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748340TGz {
    public final String LIZ;
    public final Bundle LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C748340TGz) {
            return CheckNpe.checkEqual(((C748340TGz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RetryController$PublishResult:%s,%s", LIZ());
    }

    public C748340TGz(String publishId, Bundle bundle) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = publishId;
        this.LIZIZ = bundle;
    }
}
