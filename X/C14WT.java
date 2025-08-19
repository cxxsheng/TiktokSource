package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2CoverUseARGB8888Exp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14WT, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14WT {
    public static final void LIZ(LightenImageRequestBuilder lightenImageRequestBuilder) {
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        if ((C2CoverUseARGB8888Exp.LIZ() & 1) != 0) {
            lightenImageRequestBuilder.bitmapConfig(Bitmap.Config.ARGB_8888);
        }
        if ((C2CoverUseARGB8888Exp.LIZ() & 2) != 0) {
            lightenImageRequestBuilder.LJJJJZI = true;
            lightenImageRequestBuilder.LJJJJJL = true;
        }
    }
}
