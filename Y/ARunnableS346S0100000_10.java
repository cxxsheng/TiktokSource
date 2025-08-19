package Y;

import X.AbstractC452850Hia;
import X.C0H28;
import X.C0H58;
import X.C0H59;
import X.C0HAP;
import X.C0HAY;
import X.C0HBO;
import X.C0HD7;
import X.C0HQ3;
import X.C0HZA;
import X.C0HZB;
import X.C0I7R;
import X.C1258010ijU;
import X.C1258960il1;
import X.C168000dv;
import X.C441520HCx;
import X.C444910HPy;
import X.C446260HVd;
import X.C447300HZd;
import X.C447460HZt;
import X.C447700HaH;
import X.C447950Hag;
import X.C451910Hh4;
import X.C451950Hh8;
import X.C452380Hhp;
import X.C452870Hic;
import X.C454090Hka;
import X.C454100Hkb;
import X.C454300Hkv;
import X.C458800HsB;
import X.C463080Hz5;
import X.C464230I2g;
import X.C689302fo;
import X.C837690Wmq;
import X.InterfaceC448920HcF;
import X.RunnableC447440HZr;
import X.RunnableC452760HiR;
import X.RunnableC452800HiV;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleBottomSysActivity;
import com.bytedance.android.push.permission.boot.component.GoogleTopSysActivity;
import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.bytedance.android.push.permission.boot.component.HwBSysActivity;
import com.bytedance.android.push.permission.boot.component.HwTSysActivity;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.AliveOnlineSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.BitmapFinalizeOpt;
import com.bytedance.user.engagement.widget.add.ability.SysDialogAbility;
import com.bytedance.user.engagement.widget.service.impl.WidgetEventServiceImpl;
import com.example.ug.explore.api.widget.guide.configsystem.BSysActivity;
import com.example.ug.explore.api.widget.guide.configsystem.TSysActivity;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultLauncherCommonFlavorService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.splash.IPreinstallApi;
import com.ss.android.ugc.awemepushapi.RedBadgeScene;
import com.ss.android.ugc.awemepushlib.interaction.PushInitializer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class ARunnableS346S0100000_10 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$23(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        GoogleTopSysActivity.LJ((GoogleTopSysActivity) aRunnableS346S0100000_10.l0);
    }

    @Override // java.lang.Runnable
    public final void run() {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$17(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        ((C458800HsB) aRunnableS346S0100000_10.l0).LJIILIIL = true;
    }

    public static final void run$25(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        ((GoogleTstSysActivity) aRunnableS346S0100000_10.l0).LJIILIIL();
    }

    public static final void run$26(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        ((GoogleTstSysActivity) aRunnableS346S0100000_10.l0).LJIILIIL();
    }

    public static final void run$27(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        ((GoogleTstSysActivity) aRunnableS346S0100000_10.l0).LJIILIIL();
    }

    public static final void run$10(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        Activity activity = (Activity) aRunnableS346S0100000_10.l0;
        if (PushInitializer.LJFF == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onPause(C0HBO.LIZLLL(activity));
        }
    }

    public static final void run$14(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        Activity activity = (Activity) aRunnableS346S0100000_10.l0;
        if (PushInitializer.LJFF == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onResume(C0HBO.LIZLLL(activity));
        }
    }

    public static final void run$19(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        C447300HZd.LIZ.LJIIIZ((Map) aRunnableS346S0100000_10.l0);
    }

    public static final void run$20(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        ExploreServiceImpl.LJIIJ().LJIIIZ(((RedBadgeScene) aRunnableS346S0100000_10.l0).getScene());
    }

    public static final void run$7(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        DefaultLauncherCommonFlavorService.LJ().LIZJ((Context) aRunnableS346S0100000_10.l0);
    }

    public static final void run$9(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        ((C447950Hag) aRunnableS346S0100000_10.l0).LJIL = new InterfaceC448920HcF() { // from class: X.0Hcc
        };
    }

    public static final void run$13(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        Runnable runnable = (Runnable) aRunnableS346S0100000_10.l0;
        if (PushInitializer.LIZ) {
            runnable.run();
        } else {
            ((LinkedList) PushInitializer.LJII).add(runnable);
        }
    }

    public static final void run$18(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        C0I7R c0i7r;
        C464230I2g c464230I2g = (C464230I2g) aRunnableS346S0100000_10.l0;
        if (c464230I2g.LIZ.get() && (c0i7r = c464230I2g.LIZIZ) != null) {
            c0i7r.LIZ();
        }
    }

    public static final void run$21(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        C451910Hh4 c451910Hh4 = (C451910Hh4) aRunnableS346S0100000_10.l0;
        c451910Hh4.getClass();
        ProcessLifecycleOwner.get().getLifecycle().addObserver(c451910Hh4);
    }

    public static final void run$8(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        Context context = (Context) aRunnableS346S0100000_10.l0;
        if (ABManager.getInstance().getIntValue(true, "bitmap_finalize_opt", 31744, 1) == 1 && Build.VERSION.SDK_INT == 23) {
            BitmapFinalizeOpt.start(context, false);
        }
    }

    public static final void run$0(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        SysDialogAbility this$0 = (SysDialogAbility) aRunnableS346S0100000_10.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C451950Hh8.f.get(new Object[0]).getClass();
        if (C451950Hh8.g && this$0.n == SysDialogAbility.SysDialogStatus.WAIT_FOR_SHOW) {
            this$0.n = SysDialogAbility.SysDialogStatus.SHOWING;
            WidgetEventServiceImpl.a.onWidgetAddDialogShowEvent(this$0.c, "add_pop", "sys_dialog", this$0.d, this$0.e);
        }
    }

    public static final void run$1(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        SysDialogAbility this$0 = (SysDialogAbility) aRunnableS346S0100000_10.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.f8145m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAddWidget]after fromBackgroundToForeground ");
        sb.append(this$0.a.LJII());
        sb.append(" mill,cur sysDialogStatus is ");
        sb.append(this$0.n);
        C463080Hz5.LIZ(str, StringBuilderCache.release(sb));
        if (this$0.n == SysDialogAbility.SysDialogStatus.CLOSED) {
            this$0.n = SysDialogAbility.SysDialogStatus.CAN_SHOW;
            this$0.LJIILLIIL();
        }
    }

    public static final void run$2(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        TSysActivity tSysActivity = (TSysActivity) aRunnableS346S0100000_10.l0;
        tSysActivity.getClass();
        BSysActivity bSysActivityLIZ = BSysActivity.LIZ();
        if (bSysActivityLIZ != null) {
            TSysActivity.LJ(tSysActivity.n.LIZ);
            bSysActivityLIZ.a = true;
            bSysActivityLIZ.b = true;
            bSysActivityLIZ.c = "success";
        }
        tSysActivity.finish();
    }

    public static final void run$3(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        RunnableC452760HiR runnableC452760HiR = (RunnableC452760HiR) aRunnableS346S0100000_10.l0;
        runnableC452760HiR.getClass();
        BSysActivity bSysActivityLIZ = BSysActivity.LIZ();
        if (bSysActivityLIZ != null) {
            TSysActivity.LJ(runnableC452760HiR.a.n.LIZ);
            bSysActivityLIZ.a = true;
            bSysActivityLIZ.b = true;
            bSysActivityLIZ.c = "success";
        }
        runnableC452760HiR.a.finish();
    }

    public static final void run$4(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        RunnableC452800HiV runnableC452800HiV = (RunnableC452800HiV) aRunnableS346S0100000_10.l0;
        runnableC452800HiV.getClass();
        BSysActivity bSysActivityLIZ = BSysActivity.LIZ();
        if (bSysActivityLIZ != null) {
            TSysActivity.LJ(runnableC452800HiV.a.n.LIZ);
            bSysActivityLIZ.a = true;
            bSysActivityLIZ.b = true;
            bSysActivityLIZ.c = "success";
        }
        runnableC452800HiV.a.finish();
    }

    public static final void run$6(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        LegoTask legoTaskCreateZoinSoTask;
        C1258010ijU c1258010ijU = (C1258010ijU) aRunnableS346S0100000_10.l0;
        c1258010ijU.getClass();
        IPreinstallApi iPreinstallApi = (IPreinstallApi) ServiceManager.get().getService(IPreinstallApi.class);
        if (iPreinstallApi != null) {
            legoTaskCreateZoinSoTask = iPreinstallApi.createZoinSoTask();
        } else {
            legoTaskCreateZoinSoTask = null;
        }
        legoTaskCreateZoinSoTask.run(c1258010ijU.LIZ);
    }

    public static final void run$16(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        C0H28 c0h28 = (C0H28) aRunnableS346S0100000_10.l0;
        c0h28.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(c0h28.getLooper());
        QmiHandler.setName2(transmitHandler, "ImageRequestJobScheduler_handleLooperPreparedOnUIThread_mImageAsyncHandler");
        c0h28.c = transmitHandler;
        QmiHandler.setName2(new TransmitHandler(Looper.myLooper()), "ImageRequestJobScheduler_handleLooperPreparedOnUIThread_mImageBgHandler");
        c0h28.getClass();
        List<Runnable> list = c0h28.b;
        if (list != null && !list.isEmpty()) {
            Iterator<Runnable> it = c0h28.b.iterator();
            while (it.hasNext()) {
                c0h28.c.post(it.next());
            }
            ((LinkedList) c0h28.b).clear();
        }
    }

    public static final void run$22(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        final GoogleBottomSysActivity googleBottomSysActivity = (GoogleBottomSysActivity) aRunnableS346S0100000_10.l0;
        C452870Hic c452870HicLJIIIIZZ = googleBottomSysActivity.h.LJIIIIZZ();
        final View viewLIZ = googleBottomSysActivity.h.LIZ(googleBottomSysActivity, ((GoogleCustomSysDialogServiceImpl) googleBottomSysActivity.j).LIZIZ);
        if (c452870HicLJIIIIZZ.LJFF > 0) {
            ViewGroup.MarginLayoutParams layoutParams = (ViewGroup.MarginLayoutParams) viewLIZ.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, -2);
            }
            int i = c452870HicLJIIIIZZ.LJFF;
            layoutParams.setMargins(i, 0, i, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
        }
        googleBottomSysActivity.o.addView(viewLIZ);
        googleBottomSysActivity.o.setGravity(80);
        ((ViewGroup.MarginLayoutParams) googleBottomSysActivity.o.getLayoutParams()).setMargins(0, 0, 0, (int) googleBottomSysActivity.h.LJIIIIZZ().LIZ);
        TimonTransmit.android_view_View_post(googleBottomSysActivity.o, new Runnable() { // from class: X.0Hi5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                googleBottomSysActivity.h.LJIIL(viewLIZ);
                ((GoogleCustomSysDialogServiceImpl) googleBottomSysActivity.j).LIZLLL = C837690Wmq.LIZ(viewLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(googleBottomSysActivity, new Intent(googleBottomSysActivity, (Class<?>) GoogleTopSysActivity.class));
            }
        });
    }

    public static final void run$24(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        GoogleTstSysActivity googleTstSysActivity = (GoogleTstSysActivity) aRunnableS346S0100000_10.l0;
        Bitmap bitmapLIZ = C837690Wmq.LIZ(googleTstSysActivity.q);
        AbstractC452850Hia abstractC452850Hia = googleTstSysActivity.h;
        abstractC452850Hia.getClass();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZ, 0, 0, bitmapLIZ.getWidth(), bitmapLIZ.getHeight() - abstractC452850Hia.i.LJJI);
        ImageView imageView = (ImageView) ((HashMap) abstractC452850Hia.a).get(1);
        String strLJIIIZ = abstractC452850Hia.LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateHostCustomView]hostCustomViewImageView:");
        sb.append(imageView);
        C0HZA.LIZIZ(strLJIIIZ, StringBuilderCache.release(sb));
        if (imageView != null) {
            imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0H59] */
    public static final void run$5(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        Object objCreateFailure;
        Context context = (Context) aRunnableS346S0100000_10.l0;
        Intrinsics.checkNotNullParameter(context, "$context");
        try {
            C0H58.LIZIZ = new ContentObserver() { // from class: X.0H59
                public AsyncContext _async_context;

                @Override // android.database.ContentObserver
                public final void onChange(boolean z, Uri uri) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        super.onChange(z, uri);
                        if (uri != null) {
                            C0H58.LIZ = Intrinsics.areEqual(uri.getQueryParameter("log_switch_status"), ProfileManager.VERSION);
                        }
                        C0H58.LIZLLL(Intrinsics.stringPlus("onChange: debuggable = ", Boolean.valueOf(C0H58.LIZ)));
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            String pkg = context.getPackageName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Channel.Client[1000028]");
            Intrinsics.checkNotNullExpressionValue(pkg, "pkg");
            String strSubstring = pkg.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) pkg, ".", 0, false, 6, (Object) null), pkg.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append('.');
            StringBuilderCache.release(sb);
            C0H59 c0h59 = C0H58.LIZIZ;
            if (c0h59 == null) {
                objCreateFailure = null;
            } else {
                C0H58.LIZIZ(context.getContentResolver(), C0H58.LIZJ, c0h59);
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C0H58.LIZLLL.getClass();
            Intrinsics.stringPlus(" exception:", thM1869exceptionOrNullimpl.getMessage());
        }
    }

    public static final void run$11(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        final Context context = (Context) aRunnableS346S0100000_10.l0;
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0Hkc
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "PushInitializer";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                C449430Hd4.LIZ(context).LIZIZ(user.getSecUid());
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                C449430Hd4.LIZ(context).LIZIZ("");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User user, User user2) {
                C449430Hd4.LIZ(context).LIZIZ(user2.getSecUid());
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User user2) {
                String secUid = user2.getSecUid();
                if (user != null && TextUtils.equals(secUid, user.getSecUid())) {
                    return;
                }
                C449430Hd4.LIZ(context).LIZIZ(secUid);
            }
        });
        if (!ComplianceServiceProvider.businessService().isGuestMode()) {
            C447700HaH c447700HaHLIZLLL = C447700HaH.LIZLLL();
            c447700HaHLIZLLL.getClass();
            DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
            boolean z = false;
            if (!StringUtils.isEmpty(deviceidManager.tryGetClientId()) && !StringUtils.isEmpty(deviceidManager.tryGetDeviceId())) {
                CrashlyticsWrapper.log("AwemePushConfigManager", "invoke setIsShutPushOnStopService");
                C0HAY.LIZ((Application) context.getApplicationContext());
                C0HZB c0hzbLIZIZ = C0HZB.LIZIZ();
                if (!c447700HaHLIZLLL.LIZ(context) || c447700HaHLIZLLL.LJIILL > 0) {
                    z = true;
                }
                c0hzbLIZIZ.getClass();
                C0HD7.LIZ(new RunnableC447440HZr(c0hzbLIZIZ, z));
                C0HAY.LIZ((Application) context.getApplicationContext());
                final C0HZB c0hzbLIZIZ2 = C0HZB.LIZIZ();
                if (c447700HaHLIZLLL.LIZ == null) {
                    C447460HZt c447460HZt = C447460HZt.LIZIZ;
                    if (c447460HZt != null) {
                        c447700HaHLIZLLL.LIZ = c447460HZt.LIZ.getDefaultUninstallQuestionUrl();
                    } else {
                        throw new IllegalStateException("Please call holdService to initialize");
                    }
                }
                final String str = c447700HaHLIZLLL.LIZ;
                c0hzbLIZIZ2.getClass();
                C0HD7.LIZ(new Runnable() { // from class: X.0HZP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c0hzbLIZIZ2.getClass();
                        ((AliveOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, AliveOnlineSettings.class)).LJJJIL(str);
                    }
                });
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("port", deviceidManager.getHttpMonitorPort());
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("http_monitor_port_ug", jSONObject, "com.ss.android.ugc.awemepushlib.manager.AwemePushConfigManager", "com.ss.android.ugc.awemepushlib.manager.AwemePushConfigManager", "updateAppConfig", "(Landroid/content/Context;)V", "0");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.awe.man.awe13", "uappcon", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                C447700HaH.LJFF(context);
                if (!C168000dv.LIZ) {
                    C0HAP.LJ(context);
                }
            }
            if (C441520HCx.LIZLLL.get()) {
                C441520HCx.LIZJ.set(true);
                C441520HCx.LIZ.LIZIZ();
            }
        }
    }

    public static final void run$28(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        boolean zAwait;
        HwTSysActivity hwTSysActivity = (HwTSysActivity) aRunnableS346S0100000_10.l0;
        hwTSysActivity.getClass();
        HwBSysActivity hwBSysActivityLIZ = HwBSysActivity.LIZ();
        if (hwBSysActivityLIZ != null) {
            C452380Hhp c452380Hhp = hwTSysActivity.p;
            if (c452380Hhp != null && c452380Hhp.LIZLLL == null) {
                C0HZA.LIZIZ("HwTSysActivity", "[dismissCustomDialog]latestAllDialogBitmap is null");
                long j = hwTSysActivity.g.LJIILL;
                if (j > 0) {
                    try {
                        zAwait = hwTSysActivity.p.LJ.await(j, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.HwTSysActivity", "lambda$dismissCustomDialog$2", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HZA.LJFF("HwTSysActivity", "[dismissCustomDialog]exception ", th);
                        zAwait = false;
                    }
                    C0HZA.LIZIZ("HwTSysActivity", "[dismissCustomDialog]await latestAllDialogBitmap result:" + zAwait);
                }
            } else {
                C0HZA.LIZIZ("HwTSysActivity", "[dismissCustomDialog]latestAllDialogBitmap is not null");
            }
            C452380Hhp c452380Hhp2 = hwTSysActivity.p;
            if (c452380Hhp2 != null && c452380Hhp2.LIZLLL != null) {
                C0HZA.LIZIZ("HwTSysActivity", "[dismissCustomDialog]set latestAllDialogBitmap to BSysActivity background");
                hwBSysActivityLIZ.e.setImageBitmap(hwTSysActivity.p.LIZLLL);
            } else {
                C0HZA.LIZIZ("HwTSysActivity", "[dismissCustomDialog]not update BSysActivity background");
            }
            hwBSysActivityLIZ.a = true;
            hwBSysActivityLIZ.b = true;
            hwBSysActivityLIZ.c = "success";
        }
        hwTSysActivity.finish();
    }

    public static final void run$12(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        SharedPreferences sharedPreferences;
        int i;
        Context context = (Context) aRunnableS346S0100000_10.l0;
        C447700HaH c447700HaHLIZLLL = C447700HaH.LIZLLL();
        c447700HaHLIZLLL.getClass();
        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context, "push_setting", 0);
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "push_setting", 0)) != null) {
            if (!c447700HaHLIZLLL.LIZIZ) {
                i = 1;
            } else {
                i = 0;
            }
            c447700HaHLIZLLL.LJIILL = sharedPreferences.getInt("shut_push_on_stop_service", i);
            c447700HaHLIZLLL.LJIILIIL = sharedPreferences.getInt("allow_settings_notify_enable", c447700HaHLIZLLL.LIZIZ ? 1 : 0);
            c447700HaHLIZLLL.LJIILJJIL = sharedPreferences.getBoolean("notify_enabled", true);
            C447460HZt c447460HZt = C447460HZt.LIZIZ;
            if (c447460HZt != null) {
                c447700HaHLIZLLL.LIZ = sharedPreferences.getString("uninstall_question_url", c447460HZt.LIZ.getDefaultUninstallQuestionUrl());
                c447700HaHLIZLLL.LJIIL = sharedPreferences.getInt("push_clear_switch", 1);
                c447700HaHLIZLLL.LIZLLL = sharedPreferences.getString("aweme_push_config", "");
                try {
                    JSONObject jSONObject = new JSONObject(c447700HaHLIZLLL.LIZLLL);
                    jSONObject.optInt("float_window_show_time");
                    jSONObject.optInt("oppo_unify_style");
                    c447700HaHLIZLLL.LJIIL = jSONObject.optInt("push_clear_switch", c447700HaHLIZLLL.LJIIL);
                    c447700HaHLIZLLL.LJI = jSONObject.optBoolean("auto_account_syncable", true);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.awe13", "lopuscon", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                throw new IllegalStateException("Please call holdService to initialize");
            }
        }
        c447700HaHLIZLLL.LJIIIIZZ = c447700HaHLIZLLL.LIZIZ().getInt("keep_notify_count", 0);
        c447700HaHLIZLLL.LJII = c447700HaHLIZLLL.LIZIZ().getInt("max_notify_count", 0);
        c447700HaHLIZLLL.LJIIIZ = c447700HaHLIZLLL.LIZIZ().getInt("notify_fresh_period", 0);
        C454100Hkb c454100Hkb = c447700HaHLIZLLL.LJIIJ;
        String string = c447700HaHLIZLLL.LIZIZ().getString("notify_message_ids", "");
        synchronized (c454100Hkb) {
            if (!StringUtils.isEmpty(string)) {
                Logger.debug();
                try {
                    c454100Hkb.LIZIZ.clear();
                    String[] strArrSplit = string.split("@");
                    if (strArrSplit != null) {
                        for (String str : strArrSplit) {
                            C454090Hka c454090Hka = new C454090Hka();
                            c454090Hka.LIZ(str);
                            c454100Hkb.LIZ(c454090Hka);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.pus9.ap.idc", "loids", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        C454300Hkv c454300HkvLIZIZ = C454300Hkv.LIZIZ(context);
        c454300HkvLIZIZ.getClass();
        c454300HkvLIZIZ.LIZIZ = sharedPreferences2.getString("tt_push_pop_window_rule", "");
        c454300HkvLIZIZ.LIZLLL();
    }

    public static final void run$15(ARunnableS346S0100000_10 aRunnableS346S0100000_10) {
        C446260HVd c446260HVd = (C446260HVd) aRunnableS346S0100000_10.l0;
        c446260HVd.getClass();
        try {
            String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("FakeDauFix_ProcessLaunchInfo", 1).getString("first_process_launch_reason", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onComponentLaunch]firstProcessLaunchReason from keva:");
            sb.append(string);
            C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("process_name");
                int iOptInt = jSONObject.optInt("pid");
                int iOptInt2 = jSONObject.optInt("start_type");
                String strOptString2 = jSONObject.optString("start_component");
                long jOptLong = jSONObject.optLong("time_stamp");
                Iterator<ActivityManager.RunningAppProcessInfo> it = ToolUtils.LJIILLIIL().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    if (it.next().pid == iOptInt) {
                        z = true;
                    }
                }
                if (!z) {
                    if (System.currentTimeMillis() - jOptLong <= 5000) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onComponentLaunch]set isValidProcessStartReason to true because childProcessStartInterval=");
                        sb2.append(string);
                        C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb2));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[onComponentLaunch]main process is not first process but not find valid process start info,firstProcessLaunchReason:");
                        sb3.append(string);
                        C0HZA.LJ("FakeDauFixHelper", StringBuilderCache.release(sb3));
                        c446260HVd.LJFF(2, c446260HVd.d, 0, c446260HVd.e, "unknown", "unknown_invalid_first_process_launch_reason");
                        return;
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[onComponentLaunch]find actual process start reason:");
                sb4.append(string);
                C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb4));
                c446260HVd.LJFF(2, c446260HVd.d, iOptInt2, c446260HVd.e, strOptString, strOptString2);
                return;
            }
            C0HZA.LJ("FakeDauFixHelper", "[onComponentLaunch]main process is not first process but not find valid process start info!!");
            c446260HVd.LJFF(2, c446260HVd.d, 0, c446260HVd.e, "unknown", "unknown_empty_first_process_launch_reason");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.h.fak", "lamcom2lau3", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[onComponentLaunch]exception when detect child process start reason:");
            sb5.append(th.getLocalizedMessage());
            C0HZA.LJ("FakeDauFixHelper", StringBuilderCache.release(sb5));
        }
    }

    public static final void run$29(ARunnableS346S0100000_10 aRunnableS346S0100000_10) throws Throwable {
        Application _application = (Application) aRunnableS346S0100000_10.l0;
        Intrinsics.checkNotNullParameter(_application, "$_application");
        File fileLIZIZ = C689302fo.LIZIZ(_application);
        File[] fileArrListFiles = fileLIZIZ.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.exists() && file.isDirectory()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "_file.name");
                    long j = Long.parseLong(name);
                    String absolutePath = fileLIZIZ.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "rootDir.absolutePath");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(j);
                    sb.append(".zip");
                    String fileName = StringBuilderCache.release(sb);
                    List filePathList = CollectionsKt__CollectionsJVMKt.listOf(file.getAbsolutePath());
                    Intrinsics.checkNotNullParameter(fileName, "fileName");
                    Intrinsics.checkNotNullParameter(filePathList, "filePathList");
                    if (filePathList.isEmpty()) {
                        continue;
                    } else {
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(absolutePath);
                            sb2.append((Object) File.separator);
                            sb2.append(fileName);
                            File file2 = new File(StringBuilderCache.release(sb2));
                            File parentFile = file2.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
                            try {
                                Iterator it = filePathList.iterator();
                                while (it.hasNext()) {
                                    File file3 = new File((String) it.next());
                                    if (file3.exists()) {
                                        if (file3.isDirectory()) {
                                            C444910HPy.LIZIZ(file3, zipOutputStream, Intrinsics.stringPlus(file3.getName(), File.separator));
                                        } else {
                                            C444910HPy.LIZIZ(file3, zipOutputStream, "");
                                        }
                                    }
                                }
                                zipOutputStream.flush();
                                String absolutePath2 = file2.getAbsolutePath();
                                CloseableKt.closeFinally(zipOutputStream, null);
                                if (absolutePath2 != null) {
                                    FilesKt__UtilsKt.deleteRecursively(file);
                                    C0HQ3 c0hq3 = C1258960il1.LJ;
                                    if (c0hq3 != null) {
                                        c0hq3.LIZ(CrashType.ANR, absolutePath2);
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.sw.t.com.FileUtils", "z", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        CloseableKt.closeFinally(zipOutputStream, th);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = null;
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sw.t.com.FileUtils", "z", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
    }

    public ARunnableS346S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
