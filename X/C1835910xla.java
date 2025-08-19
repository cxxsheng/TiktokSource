package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.components.common.ViewComponent;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835910xla extends ViewComponent<ImTextTitleBar> {
    public final ImTextTitleBar i;
    public final C06SA j;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.ViewComponent, com.ss.android.ugc.aweme.im.sdk.components.common.VisibleComponent, X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC2386981IPl
    public final int getVisibility() {
        ImTextTitleBar imTextTitleBarLJIJI = LJIJI();
        if (imTextTitleBarLJIJI != null) {
            return imTextTitleBarLJIJI.getVisibility();
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        View leftView = this.i.getLeftView();
        if (leftView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(leftView, new ACListenerS41S0100000_3(this, 354));
        }
        ViewGroup rightView = this.i.getRightView();
        if (rightView != null) {
            rightView.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1835910xla(ImTextTitleBar titleBar, C06SA c06sa) {
        super(titleBar);
        Intrinsics.checkNotNullParameter(titleBar, "titleBar");
        this.i = titleBar;
        this.j = c06sa;
    }
}
