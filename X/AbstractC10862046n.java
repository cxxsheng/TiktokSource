package X;

import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.046n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC10862046n extends RelativeLayout {
    public String a;
    public View b;
    public RelativeLayout c;
    public FrameLayout d;
    public ViewGroup e;
    public FrameLayout f;
    public TextView g;
    public TextView h;
    public View i;
    public ImageView j;
    public InterfaceC10863046o k;
    public int l;

    public void LIZ(Context context, AttributeSet attributeSet) {
    }

    public abstract int getRightLayoutId();

    public TextView getTxtRight() {
        return null;
    }

    public FrameLayout getDecorLayout() {
        return this.f;
    }

    public void setRightTxt(String str) {
        this.a = str;
    }

    public void setStartText(String str) {
        this.g.setText(str);
    }

    public void setOnSettingItemClickListener(InterfaceC10863046o interfaceC10863046o) {
        this.k = interfaceC10863046o;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS65S0100000_28(this, 97));
    }

    public void setRightLayoutVisibility(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.right_layout).setVisibility(i);
    }

    public void setSubText(String str) {
        this.h.setVisibility(0);
        this.h.setText(str);
    }

    public void setStartIcon(int i) {
        if (getContext() != null && getContext().getResources() != null) {
            this.j.setImageResource(i);
        }
    }

    public void setStartTextColor(int i) {
        if (getContext() != null) {
            this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        }
    }

    public void setSubTextColor(int i) {
        if (getContext() != null) {
            this.h.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.set.SettingItemBase", "com_bytedance_ies_dmt_ui_widget_setting_SettingItemBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZIZ(Context context) throws Throwable {
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d4405, this);
        this.b = viewInflate;
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.root_layout);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.tv_left_text);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.tv_left_sub_text);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.wd2);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.i07);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.iv_left_icon);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.underline);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r5__res_0x7f0a77b1);
        int rightLayoutId = getRightLayoutId();
        if (rightLayoutId != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), rightLayoutId, this.d, true);
        }
    }

    public AbstractC10862046n(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC10862046n(Context context, AttributeSet attributeSet, int i) throws Throwable {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        super(context, attributeSet, i);
        LIZIZ(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040592, R.attr.__res_0x7f040593, R.attr.__res_0x7f040648, R.attr.__res_0x7f040773, R.attr.__res_0x7f040822, R.attr.__res_0x7f04082c, R.attr.__res_0x7f040968, R.attr.__res_0x7f040b01, R.attr.__res_0x7f040b0a, R.attr.__res_0x7f040cf6, R.attr.__res_0x7f040cf9, R.attr.__res_0x7f040cfb, R.attr.__res_0x7f040d1f, R.attr.__res_0x7f040d20, R.attr.__res_0x7f040d81, R.attr.__res_0x7f040da4});
        this.c.setBackground(C1030090cns.LIZ(context));
        this.g.setText(typedArrayObtainStyledAttributes.getString(11));
        TextView textView = this.g;
        if (C1485705ky.LIZIZ(context)) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
        }
        textView.setTextColor(typedArrayObtainStyledAttributes.getColor(14, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        String string = typedArrayObtainStyledAttributes.getString(10);
        if (!TextUtils.isEmpty(string)) {
            this.h.setText(string);
            this.g.setMaxLines(1);
            this.c.getLayoutParams().height = (int) UIUtils.dip2Px(getContext(), 70.0f);
        } else {
            this.h.setVisibility(8);
        }
        if (C1485705ky.LIZIZ(context)) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        }
        int color = typedArrayObtainStyledAttributes.getColor(12, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        this.l = color;
        this.h.setTextColor(color);
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.j.setImageResource(typedArrayObtainStyledAttributes.getResourceId(9, -1));
        } else {
            this.j.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.e.getLayoutParams()).setMarginStart((int) UIUtils.dip2Px(context, 16.0f));
        }
        if (!typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.i.setVisibility(8);
        }
        this.i.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
        this.a = typedArrayObtainStyledAttributes.getString(1);
        setRightLayoutVisibility(typedArrayObtainStyledAttributes.getBoolean(2, false) ? 8 : 0);
        typedArrayObtainStyledAttributes.recycle();
        LIZ(context, attributeSet);
    }
}
