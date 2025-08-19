package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0s2R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615720s2R {
    public static boolean LIZ(Context context) {
        if (context == null) {
            return false;
        }
        if (!(context instanceof Activity)) {
            if ((context instanceof Application) || !(context instanceof ContextWrapper)) {
                return true;
            }
            return LIZ(((ContextWrapper) context).getBaseContext());
        }
        if (((Activity) context).isDestroyed()) {
            return false;
        }
        return !r3.isFinishing();
    }

    public static void LIZJ(HSImageView hSImageView, String str, int i, int i2, int i3) {
        if (!TextUtils.isEmpty(str) && LIZ(hSImageView.getContext())) {
            Context context = hSImageView.getContext();
            if (context != null) {
                C1615710s2Q c1615710s2Q = new C1615710s2Q(context);
                if (!str.startsWith("file://")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(str);
                    str = StringBuilderCache.release(sb);
                }
                c1615710s2Q.LJFF = Uri.parse(str);
                c1615710s2Q.LIZ(ImageView.ScaleType.CENTER_CROP);
                int iLIZIZ = C826900WPd.LIZIZ(i3);
                if (c1615710s2Q.LJIILL == null) {
                    c1615710s2Q.LJIILL = new RoundingParams();
                }
                c1615710s2Q.LJIILL.setCornersRadius(iLIZIZ);
                c1615710s2Q.LJII = new ResizeOptions(i, i2);
                c1615710s2Q.LIZLLL = true;
                c1615710s2Q.LJ = new C1615760s2V(null, null);
                c1615710s2Q.LIZJ(hSImageView);
                return;
            }
            throw new IllegalArgumentException("appContext == null");
        }
    }

    public static void LIZIZ(HSImageView hSImageView, ImageModel imageModel, int i, int i2, InterfaceC1615750s2U interfaceC1615750s2U) {
        String str;
        if (imageModel != null && LIZ(hSImageView.getContext())) {
            Context context = hSImageView.getContext();
            if (context != null) {
                C1615710s2Q c1615710s2Q = new C1615710s2Q(context);
                if (Lists.isEmpty(imageModel.getUrls())) {
                    str = "";
                } else {
                    str = imageModel.getUrls().get(0);
                }
                c1615710s2Q.LJFF = Uri.parse(str);
                c1615710s2Q.LIZLLL = true;
                int iLIZIZ = C826900WPd.LIZIZ(4);
                if (c1615710s2Q.LJIILL == null) {
                    c1615710s2Q.LJIILL = new RoundingParams();
                }
                c1615710s2Q.LJIILL.setCornersRadius(iLIZIZ);
                c1615710s2Q.LJI = imageModel;
                c1615710s2Q.LIZ(ImageView.ScaleType.CENTER_CROP);
                if (i > 0 && i2 > 0) {
                    c1615710s2Q.LJII = new ResizeOptions(i, i2);
                }
                c1615710s2Q.LJIIIZ = c1615710s2Q.LIZ.getResources().getDrawable(R.drawable.__res_0x7f0858c1);
                c1615710s2Q.LJ = new C1615760s2V(imageModel, interfaceC1615750s2U);
                c1615710s2Q.LIZJ(hSImageView);
                return;
            }
            throw new IllegalArgumentException("appContext == null");
        }
    }
}
