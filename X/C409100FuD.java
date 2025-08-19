package X;

import android.graphics.Bitmap;
import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409100FuD {
    public final Function3<String, Size, Bitmap, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingLocalCompileOutput:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C409100FuD(Function3<? super String, ? super Size, ? super Bitmap, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409100FuD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C409100FuD) obj).LIZ}, new Object[]{this.LIZ});
    }
}
