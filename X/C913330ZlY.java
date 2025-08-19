package X;

import Y.ACallableS409S0100000_22;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.uicomponent.loading.CircularProgressView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.Set;

/* renamed from: X.0ZlY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913330ZlY extends LiveRecyclableWidget implements InterfaceC778510UZa {
    public TextView a;
    public ImageView b;
    public CircularProgressView c;
    public Bitmap d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4365;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a228";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC778510UZa
    public final void dg() {
        ToastUtil.centerToast("作品转发取消");
        Ig();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Ig();
        Set<InterfaceC778510UZa> set = C0UZZ.LIZ;
        C0UZZ.LIZ.remove(this);
    }

    public final void Ig() {
        this.contentView.setVisibility(8);
        this.d = null;
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac62, 0));
        }
    }

    public final void Jg() {
        VideoViewParams videoViewParams;
        if (this.d == null) {
            Task.callInBackground(new ACallableS409S0100000_22(this, 19));
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null)) == null) {
            videoViewParams = new VideoViewParams(0, 0, 0, 0.0f);
        }
        UIUtils.updateLayoutMargin(this.contentView, 0, videoViewParams.c + videoViewParams.b + C1621630sBy.LIZJ(62.0f), C1621630sBy.LIZJ(16.0f), 0);
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(0);
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac62, 0));
        }
    }

    @Override // X.InterfaceC778510UZa
    public final void D3(String str) {
        Jg();
    }

    @Override // X.InterfaceC778510UZa
    public final void onFail(String str) {
        ToastUtil.centerToast("作品转发失败");
        Ig();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC778510UZa
    public final void onSuccess(String str) {
        ToastUtil.centerToast("作品已转发");
        Ig();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1ck_res_0x7f0ab228);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._09m_res_0x7f0ab112);
        this.c = (CircularProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1cj_res_0x7f0ab227);
        Ig();
        Set<InterfaceC778510UZa> set = C0UZZ.LIZ;
        C0UZZ.LIZ.add(this);
    }

    @Override // X.InterfaceC778510UZa
    public final void LJLJLLL(int i, String str) {
        if (this.contentView.getVisibility() != 0) {
            Jg();
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ac62, Integer.valueOf(i)));
        }
        CircularProgressView circularProgressView = this.c;
        if (circularProgressView != null) {
            circularProgressView.setProgress(i / 100.0f);
        }
    }
}
