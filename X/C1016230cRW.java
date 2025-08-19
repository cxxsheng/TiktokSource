package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHighlightMaskBitmap;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cRW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016230cRW {
    public static C1016400cRn LIZ(C994360bsF param, Context context) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(context, "context");
        NearbyHighlightMaskBitmap nearbyHighlightMaskBitmap = new NearbyHighlightMaskBitmap(context);
        Bitmap bitmapLIZJ = nearbyHighlightMaskBitmap.LIZJ(C547560LSt.LIZIZ(0, param.LIZLLL), C547560LSt.LIZIZ(0, param.LJ), C547560LSt.LIZIZ(0, param.LJFF), C547560LSt.LIZIZ(0, param.LJI), C547560LSt.LIZIZ(0, param.LJII), C547560LSt.LIZIZ(0, param.LJIIIIZZ));
        if (bitmapLIZJ != null) {
            return new C1016400cRn(new BitmapDrawable(bitmapLIZJ), nearbyHighlightMaskBitmap);
        }
        return new C1016400cRn(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060183)), null);
    }

    public static boolean LIZIZ(NearbyHighlightMaskBitmap maskBitMap, C994360bsF param) {
        Intrinsics.checkNotNullParameter(maskBitMap, "maskBitMap");
        Intrinsics.checkNotNullParameter(param, "param");
        if (!Intrinsics.areEqual(new RectF(0.0f, 0.0f, C840900Ws1.LIZJ(), NearbyHighlightMaskBitmap.LIZ(maskBitMap.LIZ)), maskBitMap.LJI.getValue()) || C547560LSt.LIZIZ(0, param.LJII) != maskBitMap.LIZIZ || C547560LSt.LIZIZ(0, param.LJIIIIZZ) != maskBitMap.LIZJ || !Intrinsics.areEqual(maskBitMap.LJFF.getValue(), new RectF(C547560LSt.LIZIZ(0, param.LIZLLL), C547560LSt.LIZIZ(0, param.LJ), C547560LSt.LIZIZ(0, param.LJFF), C547560LSt.LIZIZ(0, param.LJI)))) {
            return true;
        }
        return false;
    }
}
