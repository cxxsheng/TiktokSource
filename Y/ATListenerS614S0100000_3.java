package Y;

import X.AbstractC15869063c;
import X.C061L;
import X.C061N;
import X.C061V;
import X.C06OO;
import X.C06SP;
import X.C06U5;
import X.C1533805sj;
import X.C1558905wm;
import X.C1572805z1;
import X.C1575705zU;
import X.C1797806uD;
import X.C1EL5;
import X.InterfaceC1543705uK;
import X.InterfaceC1543805uL;
import X.InterfaceC1558405wh;
import X.InterfaceC1558805wl;
import X.InterfaceC1561905xG;
import X.InterfaceC1562005xH;
import X.InterfaceC1572905z2;
import X.InterfaceC1642506Om;
import X.InterfaceC1642606On;
import X.InterfaceC1876807Gp;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.panel.AnchorBizPanelTetris;
import com.bytedance.android.live.componentsmarket.impl.components.titledetail.LiveTitleDetailWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitMediaReviewFragment;
import com.bytedance.android.livesdk.chatroom.event.ForbidScrollEvent;
import com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarUnfoldedVSMsgBoardBehavior;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.AutoFallbackHybridComponentContainer;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotObserveWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.VSLiveDetailWidget;
import com.ss.android.ugc.aweme.discover.widget.SearchFlexLayout;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshLoadingDialog;
import com.ss.android.ugc.aweme.school.detail.ui.SchoolDetailFlexLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ATListenerS614S0100000_3 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    public static final boolean onTouch$12(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        return ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).lambda$new$73(view, motionEvent);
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
            default:
                return false;
        }
    }

    public ATListenerS614S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ATListenerS614S0100000_3(AbsInteractionFragment absInteractionFragment, int i) {
        this.$t = i;
        if (7 - i != 0) {
            this.l0 = absInteractionFragment;
        } else {
            this.l0 = absInteractionFragment;
        }
    }

    public static final boolean onTouch$0(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        return ((AnchorBizPanelTetris) aTListenerS614S0100000_3.l0).LJJJJLL(motionEvent);
    }

    public static final boolean onTouch$11(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        ((AutoFallbackHybridComponentContainer) aTListenerS614S0100000_3.l0).getClass();
        if (motionEvent != null) {
            motionEvent.getAction();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$14(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        GestureDetector gestureDetector = ((LandscapeQuickShotObserveWidget) aTListenerS614S0100000_3.l0).i;
        if (gestureDetector != null) {
            Intrinsics.checkNotNull(motionEvent);
            gestureDetector.onTouchEvent(motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        ((AnchorPortraitMediaReviewFragment) aTListenerS614S0100000_3.l0).mGestureDetector.onTouchEvent(motionEvent);
        return false;
    }

    public static final boolean onTouch$5(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        C061L c061l = ((AudiencePortraitInteractionFragment) aTListenerS614S0100000_3.l0).mLinkMultiControlWidget;
        if (c061l != null) {
            c061l.onRoomRootViewTouchEvent(view, motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$15(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        InterfaceC1876807Gp interfaceC1876807Gp;
        com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = (com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer) aTListenerS614S0100000_3.l0;
        autoFallbackHybridComponentContainer.getClass();
        if (motionEvent != null && motionEvent.getAction() == 0 && (interfaceC1876807Gp = autoFallbackHybridComponentContainer.e) != null) {
            interfaceC1876807Gp.onTouchDown();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$18(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        if (((AutoRefreshLoadingDialog) aTListenerS614S0100000_3.l0).isShowing()) {
            ((AutoRefreshLoadingDialog) aTListenerS614S0100000_3.l0).dismiss();
            View.OnClickListener onClickListener = ((AutoRefreshLoadingDialog) aTListenerS614S0100000_3.l0).mClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean onTouch$9(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        InterfaceC1562005xH interfaceC1562005xHLJIIIIZZ;
        LayerContext componentContext = ((C1575705zU) aTListenerS614S0100000_3.l0).getComponentContext();
        if (componentContext != null && (interfaceC1562005xHLJIIIIZZ = C1572805z1.LJIIIIZZ(componentContext)) != null) {
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNull(motionEvent);
            interfaceC1562005xHLJIIIIZZ.onRoomRootViewTouchEvent(view, motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            RxBus.LIZJ().LIZ(new ForbidScrollEvent());
        }
        LiveTitleDetailWidget liveTitleDetailWidget = (LiveTitleDetailWidget) aTListenerS614S0100000_3.l0;
        Intrinsics.checkNotNull(motionEvent);
        liveTitleDetailWidget.a.onTouchEvent(motionEvent);
        return true;
    }

    public static final boolean onTouch$16(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            RxBus.LIZJ().LIZ(new ForbidScrollEvent());
        }
        VSLiveDetailWidget vSLiveDetailWidget = (VSLiveDetailWidget) aTListenerS614S0100000_3.l0;
        Intrinsics.checkNotNull(motionEvent);
        vSLiveDetailWidget.a.onTouchEvent(motionEvent);
        return true;
    }

    public static final boolean onTouch$17(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            InterfaceC1642606On searchFlexItem = ((SearchFlexLayout) aTListenerS614S0100000_3.l0).getSearchFlexItem();
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            searchFlexItem.onClick(((Integer) tag).intValue());
        }
        return true;
    }

    public static final boolean onTouch$19(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            InterfaceC1642506Om searchFlexItem = ((SchoolDetailFlexLayout) aTListenerS614S0100000_3.l0).getSearchFlexItem();
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            searchFlexItem.onClick(((Integer) tag).intValue());
        }
        return true;
    }

    public static final boolean onTouch$2(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            RxBus.LIZJ().LIZ(new ForbidScrollEvent());
        }
        LiveTitleDetailWidget liveTitleDetailWidget = (LiveTitleDetailWidget) aTListenerS614S0100000_3.l0;
        Intrinsics.checkNotNull(motionEvent);
        liveTitleDetailWidget.a.onTouchEvent(motionEvent);
        return true;
    }

    public static final boolean onTouch$20(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C06SP c06sp = (C06SP) aTListenerS614S0100000_3.l0;
            Intrinsics.checkNotNull(view);
            c06sp.getClass();
            C06SP.LIZ(view, false);
            return false;
        }
        C06SP c06sp2 = (C06SP) aTListenerS614S0100000_3.l0;
        Intrinsics.checkNotNull(view);
        c06sp2.getClass();
        C06SP.LIZ(view, true);
        return false;
    }

    public static final boolean onTouch$21(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C06U5 c06u5 = (C06U5) aTListenerS614S0100000_3.l0;
            Intrinsics.checkNotNull(view);
            c06u5.getClass();
            C06U5.LIZ(view, false);
            return false;
        }
        C06U5 c06u52 = (C06U5) aTListenerS614S0100000_3.l0;
        Intrinsics.checkNotNull(view);
        c06u52.getClass();
        C06U5.LIZ(view, true);
        return false;
    }

    public static final boolean onTouch$3(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        C061L c061l = ((AnchorPortraitInteractionFragment) aTListenerS614S0100000_3.l0).mLinkMultiControlWidget;
        if (c061l != null) {
            c061l.onRoomRootViewTouchEvent(view, motionEvent);
        }
        ((AnchorPortraitInteractionFragment) aTListenerS614S0100000_3.l0).mLinkWidgetDelegate.onRoomRootViewTouchEvent(view, motionEvent);
        AbstractC15869063c abstractC15869063c = ((AnchorPortraitInteractionFragment) aTListenerS614S0100000_3.l0).mMediaLinkControlWidget;
        if (abstractC15869063c != null) {
            abstractC15869063c.onRoomRootViewTouchEvent(view, motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$10(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        C06OO c06ooLIZ;
        View view2;
        LayerContext componentContext;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1543805uL interfaceC1543805uL;
        InterfaceC1572905z2 interfaceC1572905z2LIZ2;
        InterfaceC1543705uK interfaceC1543705uK;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            LayerContext componentContext2 = ((GestureWidget) aTListenerS614S0100000_3.l0).getComponentContext();
            if (componentContext2 != null && (interfaceC1572905z2LIZ2 = componentContext2.LIZ()) != null && (interfaceC1543705uK = (InterfaceC1543705uK) interfaceC1572905z2LIZ2.getAbility(InterfaceC1543705uK.class)) != null) {
                interfaceC1543705uK.dismissInputDialog();
            }
            if (((GestureWidget) aTListenerS614S0100000_3.l0).isAnchor() && (componentContext = ((GestureWidget) aTListenerS614S0100000_3.l0).getComponentContext()) != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1543805uL = (InterfaceC1543805uL) interfaceC1572905z2LIZ.getAbility(InterfaceC1543805uL.class)) != null) {
                interfaceC1543805uL.hideKeyboard();
            }
            InterfaceC1558805wl interfaceC1558805wl = ((GestureWidget) aTListenerS614S0100000_3.l0).b;
            if (interfaceC1558805wl != null && (c06ooLIZ = C1558905wm.LIZ(interfaceC1558805wl)) != null && (view2 = c06ooLIZ.LJI) != null) {
                view2.setVisibility(8);
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$13(Y.ATListenerS614S0100000_3 r4, android.view.View r5, android.view.MotionEvent r6) {
        /*
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.chatroom.widget.FullInterceptTouchTetris r0 = (com.bytedance.android.livesdk.chatroom.widget.FullInterceptTouchTetris) r0
            java.lang.Class<X.067M> r1 = X.C067M.class
            r0.getClass()
            X.067P r0 = r0.getProcessChains$tetris_release()
            X.067Q r1 = r0.LIZ(r1)
            r3 = 0
            if (r1 == 0) goto L27
            X.061V r0 = new X.061V
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r0.<init>(r5, r6)
            boolean r1 = r1.LIZ(r0)
            r0 = 1
            if (r1 != r0) goto L27
        L26:
            return r3
        L27:
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.chatroom.widget.FullInterceptTouchTetris r0 = (com.bytedance.android.livesdk.chatroom.widget.FullInterceptTouchTetris) r0
            com.bytedance.android.live.core.tetris.layer.LayerContext r0 = r0.LJJIJIIJI()
            X.05y8 r0 = (X.C1567305y8) r0
            X.06Ny r0 = r0.LJIIJJI
            if (r0 == 0) goto L5b
            X.04Zy r2 = r0.al1()
        L39:
            int r0 = r6.getAction()
            if (r0 != 0) goto L4c
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.chatroom.widget.FullInterceptTouchTetris r0 = (com.bytedance.android.livesdk.chatroom.widget.FullInterceptTouchTetris) r0
            android.view.View r1 = r0.LJJIJIIJIL()
            r0 = 8
            r1.setVisibility(r0)
        L4c:
            if (r2 == 0) goto L26
            java.lang.Object r0 = r2.getValue()
            android.view.View$OnTouchListener r0 = (android.view.View.OnTouchListener) r0
            if (r0 == 0) goto L26
            boolean r3 = r0.onTouch(r5, r6)
            return r3
        L5b:
            r2 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS614S0100000_3.onTouch$13(Y.ATListenerS614S0100000_3, android.view.View, android.view.MotionEvent):boolean");
    }

    public static final boolean onTouch$6(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    view.setAlpha(1.0f);
                    return false;
                }
                return false;
            }
            view.setAlpha(1.0f);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ReplayToolbarUnfoldedVSMsgBoardBehavior replayToolbarUnfoldedVSMsgBoardBehavior = (ReplayToolbarUnfoldedVSMsgBoardBehavior) aTListenerS614S0100000_3.l0;
            if (jCurrentTimeMillis - replayToolbarUnfoldedVSMsgBoardBehavior.f < replayToolbarUnfoldedVSMsgBoardBehavior.g) {
                return true;
            }
            replayToolbarUnfoldedVSMsgBoardBehavior.f = jCurrentTimeMillis;
            if (motionEvent.getEventTime() - motionEvent.getDownTime() >= ViewConfiguration.getLongPressTimeout()) {
                return false;
            }
            ((ReplayToolbarUnfoldedVSMsgBoardBehavior) aTListenerS614S0100000_3.l0).LIZJ(view, "active");
            return true;
        }
        view.setAlpha(0.7f);
        return false;
    }

    public static final boolean onTouch$8(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1561905xG interfaceC1561905xG;
        InterfaceC1558405wh interfaceC1558405whLJII;
        InterfaceC1562005xH interfaceC1562005xHLJIIIIZZ;
        LayerContext componentContext = ((C061N) aTListenerS614S0100000_3.l0).getComponentContext();
        if (componentContext != null && (interfaceC1562005xHLJIIIIZZ = C1572805z1.LJIIIIZZ(componentContext)) != null) {
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNull(motionEvent);
            interfaceC1562005xHLJIIIIZZ.onRoomRootViewTouchEvent(view, motionEvent);
        }
        LayerContext componentContext2 = ((C061N) aTListenerS614S0100000_3.l0).getComponentContext();
        if (componentContext2 != null && (interfaceC1558405whLJII = C1572805z1.LJII(componentContext2)) != null) {
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNull(motionEvent);
            interfaceC1558405whLJII.onRoomRootViewTouchEvent(view, motionEvent);
        }
        LayerContext componentContext3 = ((C061N) aTListenerS614S0100000_3.l0).getComponentContext();
        if (componentContext3 != null && (interfaceC1572905z2LIZ = componentContext3.LIZ()) != null && (interfaceC1561905xG = (InterfaceC1561905xG) interfaceC1572905z2LIZ.getAbility(InterfaceC1561905xG.class)) != null) {
            interfaceC1561905xG.onRoomRootViewTouchEvent(view, motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS614S0100000_3 aTListenerS614S0100000_3, View view, MotionEvent motionEvent) {
        boolean z;
        AbsInteractionFragment absInteractionFragment = (AbsInteractionFragment) aTListenerS614S0100000_3.l0;
        if (absInteractionFragment.mLastX != 0.0f) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            AbsInteractionFragment absInteractionFragment2 = (AbsInteractionFragment) aTListenerS614S0100000_3.l0;
            absInteractionFragment.onAudienceScroll(x, y, absInteractionFragment2.mLastX, absInteractionFragment2.mLastY, absInteractionFragment2.mStartX, absInteractionFragment2.mStartY);
        } else {
            absInteractionFragment.mStartY = motionEvent.getY();
            ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mStartX = motionEvent.getX();
        }
        ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mLastX = motionEvent.getX();
        ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mLastY = motionEvent.getY();
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            C1EL5.LIZ(((AbsInteractionFragment) aTListenerS614S0100000_3.l0).getActivity());
            AbsInteractionFragment absInteractionFragment3 = (AbsInteractionFragment) aTListenerS614S0100000_3.l0;
            absInteractionFragment3.mLastX = 0.0f;
            absInteractionFragment3.mLastY = 0.0f;
            absInteractionFragment3.mStartX = 0.0f;
            absInteractionFragment3.mStartY = 0.0f;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mIsMoved = false;
            } else {
                AbsInteractionFragment absInteractionFragment4 = (AbsInteractionFragment) aTListenerS614S0100000_3.l0;
                absInteractionFragment4.mLastX = 0.0f;
                if (Math.abs(absInteractionFragment4.mFirstX - motionEvent.getX()) > 30.0f || Math.abs(((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mFirstY - motionEvent.getY()) > 30.0f) {
                    ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mIsMoved = true;
                }
                ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mIsMoved = false;
            }
        } else {
            ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mFirstX = motionEvent.getX();
            ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mFirstY = motionEvent.getY();
            ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).hasCanceled = false;
        }
        if (((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mIsAnchor.booleanValue() && C1797806uD.LIZ()) {
            ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).handleFlingEvent(motionEvent);
        }
        AbsInteractionFragment absInteractionFragment5 = (AbsInteractionFragment) aTListenerS614S0100000_3.l0;
        if (motionEvent.getAction() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!absInteractionFragment5.isShowStickerView(z) && !((AbsInteractionFragment) aTListenerS614S0100000_3.l0).isHandleEvent(motionEvent)) {
            AbsInteractionFragment absInteractionFragment6 = (AbsInteractionFragment) aTListenerS614S0100000_3.l0;
            if (absInteractionFragment6.mGestureDetector != null) {
                ScaleGestureDetector scaleGestureDetector = absInteractionFragment6.mScaleGestureDetector;
                if (scaleGestureDetector != null) {
                    scaleGestureDetector.onTouchEvent(motionEvent);
                    if (((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mScaleGestureDetector.isInProgress()) {
                        ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).hasCanceled = true;
                    }
                }
                if (((AbsInteractionFragment) aTListenerS614S0100000_3.l0).hasCanceled) {
                    ALogger.i("AbsInteractionFragment", "mScaleGestureDetector intercept event");
                    motionEvent.setAction(3);
                }
                if (!((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mGestureDetector.onTouchEvent(motionEvent) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
                    ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).onAudienceUp();
                }
            }
        }
        C1533805sj c1533805sj = ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mLiveRecordGestureHelper;
        if (c1533805sj != null) {
            c1533805sj.onTouchEvent(motionEvent);
        }
        for (View.OnTouchListener onTouchListener : ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mTouchListeners) {
            if (onTouchListener != null) {
                onTouchListener.onTouch(view, motionEvent);
            }
        }
        if (((AbsInteractionFragment) aTListenerS614S0100000_3.l0).mTouchEventProcessorChain.LIZ(new C061V(view, motionEvent))) {
            return false;
        }
        for (View.OnTouchListener onTouchListener2 : ((AbsInteractionFragment) aTListenerS614S0100000_3.l0).dataContext.Zl1().getValue()) {
            if (onTouchListener2 != null) {
                return onTouchListener2.onTouch(view, motionEvent);
            }
        }
        return false;
    }
}
