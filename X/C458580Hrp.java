package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hrp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458580Hrp extends C458610Hrs implements ByteXGenericLifecycleObserver {
    public boolean d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        MiraResourcesManager.LJ().getClass();
        List<String> listLIZ = C458540Hrl.LIZ(MiraResourcesManager.LIZJ().getAssets());
        Intrinsics.checkNotNullExpressionValue(listLIZ, "getAssetPaths(...)");
        CollectionsKt___CollectionsKt.toHashSet(listLIZ);
        List<String> listLIZ2 = C458540Hrl.LIZ(this.a.getResources().getAssets());
        Intrinsics.checkNotNullExpressionValue(listLIZ2, "getAssetPaths(...)");
        CollectionsKt___CollectionsKt.toHashSet(listLIZ2);
    }

    @Override // X.C458610Hrs, X.InterfaceC1297820jlh
    public final Context LIZIZ(Context originContext) {
        Intrinsics.checkNotNullParameter(originContext, "originContext");
        return super.LIZIZ(originContext);
    }

    @Override // X.C458610Hrs, X.InterfaceC1297820jlh
    public final void LIZJ(Context newBase) {
        HashSet hashSet;
        String[] strArr;
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        Set<String> hashSet2 = CollectionsKt___CollectionsKt.toHashSet(C458540Hrl.LIZ(Mira.LIZ.getAssets()));
        if (hashSet2 == null) {
            hashSet2 = new LinkedHashSet<>();
        }
        boolean z = false;
        try {
            Object objLIZIZ = C02TL.LIZIZ(newBase, "mPackageInfo");
            Object objLIZIZ2 = C02TL.LIZIZ(objLIZIZ, "mSplitResDirs");
            if (!(objLIZIZ2 instanceof String[]) || (strArr = (String[]) objLIZIZ2) == null || (hashSet = ArraysKt___ArraysKt.toHashSet(strArr)) == null) {
                hashSet = new HashSet();
            }
            LIZLLL(newBase, hashSet, hashSet2);
            String[] strArr2 = (String[]) hashSet.toArray(new String[0]);
            C02TL.LJ(objLIZIZ, "mSplitResDirs", strArr2);
            newBase.getApplicationInfo().splitSourceDirs = strArr2;
            newBase.getApplicationInfo().splitPublicSourceDirs = strArr2;
            z = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.lit11", "usplres4dir4", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.d = z;
        super.LIZJ(newBase);
    }

    @Override // X.C458610Hrs, X.InterfaceC1297820jlh
    public final void LIZ(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.LIZ(newBase);
        if (!this.d) {
            Lazy lazy = ServiceCache.LIZ;
            IHostShare iHostShare = (IHostShare) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IHostShare.class);
            if (iHostShare != null && iHostShare.isNightMode()) {
                this.a.getDelegate().setLocalNightMode(2);
            } else {
                this.a.getDelegate().setLocalNightMode(1);
            }
            C458430Hra c458430Hra = C458430Hra.LIZ;
            final AppCompatActivity activity = this.a;
            Resources resources = Mira.LIZ.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            synchronized (c458430Hra) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Resources resources2 = activity.getResources();
                try {
                    C02TL.LJ(activity.getBaseContext(), "mResources", resources);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.sea19", "uacres8", "java/lang/Exception", ProfileManager.VERSION);
                }
                C458430Hra.LIZ(activity, null);
                Resources resources3 = activity.getResources();
                if (Intrinsics.areEqual(resources3.getClass().getName(), "android.support.v7.widget.VectorEnabledTintResources")) {
                    C458430Hra.LIZ(activity, new MiraResourcesWrapper(resources3));
                }
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    c458430Hra.LIZIZ(activity);
                } else {
                    C458430Hra.LIZIZ.post(new AbstractRunnableC458440Hrb<Activity>(activity) { // from class: X.0Hrc
                        public CallbackRunnable _d_p;

                        @Override // X.AbstractRunnableC458440Hrb
                        public final void LIZ(Activity activity2) {
                            C458430Hra.LIZ.LIZIZ(activity2);
                        }
                    });
                }
                if (C457930Hqm.LIZ() && Intrinsics.areEqual(resources.getClass().getName(), "android.content.res.HwResources") && !resources2.getDisplayMetrics().equals(resources.getDisplayMetrics())) {
                    try {
                        C02TL.LJ(activity.getBaseContext(), "mDisplay", null);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.hos2.sea19", "uacres8", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C458580Hrp(AppCompatActivity activity, int i, int i2) {
        super(activity, i, i2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getLifecycle().addObserver(this);
    }

    public final void LIZLLL(Context context, Set<String> set, Set<String> set2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Plugin> listLIZJ = Mira.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "listPlugins(...)");
        for (Plugin plugin : listLIZJ) {
            if (!plugin.x) {
                plugin.LJIIJJI();
            }
            String strLJIIL = C458640Hrv.LJIIL(plugin.c, plugin.a);
            Intrinsics.checkNotNullExpressionValue(strLJIIL, "getSourceFile(...)");
            linkedHashSet.add(strLJIIL);
        }
        for (String str : set2) {
            if (!set.contains(str) && (linkedHashSet.contains(str) || Intrinsics.areEqual(str, Mira.LIZ.getApplicationInfo().sourceDir))) {
                set.add(str);
            }
        }
        set.remove(context.getApplicationInfo().sourceDir);
    }
}
