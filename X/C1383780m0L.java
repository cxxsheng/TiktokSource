package X;

import X.C1383800m0N;
import X.C1383840m0R;
import X.C428370GkC;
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
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383780m0L extends C1383790m0M<User> {
    public final View a;
    public final View b;
    public final SmartImageView c;
    public final TextView d;
    public User e;
    public User f;
    public final /* synthetic */ C1383800m0N g;

    @Override // X.C1383790m0M
    public final void bind(User user, int i) throws Resources.NotFoundException {
        C2226908hE c2226908hE;
        String uid;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        final User user2 = user;
        Intrinsics.checkNotNullParameter(user2, "user");
        this.f = user2;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(UserNameUtils.LIZIZ(user2, ""));
        }
        TextView textView2 = this.d;
        GradientDrawable gradientDrawableLIZ = null;
        if (textView2 != null) {
            textView2.setBackground(null);
        }
        UrlModel avatarThumb = user2.getAvatarThumb();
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
        String uid2 = user2.getUid();
        User user3 = this.e;
        if (user3 != null) {
            uid = user3.getUid();
        } else {
            uid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(uid2, uid);
        TextView textView3 = this.d;
        Resources resources = textView3.getResources();
        if (zAreEqual) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060156);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060095);
        }
        textView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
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
        final C1383800m0N c1383800m0N = this.g;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsHorizontalAdapter$AtViewHorizontalHolder$bind$1
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view3) {
                C1383800m0N c1383800m0N2 = c1383800m0N;
                CreativeMonitorExperiment.LJFF("add_video_at", c1383800m0N2.d, new ALambdaS252S0300000_29(c1383800m0N2, user2, this, 26));
                C428370GkC.LIZ(new C1383840m0R(user2));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1383780m0L(C1383800m0N c1383800m0N, View container, C1383800m0N adapter) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.g = c1383800m0N;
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
