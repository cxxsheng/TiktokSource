package X;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1707290uQ8 extends ConstraintLayout {
    public EnterpriseMessageCardType a;

    public abstract void D1();

    public abstract void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW interfaceC1028630clW);

    public final EnterpriseMessageCardType getMessageCardType() {
        return this.a;
    }

    public final void setMessageCardType(EnterpriseMessageCardType enterpriseMessageCardType) {
        this.a = enterpriseMessageCardType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1707290uQ8(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        D1();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.ba.AbsEnterpriseMessageCardView", "com_ss_android_ugc_aweme_enterprise_messagecard_base_AbsEnterpriseMessageCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
