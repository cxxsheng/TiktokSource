package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675210QTs implements ITask, ByteXGenericLifecycleObserver {
    public final Activity a;
    public final WeakReference<Activity> b;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        AbstractC673860QOn abstractC673860QOn;
        if (((Number) RecordPageEnableAndInflater.LIZ.getValue()).intValue() > 0) {
            ComponentCallbacks2 componentCallbacks2 = (Activity) this.b.get();
            if (componentCallbacks2 instanceof C0QLV) {
                InterfaceC1017790cU2 inflater = ((C0QLV) componentCallbacks2).getInflater();
                if ((inflater instanceof AbstractC673860QOn) && (abstractC673860QOn = (AbstractC673860QOn) inflater) != null) {
                    C673850QOm c673850QOmLJ = abstractC673860QOn.LJ();
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2e82, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d4440, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2e90, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d443b, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d4445, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d35ac, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2e8a, 1);
                    c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                }
            }
        }
    }

    public C675210QTs(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new WeakReference<>(this.a);
    }
}
