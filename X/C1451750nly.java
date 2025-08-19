package X;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS861S0100000_30;

/* renamed from: X.0nly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451750nly extends LiveRecyclableWidget {
    public TextView c;
    public ImageView d;
    public final LiveNetworkBroadcastReceiver a = new LiveNetworkBroadcastReceiver();
    public final TokenCert b = TokenCert.Companion.with("bpea-landscapenetworkinfowidget_get_network_type");
    public final C1451760nlz e = new LiveNetworkBroadcastReceiver.OnNetworkChangeListener() { // from class: X.0nlz
        @Override // com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver.OnNetworkChangeListener
        public final void onNetworkTypeChange(NetworkUtils.NetworkType networkType) {
            this.LIZ.Ig();
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4391;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.unBind();
        this.a.removeChangeListener(this.e);
    }

    public final void Ig() {
        if (NetworkUtils.LJFF(getContext())) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 684));
        } else {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 683));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Ig();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id._2rp_res_0x7f0abad5);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.m_w_res_0x7f0a594c);
        this.a.bind(getContext(), this.b);
        this.a.addChangeListener(this.e, this.b);
    }
}
