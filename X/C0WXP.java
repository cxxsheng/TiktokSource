package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.IMobClickAbility;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.ability.MobClickAbility;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WXP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WXP {
    public static InterfaceC457360Hpr LIZ;
    public static final ConcurrentHashMap<String, Intent> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, View> LIZJ = new ConcurrentHashMap<>();

    public static void LIZIZ(Intent intent, String className) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(className, "className");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("intent_name", className);
            jSONObject.put("intent_action", intent.getAction());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.dee6", "lint2i", "org/json/JSONException", ProfileManager.VERSION);
        }
        IMobClickAbility iMobClickAbilityLIZIZ = MobClickAbility.LIZIZ();
        if (iMobClickAbilityLIZIZ != null) {
            iMobClickAbilityLIZIZ.LIZ(jSONObject);
        }
    }

    public static void LIZJ(Context context, Intent intent) {
        ActivityInfo activityInfoResolveActivityInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent != null && (activityInfoResolveActivityInfo = intent.resolveActivityInfo(context.getPackageManager(), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) != null && activityInfoResolveActivityInfo.exported) {
            HashSet hashSet = new HashSet();
            hashSet.add("android.intent.action.CHOOSER");
            hashSet.add("android.intent.action.SEND");
            hashSet.add("android.intent.action.SEND_MULTIPLE");
            hashSet.add("android.media.action.IMAGE_CAPTURE");
            hashSet.add("android.media.action.IMAGE_CAPTURE_SECURE");
            hashSet.add("android.media.action.VIDEO_CAPTURE");
            if (hashSet.contains(intent.getAction())) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZLLL(android.content.Intent r22, java.lang.String[] r23) {
        /*
            r14 = 0
            r1 = r22
            if (r1 != 0) goto L6
            return r14
        L6:
            java.lang.String r0 = "VENDOR_BACK_URL_FOR_INTENT_KEY"
            java.lang.String r5 = r1.getStringExtra(r0)
            java.lang.String r0 = "VENDOR_BTN_NAME_FOR_INTENT_KEY"
            java.lang.String r4 = r1.getStringExtra(r0)
            java.lang.String r0 = "VENDOR_BACK_INTENT_FOR_INTENT_KEY"
            android.os.Parcelable r2 = r1.getParcelableExtra(r0)
            android.content.Intent r2 = (android.content.Intent) r2
            if (r2 != 0) goto L1d
            return r14
        L1d:
            android.content.Context r1 = X.C840820Wrt.LIZJ()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            android.content.ComponentName r10 = r2.resolveActivity(r0)
            r3 = 1
            if (r10 == 0) goto L93
            r1 = r23
            if (r1 == 0) goto L93
            r2 = 101322(0x18bca, float:1.41982E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r10)
            if (r0 != 0) goto Lad
            java.lang.Object[] r11 = new java.lang.Object[r14]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r10, r11)
            if (r0 != 0) goto Lad
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r13.<init>(r14, r0)
            r0 = -481651358(0xffffffffe34a9562, float:-3.7370065E21)
            r13.setHashTokenValue(r0)
            r13.psm = r3
            r7 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            java.lang.String r12 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r2 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r2.isIntercept()
            if (r0 == 0) goto L94
            java.lang.String r8 = "android/content/ComponentName"
            java.lang.String r9 = "getPackageName"
            java.lang.Object r12 = r2.getReturnValue()
            r6.postInvoke(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r0 = r2.getReturnValue()
        L7c:
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L93
            if (r5 == 0) goto L93
            int r0 = r5.length()
            if (r0 == 0) goto L93
            if (r4 == 0) goto L93
            int r0 = r4.length()
            if (r0 == 0) goto L93
            r14 = 1
        L93:
            return r14
        L94:
            java.lang.String r0 = r10.getPackageName()
            java.lang.String r17 = "android/content/ComponentName"
            java.lang.String r18 = "getPackageName"
            r15 = r6
            r16 = r7
            r19 = r10
            r20 = r11
            r21 = r0
            r22 = r13
            r23 = r3
            r15.postInvoke(r16, r17, r18, r19, r20, r21, r22, r23)
            goto L7c
        Lad:
            java.lang.String r0 = r10.getPackageName()
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WXP.LIZLLL(android.content.Intent, java.lang.String[]):boolean");
    }

    @JvmStatic
    public static final C0WXI LIZ(Intent intent, Activity activity, String[] strArr) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0WXI c0wxi = new C0WXI(intent, activity, strArr);
        c0wxi.setVisibility(4);
        int intExtra = intent.getIntExtra("VENDOR_BACK_VIEW_BG_COLOR_KEY", 0);
        if (intExtra != 0) {
            c0wxi.setAnchorBackgroundColor(intExtra);
        }
        c0wxi.setNeedBackArrow(intent.getBooleanExtra("VENDOR_BACK_VIEW_NEED_ARROW_KEY", false));
        int intExtra2 = intent.getIntExtra("VENDOR_BACK_VIEW_INTERVAL_TO_BOTTOM_KEY", Integer.MIN_VALUE);
        if (intExtra2 > Integer.MIN_VALUE) {
            c0wxi.setPxToBottom(intExtra2);
        } else {
            float f = C0WXI.j;
            c0wxi.setPxToTop(C0WXI.j);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, UnitUtils.dp2px(90.0d), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0wxi, layoutParams);
        return c0wxi;
    }
}
