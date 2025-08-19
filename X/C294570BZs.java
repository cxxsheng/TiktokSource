package X;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0BZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294570BZs extends AbsPreviewWidget {
    public final String p = "PreviewLargeFontModeWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        ConstraintLayout constraintLayout;
        View viewFindViewById;
        TextView textView;
        super.onCreate();
        if (C649420PSn.LIZJ()) {
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (interfaceC1445080nbD != null && (textView = (TextView) interfaceC1445080nbD.findViewById(R.id.ukp)) != null) {
                textView.setMaxWidth(C1621630sBy.LIZJ(260.0f));
            }
            ConstraintSet constraintSet = new ConstraintSet();
            InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
            ConstraintLayout constraintLayout2 = null;
            if (interfaceC1445080nbD2 != null) {
                constraintLayout = (ConstraintLayout) interfaceC1445080nbD2.findViewById(R.id.zb6);
            } else {
                constraintLayout = null;
            }
            constraintSet.clone(constraintLayout);
            constraintSet.clear(R.id.ukp, 3);
            constraintSet.clear(R.id.ukp, 4);
            constraintSet.connect(R.id.ukp, 3, R.id.ukh, 4);
            constraintSet.connect(R.id.ukp, 4, R.id._0tv_res_0x7f0aae96, 3);
            InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
            if (interfaceC1445080nbD3 != null) {
                constraintLayout2 = (ConstraintLayout) interfaceC1445080nbD3.findViewById(R.id.zb6);
            }
            constraintSet.applyTo(constraintLayout2);
            InterfaceC1445080nbD interfaceC1445080nbD4 = this.f;
            if (interfaceC1445080nbD4 != null && (viewFindViewById = interfaceC1445080nbD4.findViewById(R.id._0tv_res_0x7f0aae96)) != null) {
                LayoutParamExtensionsKt.LJIIJJI(viewFindViewById, C1621630sBy.LIZJ(19.0f));
            }
        }
    }
}
