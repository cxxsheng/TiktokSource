package X;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566990M5m implements C0LW3 {
    public final /* synthetic */ Bitmap LIZ;

    public C566990M5m(Bitmap bitmap) {
        this.LIZ = bitmap;
    }

    @Override // X.C0LW3
    public final boolean LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        List<String> list = C568520MBj.LIZ;
        Bitmap bitmap = this.LIZ;
        Bitmap.CompressFormat format = Bitmap.CompressFormat.JPEG;
        Intrinsics.checkNotNullParameter(format, "format");
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(format, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return C568520MBj.LIZJ(file, byteArray);
        }
        return false;
    }
}
