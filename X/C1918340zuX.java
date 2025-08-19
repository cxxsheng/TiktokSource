package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AdaptationScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918340zuX {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;

    public static int LIZ() {
        if (LJ == 0) {
            LJI();
        }
        return LJ;
    }

    public static int LIZJ() {
        if (LIZLLL == 0) {
            LIZLLL = (C840850Wrw.LIZJ() * 212) / 375;
        }
        return LIZLLL;
    }

    public static int LIZLLL() {
        if (LIZJ == 0) {
            Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            LIZJ = (int) UIUtils.dip2Px(currentActivity, 160.0f);
        }
        return LIZJ;
    }

    public static void LJI() {
        Activity activity;
        Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        LJ = ((int) UIUtils.dip2Px(currentActivity, 20.0f)) + LJ(currentActivity);
        LJFF = (int) (C840850Wrw.LIZIZ() * 0.2f);
        if ((currentActivity instanceof Activity) && (activity = (Activity) currentActivity) != null) {
            LJFF = (int) ((C840850Wrw.LIZIZ() - AdaptationScreenUtils.LIZ(activity)) * 0.2f);
        }
    }

    public static int LJ(Context context) {
        int iLJFF = LJFF(context);
        if (LIZIZ == 0) {
            LIZIZ = UIUtils.getStatusBarHeight(context);
        }
        return iLJFF + LIZIZ;
    }

    public static int LJFF(Context context) throws Resources.NotFoundException {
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
        int iLIZJ = C840850Wrw.LIZJ();
        if (LIZIZ == 0) {
            LIZIZ = UIUtils.getStatusBarHeight(context);
        }
        return ((int) (LIZIZ * model.getStatusBar())) + ((int) (LJFF(context) * model.getNaviBar())) + ((int) (C840850Wrw.LIZIZ() * model.getScreenHeight())) + ((int) (iLIZJ * model.getScreenWidth())) + iDip2Px;
    }
}
