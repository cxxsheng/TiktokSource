package X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.google.ar.core.ArCoreApk;
import com.google.ar.core.ae;
import com.google.ar.core.exceptions.FatalException;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* renamed from: X.19vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21738919vk {
    public Context LIZIZ;
    public InterfaceC21737819vZ LIZJ;
    public C21739219vn LJ;
    public Context LJFF;
    public PackageInstaller LJI;
    public C21739019vl LJII;
    public final Queue LIZ = new ArrayDeque();
    public volatile int LJIIIIZZ = 1;
    public final ServiceConnectionC21737919va LIZLLL = new ServiceConnection() { // from class: X.19va
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C21738919vk c21738919vk = this.a;
            synchronized (c21738919vk) {
                c21738919vk.LJIIIIZZ = 1;
                c21738919vk.LIZJ = null;
            }
        }

        public final void LIZ(IBinder iBinder) {
            InterfaceC21737819vZ c21737619vX;
            C21738919vk c21738919vk = this.a;
            synchronized (c21738919vk) {
                if (iBinder == null) {
                    c21737619vX = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.install.protocol.IInstallService");
                    if (iInterfaceQueryLocalInterface instanceof InterfaceC21737819vZ) {
                        c21737619vX = (InterfaceC21737819vZ) iInterfaceQueryLocalInterface;
                    } else {
                        c21737619vX = new C21737619vX(iBinder);
                    }
                }
                c21738919vk.LIZJ = c21737619vX;
                c21738919vk.LJIIIIZZ = 3;
                Iterator it = ((ArrayDeque) c21738919vk.LIZ).iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }
    };

    public static List LIZLLL(PackageManager packageManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        Object[] objArr = {intent, Integer.valueOf(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(851709799);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
    }

    public final synchronized void LIZIZ() {
        int i = this.LJIIIIZZ;
        int i2 = i - 1;
        if (i != 0) {
            if (i2 == 1 || i2 == 2) {
                this.LIZIZ.unbindService(this.LIZLLL);
                this.LIZIZ = null;
                this.LJIIIIZZ = 1;
            }
            C21739219vn c21739219vn = this.LJ;
            if (c21739219vn != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.LJFF, c21739219vn);
            }
            C21739019vl c21739019vl = this.LJII;
            if (c21739019vl != null) {
                this.LJI.unregisterSessionCallback(c21739019vl);
                this.LJII = null;
                return;
            }
            return;
        }
        throw null;
    }

    public final synchronized void LIZ(Context context) {
        this.LIZIZ = context;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, new Intent("com.google.android.play.core.install.BIND_INSTALL_SERVICE").setPackage("com.android.vending"), this.LIZLLL, 1)) {
            this.LJIIIIZZ = 2;
            return;
        }
        this.LJIIIIZZ = 1;
        this.LIZIZ = null;
        context.unbindService(this.LIZLLL);
    }

    public final synchronized void LJ(Runnable runnable) {
        int i = this.LJIIIIZZ;
        int i2 = i - 1;
        if (i != 0) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        return;
                    }
                    runnable.run();
                    return;
                }
                ((ArrayDeque) this.LIZ).offer(runnable);
                return;
            }
            throw new ae();
        }
        throw null;
    }

    public final synchronized void LIZJ(Context context, InterfaceC21738419vf interfaceC21738419vf) {
        try {
            LJ(new RunnableC21738219vd(this, context, interfaceC21738419vf));
        } catch (ae unused) {
            interfaceC21738419vf.LIZ(ArCoreApk.Availability.UNKNOWN_ERROR);
        }
    }

    public static void LJFF(Activity activity, C21739319vo c21739319vo) {
        boolean z;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.ar.core"));
            C21739419vp c21739419vp = C21739419vp.LJIIJJI;
            Iterator it = LIZLLL(activity.getPackageManager(), intent).iterator();
            while (true) {
                if (it.hasNext()) {
                    ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                    if (activityInfo != null && activityInfo.name.equals("com.sec.android.app.samsungapps.MainForChina")) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            c21739419vp.LIZJ = !z;
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        } catch (ActivityNotFoundException e) {
            c21739319vo.LIZIZ(new FatalException("Failed to launch installer.", e));
        }
    }
}
