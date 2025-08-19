package X;

import Y.ARunnableS41S0101000_32;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.view.BaseLightView;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0ri4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603090ri4 extends ConstraintLayout {
    public HSImageView a;
    public HSImageView b;
    public TextView c;
    public HSImageView d;
    public BaseLightView e;

    private int getLayoutResource() {
        return R.layout.__res_0x7f0d4318;
    }

    public final void E1() {
        int lineWidth;
        if (this.c.getLayout() != null && (lineWidth = ((int) this.c.getLayout().getLineWidth(0)) - ((this.c.getWidth() - this.c.getCompoundPaddingRight()) - this.c.getCompoundPaddingLeft())) > 0) {
            TimonTransmit.android_view_View_post(this.c, new ARunnableS41S0101000_32(this, lineWidth, 1));
        }
    }

    public final void H1() throws Resources.NotFoundException {
        BaseLightView baseLightView = this.e;
        baseLightView.a = true;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(baseLightView.getResources(), R.color.__res_0x7f062344);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(baseLightView.getResources(), R.color.__res_0x7f062346);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(baseLightView.getResources(), R.color.__res_0x7f062345);
        baseLightView.k = new RectF(0.0f, 0.0f, baseLightView.f6615m, baseLightView.n);
        baseLightView.b = new Matrix();
        baseLightView.c = baseLightView.f6615m;
        baseLightView.d = new LinearGradient(0.0f, 0.0f, baseLightView.f6615m, baseLightView.n, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, Shader.TileMode.CLAMP);
        baseLightView.e = new LinearGradient(0.0f, 0.0f, 60.0f, 14.0f, new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        baseLightView.f = new ComposeShader(baseLightView.d, baseLightView.e, PorterDuff.Mode.DST_ATOP);
        baseLightView.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) baseLightView.f6615m, (int) baseLightView.n, Bitmap.Config.ARGB_8888);
        baseLightView.j = new Canvas(baseLightView.l);
        baseLightView.d.setLocalMatrix(baseLightView.g);
        baseLightView.e.setLocalMatrix(baseLightView.g);
        baseLightView.f.setLocalMatrix(baseLightView.g);
        baseLightView.invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.BaseEnterSpecialView", "com_bytedance_android_livesdk_interactivity_enteranim_view_BaseEnterSpecialView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1603090ri4(Context context) {
        super(context);
        ViewGroup.inflate(context, getLayoutResource(), this);
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bd_);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kp8);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fxk);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.awk);
        this.e = (BaseLightView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bqf);
        if (!C1639130seC.LIZ(getContext())) {
            this.c.setTextDirection(3);
        }
        this.d.setVisibility(4);
    }

    public final void D1(BaseEnterUserMessage baseEnterUserMessage, C1587540rIz c1587540rIz) {
        if (baseEnterUserMessage.LIZLLL != null) {
            LiveImageUtils.LJIJJLI(this.a, baseEnterUserMessage.LIZLLL, R.drawable.__res_0x7f086941);
        }
        IImageModel iImageModel = baseEnterUserMessage.LJ;
        if (iImageModel != null) {
            ImageLoader.LJFF(this.b, iImageModel);
        } else {
            this.b.setVisibility(8);
        }
        IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
        if (iEffectConfigBean != null) {
            if (iEffectConfigBean.getText() != null) {
                this.c.setText(C1596160rWt.LJI(baseEnterUserMessage.LJIIJ.getText().getDefaultPattern(), baseEnterUserMessage.LJIIJ.getText(), c1587540rIz).LIZ.toString());
            }
            IMemberMessage.IEffectConfigBean iEffectConfigBean2 = baseEnterUserMessage.LJIIJ;
            if ((iEffectConfigBean2 != null && ((iEffectConfigBean2.getType() == 5 || iEffectConfigBean2.getType() == 7) && baseEnterUserMessage.LJIIJJI != null)) || baseEnterUserMessage.LJIIJ.getIcon() == null) {
                this.d.setVisibility(8);
            } else {
                ImageLoader.LJFF(this.d, baseEnterUserMessage.LJIIJ.getIcon());
            }
        }
    }
}
