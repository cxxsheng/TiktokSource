package Y;

import O.O;
import X.AbstractC20793016Ib;
import X.C15D6;
import X.C163E;
import X.C16EO;
import X.C19818512Zg;
import X.C1IIR;
import X.C20525315Dc;
import X.C20633615hr;
import X.C20634715i2;
import X.C20635115i6;
import X.C20635215i7;
import X.C454070HkY;
import X.C559630LqQ;
import X.InterfaceC20609915e2;
import android.content.Context;
import android.content.Intent;
import android.media.MediaRecorder;
import android.text.Layout;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.common.lib.AppLogNewUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingBannerActivity;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingIMActivity;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingOtherActivity;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingRecommendActivity;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingRedDotActivity;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingShoppingActivity;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingSubscribeActivity;
import com.ss.android.ugc.aweme.setting.ui.AboutActivity;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.ObservableEmitter;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ARunnableS378S0100000_42 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$28(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        ((AwemeCancelableProgressDialog) aRunnableS378S0100000_42.l0).lambda$dismiss$0();
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$4(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        ((InterfaceC20609915e2) aRunnableS378S0100000_42.l0).onConfirm();
    }

    public static final void run$1(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        Function0 tmp0 = (Function0) aRunnableS378S0100000_42.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void run$8(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        ((C20633615hr) aRunnableS378S0100000_42.l0).getClass();
        throw null;
    }

    public static final void run$0(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        ObservableEmitter emitter = (ObservableEmitter) aRunnableS378S0100000_42.l0;
        Intrinsics.checkNotNullParameter(emitter, "$emitter");
        emitter.onNext(Unit.INSTANCE);
        emitter.onComplete();
    }

    public static final void run$23(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20634715i2 c20634715i2 = (C20634715i2) aRunnableS378S0100000_42.l0;
        c20634715i2.V0.smoothScrollTo(0, c20634715i2.L0.getBottom());
        c20634715i2.V0.setBackgroundResource(R.color.BGInput);
    }

    public static final void run$29(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        Context context = (Context) aRunnableS378S0100000_42.l0;
        if (context instanceof FragmentActivity) {
            C454070HkY.LIZ().registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_COMMENT, new C15D6((FragmentActivity) context));
        }
    }

    public static final void run$30(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        final C20525315Dc c20525315Dc = (C20525315Dc) aRunnableS378S0100000_42.l0;
        C454070HkY.LIZ().registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_COMMENT, new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15Cx
            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final PermissionType getPermissionType() {
                return PermissionType.PERMISSION_TYPE_FUNCTIONAL;
            }

            @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
            public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                return c20525315Dc;
            }
        });
    }

    public static final void run$6(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20635115i6 c20635115i6 = (C20635115i6) aRunnableS378S0100000_42.l0;
        c20635115i6.K.smoothScrollTo(0, c20635115i6.f4211J.getBottom());
        c20635115i6.K.setBackgroundResource(R.color.BGInput);
    }

    public static final void run$7(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20635215i7 c20635215i7 = (C20635215i7) aRunnableS378S0100000_42.l0;
        c20635215i7.B.smoothScrollTo(0, c20635215i7.A.getBottom());
        c20635215i7.B.setBackgroundResource(R.color.BGInput);
    }

    public static final void run$10(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingOtherActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$11(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingRecommendActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$12(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingBannerActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$13(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingRedDotActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$14(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingBannerActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$15(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingRedDotActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$16(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingIMActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$17(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingShoppingActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$18(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingSubscribeActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$19(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingOtherActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$2(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        int i;
        C163E c163e = (C163E) aRunnableS378S0100000_42.l0;
        Layout layout = c163e.LJFF.getLayout();
        if (layout != null) {
            int ellipsisCount = layout.getEllipsisCount(c163e.LJFF.getLineCount() - 1);
            DmtTextView dmtTextView = c163e.LJFF;
            if (ellipsisCount > 0) {
                i = 8;
            } else {
                i = 0;
            }
            dmtTextView.setVisibility(i);
        }
    }

    public static final void run$20(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingRecommendActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$21(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingIMActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$22(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingShoppingActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$25(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        AboutActivity aboutActivity = (AboutActivity) aRunnableS378S0100000_42.l0;
        aboutActivity.o.setText("AI抖音");
        aboutActivity.n.setImageResource(R.drawable.__res_0x7f08579c);
        aboutActivity.b.setLeftText(aboutActivity.getString(R.string.__res_0x7f11b7b5));
        aboutActivity.b.setDesc("search.douyin.com");
        aboutActivity.f12281m.setText("京ICP备16016397号-70A >");
    }

    public static final void run$26(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        AboutActivity aboutActivity = (AboutActivity) aRunnableS378S0100000_42.l0;
        aboutActivity.o.setText("抖音精选");
        aboutActivity.n.setImageResource(R.drawable.__res_0x7f08579d);
        aboutActivity.b.setLeftText(aboutActivity.getString(R.string.__res_0x7f11b7b6));
        aboutActivity.b.setDesc("https://jingxuan.douyin.com");
    }

    public static final void run$27(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        AboutActivity aboutActivity = (AboutActivity) aRunnableS378S0100000_42.l0;
        aboutActivity.o.setText("抖音商城");
        aboutActivity.n.setImageResource(R.drawable.__res_0x7f08579e);
        aboutActivity.b.setLeftText(aboutActivity.getString(R.string.__res_0x7f11b7b7));
        aboutActivity.b.setDesc("https://mall.douyin.com");
    }

    public static final void run$3(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        try {
            ((C1IIR) aRunnableS378S0100000_42.l0).LIZIZ = new MediaRecorder();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.cre4", "lam7ini3", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            IMLog.e("CreatorAudioRecordManager", O.C("AudioRecordManager init exception = ", StackTraceUtils.getStackTraceString(e)));
        }
    }

    public static final void run$9(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20633615hr c20633615hr = (C20633615hr) aRunnableS378S0100000_42.l0;
        c20633615hr.getClass();
        Context context = c20633615hr.getContext();
        HashMap map = new HashMap();
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) PushSettingSubscribeActivity.class);
            intent.putExtra("mob_value", map);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static final void run$24(ARunnableS378S0100000_42 aRunnableS378S0100000_42) {
        C20634715i2 c20634715i2 = (C20634715i2) aRunnableS378S0100000_42.l0;
        Collections.addAll(c20634715i2.g2, c20634715i2.n, c20634715i2.o, c20634715i2.p, c20634715i2.q, c20634715i2.r, c20634715i2.s, c20634715i2.f4210t, c20634715i2.u, c20634715i2.v);
        Iterator it = ((HashSet) c20634715i2.g2).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    public static final void run$5(ARunnableS378S0100000_42 aRunnableS378S0100000_42) throws JSONException {
        AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) aRunnableS378S0100000_42.l0;
        abstractC20793016Ib.getClass();
        try {
            if (abstractC20793016Ib.LJII) {
                JSONObject jSONObjectLJJJJLL = C16EO.LJJJJLL(abstractC20793016Ib.LJIILIIL);
                if (((HashMap) abstractC20793016Ib.LJIILL).size() > 0) {
                    ((HashMap) abstractC20793016Ib.LIZIZ).putAll(abstractC20793016Ib.LJIILIIL);
                    ((HashMap) abstractC20793016Ib.LIZIZ).putAll(abstractC20793016Ib.LJIILL);
                    jSONObjectLJJJJLL = C16EO.LJJJJLI(abstractC20793016Ib.LIZIZ);
                }
                AppLogNewUtils.onEventV3(abstractC20793016Ib.LIZ, jSONObjectLJJJJLL);
                return;
            }
            if ("shoot".equals(abstractC20793016Ib.LIZ)) {
                IExternalService.Companion.getOrDefault().monitorService().provideMobService().onEventV3(abstractC20793016Ib.LIZ, abstractC20793016Ib.LJIILIIL);
            } else {
                C19818512Zg.LIZ(abstractC20793016Ib.LIZ, abstractC20793016Ib.LJIILIIL);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.met2.BaseMetricsEvent", "lambda$post$0", "java/lang/Throwable", ProfileManager.VERSION);
            if (abstractC20793016Ib.LIZ.equals("enter_tag_detail") && abstractC20793016Ib.getClass().getSimpleName().equals("EnterTagDetailEvent")) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, th.getMessage());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.BaseMetricsEvent", "lambda$post$0", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AppLogNewUtils.onEventV3("report_hash_tag_failed", jSONObject);
            }
        }
    }

    public ARunnableS378S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
