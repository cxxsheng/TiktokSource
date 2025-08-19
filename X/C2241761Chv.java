package X;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Chv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241761Chv implements InterfaceC2241831Ci2 {
    public final View LIZ;
    public final InterfaceC2241791Chy LIZIZ;
    public final AppCompatImageView LIZJ;
    public final DuxTextView LIZLLL;

    @Override // X.InterfaceC2241831Ci2
    public final void onHide() {
    }

    @Override // X.InterfaceC2241831Ci2
    public final View getContentView() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2241831Ci2
    public final void onShow() {
        C2241681Chn.LIZ.storeLong(C2241681Chn.LIZ(), System.currentTimeMillis());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("do_not_disturb_banner", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.diyview.floter.MuteNotifyFloater", "com.ss.android.ugc.aweme.socialnotice.view.diyview.floter.MuteNotifyFloater", "onShow", "()V", "0");
    }

    public C2241761Chv(View contentView, C2241781Chx host) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = contentView;
        this.LIZIZ = host;
        this.LIZJ = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.dx1);
        this.LIZLLL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.rvs);
    }
}
