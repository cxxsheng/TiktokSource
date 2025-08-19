package Y;

import X.C0B26;
import X.C0B3L;
import X.C0B3X;
import X.C0BBC;
import X.C0BCB;
import X.C0BE0;
import X.C0BKC;
import X.C0BPA;
import X.C1223760hqF;
import X.C1621630sBy;
import X.C285800B1z;
import X.InterfaceC309000Bx9;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.shoot.permission.SystemPermissionComponent;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabliveGuideFragment;
import com.bytedance.android.livesdk.flow.LiveMobileFlowDialog;
import com.bytedance.android.livesdk.flow.LiveMobileFlowDialogNew;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.SingleLineShortLyricsView;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ATListenerS616S0100000_6 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS616S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        VideoTalkSettingFragment videoTalkSettingFragment = (VideoTalkSettingFragment) aTListenerS616S0100000_6.l0;
        Intrinsics.checkNotNull(motionEvent);
        return videoTalkSettingFragment.TV(true, view, motionEvent);
    }

    public static final boolean onTouch$13(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        ((C285800B1z) aTListenerS616S0100000_6.l0).LJII();
        return false;
    }

    public static final boolean onTouch$17(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        return ((C0B26) aTListenerS616S0100000_6.l0).q.onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$2(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        VideoTalkSettingFragment videoTalkSettingFragment = (VideoTalkSettingFragment) aTListenerS616S0100000_6.l0;
        Intrinsics.checkNotNull(motionEvent);
        return videoTalkSettingFragment.TV(false, view, motionEvent);
    }

    public static final boolean onTouch$4(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((C0BBC) aTListenerS616S0100000_6.l0).vV(false);
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = ((LiveInnerTabliveGuideFragment) aTListenerS616S0100000_6.l0).uV();
        if (liveInnerTabGuideManagerUV != null) {
            Disposable disposable = liveInnerTabGuideManagerUV.e;
            if (disposable != null) {
                disposable.dispose();
            }
            liveInnerTabGuideManagerUV.e = null;
            return false;
        }
        return false;
    }

    public static final boolean onTouch$10(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((C0BCB) aTListenerS616S0100000_6.l0).f.setAlpha(0.75f);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        ((C0BCB) aTListenerS616S0100000_6.l0).f.setAlpha(1.0f);
        return false;
    }

    public static final boolean onTouch$11(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        C1223760hqF c1223760hqF = (C1223760hqF) aTListenerS616S0100000_6.l0;
        Intrinsics.checkNotNull(motionEvent);
        c1223760hqF.getClass();
        if (motionEvent.getAction() == 1) {
            View view2 = c1223760hqF.LJI;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (x < view2.getLeft() || x > view2.getRight() || y < view2.getTop() || y > view2.getBottom()) {
                ((C1223760hqF) aTListenerS616S0100000_6.l0).LIZ(PinTopDismissReason.CLOSE);
            }
        }
        return true;
    }

    public static final boolean onTouch$14(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((C0BPA) aTListenerS616S0100000_6.l0).itemView.setAlpha(1.0f);
            return false;
        }
        ((C0BPA) aTListenerS616S0100000_6.l0).itemView.setAlpha(0.75f);
        return false;
    }

    public static final boolean onTouch$15(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        C0B3L c0b3l = (C0B3L) aTListenerS616S0100000_6.l0;
        c0b3l.getClass();
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2 && motionEvent.getAction() != 1) {
            c0b3l.c.getParent().requestDisallowInterceptTouchEvent(true);
            return false;
        }
        c0b3l.c.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public static final boolean onTouch$6(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            LiveMobileFlowDialog liveMobileFlowDialog = (LiveMobileFlowDialog) aTListenerS616S0100000_6.l0;
            liveMobileFlowDialog.okView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(liveMobileFlowDialog.getContext().getResources(), R.color.__res_0x7f061c5d));
            return false;
        }
        LiveMobileFlowDialog liveMobileFlowDialog2 = (LiveMobileFlowDialog) aTListenerS616S0100000_6.l0;
        liveMobileFlowDialog2.okView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(liveMobileFlowDialog2.getContext().getResources(), R.color.__res_0x7f061c5e));
        return false;
    }

    public static final boolean onTouch$7(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((LiveMobileFlowDialog) aTListenerS616S0100000_6.l0).buyFlowView.setAlpha(1.0f);
            return false;
        }
        ((LiveMobileFlowDialog) aTListenerS616S0100000_6.l0).buyFlowView.setAlpha(0.5f);
        return false;
    }

    public static final boolean onTouch$8(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((LiveMobileFlowDialogNew) aTListenerS616S0100000_6.l0).buyFlowView.setAlpha(1.0f);
            return false;
        }
        ((LiveMobileFlowDialogNew) aTListenerS616S0100000_6.l0).buyFlowView.setAlpha(0.5f);
        return false;
    }

    public static final boolean onTouch$9(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((FrameLayout) aTListenerS616S0100000_6.l0);
            ((FrameLayout) aTListenerS616S0100000_6.l0).setVisibility(8);
        }
        ECLogService.INSTANCE.tag("lgz_log_debug").d("gestureContainer touch");
        return false;
    }

    public static final boolean onTouch$0(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        Iterator it = ((ArrayList) ((SystemPermissionComponent) aTListenerS616S0100000_6.l0).LJFF).iterator();
        while (it.hasNext()) {
            View view2 = (View) ((Function0) ((Pair) it.next()).getFirst()).invoke();
            if (view2 != null) {
                SystemPermissionComponent systemPermissionComponent = (SystemPermissionComponent) aTListenerS616S0100000_6.l0;
                Intrinsics.checkNotNull(motionEvent);
                systemPermissionComponent.getClass();
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                if (new Rect(i, i2, view2.getWidth() + i, view2.getHeight() + i2).contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean onTouch$16(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                SingleLineShortLyricsView singleLineShortLyricsView = (SingleLineShortLyricsView) aTListenerS616S0100000_6.l0;
                if (singleLineShortLyricsView.c) {
                    singleLineShortLyricsView.c = false;
                    return false;
                }
                if (Math.abs(motionEvent.getX() - ((SingleLineShortLyricsView) aTListenerS616S0100000_6.l0).d) <= ((SingleLineShortLyricsView) aTListenerS616S0100000_6.l0).f) {
                    float fAbs = Math.abs(motionEvent.getY() - ((SingleLineShortLyricsView) aTListenerS616S0100000_6.l0).e);
                    SingleLineShortLyricsView singleLineShortLyricsView2 = (SingleLineShortLyricsView) aTListenerS616S0100000_6.l0;
                    if (fAbs <= singleLineShortLyricsView2.f) {
                        Intrinsics.checkNotNull(motionEvent);
                        C0BE0 c0be0 = singleLineShortLyricsView2.b;
                        if (c0be0 != null) {
                            c0be0.LIZIZ(motionEvent);
                            return false;
                        }
                    }
                }
                return false;
            }
        } else {
            ((SingleLineShortLyricsView) aTListenerS616S0100000_6.l0).d = motionEvent.getX();
            ((SingleLineShortLyricsView) aTListenerS616S0100000_6.l0).e = motionEvent.getY();
        }
        return false;
    }

    public static final boolean onTouch$12(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        boolean z;
        ViewGroup viewGroup;
        if (motionEvent.getActionMasked() == 0) {
            C0BKC c0bkc = (C0BKC) aTListenerS616S0100000_6.l0;
            c0bkc.f = true;
            c0bkc.d = motionEvent.getX();
            ((C0BKC) aTListenerS616S0100000_6.l0).e = motionEvent.getY();
        } else if (motionEvent.getActionMasked() == 2) {
            C0BKC c0bkc2 = (C0BKC) aTListenerS616S0100000_6.l0;
            if (c0bkc2.f) {
                if (((float) Math.sqrt(((motionEvent.getX() - ((C0BKC) aTListenerS616S0100000_6.l0).d) * (motionEvent.getX() - ((C0BKC) aTListenerS616S0100000_6.l0).d)) + ((motionEvent.getY() - ((C0BKC) aTListenerS616S0100000_6.l0).e) * (motionEvent.getY() - ((C0BKC) aTListenerS616S0100000_6.l0).e)))) < UnitUtils.dp2px(20)) {
                    z = true;
                } else {
                    z = false;
                }
                c0bkc2.f = z;
            }
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            viewGroup.requestDisallowInterceptTouchEvent(((C0BKC) aTListenerS616S0100000_6.l0).f);
        }
        if (((C0BKC) aTListenerS616S0100000_6.l0).f && motionEvent.getActionMasked() == 1) {
            view.performClick();
        }
        return true;
    }

    public static final boolean onTouch$3(ATListenerS616S0100000_6 aTListenerS616S0100000_6, View view, MotionEvent motionEvent) {
        InterfaceC309000Bx9 interfaceC309000Bx9GuestBattleContext;
        int i;
        int i2;
        C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
        if (linkPanelTransitService != null && ((LinkPanelTransitService) linkPanelTransitService).LJ(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() != 0 || (interfaceC309000Bx9GuestBattleContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).guestBattleContext()) == null || !interfaceC309000Bx9GuestBattleContext.k3()) {
            return false;
        }
        boolean zIsChecked = ((CompoundButton) ((VideoTalkSettingFragment) aTListenerS616S0100000_6.l0)._$_findCachedViewById(R.id.zos)).isChecked();
        LiveDialog.Builder builder = new LiveDialog.Builder(((VideoTalkSettingFragment) aTListenerS616S0100000_6.l0).getContext(), 0);
        builder.LIZ.LIZ = 4;
        if (!zIsChecked) {
            i = R.string.__res_0x7f1199b5;
        } else {
            i = R.string.__res_0x7f1199b4;
        }
        builder.LIZ.LIZLLL = C1621630sBy.LJJIII(i);
        builder.LJ(2.0f);
        if (!zIsChecked) {
            i2 = R.string.__res_0x7f11b234;
        } else {
            i2 = R.string.__res_0x7f11b233;
        }
        builder.LIZIZ(0, i2, new ACListenerS45S0110000_6((VideoTalkSettingFragment) aTListenerS616S0100000_6.l0, zIsChecked, 1));
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS535S0100000_6((VideoTalkSettingFragment) aTListenerS616S0100000_6.l0, 30));
        builder.LIZ.LJIIJ = false;
        builder.LJII();
        return true;
    }
}
