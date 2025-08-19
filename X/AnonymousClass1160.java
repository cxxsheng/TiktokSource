package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS493S0200000_20;

/* renamed from: X.1160, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1160 extends LinearLayout {
    public final Context a;
    public ImageView b;
    public DmtTextView c;
    public DmtTextView d;
    public View e;
    public TextView f;

    public final DmtTextView getDouyinSlogan() {
        return this.d;
    }

    public final ImageView getQrCode() {
        return this.b;
    }

    public final View getTopRight() {
        return this.e;
    }

    public final TextView getTvDouyinID() {
        return this.f;
    }

    public final DmtTextView getTvNickName() {
        return this.c;
    }

    public AnonymousClass1160(Context context) {
        super(context, null, 0);
        this.a = context;
    }

    public final void setQRCodeBackground(String str) {
        LIZIZ(this.b, str, 128.0f);
        LIZIZ(this.e, str, 30.0f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.userqr.ui.QRCodeCardViewV3", "com_ss_android_ugc_aweme_qrcode_userqr_ui_QRCodeCardViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i) {
        boolean z;
        DmtTextView dmtTextView;
        boolean z2 = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i, this, true);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.neh);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2r__res_0x7f0abaea);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4s__res_0x7f0ac7b2);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16j_res_0x7f0ab6de);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gcz);
        Integer douyinSloganResId = C769702sm.LIZIZ.getDouyinSloganResId();
        if (douyinSloganResId != null) {
            int iIntValue = douyinSloganResId.intValue();
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(iIntValue);
            }
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && iAccountUserServiceUserService.getCurUser() != null && (dmtTextView = this.c) != null) {
            dmtTextView.setText(AccountProxyService.userService().getCurUser().getNickname());
        }
        TextView textView = this.f;
        User curUser = AccountProxyService.userService().getCurUser();
        String strLIZLLL = C10W6.LIZLLL(curUser);
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindDouyinId ");
        sb.append(strLIZLLL);
        C19404610p7.LIZ(StringBuilderCache.release(sb));
        if (strLIZLLL.length() != 0 && curUser != null && textView != null) {
            textView.setVisibility(0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1141670fhq.LIZ.LJIIIZ());
            sb2.append(": ");
            sb2.append(strLIZLLL);
            textView.setText(StringBuilderCache.release(sb2));
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS493S0200000_20(this, curUser, 80));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("preview bindDouyinId failed, user_null:");
        if (curUser == null) {
            z = true;
        } else {
            z = false;
        }
        sb3.append(z);
        sb3.append(", tv_null:");
        if (textView != null) {
            z2 = false;
        }
        sb3.append(z2);
        C19404610p7.LIZ(StringBuilderCache.release(sb3));
    }

    public final void LIZIZ(View view, String str, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(this.a, f));
        if (TextUtils.isEmpty(str)) {
            gradientDrawable.setColor(-1);
        } else {
            gradientDrawable.setColor(C019X.LIZ(0, str));
        }
        if (view != null) {
            view.setBackgroundDrawable(gradientDrawable);
        }
    }
}
