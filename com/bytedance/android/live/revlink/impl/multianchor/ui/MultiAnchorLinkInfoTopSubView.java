package com.bytedance.android.live.revlink.impl.multianchor.ui;

import X.C0XNL;
import X.C1486800ogV;
import X.C15979067i;
import X.C20901916k2;
import X.InterfaceC1147730frc;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20872216fF;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MultiAnchorLinkInfoTopSubView extends FrameLayout {
    public TextView a;
    public final InterfaceC20872216fF b;
    public final IRoom c;

    public final void setSupportClose(boolean z) {
    }

    public final void setSupportGender(boolean z) {
    }

    public final void setStartPk(boolean z) {
        if (z) {
            TextView textView = this.a;
            Intrinsics.checkNotNull(textView);
            textView.setText(R.string.__res_0x7f118f2d);
        } else {
            TextView textView2 = this.a;
            Intrinsics.checkNotNull(textView2);
            textView2.setText(R.string.__res_0x7f118f44);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.ui.MultiAnchorLinkInfoTopSubView", "com_bytedance_android_live_revlink_impl_multianchor_ui_MultiAnchorLinkInfoTopSubView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiAnchorLinkInfoTopSubView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        this.b = C20901916k2.LJJII();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1147730frc interfaceC1147730frcLJ = C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        Intrinsics.checkNotNull(interfaceC1147730frcLJ);
        this.c = ((InterfaceC1642330sjM) interfaceC1147730frcLJ).k6();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d42a8, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_avatar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xh6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m9d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m3s);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w0m);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3f__res_0x7f0abf55);
    }
}
