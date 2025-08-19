package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554510qRi {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(Context context, String str) {
        String strLIZ = str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1027220cjF.LIZIZ().getCommerceBulletExperiment()) {
            strLIZ = BulletUriBuilder.LIZ(strLIZ, null);
        }
        AdContainerServiceProvider.LIZ().LJIIL(new C1554280qRL(context, strLIZ, null, false, null, false, null, null, 4088));
    }

    public static boolean LIZ(String str, String str2, Context context, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            context = null;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            if (context != null) {
                DmtToast.makeNegativeToast(context, R.string.network_unavailable);
                return false;
            }
            return false;
        }
        return true;
    }

    public static void LIZJ(Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            DmtToast.makeNegativeToast(context, R.string.network_unavailable);
        } else if (!AbstractC1566370qkq.LJIILLIIL(context, str2, false, null)) {
            LIZLLL(str, (Activity) context, str3, false, TextUtils.isEmpty(str3));
        }
    }

    @JvmStatic
    public static final void LIZLLL(String str, Activity fromAct, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        if (!LIZ(str, null, fromAct, 2)) {
            return;
        }
        LJ(str, fromAct, str2, z, z2);
    }

    @JvmStatic
    public static final void LJ(String str, Activity activity, String str2, boolean z, boolean z2) {
        Activity activity2;
        String strLJ;
        if (activity != null) {
            activity2 = activity;
        } else {
            activity2 = null;
        }
        if (!LIZ(str, null, activity2, 2)) {
            return;
        }
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra(MiPushMessage.KEY_TITLE, str2);
        }
        intent.putExtra("hide_nav_bar", z);
        intent.putExtra("use_webview_title", z2);
        String strLJ2 = "";
        if (str == null) {
            strLJ = "";
        } else {
            C1440650nU4 c1440650nU4 = new C1440650nU4(str);
            c1440650nU4.LIZLLL("show_more_button", ProfileManager.VERSION);
            String strLJ3 = c1440650nU4.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ3, "build(...)");
            C1440650nU4 c1440650nU42 = new C1440650nU4(strLJ3);
            c1440650nU42.LIZLLL("copy_link_action", ProfileManager.VERSION);
            strLJ = c1440650nU42.LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
        }
        intent.setData(Uri.parse(strLJ));
        if (C1027220cjF.LIZIZ().getCommerceBulletExperiment()) {
            if (str != null) {
                C1440650nU4 c1440650nU43 = new C1440650nU4(str);
                c1440650nU43.LIZLLL("show_more_button", ProfileManager.VERSION);
                String strLJ4 = c1440650nU43.LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ4, "build(...)");
                C1440650nU4 c1440650nU44 = new C1440650nU4(strLJ4);
                c1440650nU44.LIZLLL("copy_link_action", ProfileManager.VERSION);
                strLJ2 = c1440650nU44.LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ2, "build(...)");
            }
            if (activity != null) {
                IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                if (iBulletServiceCreateIBulletServicebyMonsterPlugin != null) {
                    iBulletServiceCreateIBulletServicebyMonsterPlugin.open(activity, strLJ2, intent.getExtras());
                    return;
                }
                return;
            }
        }
        intent.putExtra("bdx_act_request_code", -1);
        if (activity != null) {
            AppBaseUtils.LIZJ(activity, intent);
        }
    }
}
