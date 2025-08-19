package com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility;

import X.C438450H1c;
import X.C442650HHg;
import Y.AConsumerS126S0100000_39;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BgBroadcastAccessibilityEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class AccessibilityUploadManager {
    public static Disposable LIZLLL;
    public static Disposable LJ;
    public static long LJFF;
    public static final AccessibilityUploadManager LIZ = new AccessibilityUploadManager();
    public static final List<C438450H1c> LIZIZ = new ArrayList();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static String LJI = "";
    public static final AtomicBoolean LJII = new AtomicBoolean(false);
    public static final Lazy<Boolean> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(178));

    public static void LIZ() {
        if (LJIIIIZZ.getValue().booleanValue()) {
            AtomicBoolean atomicBoolean = LJII;
            if (atomicBoolean.get()) {
                atomicBoolean.set(false);
                ((ArrayList) LIZIZ).clear();
                LIZJ.clear();
                Disposable disposable = LIZLLL;
                if (disposable != null) {
                    disposable.dispose();
                }
                LIZLLL = null;
                Disposable disposable2 = LJ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                LJ = null;
                LJFF = 0L;
                LJI = "";
            }
        }
    }

    public final void onEvent(BgBroadcastAccessibilityEvent bgBroadcastAccessibilityEvent) {
        String strValueOf;
        String currentPkgName = bgBroadcastAccessibilityEvent.getCurrentPkgName();
        if (currentPkgName.length() != 0) {
            CharSequence applicationLabel = null;
            if (0 == 0 && !StringsKt__StringsKt.contains$default((CharSequence) currentPkgName, (CharSequence) "launcher", false, 2, (Object) null) && !Intrinsics.areEqual(currentPkgName, LJI)) {
                Set<String> set = LIZJ;
                if (set.contains(bgBroadcastAccessibilityEvent.getCurrentPkgName())) {
                    return;
                }
                set.add(bgBroadcastAccessibilityEvent.getCurrentPkgName());
                String currentPkgName2 = bgBroadcastAccessibilityEvent.getCurrentPkgName();
                String currentPkgName3 = bgBroadcastAccessibilityEvent.getCurrentPkgName();
                try {
                    PackageManager packageManager = C442650HHg.LIZ().getPackageManager();
                    ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, currentPkgName3, 128);
                    Intrinsics.checkNotNullExpressionValue(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo, "getApplicationInfo(...)");
                    if (packageManager != null) {
                        applicationLabel = packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
                    }
                    strValueOf = String.valueOf(applicationLabel);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.acc9.acc17", "gappna", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.i("AccessibilityUpload", e.toString());
                    strValueOf = "";
                }
                ((ArrayList) LIZIZ).add(new C438450H1c(currentPkgName2, strValueOf));
            }
        }
    }

    public static void LIZIZ(long j) {
        if (LJIIIIZZ.getValue().booleanValue()) {
            AtomicBoolean atomicBoolean = LJII;
            if (!atomicBoolean.get()) {
                atomicBoolean.set(true);
                LJFF = j;
                String packageName = C442650HHg.LIZ().getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                LJI = packageName;
                ((ArrayList) LIZIZ).clear();
                LIZJ.clear();
                LJ = RxBus.LIZJ().LIZIZ(BgBroadcastAccessibilityEvent.class).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(152), 93));
                LIZLLL = Observable.interval(30L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(153), 93), new AConsumerS126S0100000_39((Function1) AFLambdaS386S0000000_28.get$arr$(0), 93));
            }
        }
    }
}
