package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576210Mc4 {
    public static final /* synthetic */ int LIZ = 0;

    public static Drawable LIZ(Context context, C0MYS config, InterfaceC576170Mc0 sireContext) {
        int i;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sireContext, "sireContext");
        if (context == null) {
            return null;
        }
        if (C1865790yXm.LJIILJJIL()) {
            i = R.drawable.im_bg_ref_msg_line_night;
        } else {
            i = R.drawable.im_bg_ref_msg_line_opt;
        }
        if (sireContext.isWallpaperFinalSet()) {
            Drawable drawable = ContextCompat.getDrawable(context, i);
            if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                return null;
            }
            C0MYV.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, config.LJ), drawableMutate);
            return drawableMutate;
        }
        return ContextCompat.getDrawable(context, i);
    }
}
