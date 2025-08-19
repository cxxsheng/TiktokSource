package X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;

/* renamed from: X.16Xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20832216Xd extends LinearLayout {
    public final RemoteImageView a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final TextView g;
    public final View h;
    public final ImageView i;
    public final FrameLayout j;
    public boolean k;

    public int getLayoutID() {
        return R.layout.__res_0x7f0d1e71;
    }

    public int getPointColor() {
        return -1;
    }

    public ImageView getIconRight() {
        return this.i;
    }

    public RemoteImageView getLeftDrawableView() {
        return this.a;
    }

    public Drawable getLeftDrawable() {
        return this.a.getDrawable();
    }

    public String getTitle() {
        return this.c.getText().toString();
    }

    public void setEnable(boolean z) {
        this.k = z;
    }

    public void setDrawableLeft(int i) {
        this.a.setImageResource(i);
    }

    public void setDrawableRight(int i) {
        this.i.setImageResource(i);
    }

    public void setRightIconListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, onClickListener);
    }

    public void setSubtitle(String str) {
        this.g.setText(str);
    }

    public void setSubtitleAlpha(float f) {
        this.g.setAlpha(f);
    }

    public void setTitle(int i) {
        this.c.setText(i);
    }

    public void setTitleSpannable(SpannableString spannableString) {
        this.c.setText(spannableString);
    }

    public void setDrawableLeft(Drawable drawable) {
        this.a.setImageDrawable(drawable);
    }

    public void setDrawableRight(Drawable drawable) {
        this.i.setImageDrawable(drawable);
    }

    public final void setSubTitleTextColor(int i) {
        this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public void setSubtitle(int i) {
        this.g.setText(i);
    }

    public void setTitle(String str) {
        this.c.setText(str);
    }

    public void setLabelText(String str) {
        this.e.setText(str);
        if (!TextUtils.isEmpty(str)) {
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
    }

    public void setSingleLine(boolean z) {
        if (z) {
            this.c.setSingleLine(true);
        } else {
            this.c.setSingleLine(false);
        }
        this.c.setEllipsize(TextUtils.TruncateAt.END);
    }

    public void setSubtitleLeftMargin(double d) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.g.getLayoutParams();
        layoutParams.leftMargin = UnitUtils.dp2px(d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
        this.g.setSingleLine();
        this.g.setEllipsize(TextUtils.TruncateAt.END);
    }

    public void setSubtitleMaxWidth(int i) {
        this.g.setSingleLine();
        this.g.setEllipsize(TextUtils.TruncateAt.END);
        this.g.setMaxWidth(i);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PublishSettingItem", "com_ss_android_ugc_aweme_shortvideo_ui_PublishSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTagText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.d.setVisibility(0);
            this.d.setText(str);
            this.f.setVisibility(0);
        } else {
            this.d.setVisibility(8);
            this.f.setVisibility(8);
        }
    }

    public void setTextHighlight(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06171b);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06171f);
        }
        this.c.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.g.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20832216Xd(Context context) {
        super(context, null, 0);
        Drawable drawableMutate = null;
        this.k = true;
        this.h = LayoutInflater.from(context).inflate(getLayoutID(), this);
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.upg);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.upc);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uqd);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._14k_res_0x7f0ab68f);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uo_);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uqa);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.upe);
        this.b = imageView;
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k1j);
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_2_res_0x7f0a91a3);
        boolean z = getPointColor() == -1;
        Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f082a37);
        if (z) {
            drawableMutate = drawable;
        } else {
            int pointColor = getPointColor();
            if (drawable != null) {
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(new PorterDuffColorFilter(pointColor, PorterDuff.Mode.SRC_IN));
            }
        }
        imageView.setImageDrawable(drawableMutate);
    }
}
