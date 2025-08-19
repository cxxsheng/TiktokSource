package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.1Dkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269111Dkw {
    public final String LIZ = "InteractLiveCorePermissionGuarantor";
    public final String[] LIZIZ;
    public final String[] LIZJ;
    public final String[] LIZLLL;
    public final String[] LJ;
    public final String[] LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public RunnableC2269081Dkt LJIIIZ;
    public final TransmitHandler LJIIJ;
    public WeakReference<FragmentActivity> LJIIJJI;
    public WeakReference<InterfaceC2269091Dku> LJIIL;
    public final C2269071Dks LJIILIIL;
    public final C2269101Dkv LJIILJJIL;
    public boolean LJIILL;
    public final C2269121Dkx LJIILLIIL;

    public final void LJ() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if (this.LJII) {
            ALogger.e(this.LIZ, "onStop , globalLifecycleCb unregister from lifecycleCallbacks");
            C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this.LJIILIIL);
            this.LJII = false;
        }
        ALogger.e(this.LIZ, "onStop , globalLifecycleCb unregister from lifecycleCallbacks");
        C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this.LJIILJJIL);
        WeakReference<FragmentActivity> weakReference = this.LJIIJJI;
        if (weakReference != null && (fragmentActivity = weakReference.get()) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(this.LJIILLIIL);
        }
    }

    public final void LJFF() {
        if (this.LIZLLL == null) {
            return;
        }
        this.LJII = true;
        ALogger.e(this.LIZ, "onPause , globalLifecycleCb and commonGlobalLifecycleCb registered with lifecycleCallbacks");
        C442650HHg.LIZ().registerActivityLifecycleCallbacks(this.LJIILIIL);
        C442650HHg.LIZ().registerActivityLifecycleCallbacks(this.LJIILJJIL);
    }

    public final void LJI() {
        if (this.LJII) {
            ALogger.e(this.LIZ, "onResume , globalLifecycleCb unregistered from lifecycleCallbacks");
            C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this.LJIILIIL);
            this.LJII = false;
        }
        ALogger.e(this.LIZ, "onResume , commonGlobalLifecycleCb unregistered from lifecycleCallbacks");
        C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this.LJIILJJIL);
    }

    public final void LJII() {
        if (this.LJII) {
            RunnableC2269081Dkt runnableC2269081Dkt = this.LJIIIZ;
            if (runnableC2269081Dkt != null) {
                QmiHandler.removeCallbacks2(this.LJIIJ, runnableC2269081Dkt);
                this.LJIIIZ = null;
            }
            ALogger.e(this.LIZ, "onStop , globalLifecycleCb unregistered from lifecycleCallbacks");
            C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this.LJIILIIL);
            this.LJII = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.1Dks] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.1Dkv] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.1Dkx] */
    public C2269111Dkw() {
        ReadOnlyProperty readOnlyProperty = C0Q6W.d4;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        this.LIZIZ = (String[]) readOnlyProperty.getValue(null, kPropertyArr[494]);
        this.LIZJ = (String[]) C0Q6W.e4.getValue(null, kPropertyArr[495]);
        this.LIZLLL = (String[]) C0Q6W.c4.getValue(null, kPropertyArr[493]);
        this.LJ = (String[]) C0Q6W.b4.getValue(null, kPropertyArr[492]);
        this.LJFF = (String[]) C0Q6Z.LJII.getValue(null, C0Q6Z.LIZ[6]);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InteractLiveCorePermissionGuarantor_<init>_mHandler");
        this.LJIIJ = transmitHandler;
        this.LJIILIIL = new Application.ActivityLifecycleCallbacks() { // from class: X.1Dks
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [X.1Dkt, java.lang.Runnable] */
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(final Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2269111Dkw c2269111Dkw = this.a;
                String[] strArr = c2269111Dkw.LIZLLL;
                if (strArr != null && strArr.length != 0) {
                    String str = c2269111Dkw.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("launch activity create:");
                    sb.append(activity.getClass().getName());
                    ALogger.e(str, StringBuilderCache.release(sb));
                    C2269111Dkw c2269111Dkw2 = this.a;
                    RunnableC2269081Dkt runnableC2269081Dkt = c2269111Dkw2.LJIIIZ;
                    if (runnableC2269081Dkt != null) {
                        QmiHandler.removeCallbacks2(c2269111Dkw2.LJIIJ, runnableC2269081Dkt);
                    }
                    final C2269111Dkw c2269111Dkw3 = this.a;
                    ?? r3 = new Runnable() { // from class: X.1Dkt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            WeakReference<InterfaceC2269091Dku> weakReference;
                            InterfaceC2269091Dku interfaceC2269091Dku;
                            try {
                                Activity activity2 = activity;
                                if (activity2 != null && c2269111Dkw3.LIZJ(activity2) && (weakReference = c2269111Dkw3.LJIIL) != null && (interfaceC2269091Dku = weakReference.get()) != null) {
                                    interfaceC2269091Dku.LIZ(true);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.InteractLiveCorePermissionGuarantor$globalLifecycleCb$1$onActivityCreated$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e(c2269111Dkw3.LIZ, e);
                                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                                String str2 = c2269111Dkw3.LIZ;
                                String string = e.toString();
                                talkRoomBusinessFullLinkMonitor.getClass();
                                TalkRoomBusinessFullLinkMonitor.LJIIIIZZ(str2, string);
                            }
                        }
                    };
                    c2269111Dkw3.LJIIIZ = r3;
                    c2269111Dkw3.LJIIJ.postDelayed(r3, 1200L);
                }
            }
        };
        this.LJIILJJIL = new Application.ActivityLifecycleCallbacks() { // from class: X.1Dkv
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) throws JSONException {
                String[] strArr;
                InterfaceC2269091Dku interfaceC2269091Dku;
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2269111Dkw c2269111Dkw = this.a;
                if (c2269111Dkw.LJI && (strArr = c2269111Dkw.LJFF) != null && strArr.length != 0) {
                    String str = c2269111Dkw.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("common launch activity paused:");
                    sb.append(activity.getClass().getName());
                    ALogger.e(str, StringBuilderCache.release(sb));
                    if (this.a.LIZ(activity)) {
                        ALogger.e(this.a.LIZ, "onKeepAudioTargetPageShow false");
                        WeakReference<InterfaceC2269091Dku> weakReference = this.a.LJIIL;
                        if (weakReference != null && (interfaceC2269091Dku = weakReference.get()) != null) {
                            interfaceC2269091Dku.LIZIZ(false);
                            return;
                        }
                        return;
                    }
                }
                C2269111Dkw c2269111Dkw2 = this.a;
                String[] strArr2 = c2269111Dkw2.LIZIZ;
                if (strArr2 != null && strArr2.length != 0) {
                    String str2 = c2269111Dkw2.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("common launch activity paused:");
                    sb2.append(activity.getClass().getName());
                    ALogger.e(str2, StringBuilderCache.release(sb2));
                    if (this.a.LIZIZ(activity)) {
                        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                        String str3 = this.a.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("common launch activity paused:");
                        sb3.append(activity.getClass().getName());
                        String strRelease = StringBuilderCache.release(sb3);
                        talkRoomBusinessFullLinkMonitor.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJIIIIZZ(str3, strRelease);
                        this.a.LJIIIIZZ = false;
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) throws JSONException {
                InterfaceC2269091Dku interfaceC2269091Dku;
                String[] strArr;
                InterfaceC2269091Dku interfaceC2269091Dku2;
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2269111Dkw c2269111Dkw = this.a;
                if (c2269111Dkw.LJI && (strArr = c2269111Dkw.LJFF) != null && strArr.length != 0) {
                    String str = c2269111Dkw.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("common launch activity resume:");
                    sb.append(activity.getClass().getName());
                    ALogger.e(str, StringBuilderCache.release(sb));
                    if (this.a.LIZ(activity)) {
                        ALogger.e(this.a.LIZ, "onKeepAudioTargetPageShow true");
                        C2269111Dkw c2269111Dkw2 = this.a;
                        RunnableC2269081Dkt runnableC2269081Dkt = c2269111Dkw2.LJIIIZ;
                        if (runnableC2269081Dkt != null) {
                            QmiHandler.removeCallbacks2(c2269111Dkw2.LJIIJ, runnableC2269081Dkt);
                        }
                        WeakReference<InterfaceC2269091Dku> weakReference = this.a.LJIIL;
                        if (weakReference != null && (interfaceC2269091Dku2 = weakReference.get()) != null) {
                            interfaceC2269091Dku2.LIZIZ(true);
                            return;
                        }
                        return;
                    }
                }
                C2269111Dkw c2269111Dkw3 = this.a;
                String[] strArr2 = c2269111Dkw3.LIZIZ;
                if (strArr2 != null && strArr2.length != 0) {
                    String str2 = c2269111Dkw3.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("common launch activity resume:");
                    sb2.append(activity.getClass().getName());
                    ALogger.e(str2, StringBuilderCache.release(sb2));
                    try {
                        if (this.a.LIZIZ(activity)) {
                            if (ArraysKt___ArraysKt.contains(this.a.LIZJ, activity.getClass().getSimpleName()) && C1271004rR.LIZ(activity)) {
                                String str3 = this.a.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("checkCommonTargetActivity ");
                                sb3.append(activity.getClass().getSimpleName());
                                sb3.append(" hit ");
                                String string = Arrays.toString(this.a.LIZJ);
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                sb3.append(string);
                                sb3.append(" and load ");
                                sb3.append("LivePlayFragment");
                                ALogger.i(str3, StringBuilderCache.release(sb3));
                                return;
                            }
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                            String str4 = this.a.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("common launch activity resume:");
                            sb4.append(activity.getClass().getName());
                            String strRelease = StringBuilderCache.release(sb4);
                            talkRoomBusinessFullLinkMonitor.getClass();
                            TalkRoomBusinessFullLinkMonitor.LJIIIIZZ(str4, strRelease);
                            C2269111Dkw c2269111Dkw4 = this.a;
                            c2269111Dkw4.LJIIIIZZ = true;
                            WeakReference<InterfaceC2269091Dku> weakReference2 = c2269111Dkw4.LJIIL;
                            if (weakReference2 != null && (interfaceC2269091Dku = weakReference2.get()) != null) {
                                interfaceC2269091Dku.LIZ(true);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ut.InteractLiveCorePermissionGuarantor$commonGlobalLifecycleCb$1", "oacres33", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e(this.a.LIZ, e);
                        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor2 = TalkRoomBusinessFullLinkMonitor.LIZ;
                        String str5 = this.a.LIZ;
                        String string2 = e.toString();
                        talkRoomBusinessFullLinkMonitor2.getClass();
                        TalkRoomBusinessFullLinkMonitor.LJIIIIZZ(str5, string2);
                    }
                }
            }
        };
        this.LJIILLIIL = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1Dkx
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                InterfaceC2269091Dku interfaceC2269091Dku;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDetached(fm, f);
                String str = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("launch fragment detached:");
                sb.append(f.getClass().getName());
                ALogger.e(str, StringBuilderCache.release(sb));
                C2269111Dkw c2269111Dkw = this.a;
                if (c2269111Dkw.LJIILL && c2269111Dkw.LIZLLL(f)) {
                    WeakReference<InterfaceC2269091Dku> weakReference = this.a.LJIIL;
                    if (weakReference != null && (interfaceC2269091Dku = weakReference.get()) != null) {
                        interfaceC2269091Dku.LIZ(false);
                    }
                    this.a.LJIILL = false;
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) throws JSONException {
                InterfaceC2269091Dku interfaceC2269091Dku;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                super.onFragmentAttached(fm, f, context);
                String str = this.a.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("launch fragment attached:");
                sb.append(f.getClass().getName());
                ALogger.e(str, StringBuilderCache.release(sb));
                if (this.a.LIZLLL(f)) {
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    String str2 = this.a.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("launch fragment attached:");
                    sb2.append(f.getClass().getName());
                    String strRelease = StringBuilderCache.release(sb2);
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJIIIIZZ(str2, strRelease);
                    C2269111Dkw c2269111Dkw = this.a;
                    c2269111Dkw.LJIILL = true;
                    WeakReference<InterfaceC2269091Dku> weakReference = c2269111Dkw.LJIIL;
                    if (weakReference != null && (interfaceC2269091Dku = weakReference.get()) != null) {
                        interfaceC2269091Dku.LIZ(true);
                    }
                }
            }
        };
    }

    public final void LJIIIZ(InterfaceC2269091Dku callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIL = new WeakReference<>(callback);
    }

    public final void LJIIIIZZ(FragmentActivity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        FragmentManager supportFragmentManager = act.getSupportFragmentManager();
        if (supportFragmentManager != null) {
            supportFragmentManager.registerFragmentLifecycleCallbacks(this.LJIILLIIL, false);
        }
        this.LJIIJJI = new WeakReference<>(act);
    }

    public final boolean LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkAudioPermissionWhiteActivity simpleName:");
        sb.append(simpleName);
        sb.append(", config:");
        sb.append(Arrays.toString(this.LJFF));
        ALogger.i(str, StringBuilderCache.release(sb));
        for (String str2 : this.LJFF) {
            if (!TextUtils.isEmpty(simpleName) && simpleName.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("common check target activity simpleName:");
        sb.append(simpleName);
        sb.append(", config:");
        sb.append(Arrays.toString(this.LIZIZ));
        ALogger.i(str, StringBuilderCache.release(sb));
        for (String str2 : this.LIZIZ) {
            if (!TextUtils.isEmpty(simpleName) && simpleName.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check target activity simpleName:");
        sb.append(simpleName);
        sb.append(", config:");
        sb.append(Arrays.toString(this.LIZLLL));
        ALogger.i(str, StringBuilderCache.release(sb));
        for (String str2 : this.LIZLLL) {
            if (!TextUtils.isEmpty(simpleName) && simpleName.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZLLL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String name = fragment.getClass().getName();
        String tag = fragment.getTag();
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check target fragment:");
        sb.append(name);
        sb.append(", config:");
        sb.append(Arrays.toString(this.LJ));
        ALogger.i(str, StringBuilderCache.release(sb));
        for (String str2 : this.LJ) {
            if (!TextUtils.isEmpty(name)) {
                Intrinsics.checkNotNull(name);
                if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
            if (!TextUtils.isEmpty(tag) && tag != null && StringsKt__StringsKt.contains$default((CharSequence) tag, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
