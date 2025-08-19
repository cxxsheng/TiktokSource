package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0kfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332250kfE {
    public final View LIZ;
    public final TextView LIZIZ;
    public Aweme LIZJ;

    public C1332250kfE(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b8_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ono);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String aid;
        long diggCount;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13 && (event.LIZIZ instanceof String)) {
            Aweme aweme = this.LIZJ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, event.LIZIZ)) {
                TextView textView = this.LIZIZ;
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                    diggCount = statistics.getDiggCount();
                } else {
                    diggCount = 0;
                }
                textView.setText(C1HGN.LIZ(diggCount));
            }
        }
    }
}
