package X;

import android.content.Context;
import android.content.Intent;
import android.util.LruCache;
import android.widget.RemoteViews;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118470f6Q {
    public static final LruCache<Integer, Boolean> LIZ = new LruCache<>(30);

    public static boolean LJ() {
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && C3194015p.LIZ) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJI(FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (NewUserFirstLaunchOptAB.LIZIZ()) {
            return;
        }
        Intent intent = new Intent("com.ss.android.ugc.aweme.search.widget.NOTIFICATION");
        intent.setPackage(activity.getPackageName());
        intent.putExtra("count", i);
        activity.sendBroadcast(intent);
    }

    public static void LIZ(int i, Context context, RemoteViews views) {
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(context, "context");
        views.setViewVisibility(R.id.fz, 8);
        views.setViewVisibility(R.id.ga, 8);
        views.setViewVisibility(R.id.fy, 0);
        LIZ.put(Integer.valueOf(i), Boolean.TRUE);
    }

    public static void LIZIZ(int i, Context context, RemoteViews views) {
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(context, "context");
        views.setTextViewText(R.id.f9, context.getString(R.string.__res_0x7f110057));
        views.setViewVisibility(R.id.fz, 8);
        views.setViewVisibility(R.id.ga, 8);
        views.setViewVisibility(R.id.fy, 0);
        views.setViewVisibility(R.id.gb, 0);
        views.setViewVisibility(R.id.j4, 8);
        views.setViewVisibility(R.id.j1, 8);
        views.setViewVisibility(R.id.j2, 8);
        LIZ.put(Integer.valueOf(i), Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer LIZLLL(java.util.List r10, int r11, boolean r12) {
        /*
            java.lang.String r0 = "sugWords"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r0 = X.C1118690f6m.LIZIZ()
            r9 = 0
            if (r11 == r0) goto L6b
            int r0 = X.C1118690f6m.LIZJ()
            if (r11 == r0) goto L6b
            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper.LIZ()
            java.lang.String r0 = "keva_key_hot_spot_click_cnt"
            r6 = 0
            int r5 = r1.getInt(r0, r6)
            com.bytedance.keva.Keva r3 = com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper.LIZ()
            java.lang.String r2 = "keva_key_hot_spot_click_time_stamp"
            r0 = 0
            long r3 = r3.getLong(r2, r0)
            com.bytedance.keva.Keva r2 = com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper.LIZ()
            java.lang.String r1 = "keva_key_hot_spot_click_uid"
            java.lang.String r0 = ""
            java.lang.String r7 = r2.getString(r1, r0)
            X.0f6p r8 = X.C1118710f6o.LIZ
            int r0 = r8.LIZIZ()
            if (r5 < r0) goto L6c
            java.text.SimpleDateFormat r0 = X.C1118510f6U.LIZ
            long r1 = java.lang.System.currentTimeMillis()
            java.text.SimpleDateFormat r5 = X.C1118510f6U.LIZ
            java.util.Date r0 = new java.util.Date
            r0.<init>(r3)
            java.lang.String r3 = r5.format(r0)
            java.util.Date r0 = new java.util.Date
            r0.<init>(r1)
            java.lang.String r0 = r5.format(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L6c
        L6b:
            return r9
        L6c:
            int r0 = r10.size()
            r5 = 2
            if (r0 < r5) goto L6b
            r4 = 1
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r10, r4)
            com.ss.android.ugc.aweme.discover.model.suggest.Word r0 = (com.ss.android.ugc.aweme.discover.model.suggest.Word) r0
            if (r0 == 0) goto Lbf
            int r0 = r0.getWordType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L84:
            r3 = 37
            if (r1 == 0) goto Lbd
            int r0 = r1.intValue()
            if (r0 == r5) goto L94
            int r0 = r1.intValue()
            if (r0 != r3) goto Lbd
        L94:
            r2 = 1
        L95:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r10, r5)
            com.ss.android.ugc.aweme.discover.model.suggest.Word r0 = (com.ss.android.ugc.aweme.discover.model.suggest.Word) r0
            if (r0 == 0) goto Lb4
            int r0 = r0.getWordType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto Lb4
            int r0 = r1.intValue()
            if (r0 == r5) goto Lb3
            int r0 = r1.intValue()
            if (r0 != r3) goto Lb4
        Lb3:
            r6 = 1
        Lb4:
            if (r12 == 0) goto Lc1
            if (r2 == 0) goto L6b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            return r9
        Lbd:
            r2 = 0
            goto L95
        Lbf:
            r1 = r9
            goto L84
        Lc1:
            if (r2 == 0) goto Lca
            if (r6 != 0) goto Ld1
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            return r9
        Lca:
            if (r6 == 0) goto L6b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            return r9
        Ld1:
            int r0 = r8.LIZ()
            if (r0 != r4) goto Ldc
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            return r9
        Ldc:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1118470f6Q.LIZLLL(java.util.List, int, boolean):java.lang.Integer");
    }

    public static boolean LJFF(Word word, RemoteViews views, Context context, int i, List sugWords, int i2) {
        String word2;
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sugWords, "sugWords");
        if ((i == C1118690f6m.LIZ() || i == R.layout.__res_0x7f0d0066) && sugWords.size() < 3) {
            LIZIZ(i2, context, views);
            return true;
        }
        if ((i == C1118690f6m.LIZLLL() || i == C1118690f6m.LIZIZ() || i == C1118690f6m.LIZJ() || i == R.layout.__res_0x7f0d0071 || i == R.layout.__res_0x7f0d006c || i == R.layout.__res_0x7f0d3245 || i == R.layout.__res_0x7f0d3243) && sugWords.size() < 2) {
            LIZIZ(i2, context, views);
            return true;
        }
        if (word != null && (word2 = word.getWord()) != null && word2.length() != 0) {
            if (LJ()) {
                LIZIZ(i2, context, views);
                return true;
            }
            views.setViewVisibility(R.id.fz, 0);
            views.setViewVisibility(R.id.ga, 0);
            views.setViewVisibility(R.id.fy, 8);
            LIZ.put(Integer.valueOf(i2), Boolean.FALSE);
            return false;
        }
        LIZIZ(i2, context, views);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZJ(android.content.Context r14, int r15, java.lang.String r16, java.lang.String r17, kotlin.Pair r18, float r19) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1118470f6Q.LIZJ(android.content.Context, int, java.lang.String, java.lang.String, kotlin.Pair, float):kotlin.Pair");
    }
}
