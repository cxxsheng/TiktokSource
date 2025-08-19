package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkApplyListWidget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292620BSf extends C04YA {
    public static final /* synthetic */ int h = 0;
    public InterfaceC1250204o5<Integer> c;
    public C0BUS d;
    public LinkApplyListWidget e;
    public WidgetManager f;
    public int g = -1;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/LinkApplyContainerFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LinkApplyContainerFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            WidgetManager widgetManager = this.f;
            if (widgetManager != null) {
                widgetManager.unload(this.e);
            }
            WidgetManager widgetManager2 = this.f;
            if (widgetManager2 != null) {
                widgetManager2.contentView = null;
            }
            this.f = null;
            this.d = null;
            this.c = null;
            this.e = null;
        }
    }

    public final void uV(boolean z) {
        if (this.e == null) {
            C0BUS c0bus = this.d;
            int i = this.g;
            InterfaceC1250204o5<Integer> interfaceC1250204o5 = this.c;
            LinkApplyListWidget linkApplyListWidget = new LinkApplyListWidget();
            linkApplyListWidget.a = c0bus;
            linkApplyListWidget.d = interfaceC1250204o5;
            linkApplyListWidget.g = i;
            this.e = linkApplyListWidget;
        }
        LinkApplyListWidget linkApplyListWidget2 = this.e;
        if (linkApplyListWidget2 != null) {
            linkApplyListWidget2.E = z;
            linkApplyListWidget2.vh();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.e == null) {
            C0BUS c0bus = this.d;
            int i = this.g;
            InterfaceC1250204o5<Integer> interfaceC1250204o5 = this.c;
            LinkApplyListWidget linkApplyListWidget = new LinkApplyListWidget();
            linkApplyListWidget.a = c0bus;
            linkApplyListWidget.d = interfaceC1250204o5;
            linkApplyListWidget.g = i;
            this.e = linkApplyListWidget;
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f = WidgetManager.of((FragmentActivity) context, view);
        WidgetManager widgetManager = this.f;
        if (widgetManager != null) {
            widgetManager.load(R.id.l68, this.e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39c6, viewGroup, false);
    }
}
