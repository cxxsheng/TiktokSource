package com.bytedance.android.btm.impl.page.lifecycle.layer1_outer;

import X.C1F0T;
import X.C1F0V;
import X.C1F0Y;
import X.C20308514Rs;
import X.C2303911Ezy;
import X.C438700H2b;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IActivityLifeCycleAopListener;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.btm.api.page.lifecycle.IBtmUnknownPageCallback;
import com.bytedance.android.btm.impl.ShowIdUpdateReason;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.lifecycle.PauseFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackActivityResumer;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BackProcessResumer;
import com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.BtmActivityLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.ActivityFilter;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.page.unknown.UnknownActivityLifecycleCallback;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.startnode.StartNodeManager;
import com.bytedance.android.btm.impl.thread.ThreadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BtmActivityLifecycleCallbackV2 implements Application.ActivityLifecycleCallbacks, IActivityLifeCycleAopListener {
    public static final BtmActivityLifecycleCallbackV2 a = new BtmActivityLifecycleCallbackV2();

    @Override // com.bytedance.android.btm.api.inner.IActivityLifeCycleAopListener
    public final void onActivityPreResumeAop(Activity activity) {
        if (C1F0V.LIZ) {
            C1F0V.LIZ(activity, ShowIdUpdateReason.ActivityPreResume);
        }
    }

    @Override // com.bytedance.android.btm.api.inner.IActivityLifeCycleAopListener
    public final void onActivityPreStartAop(Activity activity) {
        if (C1F0V.LIZ) {
            C1F0V.LIZ(activity, ShowIdUpdateReason.ActivityPreStart);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostPaused(Activity activity) {
        super.onActivityPostPaused(activity);
        ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivityPostPaused", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 15));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivityStarted", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 18));
        Set<IBtmUnknownPageCallback> set = UnknownActivityLifecycleCallback.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivityStopped", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 19));
        Set<IBtmUnknownPageCallback> set = UnknownActivityLifecycleCallback.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        View viewPeekDecorView;
        PageProp pageProp;
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return;
        }
        ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivityPaused", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 14));
        C1F0T c1f0tLIZ = PageWoods.LIZ(activity);
        if (c1f0tLIZ != null) {
            c1f0tLIZ.d = false;
        }
        NativeStateWriter.LIZLLL(activity);
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(activity);
        if (pageInfoStackLJIIIIZZ != null && (pageProp = pageInfoStackLJIIIIZZ.getPageProp()) != null && pageProp.getAuto()) {
            ActivityFilter.LJIIJ.LIZLLL(activity, PauseFuncOrigin.System);
        }
        UnknownActivityLifecycleCallback.b.onActivityPaused(activity);
        BackActivityResumer.LJFF.getClass();
        BackActivityResumer.LJIIJ(activity);
        if (C1F0V.LIZ && (viewPeekDecorView = activity.getWindow().peekDecorView()) != null) {
            viewPeekDecorView.setTag(R.id.cdg, Boolean.TRUE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
        super.onActivityPostResumed(activity);
        ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivityPostResumed", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 16));
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZIZ().LJJIJL() == 0 || (btmSetting.LIZIZ().LIZIZ().LJJIJL() == 1 && Build.VERSION.SDK_INT >= 29)) {
            LIZ(activity);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.app.Activity r13) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.page.lifecycle.layer1_outer.BtmActivityLifecycleCallbackV2.LIZ(android.app.Activity):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return;
        }
        ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivityDestroyed", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 13));
        NativeStateWriter.LIZJ(activity);
        ActivityFilter.LJIIJ.LIZJ(activity);
        Iterator<Map.Entry<C438700H2b<View>, C438700H2b<Dialog>>> it = BtmPageRecorder.LJIILJJIL.entrySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(C1F0Y.LIZIZ(it.next().getKey().get()), activity)) {
                it.remove();
            }
        }
        Iterator it2 = ((ArrayList) BtmPageRecorder.LJIILL).iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(C1F0Y.LIZIZ((View) ((Reference) it2.next()).get()), activity)) {
                it2.remove();
            }
        }
        StartNodeManager.LIZLLL(activity);
        PageWoods.LIZ.remove(new C438700H2b(activity));
        UnknownActivityLifecycleCallback.b.onActivityDestroyed(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(final Activity activity) {
        boolean z;
        PageProp pageProp;
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LJ() != 1) {
            return;
        }
        ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivityResumed", false, new ALambdaS137S1000000_50(activity.getClass().getName(), 17));
        Object objLIZ = C20308514Rs.LIZ();
        if (objLIZ != null) {
            String str = BtmPageRecorder.LIZ;
            PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(objLIZ);
            if (pageInfoStackLJIIIIZZ != null) {
                boolean z2 = BtmPageLifecycleCallbackV2.LIZ;
                BtmPageLifecycleCallbackV2.LIZLLL(objLIZ, pageInfoStackLJIIIIZZ, PauseFuncOrigin.PausePre);
            }
        }
        C1F0T c1f0tLIZ = PageWoods.LIZ(activity);
        if (c1f0tLIZ != null) {
            c1f0tLIZ.d = true;
            c1f0tLIZ.f = true;
        }
        NativeStateWriter.LJ(activity);
        String str2 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ2 = BtmPageRecorder.LJIIIIZZ(activity);
        if (pageInfoStackLJIIIIZZ2 != null && (pageProp = pageInfoStackLJIIIIZZ2.getPageProp()) != null && pageProp.getAuto()) {
            ActivityFilter.LJIIJ.LJ(activity, ResumeFuncOrigin.System);
        }
        StartNodeInfo startNodeInfo = StartNodeManager.LIZ;
        if (pageInfoStackLJIIIIZZ2 != null) {
            z = true;
        } else {
            z = false;
        }
        StartNodeManager.LJ(activity, z);
        Set<IBtmUnknownPageCallback> set = UnknownActivityLifecycleCallback.a;
        if ((btmSetting.LIZIZ().LIZIZ().LJJIJL() == 1 && Build.VERSION.SDK_INT < 29) || btmSetting.LIZIZ().LIZIZ().LJJIJL() == 2) {
            AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.LIZ(), new Runnable() { // from class: X.1F0g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BtmActivityLifecycleCallbackV2 btmActivityLifecycleCallbackV2 = BtmActivityLifecycleCallbackV2.a;
                    Activity activity2 = activity;
                    btmActivityLifecycleCallbackV2.getClass();
                    BtmActivityLifecycleCallbackV2.LIZ(activity2);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Activity activity2;
        FragmentManager supportFragmentManager;
        if (BtmSetting.LIZLLL.LIZIZ().LJ() != 1) {
            return;
        }
        String name = activity.getClass().getName();
        BackProcessResumer.LJII.getClass();
        BackProcessResumer.LJIIJ(activity, bundle);
        if (!(activity instanceof FragmentActivity)) {
            activity2 = null;
        } else {
            activity2 = activity;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity2;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.registerFragmentLifecycleCallbacks(BtmFragmentLifecycleCallbackV2.a, true);
        } else {
            ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivityCreated", false, new ALambdaS105S1000000_7(name, 13));
        }
        ActivityFilter.LJIIJ.getClass();
        ActivityFilter.LJII(activity, bundle, null);
        NativeStateWriter.LIZIZ(activity);
        C2303911Ezy.LIZ(activity, bundle);
        StartNodeManager.LIZJ(activity, bundle);
        UnknownActivityLifecycleCallback.b.onActivityCreated(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C1F0T c1f0tLIZ;
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LJ() != 1) {
            return;
        }
        ALogger.INSTANCE.btmLayer1("BtmActivityLifecycleCallbackV2_onActivitySaveInstanceState", false, new ALambdaS178S1100000_1(activity.getClass().getName(), bundle, 0));
        ActivityFilter.LJIIJ.getClass();
        if (BtmPageRecorder.LJIIIIZZ(activity) != null) {
            BtmPageLifecycleCallbackV2.LJFF(activity, bundle);
        }
        if (btmSetting.LIZIZ().LIZIZ().LJIIL() == 1 && (c1f0tLIZ = PageWoods.LIZ(activity)) != null) {
            bundle.putString("top_node_id", c1f0tLIZ.e);
            bundle.putString("tree_id", c1f0tLIZ.a);
            bundle.putString("page_tree", c1f0tLIZ.save());
        }
        StartNodeManager.LJFF(activity, bundle);
        UnknownActivityLifecycleCallback.b.onActivitySaveInstanceState(activity, bundle);
    }
}
