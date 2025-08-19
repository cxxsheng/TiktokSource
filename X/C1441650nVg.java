package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441650nVg implements InterfaceC1444970nb2, InterfaceC1444540naL<C1441660nVh> {
    public final View LIZ;

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return null;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "PreviewNewTopInfoAreaWidget";
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        final View view = this.LIZ;
        return new AbstractC1441630nVe(view) { // from class: X.0nVf
            @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
            public final String LLIZ() {
                return "PreviewTopInfoAreaWidget";
            }

            @Override // X.AbstractC1441630nVe, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
            public final void onCreate() {
                super.onCreate();
                View view2 = this.p;
                if (view2 != null) {
                    view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086611));
                }
            }
        };
    }

    public C1441650nVg(View view) {
        this.LIZ = view;
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        String str;
        BaseComponentModel baseComponentModel;
        Intrinsics.checkNotNullParameter(env, "env");
        TopAreaComponent topAreaComponentLJFF = env.LJFF();
        if (topAreaComponentLJFF != null && (baseComponentModel = topAreaComponentLJFF.base) != null) {
            str = baseComponentModel.key;
        } else {
            str = null;
        }
        return new C1441660nVh(C0AY3.LIZ(str, env.getComponentConfig()));
    }
}
