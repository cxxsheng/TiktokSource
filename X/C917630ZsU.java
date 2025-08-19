package X;

import Y.AConsumerS184S0000000_22;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0ZsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917630ZsU {
    public static boolean LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final C917630ZsU LIZ = new C917630ZsU();
    public static final ILiveOuterService LJFF = LiveOuterService.LLLLLLIL();
    public static final AConsumerS184S0000000_22 LJI = new AConsumerS184S0000000_22(8);
    public static final C917640ZsV LJII = new InterfaceC2270251Dmm() { // from class: X.0ZsV
        @Override // X.InterfaceC2270251Dmm
        public final void onDownloadProgressUpdate(int i) {
            C917630ZsU c917630ZsU = C917630ZsU.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentPersent  ");
            sb.append(C917630ZsU.LIZJ);
            C1EWD.LIZJ(4, "LivePluginInstallPresenter_", StringBuilderCache.release(sb));
            if (i == 100 && C917630ZsU.LJFF.isLiveAvailable() && !C917630ZsU.LIZLLL) {
                C917630ZsU.LIZLLL = true;
                C917630ZsU.LIZJ = i;
                EventBusWrapper.unregister(c917630ZsU);
                C917630ZsU.LIZ(C917630ZsU.LIZJ, false, true);
                return;
            }
            if (C917630ZsU.LIZJ < i) {
                if (i == 100) {
                    ThreadUtils.LIZJ(5000L, new Runnable() { // from class: X.0ZsX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C917630ZsU.LJFF.LLJJL(new C917670ZsY("pluginInstallPresenter"));
                        }
                    });
                    i = 99;
                }
                C917630ZsU.LIZJ = i;
                C917630ZsU.LIZ(i, false, false);
            }
        }
    };
    public static final C917650ZsW LJIIIIZZ = new InterfaceC2270331Dmu() { // from class: X.0ZsW
        @Override // X.InterfaceC2270331Dmu
        public final void onSuccess() {
            EventBusWrapper.unregister(C917630ZsU.LIZ);
            if (C917630ZsU.LIZLLL) {
                return;
            }
            C917630ZsU.LIZLLL = true;
            C917630ZsU.LIZ(C917630ZsU.LIZJ, false, true);
        }

        @Override // X.InterfaceC2270331Dmu
        public final void onFail(int i) {
            EventBusWrapper.register(C917630ZsU.LIZ);
            if (C917630ZsU.LJFF.isLiveAvailable() && !C917630ZsU.LIZLLL) {
                C917630ZsU.LIZLLL = true;
                C917630ZsU.LIZ(C917630ZsU.LIZJ, false, true);
            } else {
                C917630ZsU.LIZIZ = false;
                C917630ZsU.LIZ(C917630ZsU.LIZJ, true, false);
            }
        }
    };

    public static void LIZIZ() {
        if (!LIZIZ) {
            LIZIZ = true;
            LJFF.LLIILZL();
            C2329561G0p.LIZ.LJFF(LJII, LJIIIIZZ, 2, new String[0]);
        }
        if (!LJ) {
            LJ = true;
            LJFF.LLILLIZIL(Boolean.FALSE).subscribe(LJI);
        }
    }

    @Subscribe
    public final void onNetStateChangeEvent(C459680Htb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.0ZsT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                try {
                    Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("connectivity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                    NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                    C917630ZsU c917630ZsU = C917630ZsU.LIZ;
                    StringBuilder sb = new StringBuilder("onNetStateChangeEvent  ");
                    Integer numValueOf = null;
                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable());
                    }
                    sb.append(boolValueOf);
                    sb.append("  ");
                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                        numValueOf = Integer.valueOf(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType());
                    }
                    sb.append(numValueOf);
                    C1EWD.LIZJ(4, "LivePluginInstallPresenter_", sb.toString());
                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable() && !C917630ZsU.LIZLLL) {
                        C917630ZsU.LIZ(C917630ZsU.LIZJ, false, false);
                        C917630ZsU.LIZIZ();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LivePluginInstallPresenter$onNetStateChangeEvent$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LIZ(int i, boolean z, boolean z2) {
        C0B0M c0b0m = C0B0M.LIZ;
        C0B0M.LIZIZ = i;
        C0B0M.LIZLLL = z;
        C0B0M.LIZJ = z2;
        EventBusWrapper.post(c0b0m);
    }
}
