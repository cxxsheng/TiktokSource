package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711890RpQ {
    public final String LIZ;
    public final NLEResType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C711890RpQ) {
            return CheckNpe.checkEqual(((C711890RpQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileResourceParam:%s,%s", LIZ());
    }

    public C711890RpQ(String resourceFile, NLEResType resourceType) {
        Intrinsics.checkNotNullParameter(resourceFile, "resourceFile");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        this.LIZ = resourceFile;
        this.LIZIZ = resourceType;
    }
}
