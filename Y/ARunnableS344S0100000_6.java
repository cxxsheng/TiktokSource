package Y;

import X.AbstractC272200Aet;
import X.C0AGR;
import X.C0B2A;
import X.C0BNX;
import X.C0C05;
import X.C0Q7A;
import X.C1131604Nz;
import X.C1161304Zk;
import X.C1439705dY;
import X.C1621630sBy;
import X.C271440Adf;
import X.C271810AeG;
import X.C271890AeO;
import X.C274920AjH;
import X.C275340Ajx;
import X.C275710AkY;
import X.C309430Bxq;
import X.C311790C3y;
import X.C563890LxI;
import X.C662830PsU;
import X.C668970Q5s;
import X.HandlerC285110Azi;
import X.RunnableC273990Ahm;
import X.RunnableC274000Ahn;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.LinkDialog;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.LinkPanelManageDialog;
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.feed.banner.BannerViewPager;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaLinkDialog;
import com.bytedance.android.livesdk.radio.AudioLiveThemeReporter;
import com.bytedance.android.livesdk.widget.LiveCoverOptView;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public class ARunnableS344S0100000_6 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$15(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ((MediaLinkDialog) aRunnableS344S0100000_6.l0).lambda$popTopFragment$3();
    }

    public static final void run$17(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ((LiveCoverOptView) aRunnableS344S0100000_6.l0).getClass();
    }

    public static final void run$2(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ((LinkPanelManageDialog) aRunnableS344S0100000_6.l0).lambda$popTopFragment$3();
    }

    public static final void run$26(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ((LinkDialog) aRunnableS344S0100000_6.l0).lambda$popTopFragment$3();
    }

    public static final void run$5(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ((RevLinkDialog) aRunnableS344S0100000_6.l0).lambda$popTopFragment$3();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$29(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ((BannerViewPager) aRunnableS344S0100000_6.l0).LJIIJ();
    }

    public static final void run$0(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ((C563890LxI) aRunnableS344S0100000_6.l0).b.a.sendAccessibilityEvent(32768);
    }

    public static final void run$11(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        int i = C271440Adf.J5;
        c271440Adf.getClass();
    }

    public static final void run$12(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        int i = C271440Adf.J5;
        c271440Adf.OV();
    }

    public static final void run$13(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        int i = C271440Adf.J5;
        c271440Adf.NV();
    }

    public static final void run$21(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ViewSwitcher viewSwitcher = ((C0BNX) aRunnableS344S0100000_6.l0).b;
        if (viewSwitcher != null) {
            viewSwitcher.showPrevious();
        }
    }

    public static final void run$22(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        ViewSwitcher viewSwitcher = ((C0BNX) aRunnableS344S0100000_6.l0).b;
        if (viewSwitcher != null) {
            viewSwitcher.showNext();
        }
    }

    public static final void run$23(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        HandlerC285110Azi handlerC285110Azi = (HandlerC285110Azi) aRunnableS344S0100000_6.l0;
        LifecycleOwner lifecycleOwner = handlerC285110Azi.r;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(handlerC285110Azi);
        }
    }

    public static final void run$24(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        HandlerC285110Azi handlerC285110Azi = (HandlerC285110Azi) aRunnableS344S0100000_6.l0;
        LifecycleOwner lifecycleOwner = handlerC285110Azi.r;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(handlerC285110Azi);
        }
    }

    public static final void run$6(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        int i = C271440Adf.J5;
        c271440Adf.OV();
    }

    public static final void run$1(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        EditText editText = (EditText) aRunnableS344S0100000_6.l0;
        editText.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) C1621630sBy.LJI().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    public static final void run$14(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        RunnableC274000Ahn runnableC274000Ahn = c271440Adf.G3;
        if (runnableC274000Ahn == null) {
            C1131604Nz c1131604Nz = c271440Adf.x1;
            if (c1131604Nz != null && !c271440Adf.r4) {
                c1131604Nz.LIZJ = Boolean.FALSE;
                c1131604Nz.LIZLLL = "8";
                return;
            }
            return;
        }
        runnableC274000Ahn.run();
    }

    public static final void run$20(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        TextSwitcher textSwitcher = (TextSwitcher) aRunnableS344S0100000_6.l0;
        textSwitcher.getCurrentView().clearAnimation();
        textSwitcher.getNextView().clearAnimation();
    }

    public static final void run$25(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C1161304Zk c1161304Zk = (C1161304Zk) aRunnableS344S0100000_6.l0;
        long j = c1161304Zk.LJIILJJIL.getLong("live.intent.extra.ROOM_ID");
        C0B2A c0b2a = ((C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data")).LJIILJJIL;
        if (c0b2a != null) {
            c0b2a.LIZJ(j);
        }
    }

    public static final void run$27(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        EditText editText = (EditText) aRunnableS344S0100000_6.l0;
        editText.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) C1621630sBy.LJI().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    public static final void run$30(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C271810AeG c271810AeG = (C271810AeG) aRunnableS344S0100000_6.l0;
        RunnableC273990Ahm runnableC273990Ahm = c271810AeG.a;
        if (runnableC273990Ahm == null) {
            C1131604Nz c1131604Nz = c271810AeG.d.LJIJ;
            if (c1131604Nz != null && !c271810AeG.b) {
                c1131604Nz.LIZJ = Boolean.FALSE;
                c1131604Nz.LIZLLL = "8";
                return;
            }
            return;
        }
        runnableC273990Ahm.run();
    }

    public static final void run$10(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        long j;
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        int i = C271440Adf.J5;
        if (c271440Adf.getArguments() != null) {
            j = c271440Adf.getArguments().getLong("live.intent.extra.ROOM_ID");
        } else {
            j = 0;
        }
        C0B2A c0b2a = c271440Adf.H2;
        if (c0b2a != null) {
            c0b2a.LIZJ(j);
        }
    }

    public static final void run$16(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        TextView textView;
        LiveCoverOptView liveCoverOptView = (LiveCoverOptView) aRunnableS344S0100000_6.l0;
        if (liveCoverOptView.g != null && (textView = liveCoverOptView.d) != null && textView.getMaxEms() > 4) {
            liveCoverOptView.d.setMaxWidth(liveCoverOptView.g.getWidth() - C1621630sBy.LIZJ(46.0f));
        }
    }

    public static final void run$18(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        View view = (View) aRunnableS344S0100000_6.l0;
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.95f, 1.02f, 0.95f, 1.02f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(600L);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setRepeatCount(-1);
        view.startAnimation(scaleAnimation);
    }

    public static final void run$19(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        View view = (View) aRunnableS344S0100000_6.l0;
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.95f, 1.02f, 0.95f, 1.02f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(600L);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setRepeatCount(-1);
        view.startAnimation(scaleAnimation);
    }

    public static final void run$7(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C1439705dY c1439705dY;
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        int i = C271440Adf.J5;
        if (c271440Adf.isViewValid() && (c1439705dY = c271440Adf.G2) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c271440Adf.y2, c1439705dY);
            ValueAnimator valueAnimator = c271440Adf.G2.b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c271440Adf.G2 = null;
        }
    }

    public static final void run$3(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        AObjectS146S0100000_6 aObjectS146S0100000_6 = (AObjectS146S0100000_6) aRunnableS344S0100000_6.l0;
        C0Q7A c0q7a = (C0Q7A) aObjectS146S0100000_6.l0;
        if (c0q7a.F != null && c0q7a.a == 5) {
            C0C05 c0c05 = AudioLiveThemeReporter.Companion;
            boolean z = c0q7a.c;
            c0c05.getClass();
            Lazy<AudioLiveThemeReporter> lazy = AudioLiveThemeReporter.reporter$delegate;
            lazy.getValue().isAnchor = z;
            AudioLiveThemeReporter value = lazy.getValue();
            ((C0Q7A) aObjectS146S0100000_6.l0).F.setChangeByAnchor(true);
            value.onThemeEnd(((C0Q7A) aObjectS146S0100000_6.l0).F);
            value.onThemeStart(((C0Q7A) aObjectS146S0100000_6.l0).F);
        }
    }

    public static final void run$8(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        int i = C271440Adf.J5;
        c271440Adf.getClass();
        if (TTLiveSDKContext.getHostService() != null) {
            SubscribeRequest subscribeRequest = new SubscribeRequest();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) c271440Adf.C).iterator();
            while (it.hasNext()) {
                Room room = (Room) it.next();
                C0AGR c0agr = new C0AGR();
                c0agr.LIZ(room.getOwnerUserIdString());
                c0agr.b = 3L;
                c0agr.c = 1L;
                c0agr.d = room.getCreateTime();
                c0agr.e = System.currentTimeMillis();
                c0agr.f = room.getRoomId();
                arrayList.add(c0agr);
            }
            subscribeRequest.a = arrayList;
            c271440Adf.H1.LJI(subscribeRequest);
        }
    }

    public static final void run$28(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C275340Ajx c275340Ajx = (C275340Ajx) aRunnableS344S0100000_6.l0;
        int i = c275340Ajx.d.LJIILL + 1;
        AbstractC272200Aet abstractC272200Aet = c275340Ajx.b.LIZJ;
        if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ() != null && i < abstractC272200Aet.LJJIIJ().size()) {
            Room room = abstractC272200Aet.LJJIIJ().get(i);
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (room != null && iFeatureService != null && iFeatureService.getFeatureManager() != null) {
                String anchorId = room.getAnchorId();
                long roomId = room.getRoomId();
                if (((Double) iFeatureService.getFeatureManager().LJIILIIL(Double.valueOf(0.0d), "pull_stream_duration_avg", anchorId)).doubleValue() > C275710AkY.LIZ.getValue().LIZJ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove off live, anchor id is: ");
                    sb.append(anchorId);
                    sb.append(", room id is: ");
                    sb.append(roomId);
                    ALogger.i("remove_off_live", StringBuilderCache.release(sb));
                    C274920AjH.LIZ(c275340Ajx.b, c275340Ajx.d, roomId);
                }
            }
        }
    }

    public static final void run$9(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        C271440Adf c271440Adf = (C271440Adf) aRunnableS344S0100000_6.l0;
        int i = c271440Adf.g5 + 1;
        AbstractC272200Aet abstractC272200Aet = c271440Adf.P2;
        if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ() != null && i < c271440Adf.P2.LJJIIJ().size()) {
            Room room = c271440Adf.P2.LJJIIJ().get(i);
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (room != null && iFeatureService != null && iFeatureService.getFeatureManager() != null) {
                String anchorId = room.getAnchorId();
                long roomId = room.getRoomId();
                if (((Double) iFeatureService.getFeatureManager().LJIILIIL(Double.valueOf(0.0d), "pull_stream_duration_avg", anchorId)).doubleValue() > C275710AkY.LIZ.getValue().LIZJ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove off live, anchor id is: ");
                    sb.append(anchorId);
                    sb.append(", room id is: ");
                    sb.append(roomId);
                    ALogger.i("remove_off_live", StringBuilderCache.release(sb));
                    c271440Adf.kW(roomId);
                }
            }
        }
    }

    public static final void run$4(ARunnableS344S0100000_6 aRunnableS344S0100000_6) {
        Integer numValueOf;
        Integer numValueOf2;
        C0Q7A c0q7a = (C0Q7A) aRunnableS344S0100000_6.l0;
        c0q7a.getClass();
        Integer numLJI = C309430Bxq.LJI();
        int iLJ = C309430Bxq.LJ();
        if (numLJI != null && (iLJ == 5 || iLJ == 16)) {
            if (c0q7a.containerView != null) {
                int iIntValue = numLJI.intValue();
                ReadOnlyProperty readOnlyProperty = C668970Q5s.l1;
                KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
                if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[348])).booleanValue()) {
                    C662830PsU c662830PsU = C662830PsU.a;
                    if (c662830PsU.getCurrentLivePlayerParent() != null && c662830PsU.getCurrentLivePlayerParent().getWidth() > 0) {
                        numValueOf = Integer.valueOf(c662830PsU.getCurrentLivePlayerParent().getWidth());
                    } else if (c0q7a.containerView.getWidth() > 0) {
                        numValueOf = Integer.valueOf(c0q7a.containerView.getWidth());
                    } else {
                        numValueOf = Integer.valueOf(C1621630sBy.LJJI());
                    }
                } else {
                    numValueOf = Integer.valueOf(c0q7a.containerView.getWidth());
                }
                int iIntValue2 = numValueOf.intValue();
                if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[348])).booleanValue()) {
                    C662830PsU c662830PsU2 = C662830PsU.a;
                    if (c662830PsU2.getCurrentLivePlayerParent() != null && c662830PsU2.getCurrentLivePlayerParent().getHeight() > 0) {
                        numValueOf2 = Integer.valueOf(c662830PsU2.getCurrentLivePlayerParent().getHeight());
                    } else if (c0q7a.containerView.getHeight() > 0) {
                        numValueOf2 = Integer.valueOf(c0q7a.containerView.getHeight());
                    } else {
                        numValueOf2 = Integer.valueOf(C1621630sBy.LJJI());
                    }
                } else {
                    numValueOf2 = Integer.valueOf(c0q7a.containerView.getHeight());
                }
                Pair pairLIZIZ = C311790C3y.LIZIZ(3, iIntValue, iIntValue2, numValueOf2.intValue());
                ViewGroup.LayoutParams layoutParams = c0q7a.containerView.getLayoutParams();
                layoutParams.width = ((Integer) pairLIZIZ.getFirst()).intValue();
                layoutParams.height = ((Integer) pairLIZIZ.getSecond()).intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0q7a.containerView, layoutParams);
                return;
            }
            return;
        }
        ViewGroup viewGroup = c0q7a.containerView;
        if (viewGroup == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0q7a.containerView, layoutParams2);
    }

    public ARunnableS344S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
