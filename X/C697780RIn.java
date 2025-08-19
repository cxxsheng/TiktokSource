package X;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697780RIn {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Bitmap LIZLLL;
    public final String LJ;

    public C697780RIn(String imgFilePath, int i, int i2, Bitmap bitmap, String shootBy) {
        Intrinsics.checkNotNullParameter(imgFilePath, "imgFilePath");
        Intrinsics.checkNotNullParameter(shootBy, "shootBy");
        this.LIZ = imgFilePath;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = bitmap;
        this.LJ = shootBy;
    }
}
