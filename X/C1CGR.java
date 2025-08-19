package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.ValueCallback;
import com.aweme.storage.autoclean.CommonExpireAutoCleanV2;
import com.aweme.storage.autoclean.PluginAutoCleanService;
import com.aweme.storage.experiments.PluginAutoCleanExp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.api.IHamletService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerLevel;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerType;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CGR, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CGR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(final Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "clean_storage_pref", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        if (sharedPreferences.getLong("file_cache_pre_clean_time", 0L) - System.currentTimeMillis() > 259200000) {
            i = 0;
        } else {
            i = sharedPreferences.getInt("file_cache_pre_clean_index", 0);
        }
        LinkedList linkedList = new LinkedList();
        final Exception exc = new Exception("abortBackgroundClearStorageOpt");
        final C1CGY c1cgy = new Runnable() { // from class: X.1CGY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CGQ.LJIIIIZZ();
            }
        };
        final String str = "clearGiftMarkResource";
        linkedList.add(new Runnable(str, c1cgy) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str, "name");
                Intrinsics.checkNotNullParameter(c1cgy, "runnable");
                this.a = str;
                this.b = c1cgy;
            }
        });
        final C02RT c02rt = new Runnable() { // from class: X.02RT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C235700oq.LIZ) {
                    TTWebSdk.clearStorage(new ValueCallback() { // from class: X.02RS
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) throws JSONException {
                            int i2;
                            Boolean bool = (Boolean) obj;
                            JSONObject jSONObject = new JSONObject();
                            try {
                                if (bool.booleanValue()) {
                                    i2 = 1;
                                } else {
                                    i2 = 0;
                                }
                                jSONObject.put("clean_status", i2);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.aw.sto1.FileCacheManagerV2$buildTask$2$1", "orec1va", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            MonitorUtils.monitorEvent("web_clean_status", jSONObject, null, null);
                        }
                    });
                }
            }
        };
        final String str2 = "TTWebSdk.clearStorage";
        linkedList.add(new Runnable(str2, c02rt) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str2, "name");
                Intrinsics.checkNotNullParameter(c02rt, "runnable");
                this.a = str2;
                this.b = c02rt;
            }
        });
        final Runnable runnable = new Runnable() { // from class: X.02RN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C02RL.LIZIZ(context);
            }
        };
        final String str3 = "CleanXVideoCache";
        linkedList.add(new Runnable(str3, runnable) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str3, "name");
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                this.a = str3;
                this.b = runnable;
            }
        });
        final C1CGZ c1cgz = new Runnable() { // from class: X.1CGZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1CGQ.LJFF();
            }
        };
        final String str4 = "CleanLiveGift";
        linkedList.add(new Runnable(str4, c1cgz) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str4, "name");
                Intrinsics.checkNotNullParameter(c1cgz, "runnable");
                this.a = str4;
                this.b = c1cgz;
            }
        });
        final RunnableC2231651CGa runnableC2231651CGa = new Runnable() { // from class: X.1CGa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CGQ.LJII();
            }
        };
        final String str5 = "CleanVideoCache";
        linkedList.add(new Runnable(str5, runnableC2231651CGa) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str5, "name");
                Intrinsics.checkNotNullParameter(runnableC2231651CGa, "runnable");
                this.a = str5;
                this.b = runnableC2231651CGa;
            }
        });
        final Runnable runnable2 = new Runnable() { // from class: X.1CGN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                int i2 = C3297019o.LIZ;
                if (i2 > 0) {
                    if (!C1CGQ.LIZ()) {
                        C1560330qb6.LIZIZ(i2, 4, true, true);
                        return;
                    }
                    throw exc;
                }
            }
        };
        final String str6 = "CleanGecko";
        linkedList.add(new Runnable(str6, runnable2) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str6, "name");
                Intrinsics.checkNotNullParameter(runnable2, "runnable");
                this.a = str6;
                this.b = runnable2;
            }
        });
        final RunnableC1653920t23 runnableC1653920t23 = new Runnable() { // from class: X.0t23
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMProxy.get().getMiscService().clearResource(false, 0L);
            }
        };
        final String str7 = "CleanIM";
        linkedList.add(new Runnable(str7, runnableC1653920t23) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str7, "name");
                Intrinsics.checkNotNullParameter(runnableC1653920t23, "runnable");
                this.a = str7;
                this.b = runnableC1653920t23;
            }
        });
        final Runnable runnable3 = new Runnable() { // from class: X.0JZD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).mainEntranceService().startCleanEffect(context);
            }
        };
        final String str8 = "CleanEffect";
        linkedList.add(new Runnable(str8, runnable3) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str8, "name");
                Intrinsics.checkNotNullParameter(runnable3, "runnable");
                this.a = str8;
                this.b = runnable3;
            }
        });
        final Runnable runnable4 = new Runnable() { // from class: X.1CGP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppServiceProxy.inst().getService().cleanMiniAppStorage(context, CleanTriggerType.AUTO_CLEAN, CleanTriggerLevel.NORMAL);
            }
        };
        final String str9 = "CleanMiniApp";
        linkedList.add(new Runnable(str9, runnable4) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str9, "name");
                Intrinsics.checkNotNullParameter(runnable4, "runnable");
                this.a = str9;
                this.b = runnable4;
            }
        });
        final RunnableC21319918Os runnableC21319918Os = new Runnable() { // from class: X.18Os
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (PluginAutoCleanExp.LIZ().getStrategy() == 0) {
                    PluginAutoCleanService.LJ().LIZLLL();
                }
            }
        };
        final String str10 = "CleanPlugin";
        linkedList.add(new Runnable(str10, runnableC21319918Os) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str10, "name");
                Intrinsics.checkNotNullParameter(runnableC21319918Os, "runnable");
                this.a = str10;
                this.b = runnableC21319918Os;
            }
        });
        final RunnableC19836712cc runnableC19836712cc = new Runnable() { // from class: X.12cc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IHamletService iHamletService = (IHamletService) ServiceManagerExt.getOrNull(IHamletService.class);
                if (iHamletService != null) {
                    iHamletService.LIZ();
                }
            }
        };
        final String str11 = "CleanHamletResCache";
        linkedList.add(new Runnable(str11, runnableC19836712cc) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str11, "name");
                Intrinsics.checkNotNullParameter(runnableC19836712cc, "runnable");
                this.a = str11;
                this.b = runnableC19836712cc;
            }
        });
        final C1CGX c1cgx = new Runnable() { // from class: X.1CGX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CGQ.LIZIZ();
            }
        };
        final String str12 = "aggressiveRedlineUserCacheCleanup";
        linkedList.add(new Runnable(str12, c1cgx) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str12, "name");
                Intrinsics.checkNotNullParameter(c1cgx, "runnable");
                this.a = str12;
                this.b = c1cgx;
            }
        });
        final Runnable runnable5 = new Runnable() { // from class: X.1CGV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CGQ.LJI(context);
            }
        };
        final String str13 = "cleanOnline";
        linkedList.add(new Runnable(str13, runnable5) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str13, "name");
                Intrinsics.checkNotNullParameter(runnable5, "runnable");
                this.a = str13;
                this.b = runnable5;
            }
        });
        final Runnable runnable6 = new Runnable() { // from class: X.02RC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C629802Qz.LIZJ(context);
            }
        };
        final String str14 = "CommonExpireAutoClean";
        linkedList.add(new Runnable(str14, runnable6) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str14, "name");
                Intrinsics.checkNotNullParameter(runnable6, "runnable");
                this.a = str14;
                this.b = runnable6;
            }
        });
        final Runnable runnable7 = new Runnable() { // from class: X.02RD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CommonExpireAutoCleanV2.LIZLLL(context);
            }
        };
        final String str15 = "CommonExpireAutoCleanV2";
        linkedList.add(new Runnable(str15, runnable7) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str15, "name");
                Intrinsics.checkNotNullParameter(runnable7, "runnable");
                this.a = str15;
                this.b = runnable7;
            }
        });
        final Runnable runnable8 = new Runnable() { // from class: X.1CGW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CGQ.LJIILJJIL(context);
            }
        };
        final String str16 = "startCustomClean";
        linkedList.add(new Runnable(str16, runnable8) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str16, "name");
                Intrinsics.checkNotNullParameter(runnable8, "runnable");
                this.a = str16;
                this.b = runnable8;
            }
        });
        final Runnable runnable9 = new Runnable() { // from class: X.0zHi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1CGQ.LJ(context, false);
            }
        };
        final String str17 = "cleanByAvailableStorage";
        linkedList.add(new Runnable(str17, runnable9) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str17, "name");
                Intrinsics.checkNotNullParameter(runnable9, "runnable");
                this.a = str17;
                this.b = runnable9;
            }
        });
        final Runnable runnable10 = new Runnable() { // from class: X.1CGS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C1CGT c1cgt = C1CGQ.LIZLLL;
                if (c1cgt != null && c1cgt.LIZIZ()) {
                    C1CGQ.LJIILIIL(context);
                }
            }
        };
        final String str18 = "reportStorage";
        linkedList.add(new Runnable(str18, runnable10) { // from class: X.0IVf
            public CallbackRunnable _d_p;
            public final String a;
            public final Runnable b;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.b.run();
                    C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, this.a);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.CleanStorageTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                Intrinsics.checkNotNullParameter(str18, "name");
                Intrinsics.checkNotNullParameter(runnable10, "runnable");
                this.a = str18;
                this.b = runnable10;
            }
        });
        if (linkedList.size() <= 0) {
            return true;
        }
        if (i >= linkedList.size() - 1) {
            i = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = linkedList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            RunnableC471760IVf runnableC471760IVf = (RunnableC471760IVf) next;
            C1CGT c1cgt = C1CGQ.LIZLLL;
            if (c1cgt != null && !c1cgt.LIZIZ()) {
                C1CGQ.LIZ = false;
                return false;
            }
            if (i2 > i) {
                runnableC471760IVf.run();
                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context, "clean_storage_pref", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "getSharedPreferences(...)");
                sharedPreferences2.edit().putInt("file_cache_pre_clean_index", i2).putLong("file_cache_pre_clean_time", System.currentTimeMillis()).commit();
            }
            i2 = i3;
        }
        if (i == 0) {
            C1CGQ.LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, "clean_all_v2");
        }
        return true;
    }
}
