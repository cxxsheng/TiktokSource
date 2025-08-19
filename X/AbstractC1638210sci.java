package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.gift.tray.RelativeEnterAnimPos;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.effectDialog.GiftTrayDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0sci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1638210sci extends C0B0Q {
    public InterfaceC1638790sde a;
    public DataCenter b;
    public boolean c;

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public void LIZLLL() {
    }

    public abstract boolean LJ();

    public abstract void LJI();

    public abstract void LJII();

    public abstract void LJIIIIZZ();

    public abstract void LJIIIZ(int i, boolean z, boolean z2, IBaseUser iBaseUser);

    public abstract void LJIIJ(C1635880sYx c1635880sYx, C1635890sYy c1635890sYy);

    public abstract void LJIIJJI(boolean z);

    public void setAboveDialog(GiftTrayDialog giftTrayDialog) {
    }

    public void setBlockingState(boolean z) {
    }

    public void setPortrait(boolean z) {
    }

    public DataCenter getDataCenter() {
        return this.b;
    }

    public InterfaceC1638790sde getOnGiftTrayIdleStateListener() {
        return this.a;
    }

    public final int getPublicScreenHeight() {
        Integer numSL = ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).SL();
        if (numSL != null) {
            return numSL.intValue();
        }
        return C1621630sBy.LIZJ(197.0f);
    }

    public final int getPublicScreenMarginBottom() {
        Integer numL60 = ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).l60();
        if (numL60 != null) {
            return numL60.intValue();
        }
        return C1621630sBy.LIZJ(64.0f);
    }

    public static boolean LJFF() {
        RelativeEnterAnimPos second;
        Pair<Integer, RelativeEnterAnimPos> pairMw;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1639350seY interfaceC1639350seY = (InterfaceC1639350seY) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1639350seY.class);
        if (interfaceC1639350seY != null && (pairMw = interfaceC1639350seY.Mw()) != null) {
            second = pairMw.getSecond();
        } else {
            second = null;
        }
        if (second == RelativeEnterAnimPos.DOWN) {
            return true;
        }
        return false;
    }

    public void setContainerVisible(boolean z) {
        this.c = z;
    }

    public void setDataCenter(DataCenter dataCenter) {
        this.b = dataCenter;
    }

    public void setOnGiftTrayIdleStateListener(InterfaceC1638790sde interfaceC1638790sde) {
        this.a = interfaceC1638790sde;
    }

    @Override // X.C0B0Q, com.bytedance.common.jato.views.JatoOptFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.tra12.BaseGiftTrayAnimationView", "com_bytedance_android_livesdk_gift_platform_business_tray2_BaseGiftTrayAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC1638210sci(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIIL(long j, boolean z) {
        if (z) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1638400sd1 interfaceC1638400sd1 = (InterfaceC1638400sd1) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1638400sd1.class);
            if (interfaceC1638400sd1 != null) {
                interfaceC1638400sd1.US(0.0f);
                return;
            }
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null && interfaceC1640640sgd.tg(null)) {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0scj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredHeight;
                    AbstractC1638210sci abstractC1638210sci = this.a;
                    abstractC1638210sci.getClass();
                    if (abstractC1638210sci.getLocalVisibleRect(new Rect())) {
                        View view = null;
                        int iLIZJ = 0;
                        View view2 = null;
                        int top = 0;
                        int bottom = 0;
                        for (View view3 : C1638160scd.LIZ(this.a)) {
                            if (view3.getVisibility() == 0) {
                                if (top == 0 || top > view3.getTop()) {
                                    top = view3.getTop();
                                    view = view3;
                                }
                                if (view3.getBottom() > bottom) {
                                    bottom = view3.getBottom();
                                    view2 = view3;
                                }
                            }
                        }
                        int[] iArr = {0, 0};
                        if (view != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        }
                        int i = iArr[1];
                        if (!Intrinsics.areEqual(view2, view) && view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                        }
                        int i2 = iArr[1];
                        if (view2 != null) {
                            measuredHeight = view2.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        int i3 = i2 + measuredHeight;
                        int publicScreenHeight = this.a.getPublicScreenHeight();
                        int iLJIL = (C1621630sBy.LJIL() - publicScreenHeight) - this.a.getPublicScreenMarginBottom();
                        if (i3 > iLJIL && i < publicScreenHeight + iLJIL) {
                            int iMax = i3 - Math.max(iLJIL, i);
                            if (iMax >= 0) {
                                if (iMax > 0) {
                                    iLIZJ = iMax + C1621630sBy.LIZJ(18.0f);
                                }
                            } else {
                                return;
                            }
                        }
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1638400sd1 interfaceC1638400sd12 = (InterfaceC1638400sd1) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1638400sd1.class);
                        if (interfaceC1638400sd12 != null) {
                            interfaceC1638400sd12.US(iLIZJ);
                        }
                    }
                }
            }, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1638210sci(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
    }
}
