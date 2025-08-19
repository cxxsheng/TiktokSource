package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291130BMm {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0BMk, androidx.lifecycle.LifecycleObserver] */
    public static void LIZ(final Dialog dialog, Context pageContext, final LifecycleRegistry dialogRegistry, final Lifecycle dialogLifecycle) {
        LifecycleOwner lifecycleOwner;
        final Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(dialogRegistry, "dialogRegistry");
        Intrinsics.checkNotNullParameter(dialogLifecycle, "dialogLifecycle");
        Object obj = pageContext;
        while (true) {
            if (obj instanceof ContextWrapper) {
                if (obj instanceof LifecycleOwner) {
                    lifecycleOwner = (LifecycleOwner) obj;
                    break;
                } else {
                    Context baseContext = ((ContextWrapper) obj).getBaseContext();
                    Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
                    obj = baseContext;
                }
            } else if (!(obj instanceof LifecycleOwner)) {
                return;
            } else {
                lifecycleOwner = (LifecycleOwner) obj;
            }
        }
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != 0) {
            final ?? r1 = new ByteXGenericLifecycleObserver() { // from class: X.0BMk
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    dialogRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    dialogRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    ALogger.d("DialogUtils", "Page onDestroy");
                    Dialog dialog2 = dialog;
                    Intrinsics.checkNotNullParameter(dialog2, "<this>");
                    Context context = dialog2.getContext();
                    while (true) {
                        if (context != null) {
                            if (context instanceof Activity) {
                                Activity activity = (Activity) context;
                                if (activity != null) {
                                    if (!activity.isFinishing()) {
                                        try {
                                            ALogger.d("DialogUtils", "safeDismiss");
                                            dialog2.dismiss();
                                            return;
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.c.b.a.l.bro.ut.dia6", "safdis", "java/lang/Exception", ProfileManager.VERSION);
                                            ALogger.e(dialog2.getClass().getName(), activity.getClass().getName(), e);
                                            return;
                                        }
                                    }
                                    return;
                                }
                            } else if (!(context instanceof ContextWrapper)) {
                                break;
                            } else {
                                context = ((ContextWrapper) context).getBaseContext();
                            }
                        } else {
                            break;
                        }
                    }
                    ALogger.e(dialog2.getClass().getName(), "no activity");
                }
            };
            lifecycle.addObserver(r1);
            dialogLifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0BMl
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    ALogger.d("DialogUtils", "dialog onDestroy");
                    dialogLifecycle.removeObserver(this);
                    lifecycle.removeObserver(r1);
                }
            });
        }
    }
}
