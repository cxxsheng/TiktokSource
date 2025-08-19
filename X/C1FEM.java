package X;

import android.graphics.Bitmap;
import com.bytedance.bmf_mods_lite_api.bean.SRConfig;

/* renamed from: X.1FEM, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1FEM {
    void Free();

    int GetQueuingTaskNum();

    int Init(int i, int i2, int i3, int i4, String str, String str2, String str3, int i5, int i6);

    int Init(int i, int i2, int i3, int i4, String str, String str2, String str3, int i5, int i6, int i7);

    int Init(int i, int i2, int i3, int i4, String str, String str2, String str3, int i5, int i6, SRConfig sRConfig, C1FEJ c1fej);

    Bitmap ProcessMultiScaleBitmap(Bitmap bitmap, int i, C1887110z6A c1887110z6A, C1FEH c1feh);

    int ProcessOesTexture(int i, int i2, int i3, float[] fArr, C1FEI c1fei, C1887110z6A c1887110z6A, C1FEH c1feh, C1FA5 c1fa5);

    int ProcessOesTexture(int i, int i2, int i3, float[] fArr, C1FEI c1fei, C1887110z6A c1887110z6A, C1FEH c1feh, C1FA5 c1fa5, C2272161Dpr c2272161Dpr);

    int ProcessTexture(int i, int i2, int i3, C1FEI c1fei, C1887110z6A c1887110z6A, C1FEH c1feh);

    int ProcessTexture(int i, int i2, int i3, C1FEI c1fei, C1887110z6A c1887110z6A, C1FEH c1feh, C2272161Dpr c2272161Dpr);
}
