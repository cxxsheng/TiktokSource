package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1766606pB extends C04YA implements C06FB {
    public static final /* synthetic */ int g = 0;
    public final RecyclableWidgetManager c;
    public final Class<? extends Widget> d;
    public Widget e;
    public ViewGroup f;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/vscore_impl/component/tabs/LiveTabWidgetFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveTabWidgetFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
    }

    @Override // X.C06FB
    public final void pq() throws IllegalAccessException, InstantiationException {
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            uV(viewGroup);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Widget widget = this.e;
        if (widget != null) {
            this.c.unload(widget);
        }
    }

    @Override // X.C06FB
    public final void Dd() {
        C06FB c06fb;
        LifecycleOwner lifecycleOwner = this.e;
        if ((lifecycleOwner instanceof C06FB) && (c06fb = (C06FB) lifecycleOwner) != null) {
            c06fb.Dd();
        }
        Widget widget = this.e;
        if (widget != null) {
            this.c.unload(widget);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    public final void uV(ViewGroup viewGroup) throws IllegalAccessException, InstantiationException {
        if (LiveRecyclableWidget.class.isAssignableFrom(this.d)) {
            RecyclableWidgetManager recyclableWidgetManager = this.c;
            Class<? extends Widget> cls = this.d;
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget>");
            this.e = recyclableWidgetManager.xV(viewGroup, cls, false, null);
            return;
        }
        Widget widgetNewInstance = this.d.newInstance();
        this.e = widgetNewInstance;
        this.c.load(viewGroup, widgetNewInstance, false);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    public C1766606pB(RecyclableWidgetManager widgetManager, Class<? extends Widget> widgetClass) {
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
        this.c = widgetManager;
        this.d = widgetClass;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup != null && viewGroup.getContext() != null) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            this.f = frameLayout;
            frameLayout.setClipChildren(false);
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                uV(viewGroup2);
            }
            return this.f;
        }
        return null;
    }
}
