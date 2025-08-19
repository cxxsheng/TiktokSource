package X;

import O.O;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XT8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XT8 extends PopupWindow {
    public final DuxRadiusImageView LIZ;
    public boolean LIZIZ;
    public AnimatorSet LIZJ;
    public InterfaceC852270XOs LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;

    public static void LIZ() {
        View bubbleAnchorView;
        C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
        if (homeSideBarEntranceAbility != null && (bubbleAnchorView = homeSideBarEntranceAbility.getBubbleAnchorView()) != null) {
            bubbleAnchorView.setAlpha(1.0f);
            bubbleAnchorView.setScaleX(1.0f);
            bubbleAnchorView.setScaleY(1.0f);
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        AnimatorSet animatorSet;
        if (!this.LJFF) {
            this.LJFF = true;
            try {
                try {
                    AnimatorSet animatorSet2 = this.LIZJ;
                    if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.LIZJ) != null) {
                        animatorSet.cancel();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ent.ani2.sid4", "dis", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.d("SideBarEntryAnimPopover", O.C("cancel anim failed, message: ", e.getMessage()));
                }
                LIZ();
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    super.dismiss();
                    return;
                }
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZ(this);
                }
                super.dismiss();
            } catch (Throwable th) {
                LIZ();
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.04E0, android.view.View] */
    public C0XT8(final Context context, C0XTF animUiStyle) {
        int iLIZIZ;
        int iLJIJJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(animUiStyle, "animUiStyle");
        ?? r1 = new FrameLayout(context) { // from class: X.04E0
            public final DuxRadiusImageView a;

            public final DuxRadiusImageView getImageView() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null);
                Intrinsics.checkNotNullParameter(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
                DuxRadiusImageView duxRadiusImageView = new DuxRadiusImageView(context, null, 6, 0);
                duxRadiusImageView.setRadius(C085A.LIZIZ(4));
                duxRadiusImageView.LJIIIIZZ(-1, (int) C085A.LIZIZ(2), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadiusImageView, new FrameLayout.LayoutParams(-1, -1));
                this.a = duxRadiusImageView;
                addView(duxRadiusImageView);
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ent.ani2.SideBarAnimContentView", "com_ss_android_ugc_aweme_sidebar_entrance_anim_SideBarAnimContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.LIZ = r1.getImageView();
        setContentView(r1);
        if (animUiStyle instanceof C0XTE) {
            iLIZIZ = C0XOL.LIZIZ.LJIIIZ();
        } else {
            iLIZIZ = C0XOL.LIZIZ.LIZIZ();
        }
        int iLIZIZ2 = (int) C085A.LIZIZ(iLIZIZ);
        this.LJIIIIZZ = iLIZIZ2;
        if (animUiStyle instanceof C0XTE) {
            iLJIJJ = C0XOL.LIZIZ.LJIIIZ();
        } else {
            iLJIJJ = C0XOL.LIZIZ.LJIJJ();
        }
        int iLIZIZ3 = (int) C085A.LIZIZ(iLJIJJ);
        this.LJIIIZ = iLIZIZ3;
        setWidth(iLIZIZ2);
        setHeight(iLIZIZ3);
        setAnimationStyle(0);
        getContentView().setPivotX(C085A.LIZIZ(8));
        setElevation(C085A.LIZIZ(8));
    }
}
