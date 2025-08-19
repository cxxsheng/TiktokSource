package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tM2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666310tM2 {
    public final GradientDrawable LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final long LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final int LJIIIZ;
    public final long LJIIJ;

    public C1666310tM2(Context context) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.LIZ = gradientDrawable;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF");
        this.LIZJ = UIUtils.dip2Px(context, 3.0f);
        this.LIZLLL = UIUtils.dip2Px(context, 6.0f);
        this.LJ = 340L;
        int screenHeight = UIUtils.getScreenHeight(context);
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ) {
            iLJFF = C14HE.LJFF(context);
        } else {
            iLJFF = 0;
        }
        float fDip2Px = ((screenHeight - iLJFF) * 0.25f) - UIUtils.dip2Px(context, 64.0f);
        this.LJFF = fDip2Px;
        this.LJI = fDip2Px * 0.75f;
        float screenHeight2 = UIUtils.getScreenHeight(context) * 0.11f;
        this.LJII = screenHeight2;
        this.LJIIIIZZ = (screenHeight2 * 16.0f) / 9.0f;
        this.LJIIIZ = 100;
        this.LJIIJ = 300L;
    }
}
