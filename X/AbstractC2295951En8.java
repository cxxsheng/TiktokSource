package X;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpplatform.service.ui.picker.wheel.WheelView;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomPicker;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;

/* renamed from: X.1En8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2295951En8 extends C1ESQ<View> implements CustomPicker {
    public static boolean e;
    public boolean cycleDisable;
    public C2296001EnD dividerConfig;
    public int labelTextColor;
    public float lineSpaceMultiplier;
    public int offset;
    public int outTextSize;
    public int textColorFocus;
    public int textColorNormal;
    public int textPadding;
    public int textSize;
    public boolean textSizeAutoFit;
    public Typeface typeface;
    public boolean useWeight;

    public static void onDestroy() {
        e = false;
    }

    @Override // X.C1ESN
    public void afterDismiss() {
        e = false;
    }

    @Override // X.C1ESN
    public void showAfter() {
        e = true;
    }

    public static boolean isActive() {
        return e;
    }

    @Override // X.C1ESN
    public View getContentView() {
        if (this.centerView == null) {
            this.centerView = makeCenterView();
        }
        return this.centerView;
    }

    public TextView createLabelView() {
        TextView textView = new TextView(this.activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
        textView.setTextColor(this.labelTextColor);
        textView.setTextSize(this.textSize);
        return textView;
    }

    public WheelView createWheelView() {
        WheelView wheelView = new WheelView(this.activity);
        wheelView.setLineSpaceMultiplier(this.lineSpaceMultiplier);
        wheelView.setTextPadding(this.textPadding);
        wheelView.setTextSize(this.textSize);
        wheelView.setOutTextSize(this.outTextSize);
        wheelView.setTypeface(this.typeface);
        int i = this.textColorNormal;
        int i2 = this.textColorFocus;
        wheelView.r = i;
        wheelView.s = i2;
        wheelView.f.setColor(i);
        wheelView.g.setColor(i2);
        wheelView.setDividerConfig(this.dividerConfig);
        wheelView.setOffset(this.offset);
        wheelView.setCycleDisable(this.cycleDisable);
        wheelView.setUseWeight(this.useWeight);
        wheelView.setTextSizeAutoFit(this.textSizeAutoFit);
        return wheelView;
    }

    public void setCycleDisable(boolean z) {
        this.cycleDisable = z;
    }

    public void setLabelTextColor(int i) {
        this.labelTextColor = i;
    }

    public void setLineColor(int i) {
        setDividerColor(i);
    }

    public void setLineConfig(C2296001EnD c2296001EnD) {
        setDividerConfig(c2296001EnD);
    }

    public final void setLineSpaceMultiplier(float f) {
        this.lineSpaceMultiplier = f;
    }

    public void setLineVisible(boolean z) {
        setDividerVisible(z);
    }

    public void setOutTextSize(int i) {
        this.outTextSize = i;
    }

    public void setPadding(int i) {
        this.textPadding = i;
    }

    public void setTextColor(int i) {
        this.textColorFocus = i;
    }

    public void setTextPadding(int i) {
        this.textPadding = i;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }

    public void setTextSizeAutoFit(boolean z) {
        this.textSizeAutoFit = z;
    }

    public void setUseWeight(boolean z) {
        this.useWeight = z;
    }

    public void setShadowColor(int i) {
        setShadowColor(i, 100);
    }

    public void setDividerRatio(float f) {
        if (this.dividerConfig == null) {
            this.dividerConfig = new C2296001EnD();
        }
        this.dividerConfig.LJI = f;
    }

    public void setDividerVisible(boolean z) {
        if (this.dividerConfig == null) {
            this.dividerConfig = new C2296001EnD();
        }
        this.dividerConfig.LIZ = z;
    }

    public void setDividerColor(int i) {
        if (this.dividerConfig == null) {
            this.dividerConfig = new C2296001EnD();
        }
        C2296001EnD c2296001EnD = this.dividerConfig;
        c2296001EnD.LIZ = true;
        c2296001EnD.LIZJ = i;
    }

    public void setDividerConfig(C2296001EnD c2296001EnD) {
        if (c2296001EnD == null) {
            C2296001EnD c2296001EnD2 = new C2296001EnD();
            this.dividerConfig = c2296001EnD2;
            c2296001EnD2.LIZ = false;
            c2296001EnD2.LIZ(false);
            return;
        }
        this.dividerConfig = c2296001EnD;
    }

    public void setShadowVisible(boolean z) {
        if (this.dividerConfig == null) {
            this.dividerConfig = new C2296001EnD();
        }
        this.dividerConfig.LIZ(z);
    }

    public AbstractC2295951En8(Activity activity) {
        super(activity);
        this.lineSpaceMultiplier = 3.0f;
        this.textPadding = -1;
        this.textSize = 17;
        this.outTextSize = 15;
        this.typeface = Typeface.DEFAULT;
        this.textColorNormal = -6710887;
        this.textColorFocus = -14540254;
        this.labelTextColor = -14540254;
        this.offset = 5;
        this.cycleDisable = true;
        this.useWeight = true;
        this.textSizeAutoFit = true;
        this.dividerConfig = new C2296001EnD();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.CustomPicker
    public void setPickerStyle(PickerStyleConfig pickerStyleConfig) {
        if (pickerStyleConfig == null) {
            return;
        }
        setTitleText(pickerStyleConfig.getTitle());
        setCancelTextColor(pickerStyleConfig.getCancelColor());
        setSubmitTextColor(pickerStyleConfig.getConfirmColor());
        setTopLineVisible(pickerStyleConfig.hasDivider());
        setTopLineColor(pickerStyleConfig.getDividerColor());
        setLeftTopBorderRadius(pickerStyleConfig.getTopBorderRadius());
        setRightTopBorderRadius(pickerStyleConfig.getTopBorderRadius());
        setTitleTextColor(pickerStyleConfig.getTitleColor());
        setTitleTextSize(pickerStyleConfig.getTitleSize());
        setTitleTypeface(pickerStyleConfig.getTitleType());
        setTopHeight(pickerStyleConfig.getTopHeight());
    }

    public void setTextColor(int i, int i2) {
        this.textColorFocus = i;
        this.textColorNormal = i2;
    }

    public void setShadowColor(int i, int i2) {
        if (this.dividerConfig == null) {
            this.dividerConfig = new C2296001EnD();
        }
        C2296001EnD c2296001EnD = this.dividerConfig;
        c2296001EnD.LIZIZ = true;
        c2296001EnD.LIZLLL = i;
        c2296001EnD.LJ = i2;
    }
}
