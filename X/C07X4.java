package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.message.model.AnchorStatusPanelMessage;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07X4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07X4 extends C04YA implements InterfaceC1918907Wu {
    public static final /* synthetic */ int j = 0;
    public final Widget c;
    public final Map<String, String> d;
    public final int e;
    public String f;
    public WidgetManager g;
    public ViewGroup h;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/tabs/LiveWidgetTabFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveWidgetTabFragment";
    }

    @Override // X.InterfaceC1918907Wu
    public final String Ua() {
        return this.f;
    }

    @Override // X.InterfaceC1918907Wu
    public final int getType() {
        return this.e;
    }

    @Override // X.InterfaceC1918907Wu
    public final void LJJZZI() {
        C07X8 c07x8;
        LifecycleOwner lifecycleOwner = this.c;
        if ((lifecycleOwner instanceof C07X8) && (c07x8 = (C07X8) lifecycleOwner) != null) {
            c07x8.LJJZZI();
        }
    }

    @Override // X.InterfaceC1918907Wu
    public final void LLJJI() {
        C07X8 c07x8;
        LifecycleOwner lifecycleOwner = this.c;
        if ((lifecycleOwner instanceof C07X8) && (c07x8 = (C07X8) lifecycleOwner) != null) {
            c07x8.LLJJI();
        }
    }

    @Override // X.InterfaceC1918907Wu
    public final void onTabSelected() {
        C07X8 c07x8;
        LifecycleOwner lifecycleOwner = this.c;
        if ((lifecycleOwner instanceof C07X8) && (c07x8 = (C07X8) lifecycleOwner) != null) {
            c07x8.onTabSelected();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ALogger.i("AnchorStatuslogWidget", "fragment onDestroy");
        super.onDestroy();
        Widget widget = this.c;
        WidgetManager widgetManager = this.g;
        if (widgetManager != null) {
            widgetManager.unload(widget);
        }
    }

    @Override // X.InterfaceC1918907Wu
    public final void LLLILZ(C09V6 bizMessage) {
        C07X8 c07x8;
        Intrinsics.checkNotNullParameter(bizMessage, "bizMessage");
        LifecycleOwner lifecycleOwner = this.c;
        if ((lifecycleOwner instanceof C07X8) && (c07x8 = (C07X8) lifecycleOwner) != null) {
            c07x8.LLLILZ(bizMessage);
        }
    }

    @Override // X.InterfaceC1918907Wu
    public final void V1(AnchorStatusPanelMessage panelData) {
        C07X8 c07x8;
        Intrinsics.checkNotNullParameter(panelData, "panelData");
        LifecycleOwner lifecycleOwner = this.c;
        if ((lifecycleOwner instanceof C07X8) && (c07x8 = (C07X8) lifecycleOwner) != null) {
            c07x8.V1(panelData);
        }
    }

    public C07X4(Widget widget, Map initData) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.c = widget;
        this.d = initData;
        this.e = 2;
        this.f = "";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.g = WidgetManager.of(this, view);
        WidgetManager widgetManager = this.g;
        if (widgetManager != null) {
            widgetManager.load(this.h, this.c, false);
        }
        LifecycleOwner lifecycleOwner = this.c;
        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.tabs.IStatusPanelWidget");
        ((C07X8) lifecycleOwner).Vb(this.d);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup != null && viewGroup.getContext() != null) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            this.h = frameLayout;
            frameLayout.setClipChildren(false);
            return this.h;
        }
        return null;
    }
}
