package X;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.im.rips.slot.SlotView;
import com.ss.android.ugc.aweme.rips.RipsUI;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0um9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720940um9 implements InterfaceC2277001Dxf {
    public final RipsUI<?, ?> LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC2277001Dxf
    public final void LIZIZ(RipsUI<?, ?> ripsUI) {
        Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
        C19527011Ld c19527011LdLJ = ripsUI.getRipsContext().LJ();
        String strValueOf = String.valueOf(Reflection.getOrCreateKotlinClass(ripsUI.getClass()).getSimpleName());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (ripsUI.needDoFirstFrameOpt()) {
            ripsUI.onViewCreatedOpt(ripsUI.getMyView());
        } else {
            ripsUI.onViewCreated(ripsUI.getMyView());
        }
        c19527011LdLJ.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime, "rips_ui_on_view_created_duration_detail", strValueOf);
    }

    public C1720940um9(RipsUI<?, ?> parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC2277001Dxf
    public final void LIZ(View target, RipsUI<?, ?> ripsUI) {
        ViewGroup viewGroup;
        int i;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getMyView(), this.LIZIZ);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            target.setId(this.LIZIZ);
            SceneContextHookUtil.setViewInvokePoint(target, "com.ss.android.ugc.aweme.im.rips.slot.ViewIdInstaller.installView()");
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                int iIndexOfChild = viewGroup.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams != null) {
                    viewGroup.addView(target, iIndexOfChild, layoutParams);
                } else {
                    viewGroup.addView(target, iIndexOfChild);
                }
                if (viewGroup instanceof SlotView) {
                    SlotView slotView = (SlotView) viewGroup;
                    if (target.getId() == slotView.getShowViewId()) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    target.setVisibility(i);
                    slotView.LIZ();
                }
            }
            ripsUI.setRootView(this.LIZ.getRootView());
            ripsUI.setMyView(target);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ripsUI's stub view is null, it's ");
        sb.append(ripsUI);
        sb.append(", id = ");
        sb.append(this.LIZIZ);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
