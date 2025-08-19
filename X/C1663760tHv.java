package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663760tHv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(C1663770tHw photoParam) {
        Intrinsics.checkNotNullParameter(photoParam, "photoParam");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(photoParam.LIZIZ);
        lightenImageRequestBuilderLoad.with(photoParam.LIZ);
        lightenImageRequestBuilderLoad.LJJJJZI = true;
        LIZ(lightenImageRequestBuilderLoad, photoParam);
        lightenImageRequestBuilderLoad.loadBitmap(photoParam.LJII);
    }

    public static void LIZIZ(C1663770tHw photoParam) {
        Intrinsics.checkNotNullParameter(photoParam, "photoParam");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(photoParam.LIZIZ);
        lightenImageRequestBuilderLoad.with(photoParam.LIZ);
        lightenImageRequestBuilderLoad.callerId("horizon");
        ScaleType scaleType = photoParam.LJ;
        if (scaleType != null) {
            lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
        }
        BitmapDrawable bitmapDrawable = photoParam.LJFF;
        if (bitmapDrawable != null) {
            ScaleType scaleType2 = ScaleType.CENTER_CROP;
            lightenImageRequestBuilderLoad.LJIIZILJ = bitmapDrawable;
            lightenImageRequestBuilderLoad.LJIJ = scaleType2;
        }
        LIZ(lightenImageRequestBuilderLoad, photoParam);
        lightenImageRequestBuilderLoad.into(photoParam.LIZJ);
        lightenImageRequestBuilderLoad.display(photoParam.LJI);
    }

    public static void LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, C1663770tHw c1663770tHw) {
        Bitmap.Config config = c1663770tHw.LIZLLL;
        if (config != null) {
            lightenImageRequestBuilder.bitmapConfig(config);
        }
        int i = c1663770tHw.LJIIIIZZ;
        if (i >= 0) {
            lightenImageRequestBuilder.LJIILLIIL = i;
        }
        Iterator it = ((ArrayList) c1663770tHw.LJIIIZ).iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(lightenImageRequestBuilder, c1663770tHw.LIZIZ);
        }
    }
}
