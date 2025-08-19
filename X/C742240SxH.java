package X;

import Y.ARunnableS353S0100000_17;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interact.view.StickerHelpBoxView;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.view.PoiStickerHollowTextView;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0SxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742240SxH extends C742870SyI {
    public PoiStickerHollowTextView I;

    /* renamed from: J, reason: collision with root package name */
    public final int f2259J;
    public final float K;
    public final int L;

    public PoiStickerHollowTextView getContentTextView() {
        return this.I;
    }

    public int getScreenWidth() {
        return this.f2259J;
    }

    @Override // X.C742870SyI, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.p.PoiStickerView", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_poi_PoiStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPoiContentTxt(String str) {
        this.I.setText(str);
        this.I.setTextSize(this.K);
        ViewGroup.LayoutParams layoutParams = this.I.getLayoutParams();
        layoutParams.width = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.I, layoutParams);
        setVisibility(4);
        TimonTransmit.android_view_View_post(this.I, new ARunnableS353S0100000_17(this, 18));
    }

    public C742240SxH(Context context) {
        super(context, null);
        this.K = 28.0f;
        this.a = context;
        int screenWidth = UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 32.0f));
        this.f2259J = screenWidth;
        this.L = screenWidth;
        this.K = UIUtils.dip2Px(context, 28.0f);
        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d2111, this);
        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
        PoiStickerHollowTextView poiStickerHollowTextView = (PoiStickerHollowTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e5__res_0x7f0a257d);
        this.I = poiStickerHollowTextView;
        poiStickerHollowTextView.setMaxWidth(screenWidth);
        setVisibility(8);
        this.H = LIZJ();
    }
}
