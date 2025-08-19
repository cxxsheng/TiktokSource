package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Arrays;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10pE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19405310pE extends C1DXN {
    public final DmtTextView A;
    public long z;

    static {
        Intrinsics.checkNotNullExpressionValue(AppContextManager.INSTANCE.getApplicationContext().getResources().getStringArray(R.array.__res_0x7f03003a), "getStringArray(...)");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19405310pE(View view, String eventLabel, InterfaceC1477705jg clickListener) {
        super(view, eventLabel, clickListener);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_l_res_0x7f0a5fb1);
    }

    @Override // X.C1DXN
    public final void p2(Aweme aweme, int i, boolean z, String str, boolean z2, int i2) {
        long createTime;
        super.p2(aweme, i, z, str, z2, i2);
        this.A.setVisibility(8);
        long j = this.z;
        if (aweme != null) {
            createTime = aweme.getCreateTime();
        } else {
            createTime = 0;
        }
        if (j == 0 || createTime < j) {
            Calendar calendar = Calendar.getInstance();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            calendar.setTimeInMillis(timeUnit.toMillis(j));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(timeUnit.toMillis(createTime));
            Intrinsics.checkNotNull(calendar);
            Intrinsics.checkNotNull(calendar2);
            if (calendar.get(1) != calendar2.get(1) || calendar.get(2) != calendar2.get(2) || calendar.get(5) != calendar2.get(5)) {
                this.A.setVisibility(0);
                DmtTextView dmtTextView = this.A;
                String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117020);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str2 = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(calendar2.get(2)), String.valueOf(calendar2.get(5))}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                dmtTextView.setText(str2);
            }
        }
        this.o.setVisibility(8);
        this.p.setVisibility(8);
    }
}
