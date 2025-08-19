package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383810m0O extends C1383790m0M<User> {
    public final View a;
    public final View b;
    public final SmartImageView c;
    public final TextView d;
    public User e;
    public User f;
    public SugMonitorBean g;
    public final /* synthetic */ C1383820m0P h;

    public final void i2(final User user) {
        C2226908hE c2226908hE;
        String uid;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        this.f = user;
        this.d.setText(UserNameUtils.LIZIZ(user, ""));
        GradientDrawable gradientDrawableLIZ = null;
        this.d.setBackground(null);
        UrlModel avatarThumb = user.getAvatarThumb();
        if (avatarThumb == null) {
            c2226908hE = null;
        } else {
            c2226908hE = new C2226908hE(avatarThumb.getUri(), avatarThumb.getUrlList());
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builder.build());
        lightenImageRequestBuilderLoad.into(this.c);
        lightenImageRequestBuilderLoad.display();
        String uid2 = user.getUid();
        User user2 = this.e;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(uid2, uid);
        TextView textView = this.d;
        Resources resources = textView.getResources();
        if (zAreEqual) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060156);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060095);
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        View view = this.b;
        if (zAreEqual) {
            C0QZ3 c0qz3 = new C0QZ3();
            c0qz3.LIZLLL(1);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getResources(), R.color.__res_0x7f060156);
            Context context = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, (int) UIUtils.dip2Px(context, 2.0f));
            c0qz3.LIZIZ(0);
            gradientDrawableLIZ = c0qz3.LIZ();
        }
        view.setBackground(gradientDrawableLIZ);
        View view2 = this.a;
        final C1383820m0P c1383820m0P = this.h;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0m0Q
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                C1383810m0O c1383810m0O = this;
                User user3 = user;
                c1383810m0O.getClass();
                CreativeMonitorExperiment.LJII("add_video_at", new ALambdaS252S0300000_29(c1383810m0O.h, user3, c1383810m0O, 27));
                SugMonitorBean sugMonitorBean = this.g;
                if (sugMonitorBean != null) {
                    CreativeMonitorExperiment.LJII("trending_words_click", new ALambdaS908S0100000_24(sugMonitorBean, 652));
                }
                C1383820m0P c1383820m0P2 = c1383820m0P;
                c1383820m0P2.getClass();
                c1383820m0P2.f = String.valueOf(System.currentTimeMillis());
                C428370GkC.LIZ(new C1383840m0R(user));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383810m0O(C1383820m0P c1383820m0P, View container, C1383820m0P adapter) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.h = c1383820m0P;
        this.a = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.mkx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.mky);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._1pq_res_0x7f0ab43b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
