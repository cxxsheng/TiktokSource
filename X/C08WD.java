package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.rebranding.NiceWidthTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.08WD, reason: invalid class name */
/* loaded from: classes45.dex */
public class C08WD extends FollowUserBtn {
    public final Lazy j;
    public final Lazy k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public int f1286m;
    public int n;

    public int getFollowButtonTextColorRes() {
        return R.color.TextPrimary;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getLayout() {
        return R.layout.__res_0x7f0d05e8;
    }

    public void setFromFollowAction(boolean z) {
    }

    public final int getClickedBgResId() {
        return this.f1286m;
    }

    public float getDefaultWidth() {
        return this.l;
    }

    public final int getMaxWidth() {
        return this.e;
    }

    public final int getNormalBgResId() {
        return this.n;
    }

    private final int getHorizontalWidthForFour() {
        return ((Number) this.k.getValue()).intValue();
    }

    private final int getHorizontalWidthForTwo() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final int getDefaultMeasureNiceWidth() {
        NiceWidthTextView mMainBtn = this.a;
        Intrinsics.checkNotNullExpressionValue(mMainBtn, "mMainBtn");
        return LIZ(mMainBtn);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public final void LIZLLL() {
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            niceWidthTextView.setText(getResources().getText(R.string.__res_0x7f1125b7));
        }
    }

    public final void setClickedBgResId(int i) {
        this.f1286m = i;
    }

    public void setDefaultWidth(float f) {
        this.l = f;
    }

    public final void setNormalBgResId(int i) {
        this.n = i;
    }

    public final void setTextSize(float f) {
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            niceWidthTextView.setTextSize(f);
        }
    }

    public final void setTypeAppearance(int i) {
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            TextViewCompat.setTextAppearance(niceWidthTextView, i);
        }
    }

    public final void setAutoSize(int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            TextViewCompat.setAutoSizeTextTypeUniformWithPresetSizes(niceWidthTextView, array, 2);
        }
    }

    public final void setFontType(String fontType) {
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            niceWidthTextView.setFontType(fontType);
        }
    }

    public final void setTypeface(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            niceWidthTextView.setTypeface(typeface);
        }
    }

    public final int LJ(int i) {
        float fMeasureText;
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            fMeasureText = niceWidthTextView.getPaint().measureText(StringsKt__StringsJVMKt.repeat("一", i));
        } else {
            fMeasureText = 0.0f;
        }
        return (int) Math.max(0.0f, ((UIUtils.dip2Px(getContext(), getDefaultWidth()) - fMeasureText) - UIUtils.dip2Px(getContext(), 12 + 2.0f)) / 2);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.FansFollowUserBtn", "com_ss_android_ugc_aweme_friends_ui_FansFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public void setText(String text) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(text, "text");
        setVisibility(0);
        setFollowButtonStyle(-1);
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView != null) {
            niceWidthTextView.setText(text);
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
            this.a.setBackground(getResources().getDrawable(this.n));
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, X.C08WC
    public int LIZ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(R.string.__res_0x7f1132a2));
        arrayList.add(Integer.valueOf(R.string.__res_0x7f1125b7));
        arrayList.add(Integer.valueOf(R.string.__res_0x7f113291));
        arrayList.add(Integer.valueOf(R.string.__res_0x7f1125b9));
        arrayList.add(Integer.valueOf(R.string.__res_0x7f113156));
        int iLIZ = C045C.LIZ(textView, arrayList, (int) UIUtils.dip2Px(getContext(), getDefaultWidth()), (int) UIUtils.dip2Px(getContext(), getDefaultWidth()));
        int i = this.e;
        if (iLIZ <= i) {
            return i;
        }
        return iLIZ;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public void setFollowButtonStyle(int i) throws Resources.NotFoundException {
        NiceWidthTextView niceWidthTextView = this.a;
        if (niceWidthTextView == null) {
            return;
        }
        if (i == -1) {
            niceWidthTextView.setPadding(0, 0, 0, 0);
            this.a.setGravity(17);
            this.a.setCompoundDrawables(null, null, null, null);
        } else {
            Drawable drawable = getContext().getResources().getDrawable(i);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.a.setPadding(LIZIZ(drawable), 0, 0, 0);
            this.a.setCompoundDrawables(drawable, null, null, null);
            this.a.setGravity(16);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Class<?> cls = getClass();
        NiceWidthTextView mMainBtn = this.a;
        Intrinsics.checkNotNullExpressionValue(mMainBtn, "mMainBtn");
        C08WA.LIZ(cls, new C08WB(LIZ(mMainBtn)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08WD(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 304));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 303));
        new HashMap();
        this.l = 48.0f;
        this.f1286m = R.drawable.__res_0x7f080eb6;
        this.n = R.drawable.__res_0x7f0841e6;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, X.InterfaceC1382030lxW
    public void LJIIIZ(int i, int i2) throws Resources.NotFoundException {
        setVisibility(0);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            setFollowButtonStyle(-1);
                            NiceWidthTextView niceWidthTextView = this.a;
                            if (niceWidthTextView != null) {
                                niceWidthTextView.setText(getResources().getText(R.string.__res_0x7f113291));
                                this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
                                this.a.setBackground(getResources().getDrawable(this.f1286m));
                            }
                        }
                    } else {
                        setVisibility(8);
                    }
                } else {
                    setFollowButtonStyle(-1);
                    LIZLLL();
                    NiceWidthTextView niceWidthTextView2 = this.a;
                    if (niceWidthTextView2 != null) {
                        niceWidthTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowButtonTextColorRes()));
                        this.a.setBackground(getResources().getDrawable(this.f1286m));
                    }
                }
            } else {
                setFollowButtonStyle(-1);
                NiceWidthTextView niceWidthTextView3 = this.a;
                if (niceWidthTextView3 != null) {
                    niceWidthTextView3.setText(getResources().getText(R.string.__res_0x7f1132a2));
                    this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), getFollowButtonTextColorRes()));
                    this.a.setBackground(getResources().getDrawable(this.f1286m));
                }
            }
        } else {
            setFollowButtonTextAndIcon(i2);
            NiceWidthTextView niceWidthTextView4 = this.a;
            if (niceWidthTextView4 != null) {
                niceWidthTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
                this.a.setBackground(getResources().getDrawable(this.n));
            }
        }
        this.b = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08WD(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 304));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 303));
        new HashMap();
        this.l = 48.0f;
        this.f1286m = R.drawable.__res_0x7f080eb6;
        this.n = R.drawable.__res_0x7f0841e6;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public void LIZJ(Context context, AttributeSet attributeSet, int i) {
        NiceWidthTextView niceWidthTextView = (NiceWidthTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayout(), this, true), R.id.ch_);
        this.a = niceWidthTextView;
        if (niceWidthTextView != null) {
            niceWidthTextView.a = this;
        }
        this.b = 0;
        if (niceWidthTextView != null) {
            niceWidthTextView.setCompoundDrawablePadding((int) UIUtils.dip2Px(context, 2.0f));
        }
    }
}
