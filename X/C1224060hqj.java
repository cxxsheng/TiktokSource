package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224060hqj {
    public final Activity LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final long LIZLLL;
    public final RunnableC1223960hqZ LJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hqZ] */
    public C1224060hqj(FragmentActivity activity, View anchorView, DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.LIZ = activity;
        this.LIZIZ = anchorView;
        this.LIZJ = dmtTextView;
        this.LIZLLL = 5800L;
        this.LJ = new Runnable() { // from class: X.0hqZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxPopover.Builder builder = new DuxPopover.Builder(this.a.LIZ);
                builder.setUseDefaultView(true);
                builder.setNeedArrow(true);
                builder.setBubbleText("对准商品，点击这里拍照");
                builder.setBgColor(2130706432);
                final C1224060hqj c1224060hqj = this.a;
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0hqy
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        View view = c1224060hqj.LIZJ;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                    }
                });
                final C1224060hqj c1224060hqj2 = this.a;
                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0hqz
                    @Override // X.InterfaceC1036180cxh
                    public final void bubbleShow() {
                        View view = c1224060hqj2.LIZJ;
                        if (view != null) {
                            view.setVisibility(4);
                        }
                    }
                };
                builder.getClass();
                builder.LJIJJLI = interfaceC1036180cxh;
                builder.build().show(this.a.LIZIZ, 48, true);
                C03XP.LIZIZ(C03XP.LIZ() + 1);
            }
        };
    }
}
