package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505080Jkd implements ICallbackService {
    public static final C505080Jkd LJ = new C505080Jkd();
    public static final Set<String> LJFF = SetsKt__SetsKt.setOf((Object[]) new String[]{"VideoRecordNewActivity", "CreationInfiniEditActivity", "InfiniEditActivity", "PublishActivity"});
    public final ConcurrentHashMap<String, C502800Jgx> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public final TransmitHandler LIZJ;
    public RunnableC505050Jka LIZLLL;

    public C505080Jkd() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CallbackServiceImpl_<init>_handler");
        this.LIZJ = transmitHandler;
        C2268221DjV.LIZIZ().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0Jkc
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
            /* JADX WARN: Type inference failed for: r3v0, types: [X.0Jka, java.lang.Runnable] */
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (C505080Jkd.LJFF.contains(activity.getClass().getSimpleName())) {
                    this.a.LIZIZ.remove(activity.getClass().getSimpleName());
                    final C505080Jkd c505080Jkd = this.a;
                    if (c505080Jkd.LIZIZ.isEmpty()) {
                        RunnableC505050Jka runnableC505050Jka = c505080Jkd.LIZLLL;
                        if (runnableC505050Jka != null) {
                            QmiHandler.removeCallbacks2(c505080Jkd.LIZJ, runnableC505050Jka);
                        }
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        ?? r3 = new Runnable() { // from class: X.0Jka
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Set<Map.Entry<String, C502800Jgx>> setEntrySet = c505080Jkd.LIZ.entrySet();
                                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                                long j = jCurrentTimeMillis;
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : setEntrySet) {
                                    if (((C502800Jgx) ((Map.Entry) obj).getValue()).LIZIZ <= j) {
                                        arrayList.add(obj);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((Map.Entry) it.next()).getKey());
                                }
                                C505080Jkd c505080Jkd2 = c505080Jkd;
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    c505080Jkd2.LIZ.remove(it2.next());
                                }
                                c505080Jkd.LIZLLL = null;
                            }
                        };
                        c505080Jkd.LIZJ.postDelayed(r3, PageSessionHandleDelay.DEFAULT);
                        c505080Jkd.LIZLLL = r3;
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (C505080Jkd.LJFF.contains(activity.getClass().getSimpleName())) {
                    this.a.LIZIZ.put(activity.getClass().getSimpleName(), Boolean.TRUE);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.composer.ICallbackService
    public final void removeCallback(String str) {
        if (str != null && str.length() != 0) {
            this.LIZ.remove(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.ICallbackService
    public final Callback getCallback(String str) {
        boolean z;
        C502800Jgx c502800Jgx;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c502800Jgx = this.LIZ.get(str)) == null) {
            return null;
        }
        return c502800Jgx.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.ICallbackService
    public final void onStageUpdateV2(String currentStage, float f) {
        Intrinsics.checkNotNullParameter(currentStage, "currentStage");
        RunnableC505050Jka runnableC505050Jka = this.LIZLLL;
        if (runnableC505050Jka != null) {
            QmiHandler.removeCallbacks2(this.LIZJ, runnableC505050Jka);
            this.LIZLLL = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.ICallbackService
    public final void setCallback(String businessId, Callback callback) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RunnableC505050Jka runnableC505050Jka = this.LIZLLL;
        if (runnableC505050Jka != null) {
            QmiHandler.removeCallbacks2(this.LIZJ, runnableC505050Jka);
            this.LIZLLL = null;
        }
        this.LIZ.put(businessId, new C502800Jgx(callback));
    }
}
