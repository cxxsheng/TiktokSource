package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0Zza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922030Zza extends VHWidget {
    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveVoipPreviewGestureWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.p24;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        super.Wh();
        LongPressLayout longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.p23);
        if (longPressLayout != null) {
            longPressLayout.setListener(new InterfaceC1312030k8c() { // from class: X.0Zzb
                @Override // X.InterfaceC1312030k8c
                public final void LIZ(float f, float f2) {
                    Context context = this.LIZ.context;
                    if (context == null) {
                        return;
                    }
                    EventBusWrapper.post(new C1351460lAD(true, 3, context.hashCode()));
                }
            });
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        boolean z = Eh() instanceof C920120ZwV;
    }
}
