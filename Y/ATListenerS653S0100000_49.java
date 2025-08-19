package Y;

import X.AbstractC2296211EnY;
import X.C1484260ocP;
import X.C1EF8;
import X.C1EF9;
import X.C1EFX;
import X.C1EP1;
import X.C1EP2;
import X.C1ES7;
import X.C1ES8;
import X.C1EU7;
import X.C1EVE;
import X.C2295751Emo;
import X.C2297031Eos;
import X.C430450GnY;
import android.content.res.Resources;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioUI;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseRefreshLayout;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.livesdk.drawer.LiveDrawerContainerDialog;
import com.bytedance.ies.xelement.input.LynxBaseInputView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.WebBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioUI;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.share.utils.LongPressEventDelegate;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.widget.SwipeBackLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ATListenerS653S0100000_49 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    public static final boolean onTouch$25(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        return LynxBaseInputView.m504createView$lambda4((LynxBaseInputView) aTListenerS653S0100000_49.l0, view, motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            case 13:
                return onTouch$13(this, view, motionEvent);
            case 14:
                return onTouch$14(this, view, motionEvent);
            case 15:
                return onTouch$15(this, view, motionEvent);
            case 16:
                return onTouch$16(this, view, motionEvent);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return onTouch$17(this, view, motionEvent);
            case 18:
                return onTouch$18(this, view, motionEvent);
            case 19:
                return onTouch$19(this, view, motionEvent);
            case 20:
                return onTouch$20(this, view, motionEvent);
            case 21:
                return onTouch$21(this, view, motionEvent);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return onTouch$22(this, view, motionEvent);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return onTouch$23(this, view, motionEvent);
            case 24:
                return onTouch$24(this, view, motionEvent);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return onTouch$25(this, view, motionEvent);
            case 26:
                return onTouch$26(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS653S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        return ((BaseRefreshLayout) aTListenerS653S0100000_49.l0).s;
    }

    public static final boolean onTouch$2(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        return ((com.bytedance.android.live.livepkaudience.view.BaseRefreshLayout) aTListenerS653S0100000_49.l0).s;
    }

    public static final boolean onTouch$3(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        return ((PkInviteUserListRefreshLayout) aTListenerS653S0100000_49.l0).r;
    }

    public static final boolean onTouch$10(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        AudioRecordAnimView audioRecordAnimView = ((AudioUI) aTListenerS653S0100000_49.l0).audioRecordAnimView;
        if (audioRecordAnimView != null) {
            Intrinsics.checkNotNull(motionEvent);
            audioRecordAnimView.LJ(motionEvent);
            return true;
        }
        return true;
    }

    public static final boolean onTouch$20(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((AbstractC2296211EnY) aTListenerS653S0100000_49.l0).LIZ();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        C1484260ocP.LIZLLL(((FormatLiveAudioUI) aTListenerS653S0100000_49.l0).TAG, "intercept other click when recording", false);
        return ((FormatLiveAudioUI) aTListenerS653S0100000_49.l0).isRecording;
    }

    public static final boolean onTouch$14(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        C1ES7 c1es7 = (C1ES7) aTListenerS653S0100000_49.l0;
        c1es7.getClass();
        if (motionEvent.getActionMasked() == 4) {
            C1ES8 c1es8 = c1es7.h;
            if (c1es8 != null) {
                c1es8.LIZIZ(c1es7);
                return true;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$15(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        C430450GnY c430450GnY;
        MutableLiveData<Unit> mutableLiveData;
        if (motionEvent != null && motionEvent.getAction() == 0 && (c430450GnY = ((C1EFX) aTListenerS653S0100000_49.l0).d) != null && (mutableLiveData = c430450GnY.h) != null) {
            mutableLiveData.setValue(Unit.INSTANCE);
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            ((C1EU7) aTListenerS653S0100000_49.l0).a.stopScroll();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            WebBottomSheetDialogFragment webBottomSheetDialogFragment = (WebBottomSheetDialogFragment) aTListenerS653S0100000_49.l0;
            webBottomSheetDialogFragment.canChangeCollapsible = true;
            webBottomSheetDialogFragment.getBehavior().LLJLLIL(false);
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            C1EF8 c1ef8 = (C1EF8) aTListenerS653S0100000_49.l0;
            c1ef8.F = true;
            c1ef8.getBehavior().LLJLLIL(false);
        }
        return false;
    }

    public static final boolean onTouch$9(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            C1EF9 c1ef9 = (C1EF9) aTListenerS653S0100000_49.l0;
            c1ef9.x = true;
            c1ef9.getBehavior().LLJLLIL(false);
        }
        return false;
    }

    public static final boolean onTouch$11(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4) {
            if (!TextSelectHelper.LIZ((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), ((TextSelectHelper) aTListenerS653S0100000_49.l0).LIZJ)) {
                if (TextSelectHelper.LIZ((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), ((TextSelectHelper) aTListenerS653S0100000_49.l0).LJI)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$12(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4) {
            if (!TextSelectHelper.LIZ((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), ((TextSelectHelper) aTListenerS653S0100000_49.l0).LIZJ)) {
                if (TextSelectHelper.LIZ((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), ((TextSelectHelper) aTListenerS653S0100000_49.l0).LJFF)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r3 < r1.i) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$18(Y.ATListenerS653S0100000_49 r5, android.view.View r6, android.view.MotionEvent r7) {
        /*
            float r0 = r7.getX()
            int r4 = (int) r0
            float r0 = r7.getY()
            int r3 = (int) r0
            int r0 = r7.getAction()
            r2 = 1
            if (r0 != 0) goto L22
            if (r4 < 0) goto L21
            java.lang.Object r1 = r5.l0
            com.bytedance.android.livesdk.popup.LiveBasePopup r1 = (com.bytedance.android.livesdk.popup.LiveBasePopup) r1
            int r0 = r1.h
            if (r4 >= r0) goto L21
            if (r3 < 0) goto L21
            int r0 = r1.i
            if (r3 < r0) goto L22
        L21:
            return r2
        L22:
            int r1 = r7.getAction()
            r0 = 4
            if (r1 != r0) goto L2a
            return r2
        L2a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS653S0100000_49.onTouch$18(Y.ATListenerS653S0100000_49, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r3 < r1.g) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$19(Y.ATListenerS653S0100000_49 r5, android.view.View r6, android.view.MotionEvent r7) {
        /*
            float r0 = r7.getX()
            int r4 = (int) r0
            float r0 = r7.getY()
            int r3 = (int) r0
            int r0 = r7.getAction()
            r2 = 1
            if (r0 != 0) goto L22
            if (r4 < 0) goto L21
            java.lang.Object r1 = r5.l0
            X.1ELy r1 = (X.AbstractC2284151ELy) r1
            int r0 = r1.f
            if (r4 >= r0) goto L21
            if (r3 < 0) goto L21
            int r0 = r1.g
            if (r3 < r0) goto L22
        L21:
            return r2
        L22:
            int r1 = r7.getAction()
            r0 = 4
            if (r1 != r0) goto L2a
            return r2
        L2a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS653S0100000_49.onTouch$19(Y.ATListenerS653S0100000_49, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r3 < r1.f) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$22(Y.ATListenerS653S0100000_49 r5, android.view.View r6, android.view.MotionEvent r7) {
        /*
            float r0 = r7.getX()
            int r4 = (int) r0
            float r0 = r7.getY()
            int r3 = (int) r0
            int r0 = r7.getAction()
            r2 = 1
            if (r0 != 0) goto L22
            if (r4 < 0) goto L21
            java.lang.Object r1 = r5.l0
            X.1EM1 r1 = (X.C1EM1) r1
            int r0 = r1.e
            if (r4 >= r0) goto L21
            if (r3 < 0) goto L21
            int r0 = r1.f
            if (r3 < r0) goto L22
        L21:
            return r2
        L22:
            int r1 = r7.getAction()
            r0 = 4
            if (r1 != r0) goto L2a
            return r2
        L2a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS653S0100000_49.onTouch$22(Y.ATListenerS653S0100000_49, android.view.View, android.view.MotionEvent):boolean");
    }

    public static final boolean onTouch$23(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4) {
            if (!Selector.LIZLLL((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), ((Selector) aTListenerS653S0100000_49.l0).LIZLLL)) {
                if (Selector.LIZLLL((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), ((Selector) aTListenerS653S0100000_49.l0).LJIIL.getContentView())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$24(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4) {
            if (!Selector.LIZLLL((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), ((Selector) aTListenerS653S0100000_49.l0).LIZLLL)) {
                if (Selector.LIZLLL((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), ((Selector) aTListenerS653S0100000_49.l0).LJIIJJI.getContentView())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$26(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        C1EP2 c1ep2 = (C1EP2) aTListenerS653S0100000_49.l0;
        c1ep2.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            TimonTransmit.android_view_View_removeCallbacks(c1ep2.c, c1ep2.f);
            return false;
        }
        if (action != 3 && action != 1) {
            return false;
        }
        TimonTransmit.android_view_View_postDelayed(c1ep2.c, c1ep2.f, 5000L);
        return false;
    }

    public static final boolean onTouch$4(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && ((LiveDrawerContainerDialog) aTListenerS653S0100000_49.l0).isShowing() && !((LiveDrawerContainerDialog) aTListenerS653S0100000_49.l0).isDrawerShowing()) {
            ALogger.e("LiveDrawerContainerDialog", "drawer state error! without continue show");
            ((LiveDrawerContainerDialog) aTListenerS653S0100000_49.l0).closeContainer();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        C1EP1 c1ep1 = (C1EP1) aTListenerS653S0100000_49.l0;
        c1ep1.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            TimonTransmit.android_view_View_removeCallbacks(c1ep1.c, c1ep1.f);
            return false;
        }
        if (action != 3 && action != 1) {
            return false;
        }
        TimonTransmit.android_view_View_postDelayed(c1ep1.c, c1ep1.f, 5000L);
        return false;
    }

    public static final boolean onTouch$17(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                C2295751Emo c2295751Emo = (C2295751Emo) aTListenerS653S0100000_49.l0;
                c2295751Emo.getClass();
                c2295751Emo.LIZ(AFLambdaS347S0000000_49.get$arr$(82));
                c2295751Emo.LIZIZ.clearAnimation();
                return false;
            }
            return false;
        }
        C2295751Emo c2295751Emo2 = (C2295751Emo) aTListenerS653S0100000_49.l0;
        c2295751Emo2.getClass();
        c2295751Emo2.LIZIZ(AFLambdaS347S0000000_49.get$arr$(83));
        c2295751Emo2.LIZIZ.startAnimation(AnimationUtils.loadAnimation(c2295751Emo2.LIZ, R.anim.detail_base_start_recode_click_scale));
        return false;
    }

    public static final boolean onTouch$16(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((SwipeBackLayout) aTListenerS653S0100000_49.l0).f13715t = motionEvent.getRawY();
            ((SwipeBackLayout) aTListenerS653S0100000_49.l0).w = motionEvent.getRawX();
        } else if (motionEvent.getAction() == 2) {
            ((SwipeBackLayout) aTListenerS653S0100000_49.l0).u = motionEvent.getRawY();
            ((SwipeBackLayout) aTListenerS653S0100000_49.l0).x = motionEvent.getRawX();
            SwipeBackLayout swipeBackLayout = (SwipeBackLayout) aTListenerS653S0100000_49.l0;
            swipeBackLayout.v = Math.abs(swipeBackLayout.u - swipeBackLayout.f13715t);
            SwipeBackLayout swipeBackLayout2 = (SwipeBackLayout) aTListenerS653S0100000_49.l0;
            swipeBackLayout2.f13715t = swipeBackLayout2.u;
            swipeBackLayout2.y = Math.abs(swipeBackLayout2.x - swipeBackLayout2.w);
            SwipeBackLayout swipeBackLayout3 = (SwipeBackLayout) aTListenerS653S0100000_49.l0;
            swipeBackLayout3.w = swipeBackLayout3.x;
            int i = C2297031Eos.LIZ[swipeBackLayout3.b.ordinal()];
            boolean z = true;
            if (i != 1 && i != 2) {
                if (i != 3 && i != 4) {
                    return false;
                }
                SwipeBackLayout swipeBackLayout4 = (SwipeBackLayout) aTListenerS653S0100000_49.l0;
                if (swipeBackLayout4.v >= swipeBackLayout4.y) {
                    z = false;
                }
                swipeBackLayout4.setEnablePullToBack(z);
                return false;
            }
            SwipeBackLayout swipeBackLayout5 = (SwipeBackLayout) aTListenerS653S0100000_49.l0;
            if (swipeBackLayout5.v <= swipeBackLayout5.y) {
                z = false;
            }
            swipeBackLayout5.setEnablePullToBack(z);
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (r8.getY() > ((com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r6.l0).u) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$21(Y.ATListenerS653S0100000_49 r6, android.view.View r7, android.view.MotionEvent r8) {
        /*
            int r2 = r8.getAction()
            r5 = 1
            r3 = 0
            if (r2 == 0) goto Lb2
            r4 = 10
            r1 = 0
            if (r2 == r5) goto L89
            r0 = 2
            if (r2 == r0) goto L3c
            r0 = 3
            if (r2 != r0) goto L3b
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            r0.getClass()
            java.lang.Object r2 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r2 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r2
            r2.u = r1
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r7)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            int r0 = r0.v
            int r1 = r1 - r0
            int r0 = java.lang.Math.abs(r1)
            if (r0 > r4) goto L39
            r5 = 0
        L39:
            r2.w = r5
        L3b:
            return r3
        L3c:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            X.1Eiw r0 = r0.a
            r4 = 0
            java.lang.String r2 = "mEditText"
            if (r0 != 0) goto L4b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r4
        L4b:
            boolean r0 = r0.canScrollVertically(r5)
            if (r0 != 0) goto L5f
            float r1 = r8.getY()
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            float r0 = r0.u
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L7f
        L5f:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            X.1Eiw r0 = r0.a
            if (r0 != 0) goto L87
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L6a:
            r0 = -1
            boolean r0 = r4.canScrollVertically(r0)
            if (r0 != 0) goto L3b
            float r1 = r8.getY()
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            float r0 = r0.u
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3b
        L7f:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            return r3
        L87:
            r4 = r0
            goto L6a
        L89:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            r0.getClass()
            java.lang.Object r2 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r2 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r2
            r2.u = r1
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r7)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            int r0 = r0.v
            int r1 = r1 - r0
            int r0 = java.lang.Math.abs(r1)
            if (r0 > r4) goto Laf
            r5 = 0
        Laf:
            r2.w = r5
            return r3
        Lb2:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r5)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r0 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r0
            r8.getX()
            r0.getClass()
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r1 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r1
            float r0 = r8.getY()
            r1.u = r0
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView r1 = (com.ss.android.ugc.aweme.poi.lynx.element.base.input.PoiLynxBaseInputView) r1
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r7)
            r1.v = r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS653S0100000_49.onTouch$21(Y.ATListenerS653S0100000_49, android.view.View, android.view.MotionEvent):boolean");
    }

    public static final boolean onTouch$13(ATListenerS653S0100000_49 aTListenerS653S0100000_49, View view, MotionEvent motionEvent) {
        Function2<? super View, ? super MotionEvent, Unit> function2;
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).getClass();
                        if (motionEvent.getX() == 0.0f && motionEvent.getY() == 0.0f) {
                            return false;
                        }
                        if (QmiHandler.hasMessages2(((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJIIIZ, 9527)) {
                            QmiHandler.removeMessages2(((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJIIIZ, 9527);
                        }
                        ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LIZ(false);
                        return true;
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(motionEvent.getX());
                    sb.append(", ");
                    sb.append(((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJI);
                    sb.append(", ");
                    sb.append(motionEvent.getY());
                    sb.append(", ");
                    sb.append(((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJII);
                    sb.append(", ");
                    sb.append(((Number) ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJIIIIZZ.getValue()).intValue());
                    IMLog.LIZIZ("LongPressEventDelegate", StringBuilderCache.release(sb));
                    if ((Math.abs(motionEvent.getX() - ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJI) > ((Number) ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJIIIIZZ.getValue()).intValue() || Math.abs(motionEvent.getY() - ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJII) > ((Number) ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJIIIIZZ.getValue()).intValue()) && (function2 = ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJIIL) != null) {
                        function2.invoke(view, motionEvent);
                        return true;
                    }
                }
            } else {
                ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).getClass();
                LongPressEventDelegate longPressEventDelegate = (LongPressEventDelegate) aTListenerS653S0100000_49.l0;
                if (longPressEventDelegate.LIZLLL != null) {
                    if (QmiHandler.hasMessages2(longPressEventDelegate.LJIIIZ, 9527)) {
                        LongPressEventDelegate longPressEventDelegate2 = (LongPressEventDelegate) aTListenerS653S0100000_49.l0;
                        if (longPressEventDelegate2.LJFF) {
                            longPressEventDelegate2.LIZ.performClick();
                        }
                        QmiHandler.removeMessages2(((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJIIIZ, 9527);
                    }
                } else {
                    longPressEventDelegate.LIZ.performClick();
                }
                ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LIZ(false);
                return true;
            }
        } else {
            ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).getClass();
            ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJI = motionEvent.getX();
            ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LJII = motionEvent.getY();
            ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).getClass();
            LongPressEventDelegate longPressEventDelegate3 = (LongPressEventDelegate) aTListenerS653S0100000_49.l0;
            if (longPressEventDelegate3.LIZLLL != null) {
                C1EVE c1eve = longPressEventDelegate3.LJIIIZ;
                c1eve.sendMessageDelayed(Message.obtain(c1eve, 9527), ((LongPressEventDelegate) aTListenerS653S0100000_49.l0).LIZJ);
            }
            LongPressEventDelegate longPressEventDelegate4 = (LongPressEventDelegate) aTListenerS653S0100000_49.l0;
            longPressEventDelegate4.LJFF = true;
            longPressEventDelegate4.LIZ(true);
        }
        return true;
    }
}
