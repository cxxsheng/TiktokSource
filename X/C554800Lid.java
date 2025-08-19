package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554800Lid extends RecyclerView.ViewHolder {
    public final TextView a;
    public final int b;

    public final int h2(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.ada.vie.sea417", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C554800Lid(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rum);
        this.b = (int) UIUtils.dip2Px(itemView.getContext(), 0.5f);
    }
}
