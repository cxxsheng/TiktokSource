package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.widgets.RadioSettingGroup;
import defpackage.v2;

/* renamed from: X.0Whg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834490Whg extends C837360WmJ {
    public TextView E;
    public TextView F;
    public View G;
    public ImageView H;
    public InterfaceC834510Whi I;

    /* renamed from: J, reason: collision with root package name */
    public RadioSettingGroup f2377J;

    public void setOnSettingItemClickListener(InterfaceC834510Whi interfaceC834510Whi) {
        this.I = interfaceC834510Whi;
    }

    public void setStartSubTextColor(int i) {
        TextView textView = this.F;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setStartText(String str) {
        this.E.setText(str);
    }

    public void setStartTextColor(int i) {
        TextView textView = this.E;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public void setStartSubText(String str) {
        TextView textView = this.F;
        if (textView != null) {
            textView.setVisibility(0);
            this.F.setText(str);
        }
    }

    public void setSelfChecked(boolean z) {
        this.H.setSelected(z);
        if (z) {
            this.H.setImageDrawable(C817760Vvn.LIZLLL(R.drawable.__res_0x7f081656));
        } else {
            this.H.setImageDrawable(null);
        }
    }

    @Override // X.C837360WmJ, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.RadioSettingItem", "com_ss_android_ugc_aweme_compliance_protection_widgets_RadioSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setChecked(boolean z) {
        if (this.H.isSelected()) {
            return;
        }
        if (this.f2377J == null && (getParent() instanceof RadioSettingGroup)) {
            this.f2377J = (RadioSettingGroup) getParent();
        }
        if (this.f2377J != null) {
            for (int i = 0; i < this.f2377J.getChildCount(); i++) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.f2377J, i) instanceof C834490Whg) {
                    C834490Whg c834490Whg = (C834490Whg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.f2377J, i);
                    if (equals(c834490Whg)) {
                        c834490Whg.setSelfChecked(z);
                    } else {
                        c834490Whg.setSelfChecked(!z);
                    }
                }
            }
            return;
        }
        setSelfChecked(z);
    }

    public C834490Whg(Context context) {
        super(context);
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d0a75, this);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.root_layout);
        this.E = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_left_text);
        this.H = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.oo7);
        this.F = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_left_sub_text);
        if (this.f2377J == null && (getParent() instanceof RadioSettingGroup)) {
            this.f2377J = (RadioSettingGroup) getParent();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040592, R.attr.__res_0x7f040593, R.attr.__res_0x7f040648, R.attr.__res_0x7f040773, R.attr.__res_0x7f040822, R.attr.__res_0x7f04082c, R.attr.__res_0x7f040968, R.attr.__res_0x7f040b01, R.attr.__res_0x7f040b0a, R.attr.__res_0x7f040cf6, R.attr.__res_0x7f040cf9, R.attr.__res_0x7f040cfb, R.attr.__res_0x7f040d1f, R.attr.__res_0x7f040d20, R.attr.__res_0x7f040d81, R.attr.__res_0x7f040da4});
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 11) {
                this.E.setText(typedArrayObtainStyledAttributes.getString(index));
            } else if (index == 15) {
                this.E.setTextSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) TypedValue.applyDimension(2, 15.0f, getResources().getDisplayMetrics())));
            } else if (index == 14) {
                this.E.setTextColor(typedArrayObtainStyledAttributes.getColor(index, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.G, new ACListenerS57S0100000_20(this, 76));
    }
}
