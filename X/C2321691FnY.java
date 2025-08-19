package X;

import Y.AConsumerS137S0100000_50;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.sdk.incentivechat.widget.RequestApi;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321691FnY {
    public final ViewGroup LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final View LIZLLL;
    public final RemoteImageView LJ;
    public final DuxTextView LJFF;

    public final void LIZIZ() {
        if (this.LIZLLL.getVisibility() == 0) {
            IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
            if (!IMIncentiveMangoControlSettings.LIZ().LJIIIZ()) {
                return;
            }
            C1866710yZG.LJFF("mango_social_incentive_bubble_click", MapsKt__MapsKt.mapOf(TuplesKt.to("activity_name", this.LIZIZ), TuplesKt.to("enter_from", this.LIZJ)));
        }
    }

    public final void LIZ(long j, Function1<? super Boolean, Unit> function1) {
        Integer numValueOf;
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        if (!IMIncentiveMangoControlSettings.LIZ().LJIIIZ()) {
            return;
        }
        C2321681FnX c2321681FnX = new C2321681FnX(this.LIZLLL, this.LJ, this.LJFF, this.LIZIZ, this.LIZJ, function1);
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(j));
        c2321681FnX.LIZ.addOnAttachStateChangeListener(c2321681FnX.LJII);
        RequestApi.LIZ.getClass();
        RequestApi value = RequestApi.Companion.LIZIZ.getValue();
        if (conversationLJI != null) {
            numValueOf = Integer.valueOf(conversationLJI.getConversationType());
        } else {
            numValueOf = null;
        }
        c2321681FnX.LJI.add(value.getBannerInfo(j, numValueOf, c2321681FnX.LJ, c2321681FnX.LIZLLL, 1).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(c2321681FnX, 157), 38), new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(c2321681FnX, 158), 38)));
    }

    public C2321691FnY(ViewGroup container, String activityName, String enterFrom) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = container;
        this.LIZIZ = activityName;
        this.LIZJ = enterFrom;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d18cd, container, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(8);
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
