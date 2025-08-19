package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zLU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896610zLU implements LifecycleEventObserver {
    public static final C1896650zLY f = new Object() { // from class: X.0zLY
    };
    public static final ConcurrentHashMap<LifecycleOwner, C1896610zLU> g = new ConcurrentHashMap<>();
    public final LifecycleOwner a;
    public final LinkedBlockingDeque<SlcTemplateViewInfo> b;
    public final LinkedBlockingDeque<SlcTemplateViewInfo> c;
    public long d;
    public long e;

    public final void LIZ(SlcTemplateViewInfo tagTemplateViewInfo) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(tagTemplateViewInfo, "tagTemplateViewInfo");
        try {
            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                return;
            }
            View view = tagTemplateViewInfo.getView();
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            this.b.offer(tagTemplateViewInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.sl.ect4.ECTagLiveCache", "rec14", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public final void LIZIZ(SlcTemplateViewInfo tagTemplateViewInfo) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(tagTemplateViewInfo, "tagTemplateViewInfo");
        try {
            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                return;
            }
            View view = tagTemplateViewInfo.getView();
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            this.c.offer(tagTemplateViewInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.sl.ect4.ECTagLiveCache", "recycleGroupTag", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            this.b.clear();
        }
    }

    public C1896610zLU(FragmentActivity fragmentActivity, Integer num, Integer num2) {
        int iIntValue;
        int iIntValue2;
        this.a = fragmentActivity;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 20;
        }
        this.b = new LinkedBlockingDeque<>(iIntValue);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 1;
        }
        this.c = new LinkedBlockingDeque<>(iIntValue2);
        fragmentActivity.getLifecycle().addObserver(this);
    }
}
