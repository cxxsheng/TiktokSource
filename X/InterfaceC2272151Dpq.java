package X;

import android.graphics.Bitmap;

/* renamed from: X.1Dpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2272151Dpq {
    void Free();

    int GetResult();

    int Init(int i, int i2, int i3, int i4, String str, float f, float f2, float f3, boolean z, float f4, float f5);

    int Init(int i, int i2, int i3, int i4, String str, int i5, float f, float f2, float f3, boolean z, float f4, float f5);

    Bitmap ProcessBitmap(Bitmap bitmap, float f, float f2, float f3, boolean z, float f4, float f5);

    int ProcessOesTexture(int i, int i2, int i3, float[] fArr, float f, float f2, float f3, boolean z, float f4, float f5, C1FA5 c1fa5);

    int ProcessOesTexture(int i, int i2, int i3, float[] fArr, float f, float f2, float f3, boolean z, float f4, float f5, C1FA5 c1fa5, C2272161Dpr c2272161Dpr);

    int ProcessOesTexture(int i, int i2, int i3, float[] fArr, C1FA5 c1fa5);

    int ProcessOesTexture(int i, int i2, int i3, float[] fArr, C1FA5 c1fa5, C2272161Dpr c2272161Dpr);

    int ProcessTexture(int i, int i2, int i3);

    int ProcessTexture(int i, int i2, int i3, float f, float f2, float f3, boolean z, float f4, float f5);

    int ProcessTexture(int i, int i2, int i3, float f, float f2, float f3, boolean z, float f4, float f5, C2272161Dpr c2272161Dpr);

    int ProcessTexture(int i, int i2, int i3, C2272161Dpr c2272161Dpr);

    int getQueuingTaskNum();
}
