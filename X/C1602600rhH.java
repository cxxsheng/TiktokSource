package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.view.UserEnterLevelView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0rhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602600rhH extends LinearLayout {
    public HSImageView a;
    public TextView b;
    public TextView c;
    public ImageView d;
    public View e;
    public InterfaceC1602610rhI f;

    private int getLayoutResource() {
        return R.layout.__res_0x7f0d420e;
    }

    public void setDrawingCacheListener(InterfaceC1602610rhI interfaceC1602610rhI) {
        this.f = interfaceC1602610rhI;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.BaseEnterView", "com_bytedance_android_livesdk_interactivity_enteranim_view_BaseEnterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1602600rhH(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(getLayoutResource(), this);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bp6);
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kp9);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32p_res_0x7f0ac2e2);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fxk);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yxu);
    }

    public void setUI(BaseEnterUserMessage baseEnterUserMessage) {
        int i = baseEnterUserMessage.LJII;
        this.b.setText(baseEnterUserMessage.LIZIZ);
        if (i == 2) {
            this.c.setText(R.string.__res_0x7f119646);
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062347));
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062347));
        } else {
            this.c.setText(R.string.__res_0x7f119647);
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062348));
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062348));
            if (i == 0) {
                this.e.setBackgroundResource(R.drawable.__res_0x7f086572);
                this.d.setBackgroundResource(R.drawable.__res_0x7f086bb4);
                this.a.setBackgroundResource(R.drawable.__res_0x7f086c03);
                return;
            } else {
                if (i != 2) {
                    this.e.setBackgroundResource(R.drawable.__res_0x7f086571);
                    this.d.setBackgroundResource(R.drawable.__res_0x7f086bb4);
                }
                ImageLoader.LJIJI(baseEnterUserMessage.LJI, 0, 0, new InterfaceC1611690rvw() { // from class: X.0rhF
                    @Override // X.InterfaceC1611690rvw
                    public final void onFailed() {
                    }

                    @Override // X.InterfaceC1611690rvw
                    public final void onSuccess(Bitmap bitmap) {
                        if (bitmap != null) {
                            this.LIZ.a.setImageBitmap(bitmap);
                            this.LIZ.invalidate();
                            C1602600rhH c1602600rhH = this.LIZ;
                            InterfaceC1602610rhI interfaceC1602610rhI = c1602600rhH.f;
                            if (interfaceC1602610rhI != null) {
                                ((UserEnterLevelView) interfaceC1602610rhI).LJ(c1602600rhH);
                            }
                        }
                    }
                });
            }
        }
        this.e.setBackgroundResource(R.drawable.__res_0x7f086570);
        this.d.setBackgroundResource(R.drawable.__res_0x7f086bb2);
        ImageLoader.LJIJI(baseEnterUserMessage.LJI, 0, 0, new InterfaceC1611690rvw() { // from class: X.0rhF
            @Override // X.InterfaceC1611690rvw
            public final void onFailed() {
            }

            @Override // X.InterfaceC1611690rvw
            public final void onSuccess(Bitmap bitmap) {
                if (bitmap != null) {
                    this.LIZ.a.setImageBitmap(bitmap);
                    this.LIZ.invalidate();
                    C1602600rhH c1602600rhH = this.LIZ;
                    InterfaceC1602610rhI interfaceC1602610rhI = c1602600rhH.f;
                    if (interfaceC1602610rhI != null) {
                        ((UserEnterLevelView) interfaceC1602610rhI).LJ(c1602600rhH);
                    }
                }
            }
        });
    }
}
