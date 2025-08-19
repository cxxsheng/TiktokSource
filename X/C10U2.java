package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10U2, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10U2 {
    public final C10TZ LIZ;
    public DuxPopover LIZIZ;
    public String LIZJ;
    public IProfileCardEntryView LIZLLL;
    public CardEntriesScrollView LJ;
    public Runnable LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public final C10U0 LJIIJJI;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.10U0] */
    public C10U2(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
        this.LJIIJJI = new Runnable() { // from class: X.10U0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity fragmentActivityLJFF;
                View view;
                DuxPopover duxPopover = this.a.LIZIZ;
                if ((duxPopover != null && duxPopover.isShowing() && this.a.LIZ.q.LIZLLL()) || (fragmentActivityLJFF = this.a.LIZ.LJFF()) == null) {
                    return;
                }
                C10U2 c10u2 = this.a;
                if (c10u2.LIZJ != null) {
                    DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLJFF);
                    String str = this.a.LIZJ;
                    Intrinsics.checkNotNull(str);
                    builder.setBubbleText(str);
                    builder.setBgColor(-449234108);
                    builder.setTextSize(12.0f);
                    builder.getClass();
                    builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJFF, R.color.ConstTextInverse);
                    builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                    final C10U2 c10u22 = this.a;
                    builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10U3
                        @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                        public final void bubbleDismiss() {
                            C10U2 c10u23 = c10u22;
                            c10u23.LIZIZ = null;
                            c10u23.LIZ.q.LIZIZ = false;
                        }
                    });
                    final C10U2 c10u23 = this.a;
                    InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.10UD
                        @Override // X.InterfaceC1036180cxh
                        public final void bubbleShow() {
                            Runnable runnable = c10u23.LJFF;
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                    };
                    builder.getClass();
                    builder.LJIJJLI = interfaceC1036180cxh;
                    c10u2.LIZIZ = builder.build();
                }
                this.a.getClass();
                C10U2 c10u24 = this.a;
                final DuxPopover duxPopover2 = c10u24.LIZIZ;
                Object obj = c10u24.LIZLLL;
                final SmartImageView iconView = null;
                if (obj instanceof AbstractC19412610qP) {
                    view = (View) obj;
                    AbstractC19412610qP abstractC19412610qP = (AbstractC19412610qP) obj;
                    if (abstractC19412610qP != null) {
                        iconView = abstractC19412610qP.getIconView();
                    }
                } else {
                    view = null;
                }
                C10U2 c10u25 = this.a;
                CardEntriesScrollView cardEntriesScrollView = c10u25.LJ;
                if (duxPopover2 != null && view != null && cardEntriesScrollView != null && iconView != null) {
                    c10u25.LIZ.q.LIZIZ = true;
                    C1222390ho2.LIZ(view, cardEntriesScrollView, true, new int[]{0, 0}, new Runnable() { // from class: X.0cxY
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxPopover duxPopover3 = duxPopover2;
                            duxPopover3.LJIILLIIL = true;
                            C1222390ho2.LIZJ(duxPopover3, iconView, UnitUtils.px2dp(duxPopover3.getBubbledWidth()));
                        }
                    });
                }
            }
        };
    }
}
