package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0clR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028580clR extends FrameLayout implements InterfaceC1028590clS {
    public final InterfaceC1028590clS a;

    @Override // X.InterfaceC1028590clS
    public void setMaxWidth(int i) {
        InterfaceC1028590clS interfaceC1028590clS = this.a;
        if (interfaceC1028590clS != null) {
            interfaceC1028590clS.setMaxWidth(i);
        }
    }

    @Override // X.InterfaceC1028590clS
    public void setWeakIcon(String str) {
        InterfaceC1028590clS interfaceC1028590clS = this.a;
        if (interfaceC1028590clS != null) {
            interfaceC1028590clS.setWeakIcon(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1028580clR(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C1027220cjF.LIZIZ().createPicGoodsAnchorView(this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.an.PicGoodsAnchorView", "com_ss_android_ugc_aweme_commerce_anchor_PicGoodsAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1028590clS
    public final void LIZ(FragmentActivity fragmentActivity, Aweme aweme, C1028420clB c1028420clB) {
        InterfaceC1028590clS interfaceC1028590clS = this.a;
        if (interfaceC1028590clS != null) {
            interfaceC1028590clS.LIZ(fragmentActivity, aweme, c1028420clB);
        }
    }
}
