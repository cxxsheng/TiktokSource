package com.bytedance.android.livesdk.interactivity.comment.view;

import X.C04DV;
import X.C1610470rty;
import X.C1621630sBy;
import X.C1963307fo;
import X.C274780Aj3;
import X.InterfaceC1578010r3c;
import X.InterfaceC1584170rDY;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class CommentWidgetAnimator {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final LottieAnimationView LIZLLL;
    public final boolean LJ;
    public ManyAnimator.Controller LJFF;
    public ManyAnimator.Controller LJI;
    public InterfaceC1578010r3c LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ = "comment/close.json";
    public String LJIIJJI = "comment/open.json";

    public final void LIZ() {
        Boolean boolLIZ = InterfaceC1584170rDY.LJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolean zBooleanValue = boolLIZ.booleanValue();
        this.LJIIIZ = zBooleanValue;
        LIZJ(zBooleanValue, false);
    }

    public final void LIZLLL() {
        View view;
        View view2 = this.LIZIZ;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        View view4 = this.LIZ;
        if (view4 != null) {
            view4.setBackground(this.LJII.getDrawable());
        }
        if (this.LJIIIIZZ == 1 && (view = this.LIZ) != null) {
            view.setPadding(0, 0, 0, 0);
        }
    }

    public void LIZIZ(boolean z) {
        String str;
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("room_orientation", ProfileManager.VERSION);
        if (z) {
            str = "close";
        } else {
            str = "open";
        }
        pairArr[1] = TuplesKt.to("mute_barrage_type", str);
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_detail";
        middlewareLiveLoggerInst.sendLog("livesdk_landscape_mute_gift_barrage_click", mapMapOf, IRoom.class, c274780Aj3);
    }

    public void LIZJ(boolean z, boolean z2) {
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        if (z) {
            LiveAccessibilityHelper.LIZIZ(this.LIZLLL, C1621630sBy.LJJIII(R.string.__res_0x7f11b0ce), true);
            LottieAnimationView lottieAnimationView = this.LIZLLL;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation(this.LJIIJ);
            }
            if (!z2) {
                if (!this.LJ) {
                    View view2 = this.LIZIZ;
                    if (view2 != null) {
                        view2.setAlpha(0.0f);
                    }
                    View view3 = this.LIZJ;
                    if (view3 != null) {
                        view3.setAlpha(0.0f);
                    }
                    View view4 = this.LIZ;
                    if (view4 != null) {
                        view4.setBackground(null);
                    }
                } else {
                    LIZLLL();
                }
            } else if (!this.LJ) {
                this.LJII.LIZ();
                view.setBackground(this.LJII.getDrawable());
                if (this.LJIIIIZZ == 1) {
                    view.setPadding(0, 0, 0, 0);
                }
                ALambdaS132S0101000_32 aLambdaS132S0101000_32 = new ALambdaS132S0101000_32(width, this, 13);
                ManyAnimator.Companion.getClass();
                ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS132S0101000_32, C1610470rty.LIZ());
                controllerLIZIZ.LIZ.start();
                this.LJFF = controllerLIZIZ;
            }
        } else {
            LiveAccessibilityHelper.LIZIZ(this.LIZLLL, C1621630sBy.LJJIII(R.string.__res_0x7f11b0cd), true);
            LottieAnimationView lottieAnimationView2 = this.LIZLLL;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setAnimation(this.LJIIJJI);
            }
            if (!z2) {
                LIZLLL();
            } else if (!this.LJ) {
                view.setBackground(this.LJII.getDrawable());
                if (this.LJIIIIZZ == 1) {
                    view.setPadding(0, 0, 0, 0);
                }
                ALambdaS132S0101000_32 aLambdaS132S0101000_322 = new ALambdaS132S0101000_32(width, this, 16);
                ManyAnimator.Companion.getClass();
                ManyAnimator.Controller controllerLIZIZ2 = C1963307fo.LIZIZ(aLambdaS132S0101000_322, C1610470rty.LIZ());
                controllerLIZIZ2.LIZ.start();
                this.LJI = controllerLIZIZ2;
            }
        }
        LottieAnimationView lottieAnimationView3 = this.LIZLLL;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
    }

    public CommentWidgetAnimator(View view, View view2, View view3, LottieAnimationView lottieAnimationView, int i, boolean z) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = view3;
        this.LIZLLL = lottieAnimationView;
        this.LJ = z;
        this.LJII = new C04DV(i);
    }
}
