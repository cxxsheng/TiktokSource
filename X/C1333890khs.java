package X;

import Y.ATListenerS634S0100000_28;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0khs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333890khs implements InterfaceC1330820kcv {
    public final ViewGroup LIZ;

    @Override // X.InterfaceC1330820kcv
    public final void LIZ() {
    }

    @Override // X.InterfaceC1330820kcv
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1330820kcv
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1330820kcv
    public final void onPageSelected() {
    }

    @Override // X.InterfaceC1330820kcv
    public final void start() {
    }

    @Override // X.InterfaceC1330820kcv
    public final void stop() {
    }

    public /* synthetic */ C1333890khs(ViewGroup viewGroup) {
        this(viewGroup, Boolean.FALSE);
    }

    public C1333890khs(ViewGroup viewGroup, Boolean bool) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ = viewGroup;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            View viewLJIJI = ToolsDetailServiceImpl.LJJIJIIJI().LJIJI(viewGroup);
            if (viewLJIJI != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIJI, R.id.yy3);
            } else {
                return;
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yy3);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS634S0100000_28(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 11));
        }
    }
}
