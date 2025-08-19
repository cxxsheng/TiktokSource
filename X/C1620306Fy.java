package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06Fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1620306Fy extends LiveWidget {
    public AbstractC1620406Fz a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        AbstractC1620406Fz abstractC1620406Fz = this.a;
        if (abstractC1620406Fz != null) {
            return abstractC1620406Fz.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        AbstractC1620406Fz abstractC1620406Fz = this.a;
        if (abstractC1620406Fz != null) {
            ViewGroup viewGroup = this.containerView;
            if (!(viewGroup instanceof ViewGroup)) {
                viewGroup = null;
            }
            abstractC1620406Fz.LIZ = viewGroup;
            abstractC1620406Fz.LIZIZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        AbstractC1620406Fz abstractC1620406Fz = this.a;
        if (abstractC1620406Fz != null) {
            abstractC1620406Fz.LIZJ();
        }
        try {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.wid1.tem.dis10.ext51.ext52", "odes", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
