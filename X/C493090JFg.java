package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.view.loading.NewLoadingView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0JFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493090JFg extends FrameLayout {
    public final NewLoadingView a;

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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.ent.LoadingView", "com_minigame_merge_miniapp_feedback_entrance_LoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C493090JFg(Context context) {
        super(context);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2570, this);
        setBackgroundColor(-1);
        NewLoadingView newLoadingView = (NewLoadingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.noc);
        this.a = newLoadingView;
        newLoadingView.LIZ();
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6E6E6");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CACACA");
        newLoadingView.setLoadingPoint1OrgColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        newLoadingView.setLoadingPoint2OrgColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        newLoadingView.setLoadingPoint3OrgColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        newLoadingView.setLoadingPoint1AnimColor(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2});
        newLoadingView.setLoadingPoint2AnimColor(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2});
        newLoadingView.setLoadingPoint3AnimColor(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2});
    }
}
