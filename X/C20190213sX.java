package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS139S0101000_40;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13sX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20190213sX implements InterfaceC455590Hn0 {
    public static final C20190213sX LIZ = new C20190213sX();
    public static final Keva LIZIZ;
    public static long LIZJ;
    public static int LIZLLL;

    @Override // X.InterfaceC455590Hn0
    public final int LIZJ() {
        if (LIZIZ()) {
            return C19918812pr.LIZ();
        }
        return 0;
    }

    static {
        Keva repo = Keva.getRepo("privacy");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
        LIZJ = -1L;
        LIZLLL = -1;
    }

    public static int LIZLLL() {
        if (LIZLLL < 0) {
            LIZLLL = LIZIZ.getInt("app_list_check_count", 0);
        }
        return LIZLLL;
    }

    @Override // X.InterfaceC455590Hn0
    public final boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "app_list_permission_v2", 31744, 0) > 0) {
            return true;
        }
        return false;
    }

    public static void LJ(String str, Pair... pairArr) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) MapsKt__MapsKt.toMap(pairArr), "com.ss.android.ugc.aweme.compliance.business.permission.custom.applist.AppListPermissionManager", "com.ss.android.ugc.aweme.compliance.business.permission.custom.applist.AppListPermissionManager", "mob", "(Ljava/lang/String;[Lkotlin/Pair;)V", "0");
    }

    @Override // X.InterfaceC455590Hn0
    public final void LIZ(Context context, int i, C20192213sr c20192213sr) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            CrashlyticsWrapper.log("AppListPermissionManage", "guest mode, don't show dialog");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check count ");
        sb.append(LIZLLL());
        sb.append(' ');
        sb.append(C20190313sY.LIZ().LIZJ());
        CrashlyticsWrapper.log("AppListPermissionManage", StringBuilderCache.release(sb));
        if (LIZLLL() < C20190313sY.LIZ().LIZJ()) {
            if (LIZLLL() == 0) {
                CrashlyticsWrapper.log("AppListPermissionManage", "haven't shown");
                if (C20190313sY.LIZ().LIZ() == i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("position match ");
                    sb2.append(i);
                    CrashlyticsWrapper.log("AppListPermissionManage", StringBuilderCache.release(sb2));
                    if (C19918812pr.LIZ() != 0) {
                        CrashlyticsWrapper.log("AppListPermissionManage", "not granted, now show dialog");
                        LJFF(context, System.currentTimeMillis(), i, c20192213sr);
                        return;
                    }
                }
            } else {
                CrashlyticsWrapper.log("AppListPermissionManage", "have shown");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C20190313sY.LIZ().LJ() == i) {
                    if (LIZJ < 0) {
                        LIZJ = LIZIZ.getLong("last_app_list_check_time", 0L);
                    }
                    if (jCurrentTimeMillis - LIZJ > C20190313sY.LIZ().LIZLLL() * 24 * 3600 * 1000) {
                        CrashlyticsWrapper.log("AppListPermissionManage", "position match, time OK");
                        if (C19918812pr.LIZ() != 0) {
                            CrashlyticsWrapper.log("AppListPermissionManage", "not granted, now show dialog");
                            LJFF(context, jCurrentTimeMillis, i, c20192213sr);
                            return;
                        }
                    }
                }
            }
        }
        c20192213sr.invoke(100);
    }

    public static void LJFF(Context context, long j, int i, C20192213sr c20192213sr) throws Resources.NotFoundException {
        int i2 = i + 1;
        int iLIZLLL = LIZLLL() + 1;
        LIZLLL = iLIZLLL;
        Keva keva = LIZIZ;
        keva.storeInt("app_list_check_count", iLIZLLL);
        LIZJ = j;
        keva.storeLong("last_app_list_check_time", j);
        LJ("applist_permission_popup_show", TuplesKt.to("video_cnt", String.valueOf(i2)), TuplesKt.to("popup_cnt", String.valueOf(LIZLLL())));
        ALambdaS139S0101000_40 aLambdaS139S0101000_40 = new ALambdaS139S0101000_40(i2, (int) c20192213sr, (Function1<? super Integer, Unit>) 2);
        C19918812pr c19918812pr = C19918812pr.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C19918812pr.LIZ() != 0) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            Drawable drawable = AppCompatResources.getDrawable(duxAlertDialogBuilder.LJIIIZ, R.drawable.__res_0x7f08163c);
            Intrinsics.checkNotNull(drawable);
            duxAlertDialogBuilder.banner(drawable);
            CharSequence text = context.getResources().getText(R.string.__res_0x7f111dda);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            duxAlertDialogBuilder.positiveButton(text, new ALambdaS977S0100000_40(aLambdaS139S0101000_40, (Function1<? super Integer, Unit>) 2));
            CharSequence text2 = context.getResources().getText(R.string.__res_0x7f111dd9);
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            duxAlertDialogBuilder.negativeButton(text2, new ALambdaS977S0100000_40(aLambdaS139S0101000_40, (Function1<? super Integer, Unit>) 3));
            duxAlertDialogBuilder.title(R.string.__res_0x7f111ddb);
            duxAlertDialogBuilder.message(R.string.__res_0x7f111dd8);
            duxAlertDialogBuilder.autoDismiss(false);
            duxAlertDialogBuilder.show();
        }
    }
}
