package X;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307150k0k extends AbstractC1306360jzT {
    public final View d;
    public final SmartImageView e;
    public final TextView f;
    public final TextView g;
    public final LinearLayout h;
    public final LinearLayout i;
    public final View j;
    public C1307230k0s k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Channel f3145m;

    public final Map<String, String> h2() {
        String strLJII;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1307230k0s c1307230k0s = this.k;
        String strLJI = null;
        if (c1307230k0s != null) {
            strLJII = c1307230k0s.LJII();
        } else {
            strLJII = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", strLJII);
        C1307230k0s c1307230k0s2 = this.k;
        if (c1307230k0s2 != null) {
            strLJI = c1307230k0s2.LJI();
        }
        eventMapBuilderNewBuilder.appendParam("album_title", strLJI);
        eventMapBuilderNewBuilder.appendParam("show_type", "explore_recom_card");
        eventMapBuilderNewBuilder.appendParam("rank", this.l);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // X.AbstractC1306360jzT
    public final void LJJIL() {
        Integer numLIZJ;
        String strLIZLLL;
        String channelId;
        String channelName;
        Integer numLIZJ2;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        c1298460jmj.onEvent("teen_explore_recom_card_show", i2());
        C1307230k0s c1307230k0s = this.k;
        if (c1307230k0s != null && (numLIZJ2 = c1307230k0s.LIZJ()) != null && numLIZJ2.intValue() == 1) {
            c1298460jmj.onEvent("teen_album_show", h2());
            return;
        }
        C1307230k0s c1307230k0s2 = this.k;
        if (c1307230k0s2 == null || (numLIZJ = c1307230k0s2.LIZJ()) == null || numLIZJ.intValue() != 4) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1307230k0s c1307230k0s3 = this.k;
        String strLJI = null;
        if (c1307230k0s3 != null) {
            strLIZLLL = c1307230k0s3.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_index_id", strLIZLLL);
        C1307230k0s c1307230k0s4 = this.k;
        if (c1307230k0s4 != null) {
            strLJI = c1307230k0s4.LJI();
        }
        eventMapBuilderNewBuilder.appendParam("album_index_name", strLJI);
        Channel channel = this.f3145m;
        String str = "";
        if (channel == null || (channelId = channel.getChannelId()) == null) {
            channelId = "";
        }
        eventMapBuilderNewBuilder.appendParam("channel_id", channelId);
        Channel channel2 = this.f3145m;
        if (channel2 != null && (channelName = channel2.getChannelName()) != null) {
            str = channelName;
        }
        eventMapBuilderNewBuilder.appendParam("channel_title", str);
        eventMapBuilderNewBuilder.appendParam("show_type", "explore_recom_card");
        eventMapBuilderNewBuilder.appendParam("rank", this.l);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_album_index_show", mapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> i2() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            X.0k0s r0 = r6.k
            r4 = 0
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.LIZLLL()
        Ld:
            java.lang.String r0 = "explore_recom_card_id"
            r2.appendParam(r0, r1)
            X.0k0s r0 = r6.k
            if (r0 == 0) goto L99
            java.lang.Integer r5 = r0.LIZJ()
        L1a:
            java.lang.String r3 = ""
            if (r5 == 0) goto L97
            int r1 = r5.intValue()
            r0 = 1
            if (r1 != r0) goto L79
            java.lang.String r1 = "album"
        L27:
            java.lang.String r0 = "target_type"
            r2.appendParam(r0, r1)
            X.0k0s r0 = r6.k
            if (r0 == 0) goto L77
            java.lang.String r1 = r0.LJII()
        L34:
            java.lang.String r0 = "target_id"
            r2.appendParam(r0, r1)
            X.0k0s r0 = r6.k
            if (r0 == 0) goto L41
            java.lang.String r4 = r0.LJI()
        L41:
            java.lang.String r0 = "target_title"
            r2.appendParam(r0, r4)
            com.ss.android.ugc.aweme.teen.discovery.model.Channel r0 = r6.f3145m
            if (r0 == 0) goto L50
            java.lang.String r1 = r0.getChannelId()
            if (r1 != 0) goto L51
        L50:
            r1 = r3
        L51:
            java.lang.String r0 = "channel_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.teen.discovery.model.Channel r0 = r6.f3145m
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.getChannelName()
            if (r0 == 0) goto L61
            r3 = r0
        L61:
            java.lang.String r0 = "channel_title"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "rank"
            int r0 = r6.l
            r2.appendParam(r1, r0)
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L77:
            r1 = r4
            goto L34
        L79:
            int r1 = r5.intValue()
            r0 = 3
            if (r1 != r0) goto L83
            java.lang.String r1 = "channel"
            goto L27
        L83:
            int r1 = r5.intValue()
            r0 = 4
            if (r1 != r0) goto L8d
            java.lang.String r1 = "album_index"
            goto L27
        L8d:
            int r1 = r5.intValue()
            r0 = 2
            if (r1 != r0) goto L97
            java.lang.String r1 = "H5"
            goto L27
        L97:
            r1 = r3
            goto L27
        L99:
            r5 = r4
            goto L1a
        L9b:
            r1 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1307150k0k.i2():java.util.Map");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307150k0k(View view, InterfaceC1306350jzS context) {
        Object serializable;
        Fragment fragment;
        Bundle arguments;
        super(view, context);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c4i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0pm_res_0x7f0aadda);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qm_res_0x7f0aae02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0sv_res_0x7f0aae6e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cug);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c4b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.l = -1;
        Object obj = this.a;
        if ((obj instanceof Fragment) && (fragment = (Fragment) obj) != null && (arguments = fragment.getArguments()) != null) {
            serializable = arguments.getSerializable("channel");
        } else {
            serializable = null;
        }
        this.f3145m = serializable instanceof Channel ? (Channel) serializable : null;
    }
}
