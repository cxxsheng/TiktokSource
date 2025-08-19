package com.bytedance.adapterclass;

import X.InterfaceC21730219uL;
import Y.ARunnableS147S0000000_10;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.adapterclass.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class ActivityStack {
    public static final Activity validTopActivity = null;
    public static final ActivityStack INSTANCE = new ActivityStack();
    public static LinkedList<Activity> sActivityStack = new LinkedList<>();
    public static ArrayList<InterfaceC21730219uL> resumeListeners = new ArrayList<>();
    public static int fgActivityCount = 1;
    public static Application.ActivityLifecycleCallbacks lifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: X.19uK
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            synchronized (ActivityStack.class) {
                ActivityStack.INSTANCE.getSActivityStack().remove(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = ActivityStack.fgActivityCount + 1;
            ActivityStack.fgActivityCount = i;
            if (i == 1) {
                ThreadMethodProxy.start(new TransmitThread(new ARunnableS147S0000000_10(0)));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = ActivityStack.fgActivityCount - 1;
            ActivityStack.fgActivityCount = i;
            if (i == 0) {
                ThreadMethodProxy.start(new TransmitThread(new ARunnableS147S0000000_10(0)));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator<InterfaceC21730219uL> it = ActivityStack.INSTANCE.getResumeListeners().iterator();
            while (it.hasNext()) {
                it.next().onActivityResume();
            }
            ActivityStack.INSTANCE.getResumeListeners().clear();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            synchronized (ActivityStack.class) {
                ActivityStack activityStack = ActivityStack.INSTANCE;
                activityStack.getSActivityStack().remove(activity);
                activityStack.getSActivityStack().add(activity);
            }
        }
    };

    public final Application.ActivityLifecycleCallbacks getLifecycleCallbacks() {
        return lifecycleCallbacks;
    }

    public final ArrayList<InterfaceC21730219uL> getResumeListeners() {
        return resumeListeners;
    }

    public final LinkedList<Activity> getSActivityStack() {
        return sActivityStack;
    }

    public final synchronized Activity getTopActivity() {
        Activity last;
        if (!sActivityStack.isEmpty()) {
            last = sActivityStack.getLast();
        } else {
            last = null;
        }
        return last;
    }

    public final synchronized Activity getValidTopActivity() {
        Activity topActivity;
        topActivity = getTopActivity();
        if (topActivity != null && topActivity.isFinishing()) {
            sActivityStack.removeLast();
            topActivity = validTopActivity;
        }
        return topActivity;
    }

    public final void setLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        Intrinsics.checkNotNullParameter(activityLifecycleCallbacks, "<set-?>");
        lifecycleCallbacks = activityLifecycleCallbacks;
    }

    public final void setResumeListeners(ArrayList<InterfaceC21730219uL> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        resumeListeners = arrayList;
    }

    public final void setSActivityStack(LinkedList<Activity> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
        sActivityStack = linkedList;
    }
}
