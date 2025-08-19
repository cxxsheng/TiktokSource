package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.accessibility.AccessibilityArbiterKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824510xTC implements InterfaceC1826330xW8 {
    public final View LIZ;

    @Override // X.InterfaceC1826330xW8
    public final void LIZ() {
        this.LIZ.setVisibility(8);
    }

    @Override // X.InterfaceC1826330xW8
    public final void LIZIZ() {
        this.LIZ.setContentDescription("清除效果");
    }

    @Override // X.InterfaceC1826330xW8
    public final void setOnClickListener(View.OnClickListener observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, observer);
        AccessibilityArbiterKt.LIZ(this.LIZ);
    }

    public C1824510xTC(View clearView) {
        Intrinsics.checkNotNullParameter(clearView, "clearView");
        this.LIZ = clearView;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(clearView, new ViewOnTouchListenerC1302204wT(200L));
    }
}
