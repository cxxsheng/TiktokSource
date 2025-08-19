package X;

import android.graphics.Bitmap;
import com.ss.android.vesdk.VERecorder;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759650vma implements VERecorder.IBitmapShotScreenCallback {
    public final /* synthetic */ Function2 LIZ;

    public C1759650vma(Function2 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZ = function;
    }

    @Override // com.ss.android.vesdk.VERecorder.IBitmapShotScreenCallback
    public final /* synthetic */ void LIZ(int i, Bitmap bitmap) {
        this.LIZ.invoke(bitmap, Integer.valueOf(i));
    }
}
