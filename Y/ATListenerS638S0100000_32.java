package Y;

import X.C0AE9;
import X.C1486800ogV;
import X.C1582740rBF;
import X.C1623960sFj;
import X.C1624220sG9;
import X.C1643980sm1;
import X.C1646440spz;
import X.C1648290ssy;
import X.C1648520stL;
import X.C1652640szz;
import X.C2398081InT;
import X.C2398091InU;
import X.C2398101InV;
import X.C2398141InZ;
import X.C274780Aj3;
import X.C971410bHE;
import X.InterfaceC1623900sFd;
import X.InterfaceC1650740swv;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.messagewindow.business.card.BottomRightCommonCard;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Position;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget;
import com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListCacheRepo;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService;
import com.bytedance.android.livesdk.gift.platform.format.panel.viewholder.FormatGiftDialogViewHolder;
import com.bytedance.android.livesdk.gift.vs.panel.viewholder.VSGiftDialogViewHolder;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view.PSSelectedMsgView;
import com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ATListenerS638S0100000_32 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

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
            default:
                return false;
        }
    }

    public ATListenerS638S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$7(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View view, MotionEvent motionEvent) {
        return ((C1582740rBF) aTListenerS638S0100000_32.l0).j;
    }

    public static final boolean onTouch$1(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View view, MotionEvent motionEvent) {
        ((BottomRightBannerWidget) aTListenerS638S0100000_32.l0).f6376m.onTouchEvent(motionEvent);
        return false;
    }

    public static final boolean onTouch$11(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            ((BaseBannerWidget) aTListenerS638S0100000_32.l0).g.onTouchEvent(motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$10(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            ((PSSelectedMsgView) aTListenerS638S0100000_32.l0).e = false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return ((BigGiftComboDialog) aTListenerS638S0100000_32.l0).touchController.LIZIZ(event, v);
    }

    public static final boolean onTouch$6(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 3) {
                ((MentionSectionController) aTListenerS638S0100000_32.l0).n = false;
            }
            return false;
        }
        if (((MentionSectionController) aTListenerS638S0100000_32.l0).n) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_comment_expansion_mention_list_slide", null, IRoom.class, C274780Aj3.class);
        }
        ((MentionSectionController) aTListenerS638S0100000_32.l0).n = false;
        return false;
    }

    public static final boolean onTouch$9(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (!((MessageListScrollManager) aTListenerS638S0100000_32.l0).LIZ.canScrollVertically(1)) {
                ((MessageListScrollManager) aTListenerS638S0100000_32.l0).LJ(MessageListScrollManager.ScrollState.AutoScroll);
                return false;
            }
            ((MessageListScrollManager) aTListenerS638S0100000_32.l0).LJ(MessageListScrollManager.ScrollState.Focus);
            ((MessageListScrollManager) aTListenerS638S0100000_32.l0).LIZ();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View view, MotionEvent motionEvent) {
        Integer num;
        String str;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
            BottomRightCommonCard bottomRightCommonCard = (BottomRightCommonCard) aTListenerS638S0100000_32.l0;
            if (interfaceC1623900sFdLIZ != null) {
                C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_click");
                c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
                C0AE9 c0ae9 = bottomRightCommonCard.f6004m;
                if (c0ae9 != null) {
                    num = c0ae9.a;
                } else {
                    num = null;
                }
                c1624220sG9.LIZIZ(num, "type");
                if (view.getBottom() - motionEvent.getY() != 0.0f && (view.getBottom() - view.getTop()) / (view.getBottom() - motionEvent.getY()) > 4.0f) {
                    str = "action";
                } else {
                    str = "picture";
                }
                c1624220sG9.LIZIZ(str, "click_area");
                interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
            }
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View view, MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            ToolbarGiftBehavior toolbarGiftBehavior = (ToolbarGiftBehavior) aTListenerS638S0100000_32.l0;
            toolbarGiftBehavior.getClass();
            if (C1646440spz.LJIIIIZZ().LIZJ() == 2) {
                ((GiftListCacheRepo) C1486800ogV.LIZ(GiftListCacheRepo.class)).LJIIIZ();
            }
            if (C1646440spz.LJIILIIL().LJII()) {
                toolbarGiftBehavior.K = System.currentTimeMillis();
                GiftListPreLoadService giftListPreLoadService = toolbarGiftBehavior.e;
                C971410bHE c971410bHE = GiftListPreLoadService.i;
                giftListPreLoadService.LIZ(3, null, true);
            }
            GiftPanelViewPreloadService giftPanelViewPreloadService = toolbarGiftBehavior.f;
            GiftPanelViewPreloadService.PreloadSource preloadSource = GiftPanelViewPreloadService.PreloadSource.CLICK_ACTION_DOWN;
            giftPanelViewPreloadService.LIZIZ(preloadSource);
            toolbarGiftBehavior.f.LIZJ(preloadSource);
            HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
            GiftPreloadManager.LIZIZ(C1643980sm1.LIZ);
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View v, MotionEvent event) {
        AbsPanel<?> absPanelLIZIZ;
        AbsPanel<?> absPanelLIZIZ2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        FormatGiftDialogViewHolder formatGiftDialogViewHolder = (FormatGiftDialogViewHolder) aTListenerS638S0100000_32.l0;
        formatGiftDialogViewHolder.getClass();
        if (((C1648520stL.LJ() instanceof C2398101InV) || (C1648520stL.LJ() instanceof C2398081InT) || (C1648520stL.LJ() instanceof C2398091InU) || (C1648520stL.LJ() instanceof C1652640szz)) && (absPanelLIZIZ = C1648520stL.LIZIZ()) != null && absPanelLIZIZ.LIZJ() == formatGiftDialogViewHolder.b.LIZJ()) {
            return formatGiftDialogViewHolder.w2(v, event, 2, 0, 1);
        }
        if ((C1648520stL.LJ() instanceof C2398141InZ) && (absPanelLIZIZ2 = C1648520stL.LIZIZ()) != null && absPanelLIZIZ2.LIZJ() == formatGiftDialogViewHolder.b.LIZJ()) {
            return formatGiftDialogViewHolder.w2(v, event, 2, 3, 2);
        }
        return formatGiftDialogViewHolder.w2(v, event, 1, 0, 0);
    }

    public static final boolean onTouch$5(ATListenerS638S0100000_32 aTListenerS638S0100000_32, View v, MotionEvent event) {
        AbsPanel<?> absPanelLIZLLL;
        AbsPanel<?> absPanelLIZLLL2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        VSGiftDialogViewHolder vSGiftDialogViewHolder = (VSGiftDialogViewHolder) aTListenerS638S0100000_32.l0;
        vSGiftDialogViewHolder.getClass();
        if (((C1648290ssy.LJIIIIZZ() instanceof C2398101InV) || (C1648290ssy.LJIIIIZZ() instanceof C2398081InT) || (C1648290ssy.LJIIIIZZ() instanceof C2398091InU) || (C1648290ssy.LJIIIIZZ() instanceof C1652640szz)) && (absPanelLIZLLL = C1648290ssy.LIZLLL()) != null && absPanelLIZLLL.LIZJ() == vSGiftDialogViewHolder.b.LIZJ()) {
            return vSGiftDialogViewHolder.A2(v, event, 2, 0, 1);
        }
        if ((C1648290ssy.LJIIIIZZ() instanceof C2398141InZ) && (absPanelLIZLLL2 = C1648290ssy.LIZLLL()) != null && absPanelLIZLLL2.LIZJ() == vSGiftDialogViewHolder.b.LIZJ()) {
            return vSGiftDialogViewHolder.A2(v, event, 2, 3, 2);
        }
        return vSGiftDialogViewHolder.A2(v, event, 1, 0, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        if (r1 != 3) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$8(Y.ATListenerS638S0100000_32 r8, android.view.View r9, android.view.MotionEvent r10) {
        /*
            java.lang.Object r1 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r1 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r1
            boolean r0 = r1.i
            r3 = 1
            if (r0 != 0) goto L76
            boolean r0 = r1.getDisable()
            if (r0 != 0) goto L76
            int r1 = r10.getAction()
            if (r1 == 0) goto La5
            r7 = 0
            if (r1 == r3) goto L92
            r6 = 2
            if (r1 == r6) goto L1f
            r0 = 3
            if (r1 == r0) goto L92
        L1e:
            return r3
        L1f:
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r0 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r0
            float r5 = r0.j
            float r2 = r10.getRawY()
            java.lang.Object r1 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r1 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r1
            float r0 = r1.k
            float r2 = r2 - r0
            float r5 = r5 + r2
            float[] r1 = r1.g
            r0 = r1[r6]
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L57
            r0 = r1[r7]
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L57
            r9.setY(r5)
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r0 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r0
            X.0rm9 r4 = r0.d
            if (r4 == 0) goto L57
            float r2 = (float) r3
            float[] r0 = r0.g
            r1 = r0[r7]
            r0 = r0[r6]
            float r1 = r1 - r0
            float r5 = r5 / r1
            float r2 = r2 - r5
            r4.LIZIZ(r2)
        L57:
            java.lang.Object r4 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r4 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r4
            int r2 = r4.LIZ()
            int r0 = r4.f
            if (r0 == r2) goto L1e
            r4.f = r2
            android.widget.TextView r1 = r4.c
            java.lang.String[] r0 = r4.h
            r0 = r0[r2]
            r1.setText(r0)
            X.0rm9 r0 = r4.d
            if (r0 == 0) goto L1e
            r0.LIZ(r2)
            return r3
        L76:
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r0 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r0
            boolean r0 = r0.getDisable()
            if (r0 == 0) goto L1e
            int r0 = r10.getAction()
            if (r0 != 0) goto L1e
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r0 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r0
            X.0QQC r0 = r0.e
            if (r0 == 0) goto L1e
            r0.LIZ()
            return r3
        L92:
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r0 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r0
            r0.requestDisallowInterceptTouchEvent(r7)
            java.lang.Object r1 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r1 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r1
            int r0 = r1.LIZ()
            r1.LIZIZ(r0, r3)
            return r3
        La5:
            java.lang.Object r0 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r0 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r0
            r0.requestDisallowInterceptTouchEvent(r3)
            java.lang.Object r1 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r1 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r1
            float r0 = r10.getRawY()
            r1.k = r0
            java.lang.Object r2 = r8.l0
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r2 = (com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) r2
            float[] r1 = r2.g
            int r0 = r2.f
            r0 = r1[r0]
            r2.j = r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS638S0100000_32.onTouch$8(Y.ATListenerS638S0100000_32, android.view.View, android.view.MotionEvent):boolean");
    }
}
