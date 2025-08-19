package X;

import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19295210Tz implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ C10U1 b;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        String str;
        FragmentActivity fragmentActivityLJFF = this.b.LIZ.LJFF();
        if (fragmentActivityLJFF == null) {
            return;
        }
        C10U1 c10u1 = this.b;
        if (c10u1.LIZ.a) {
            c10u1.LIZIZ.storeInt(C08RA.LIZ("show_my_personal_search_bubble_guide"), 1);
        } else {
            c10u1.LIZIZ.storeInt(C08RA.LIZ("show_others_personal_search_bubble_guide"), 1);
        }
        C10U1 c10u12 = this.b;
        c10u12.LIZJ = false;
        c10u12.LIZ(true);
        C10U1 c10u13 = this.b;
        C1668590tPi c1668590tPi = new C1668590tPi(fragmentActivityLJFF);
        if (this.b.LIZ.a) {
            i = R.string.__res_0x7f117944;
        } else {
            i = R.string.__res_0x7f1179dd;
        }
        c1668590tPi.LJIIJJI = i;
        c1668590tPi.LJII = 5000L;
        c1668590tPi.LJIJI = false;
        c1668590tPi.LJJIFFI = UIUtils.dip2Px(fragmentActivityLJFF, 8.0f);
        c1668590tPi.LJI = (int) (-UIUtils.dip2Px(fragmentActivityLJFF, 4.0f));
        c1668590tPi.LJ = false;
        c10u13.LIZLLL = new C10XR(c1668590tPi);
        Intrinsics.checkNotNull(this.b.LIZLLL);
        float fLJ = r0.LJ() - UIUtils.dip2Px(fragmentActivityLJFF, 64.0f);
        int i2 = (int) (-UIUtils.dip2Px(fragmentActivityLJFF, 79.0f));
        C10U1 c10u14 = this.b;
        c10u14.LIZ.q.LIZIZ = true;
        C10XR c10xr = c10u14.LIZLLL;
        if (c10xr != null) {
            c10xr.LJIIL(c10u14.LIZIZ(), 80, fLJ, i2);
        }
        final C10U1 c10u15 = this.b;
        C10XR c10xr2 = c10u15.LIZLLL;
        if (c10xr2 != null) {
            c10xr2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.10U4
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    c10u15.LIZ.q.LIZIZ = false;
                }
            });
        }
        C10U1 c10u16 = this.b;
        boolean z = this.a;
        c10u16.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        if (z) {
            str = "top";
        } else {
            str = "pull";
        }
        eventMapBuilderNewBuilder.appendParam("position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_search_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.bubble.SearchBubbleManager", "com.ss.android.ugc.aweme.profile.panda.bubble.SearchBubbleManager", "mobSearchGuildShow", "(Z)V", "0");
    }

    public RunnableC19295210Tz(C10U1 c10u1) {
        this.b = c10u1;
    }
}
