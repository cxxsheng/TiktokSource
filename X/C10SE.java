package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.moment.MomentTabOfflineHint;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10SE, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10SE {
    public static boolean LJFF;
    public final C10TZ LIZ;
    public boolean LIZIZ;
    public DuxPopover LIZJ;
    public View LIZLLL;
    public final C10SD LJ;

    public final C1678270tfK LIZ() {
        FragmentActivity fragmentActivityLJFF = this.LIZ.LJFF();
        if (fragmentActivityLJFF == null || !(!fragmentActivityLJFF.isDestroyed())) {
            return null;
        }
        return (C1678270tfK) ViewModelProviders.of(fragmentActivityLJFF).get(C1678270tfK.class);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.10SD] */
    public C10SE(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LJ = new Runnable() { // from class: X.10SD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity fragmentActivityLJFF = this.a.LIZ.LJFF();
                if (fragmentActivityLJFF == null) {
                    return;
                }
                C10SE.LJFF = true;
                this.a.LIZ.q.LIZIZ = true;
                DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLJFF);
                builder.setUseDefaultView(true);
                builder.setNeedArrow(true);
                builder.setBubbleText((String) MomentTabOfflineHint.LIZ.getValue());
                builder.setArrowOffset(0.0f);
                builder.showAsDropDown(true);
                builder.setOutSideTouchable(true);
                builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                final C10SE c10se = this.a;
                builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.10SF
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                    public final void clickBubble() {
                        C10SE c10se2 = c10se;
                        DuxPopover duxPopover = c10se2.LIZJ;
                        if (duxPopover != null && duxPopover.isShowing()) {
                            DuxPopover duxPopover2 = c10se2.LIZJ;
                            if (duxPopover2 != null) {
                                duxPopover2.LJFF();
                            }
                            c10se2.LIZJ = null;
                        }
                    }
                });
                final C10SE c10se2 = this.a;
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10SG
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        c10se2.LIZ.q.LIZIZ = false;
                    }
                });
                DuxPopover duxPopoverBuild = builder.build();
                C10SE c10se3 = this.a;
                c10se3.LIZJ = duxPopoverBuild;
                View view = c10se3.LIZLLL;
                if (view != null) {
                    PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, view, 80, true, 0.0f, 0, PandaViewUtils.LJIIL(9.0f), false);
                }
                C1678270tfK c1678270tfKLIZ = this.a.LIZ();
                if (c1678270tfKLIZ != null && c1678270tfKLIZ.Yk1()) {
                    C430801fD.LIZ().storeInt("count", C430801fD.LIZ().getInt("count", 0) + 1);
                    c1678270tfKLIZ.b.setValue(Boolean.valueOf(c1678270tfKLIZ.Yk1()));
                }
            }
        };
    }
}
