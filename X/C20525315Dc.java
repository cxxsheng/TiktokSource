package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.15Dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20525315Dc implements IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> {
    public WeakReference<Context> LIZ;
    public Function1<Integer, Unit> LIZIZ;

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
    public final void onLoadFailed(FailedType failedType) {
        Function1<Integer, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(2);
        }
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
    public final void onLoadSucceed(IPushPermissionGuideData iPushPermissionGuideData) {
        C15GR c15gr = new C15GR() { // from class: X.15Dd
            @Override // X.InterfaceC20533815Gj
            public final C15E7 LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC20533815Gj
            public final InterfaceC20534015Gl LIZ() {
                return new InterfaceC20534015Gl() { // from class: X.15De
                    @Override // X.InterfaceC20534015Gl
                    public final void LIZ(DialogFragment dialogFragment) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_deny", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper$PushPermissionGuideLoadListener$1", "lambda$getNegativeBtnClickListener$0", "(Landroidx/fragment/app/DialogFragment;)Z", ProfileManager.VERSION);
                    }
                };
            }

            @Override // X.InterfaceC20533815Gj
            public final InterfaceC20534115Gm LIZJ() {
                return new InterfaceC20534115Gm() { // from class: X.15Df
                    @Override // X.InterfaceC20534115Gm
                    public final void LIZIZ(DialogFragment dialogFragment, Map map) {
                    }

                    @Override // X.InterfaceC20534115Gm
                    public final void LIZ(DialogFragment dialogFragment) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper$PushPermissionGuideLoadListener$1$1", "onPositiveBtnClick", "(Landroidx/fragment/app/DialogFragment;)Z", "0");
                    }
                };
            }

            @Override // X.InterfaceC320030CZq
            public final Map<String, Object> LIZLLL() {
                return Collections.emptyMap();
            }
        };
        final DialogFragment dialogFragmentMakeDefaultPushPermissionGuideDialog = C454070HkY.LIZ().makeDefaultPushPermissionGuideDialog(iPushPermissionGuideData, c15gr);
        Context context = this.LIZ.get();
        if (context != null && dialogFragmentMakeDefaultPushPermissionGuideDialog != null) {
            if (context instanceof FragmentActivity) {
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PushPermissionGuideDialog");
                    sb.append(context.getClass().getName());
                    dialogFragmentMakeDefaultPushPermissionGuideDialog.showNow(supportFragmentManager, StringBuilderCache.release(sb));
                    if (dialogFragmentMakeDefaultPushPermissionGuideDialog.isResumed()) {
                        dialogFragmentMakeDefaultPushPermissionGuideDialog.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0UqD
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    dialogFragmentMakeDefaultPushPermissionGuideDialog.getLifecycle().removeObserver(this);
                                    Function1<Integer, Unit> function1 = this.b.LIZIZ;
                                    if (function1 != null) {
                                        function1.invoke(1);
                                    }
                                }
                            }
                        });
                    } else {
                        Function1<Integer, Unit> function1 = this.LIZIZ;
                        if (function1 != null) {
                            function1.invoke(2);
                        }
                    }
                    C1304180jvx.LIZ().storeLong("publish_experiment_ug_dialog_show_time", System.currentTimeMillis());
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.not34", "olosuc1", "java/lang/Throwable", ProfileManager.VERSION);
                    Function1<Integer, Unit> function12 = this.LIZIZ;
                    if (function12 != null) {
                        function12.invoke(2);
                        return;
                    }
                    return;
                }
            }
            Function1<Integer, Unit> function13 = this.LIZIZ;
            if (function13 != null) {
                function13.invoke(2);
                return;
            }
            return;
        }
        Function1<Integer, Unit> function14 = this.LIZIZ;
        if (function14 != null) {
            function14.invoke(2);
        }
    }
}
