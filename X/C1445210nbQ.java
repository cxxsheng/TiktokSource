package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0nbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445210nbQ extends AbsPreviewWidget {
    public final String p = "SinglePageAdapterWidget";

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
        StartLiveScene startLiveScene;
        C1444870nas c1444870nasLJ;
        View viewFindViewById;
        View viewFindViewById2;
        Context context;
        View viewFindViewById3;
        Context context2;
        View viewFindViewById4;
        Context context3;
        View viewFindViewById5;
        Context context4;
        View viewFindViewById6;
        Context context5;
        super.onCreate();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        Context context6 = null;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (c1444870nasLJ = startLiveScene.LJ()) != null && c1444870nasLJ.LJI) {
            InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
            if (interfaceC1445080nbD2 != null && (viewFindViewById6 = interfaceC1445080nbD2.findViewById(R.id.xo4)) != null) {
                int iLJII = LayoutParamExtensionsKt.LJII(viewFindViewById6);
                InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
                if (interfaceC1445080nbD3 != null) {
                    context5 = interfaceC1445080nbD3.getContext();
                } else {
                    context5 = null;
                }
                LayoutParamExtensionsKt.LJIILJJIL(iLJII - UIUtils.getStatusBarHeight(context5), viewFindViewById6);
            }
            InterfaceC1445080nbD interfaceC1445080nbD4 = this.f;
            if (interfaceC1445080nbD4 != null && (viewFindViewById5 = interfaceC1445080nbD4.findViewById(R.id.dyn)) != null) {
                int iLJII2 = LayoutParamExtensionsKt.LJII(viewFindViewById5);
                InterfaceC1445080nbD interfaceC1445080nbD5 = this.f;
                if (interfaceC1445080nbD5 != null) {
                    context4 = interfaceC1445080nbD5.getContext();
                } else {
                    context4 = null;
                }
                LayoutParamExtensionsKt.LJIILJJIL(iLJII2 - UIUtils.getStatusBarHeight(context4), viewFindViewById5);
            }
            InterfaceC1445080nbD interfaceC1445080nbD6 = this.f;
            if (interfaceC1445080nbD6 != null && (viewFindViewById4 = interfaceC1445080nbD6.findViewById(R.id.fke)) != null) {
                int iLJII3 = LayoutParamExtensionsKt.LJII(viewFindViewById4);
                InterfaceC1445080nbD interfaceC1445080nbD7 = this.f;
                if (interfaceC1445080nbD7 != null) {
                    context3 = interfaceC1445080nbD7.getContext();
                } else {
                    context3 = null;
                }
                LayoutParamExtensionsKt.LJIILJJIL(iLJII3 - UIUtils.getStatusBarHeight(context3), viewFindViewById4);
            }
            InterfaceC1445080nbD interfaceC1445080nbD8 = this.f;
            if (interfaceC1445080nbD8 != null && (viewFindViewById3 = interfaceC1445080nbD8.findViewById(R.id.xo5)) != null) {
                int iLJII4 = LayoutParamExtensionsKt.LJII(viewFindViewById3);
                InterfaceC1445080nbD interfaceC1445080nbD9 = this.f;
                if (interfaceC1445080nbD9 != null) {
                    context2 = interfaceC1445080nbD9.getContext();
                } else {
                    context2 = null;
                }
                LayoutParamExtensionsKt.LJIILJJIL(iLJII4 - UIUtils.getStatusBarHeight(context2), viewFindViewById3);
            }
            InterfaceC1445080nbD interfaceC1445080nbD10 = this.f;
            if (interfaceC1445080nbD10 != null && (viewFindViewById2 = interfaceC1445080nbD10.findViewById(R.id.dyo)) != null) {
                int iLJII5 = LayoutParamExtensionsKt.LJII(viewFindViewById2);
                InterfaceC1445080nbD interfaceC1445080nbD11 = this.f;
                if (interfaceC1445080nbD11 != null) {
                    context = interfaceC1445080nbD11.getContext();
                } else {
                    context = null;
                }
                LayoutParamExtensionsKt.LJIILJJIL(iLJII5 - UIUtils.getStatusBarHeight(context), viewFindViewById2);
            }
            InterfaceC1445080nbD interfaceC1445080nbD12 = this.f;
            if (interfaceC1445080nbD12 != null && (viewFindViewById = interfaceC1445080nbD12.findViewById(R.id.fkf)) != null) {
                int iLJII6 = LayoutParamExtensionsKt.LJII(viewFindViewById);
                InterfaceC1445080nbD interfaceC1445080nbD13 = this.f;
                if (interfaceC1445080nbD13 != null) {
                    context6 = interfaceC1445080nbD13.getContext();
                }
                LayoutParamExtensionsKt.LJIILJJIL(iLJII6 - UIUtils.getStatusBarHeight(context6), viewFindViewById);
            }
        }
    }
}
