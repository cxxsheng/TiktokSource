package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Position;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624230sGA extends FrameLayout implements C0ZMH {
    public String a;

    public String getCardType() {
        return this.a;
    }

    @Override // X.C0ZMH
    public void setCardType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1624230sGA(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = CardTypeAndPriority.AssembledIntroduceCard.getType();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.r.pla20.w.RightCardPlaceHolderLayout", "com_bytedance_android_livesdk_room_placeholder_widget_RightCardPlaceHolderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ;
        String str;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 0 && (interfaceC1623900sFdLIZ = C1623960sFj.LIZ()) != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_msg_card_click");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
            c1624220sG9.LIZIZ(getCardType(), "type");
            if (getHeight() - motionEvent.getY() != 0.0f && getHeight() / (getHeight() - motionEvent.getY()) > 4.0f) {
                str = "action";
            } else {
                str = "picture";
            }
            c1624220sG9.LIZIZ(str, "click_area");
            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.r.pla20.w.RightCardPlaceHolderLayout", "com_bytedance_android_livesdk_room_placeholder_widget_RightCardPlaceHolderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
