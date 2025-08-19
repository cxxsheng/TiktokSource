package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LiveCountDisplayUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0rcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599810rcm extends AbstractC1599830rco {
    public TextView b;
    public HSImageView c;
    public ConstraintLayout d;

    @Override // X.AbstractC1599830rco
    public void setTextSize(float f) {
        this.b.setTextSize(0, f);
    }

    @Override // X.AbstractC1599830rco
    public final void D1(C1599860rcr c1599860rcr) {
        if (c1599860rcr == null) {
            return;
        }
        setTextContent(c1599860rcr);
        setIcon(c1599860rcr);
        setBackground(c1599860rcr);
    }

    public void setIcon(Bitmap bitmap) {
        this.c.setImageBitmap(bitmap);
        this.a.LIZJ();
    }

    @Override // X.AbstractC1599830rco, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.enterAnim.WindScreenCommonAnimTrayView", "com_bytedance_android_livesdk_interactivity_common_enterAnim_WindScreenCommonAnimTrayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBackground(C1599860rcr c1599860rcr) {
        Drawable background = this.d.getBackground();
        INotifyEffectMessage iNotifyEffectMessage = c1599860rcr.LJIJ;
        if (iNotifyEffectMessage != null && iNotifyEffectMessage.getBackground() != null && c1599860rcr.LJIJ.getBackground().getBackgroundColor() != null) {
            ((GradientDrawable) background).setColor(C18D6.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FAA14F"), c1599860rcr.LJIJ.getBackground().getBackgroundColor()));
        }
    }

    public void setIcon(C1599860rcr c1599860rcr) {
        INotifyEffectMessage iNotifyEffectMessage = c1599860rcr.LJIJ;
        if (iNotifyEffectMessage != null && iNotifyEffectMessage.getIconList() != null && !c1599860rcr.LJIJ.getIconList().isEmpty() && c1599860rcr.LJIJ.getIconList().get(0) != null) {
            ImageUtil.LJ(this.c, c1599860rcr.LJIJ.getIconList().get(0), 0);
        }
    }

    public void setTextContent(C1599860rcr c1599860rcr) {
        IText text;
        INotifyEffectMessage iNotifyEffectMessage = c1599860rcr.LJIJ;
        if (iNotifyEffectMessage != null && iNotifyEffectMessage.getSceneConfig() != null) {
            if (c1599860rcr.LJIJ.getSceneConfig().getAggregateNum() != null && c1599860rcr.LJIJI) {
                String displayCount = LiveCountDisplayUtil.getDisplayCount(c1599860rcr.LJIJ.getSceneConfig().getAggregateNum().longValue());
                if (c1599860rcr.LJIJ.getSceneConfig().getAggregateText() != null && (text = c1599860rcr.LJIJ.getSceneConfig().getAggregateText()) != null) {
                    if (text.getPieces() != null && !text.getPieces().isEmpty()) {
                        for (int i = 0; i < text.getPieces().size(); i++) {
                            if (text.getPieces().get(i) != null && text.getPieces().get(i).getStringValue() != null && text.getPieces().get(i).getStringValue().contains("$aggregate_num_sum")) {
                                text.getPieces().get(i).setStringValue(text.getPieces().get(i).getStringValue().replace("$aggregate_num_sum", displayCount));
                            }
                        }
                    }
                } else {
                    return;
                }
            } else {
                text = c1599860rcr.LJIJ.getText();
                if (text == null) {
                    return;
                }
            }
            C1599940rcz.LIZ(text);
            C1589500rM9.LIZIZ(text, new InterfaceC1589520rMB() { // from class: X.0rcq
                @Override // X.InterfaceC1589520rMB
                public final void LIZ(IImageModel iImageModel) {
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZIZ(C1592980rRl c1592980rRl) {
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZLLL(C1592980rRl c1592980rRl) {
                    this.LIZ.b.setText(c1592980rRl.LIZ);
                    InterfaceC1599910rcw interfaceC1599910rcw = this.LIZ.a;
                    if (interfaceC1599910rcw != null) {
                        interfaceC1599910rcw.LIZIZ();
                    }
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZJ(SpannableString spannableString, C1596560rXX c1596560rXX) {
                    this.LIZ.b.setText(spannableString);
                    InterfaceC1599910rcw interfaceC1599910rcw = this.LIZ.a;
                    if (interfaceC1599910rcw != null) {
                        interfaceC1599910rcw.LIZIZ();
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1599830rco
    public final void I1(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
    }

    public C1599810rcm(Context context, int i) {
        super(context, null, 0);
        ViewGroup.inflate(getContext(), R.layout.__res_0x7f0d43b7, this);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_j_res_0x7f0acac0);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_i_res_0x7f0acabf);
        this.d = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cvt);
    }
}
