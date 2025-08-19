package X;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0nqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454370nqC {
    public boolean LIZ;
    public final C1454410nqG LIZIZ = new Application.ActivityLifecycleCallbacks() { // from class: X.0nqG
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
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
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String name = activity.getClass().getName();
            this.a.getClass();
            if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "LivePlayActivity", false, 2, (Object) null)) {
                String name2 = activity.getClass().getName();
                this.a.getClass();
                if (!StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "LivePlayActivityV2", false, 2, (Object) null)) {
                    String name3 = activity.getClass().getName();
                    this.a.getClass();
                    if (!StringsKt__StringsKt.contains$default((CharSequence) name3, (CharSequence) "TransparentLiveBroadcastActivity", false, 2, (Object) null)) {
                        String name4 = activity.getClass().getName();
                        this.a.getClass();
                        if (!StringsKt__StringsKt.contains$default((CharSequence) name4, (CharSequence) "LiveBroadcastActivity", false, 2, (Object) null)) {
                            return;
                        }
                    }
                }
            }
            C1454620nqb.LIZ(activity, "rule_tag_live_activity_destroy");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(final Activity activity) throws JSONException {
            Activity activity2;
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityUtil.LIZ.getClass();
            String str = null;
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.act52", "gpre14acofgivac", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            synchronized (ActivityUtil.LIZLLL) {
                LinkedList<Activity> linkedList = ActivityUtil.LIZJ;
                int iIndexOf = linkedList.indexOf(activity);
                if (iIndexOf > 0) {
                    activity2 = linkedList.get(iIndexOf - 1);
                } else {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    activity2 = null;
                }
            }
            this.a.getClass();
            if ((LiveFlavorUtils.isDouyin || LiveFlavorUtils.isDylite) && activity2 != null && (StringsKt__StringsKt.contains$default((CharSequence) activity2.getClass().getName(), (CharSequence) "LivePlayActivity", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) activity2.getClass().getName(), (CharSequence) "LivePlayActivityV2", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) activity2.getClass().getName(), (CharSequence) "LiveBroadcastActivity", false, 2, (Object) null))) {
                Window window = activity.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0nqH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1454620nqb.LIZ(activity, "rule_tag_new_activity_appear");
                        }
                    });
                }
                str = "AudioAndVideoPrivacy";
                InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(activity.getComponentName());
                sb.append(" onResume");
                interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", "resume");
            if (str != null) {
                jSONObject.put("privacy_tag", str);
            }
            ComponentName componentName = activity.getComponentName();
            if (componentName != null) {
                jSONObject.put("activity_name", componentName);
            }
            C299160BhH.LIZ("activity_appear", jSONObject);
        }
    };
}
