package X;

import android.view.SurfaceView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;

/* renamed from: X.0QI5, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0QI5 extends C0QI6 {
    public final InterfaceC637850OtI d;
    public SurfaceView e;
    public FrameLayout f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d42cb;
    }

    @Override // X.C0QI6, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0QI6, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        LiveMode liveMode = LiveMode.VIDEO;
        if (this instanceof C672100QHt) {
            liveMode = LiveMode.AUDIO;
        }
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (!NewStartLiveFragmentConfig.LIZ(liveMode)) {
            this.e = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ult);
            this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.ulu);
        }
        LivePluginProperties.LIVE_BROADCAST_HAS_USED_LINK.LIZJ(Boolean.FALSE);
    }

    public C0QI5(C657130PjI c657130PjI, InterfaceC639450Ovs interfaceC639450Ovs) {
        super(interfaceC639450Ovs);
        this.d = c657130PjI;
    }
}
