package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLampStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337780D5x extends FrameLayout {
    public final RoundedLinearLayout a;
    public final ECDraweeView b;
    public final TextView c;
    public final TextView d;

    public final RoundedLinearLayout getBuyAndCommentContainer() {
        return this.a;
    }

    public final TextView getBuyOrCommentArea() {
        return this.d;
    }

    public final ECDraweeView getUserAvatarImage() {
        return this.b;
    }

    public final TextView getUserNameArea() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.LampItemView", "com_bytedance_android_shopping_feed_view_LampItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionLampStruct lamp) {
        Intrinsics.checkNotNullParameter(lamp, "lamp");
        ECFrescoHelper.bindImage(this.b, lamp.getUserAvatar());
        String userName = lamp.getUserName();
        if (userName != null) {
            if (userName.length() > 7) {
                TextView textView = this.c;
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = userName.substring(0, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                textView.setText(StringBuilderCache.release(sb));
            } else {
                this.c.setText(userName);
            }
        }
        this.d.setText(lamp.getLampMessage());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C337780D5x(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d34ed, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d34ed, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cvk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RoundedLinearLayout roundedLinearLayout = (RoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = roundedLinearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3z4_res_0x7f0ac279);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ECDraweeView eCDraweeView = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = eCDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32k_res_0x7f0ac2dd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cvr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = textView2;
        ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = C357840Dtj.LIZIZ(22);
        marginLayoutParams.height = C357840Dtj.LIZIZ(22);
        marginLayoutParams.setMargins(C357840Dtj.LIZIZ(2), C357840Dtj.LIZIZ(2), C357840Dtj.LIZIZ(2), C357840Dtj.LIZIZ(2));
        C0DU9.LJI(13, textView);
        C0DU9.LJI(13, textView2);
        roundedLinearLayout.setRadius(C357840Dtj.LIZIZ(24));
    }
}
