package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918330zuW {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public static int LJII;

    public static int LIZ() {
        if (LJFF == 0) {
            LJIIIIZZ();
        }
        return LJFF;
    }

    public static int LIZJ() {
        int iLIZJ = LIZJ;
        if (iLIZJ == 0) {
            iLIZJ = C305480BrT.LIZJ();
        }
        if (LJ == 0) {
            LJ = (iLIZJ * 212) / 375;
        }
        return LJ;
    }

    public static int LIZLLL() {
        if (LIZLLL == 0) {
            InterfaceC1559560qZr interfaceC1559560qZrLJJII = HostServiceUtilsKt.LJJII();
            Context currentActivity = interfaceC1559560qZrLJJII.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = interfaceC1559560qZrLJJII.getApplicationContext();
            }
            LIZLLL = (int) UIUtils.dip2Px(currentActivity, 160.0f);
        }
        return LIZLLL;
    }

    public static void LJIIIIZZ() {
        Activity activity;
        InterfaceC1559560qZr interfaceC1559560qZrLJJII = HostServiceUtilsKt.LJJII();
        Context currentActivity = interfaceC1559560qZrLJJII.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = interfaceC1559560qZrLJJII.getApplicationContext();
        }
        LJFF = ((int) UIUtils.dip2Px(currentActivity, 20.0f)) + LJFF(currentActivity);
        LJI = (int) (C305480BrT.LIZIZ() * 0.2f);
        if ((currentActivity instanceof Activity) && (activity = (Activity) currentActivity) != null) {
            LJI = (int) ((C305480BrT.LIZIZ() - HostServiceUtilsKt.LJIJ().LJIJJLI(activity)) * 0.2f);
        }
    }

    public static int LJFF(Context context) {
        return LJII(context) + LJI(context);
    }

    public static int LJI(Context context) {
        if (LIZIZ == 0) {
            LIZIZ = UIUtils.getStatusBarHeight(context);
        }
        return LIZIZ;
    }

    public static int LJII(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        Resources resources;
        if (LIZ == 0) {
            if (context != null && (resources = context.getResources()) != null) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.uikit_default_title_bar_height);
            } else {
                dimensionPixelSize = 0;
            }
            LIZ = dimensionPixelSize;
        }
        return LIZ;
    }

    public static int LIZIZ(PoiDistanceModel model, Context context) {
        Intrinsics.checkNotNullParameter(model, "model");
        int iDip2Px = (int) UIUtils.dip2Px(context, Math.abs(model.getDistance()));
        if (model.getDistance() < 0.0f) {
            iDip2Px = -iDip2Px;
        }
        int iLIZJ = LIZJ;
        if (iLIZJ == 0) {
            iLIZJ = C305480BrT.LIZJ();
        }
        return ((int) (LJI(context) * model.getStatusBar())) + ((int) (LJII(context) * model.getNaviBar())) + ((int) (C305480BrT.LIZIZ() * model.getScreenHeight())) + ((int) (iLIZJ * model.getScreenWidth())) + iDip2Px;
    }

    public static int LJ(int i, Integer num, String mobParam) {
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        if (num != null && num.intValue() > 0 && i + 50 > num.intValue()) {
            int iIntValue = num.intValue() - 50;
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("interact_fault", mobParam);
            Map<String, String> map = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "newBuilder().appendParam…ult\", mobParam).builder()");
            C1015280cPz.LIZJ("poi_light_page_landing_error", map);
            return iIntValue;
        }
        return i;
    }
}
