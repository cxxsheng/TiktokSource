package X;

import android.app.Dialog;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.lang.ref.WeakReference;

/* renamed from: X.05fR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1451405fR {
    public static final void LIZIZ(Dialog dialog) {
        if (dialog != null) {
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.no.dia44", "dissaf1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final Dialog LIZ(Dialog dialog, int i, final LifecycleOwner lifecycleOwner) {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImDialogBindLifeCycleSetting bind lifecycleOwner { ");
        sb.append(lifecycleOwner);
        sb.append(" } , tag is ");
        sb.append(i);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        final WeakReference weakReference = new WeakReference(dialog);
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.05fS
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Dialog dialog2;
                    IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_ROOM;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ImDialogBindLifeCycleSetting bindLifecycleOwner lifecycleOwner ");
                    sb2.append(lifecycleOwner);
                    sb2.append(" onDestroy");
                    IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    WeakReference<Dialog> weakReference2 = weakReference;
                    if (weakReference2 != null && (dialog2 = weakReference2.get()) != null) {
                        C1451405fR.LIZIZ(dialog2);
                    }
                    lifecycleOwner.getLifecycle().removeObserver(this);
                }
            });
        }
        return dialog;
    }
}
