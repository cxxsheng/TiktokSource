package X;

import android.content.Context;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376660lor {
    public static final float LIZ;
    public static final float[] LIZIZ;
    public static final float[] LIZJ;
    public static final float[] LIZLLL;
    public static final float[] LJ;

    static {
        float fLIZ = C085A.LIZ(12.0f);
        LIZ = fLIZ;
        int i = 0;
        LIZIZ = new float[]{fLIZ, fLIZ, fLIZ, fLIZ, 0.0f, 0.0f, 0.0f, 0.0f};
        LIZJ = new float[]{0.0f, 0.0f, 0.0f, 0.0f, fLIZ, fLIZ, fLIZ, fLIZ};
        float[] fArr = new float[8];
        int i2 = 0;
        do {
            fArr[i2] = LIZ;
            i2++;
        } while (i2 < 8);
        LIZLLL = fArr;
        float[] fArr2 = new float[8];
        do {
            fArr2[i] = 0.0f;
            i++;
        } while (i < 8);
        LJ = fArr2;
    }

    public static void LIZ(NormalTitleBar normalTitleBar) {
        ImageView startBtn = normalTitleBar.getStartBtn();
        if (startBtn != null) {
            startBtn.setImageResource(R.drawable.__res_0x7f08211e);
        }
        normalTitleBar.setTitleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(normalTitleBar.getContext(), R.color.ConstTextInverse));
        normalTitleBar.showDividerLine(false);
    }

    public static void LIZIZ(Context context, String str) {
        int i;
        if (context == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            if (C2178201A6l.LIZLLL(context)) {
                i = R.string.__res_0x7f11339d;
            } else {
                i = R.string.__res_0x7f1133a6;
            }
            str = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        UIUtils.displayToast(context, str);
    }
}
