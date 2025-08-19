package X;

import Y.ARunnableS361S0100000_25;
import android.content.Intent;
import android.view.View;
import cn.everphohto.template_base.process.clip.CutClipActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ewm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractViewOnClickListenerC1112490ewm implements View.OnClickListener {
    public final long a = 600;
    public boolean b = true;
    public final ARunnableS361S0100000_25 c = new ARunnableS361S0100000_25(this, 23);

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.b) {
            this.b = false;
            TimonTransmit.android_view_View_postDelayed(v, this.c, this.a);
            C1112480ewl c1112480ewl = (C1112480ewl) this;
            CutClipActivity cutClipActivity = c1112480ewl.d;
            AbstractBinderC1112620ewz abstractBinderC1112620ewz = cutClipActivity.f5114m;
            if (abstractBinderC1112620ewz != null) {
                abstractBinderC1112620ewz.report(1017, String.valueOf(cutClipActivity.n), null, null, null, null, null);
            }
            CutClipActivity cutClipActivity2 = c1112480ewl.d;
            cutClipActivity2.getClass();
            Intent intent = new Intent("com.ss.android.ugc.cut_ui.process.PICKER");
            intent.setPackage(cutClipActivity2.getPackageName());
            intent.putExtras(cutClipActivity2.getIntent());
            intent.putExtra("picker_mode", "SINGLE");
            intent.putExtra("mv_click_start_time", System.currentTimeMillis());
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(cutClipActivity2, intent, 1000);
        }
    }
}
