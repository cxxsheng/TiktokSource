package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.im.streak.settings.StreakFpsOpt;
import com.ss.android.ugc.aweme.im.streak.settings.StreakIconSetting;
import com.ss.android.ugc.aweme.im.streak.settings.StreakTextColorSetting;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NM {
    public static String LIZ(C15NB data) {
        Intrinsics.checkNotNullParameter(data, "data");
        StreakState streakState = data.a;
        if (streakState != StreakState.LIGHT_DOWN) {
            Map<String, Integer> map = StreakIconSetting.LIZ;
            String strLIZ = StreakIconSetting.LIZ(data.c, streakState);
            if (strLIZ != null) {
                return strLIZ;
            }
        }
        return "";
    }

    public static int LIZJ(C15NB data, StreakUIConfigParams streakUIConfig, Context context) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(streakUIConfig, "streakUIConfig");
        if (StreakFpsOpt.LIZLLL && data.a == StreakState.LIGHT_DOWN) {
            return 0;
        }
        if (context == null) {
            context = C1740710vI2.LIZJ();
        }
        if (data.a == StreakState.GRAY && streakUIConfig.getGrayTextColor() != 0) {
            return streakUIConfig.getGrayTextColor();
        }
        StreakState streakState = data.a;
        StreakState streakState2 = StreakState.RECOVER;
        if (streakState == streakState2 && streakUIConfig.getRecoverTextColor() != 0) {
            return streakUIConfig.getRecoverTextColor();
        }
        if (data.a == streakState2) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198);
        }
        Map<String, String> map = StreakTextColorSetting.LIZ;
        String str = (String) ((Map) StreakTextColorSetting.LIZIZ.getValue()).get(data.c);
        if (str != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZLLL(X.C15NB r6, com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "streakUIConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List<java.lang.String> r0 = r6.n
            if (r0 == 0) goto L72
            java.util.Iterator r5 = r0.iterator()
        L1c:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r3 = r5.next()
            java.lang.String r0 = "label"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L1c
            java.util.Map<java.lang.String, java.util.ArrayList<java.lang.String>> r0 = com.ss.android.ugc.aweme.im.streak.settings.StreakUseLabelTextSceneSettings.LIZ
            java.lang.String r2 = r6.c
            java.lang.String r1 = r7.getStyleSuffix()
            java.lang.String r0 = "level"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r1 == 0) goto L4d
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r8)
            r0.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            if (r1 != 0) goto L4e
        L4d:
            r1 = r8
        L4e:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.streak.settings.StreakUseLabelTextSceneSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r2)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L70
            boolean r0 = r0.contains(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L66:
            boolean r0 = com.ss.android.ugc.aweme.im.extension.UnitExtensionKt.LIZ(r0)
            if (r0 == 0) goto L1c
            r4.add(r3)
            goto L1c
        L70:
            r0 = 0
            goto L66
        L72:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15NM.LIZLLL(X.15NB, com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams, java.lang.String):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(X.C15NB r6, com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "streakUIConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r1 = r6.a
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.LIGHT_DOWN
            java.lang.String r5 = ""
            if (r1 != r0) goto L18
            return r5
        L18:
            java.lang.String r2 = r7.getStyleSuffix()
            java.util.Map<java.lang.String, java.util.ArrayList<java.lang.String>> r0 = com.ss.android.ugc.aweme.im.streak.settings.StreakLabelTextSettings.LIZ
            java.lang.String r3 = r6.c
            java.lang.String r0 = "level"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r2 == 0) goto L37
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r8)
            r0.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            if (r1 != 0) goto L38
        L37:
            r1 = r8
        L38:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.streak.settings.StreakLabelTextSettings.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r3)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 != 0) goto L4a
            java.util.ArrayList<java.lang.String> r0 = com.ss.android.ugc.aweme.im.streak.settings.StreakLabelTextSettings.LIZIZ
        L4a:
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto Lc0
            java.lang.String r4 = r6.o
            if (r4 != 0) goto L58
            java.lang.String r4 = r6.g
            if (r4 == 0) goto L5e
        L58:
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 == 0) goto L71
        L5e:
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r1 = r6.a
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.LIGHT
            if (r1 == r0) goto L68
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.GRAY
            if (r1 != r0) goto La9
        L68:
            int r0 = r6.b
            if (r0 <= 0) goto La9
            java.lang.String r5 = java.lang.String.valueOf(r0)
        L70:
            r4 = r5
        L71:
            X.0vUl r3 = X.C1748600vUl.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "flame text show: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " from="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " suffix="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 0
            r0 = 6
            X.C1748600vUl.LJFF(r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 32
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        La9:
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.RECOVER
            if (r1 != r0) goto L70
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131839852(0x7f114b6c, float:1.9312967E38)
            java.lang.String r5 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            goto L70
        Lc0:
            java.lang.String r4 = r6.g
            if (r4 != 0) goto L58
            r4 = r5
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15NM.LIZIZ(X.15NB, com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams, java.lang.String):java.lang.String");
    }
}
