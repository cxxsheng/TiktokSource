package Y;

import X.AnonymousClass0701;
import X.C06XX;
import X.C06Z7;
import X.C070R;
import X.C07HD;
import X.C07JV;
import X.C07LC;
import X.C07VK;
import X.C1461740o25;
import X.C1640606Nt;
import X.C1641106Ny;
import X.C1641206Nz;
import X.C1EMI;
import X.InterfaceC1162704Zy;
import X.InterfaceC1563005xR;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.broadcast.viewmodel.AnchorBizPanelViewModel;
import com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlBottomDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.widget.LiveRoomAudienceWidget;
import com.bytedance.android.live.room.widget.NoTouchRecyclerView;
import com.bytedance.android.live.screenrotate.monitor.ScreenRotateMonitor;
import com.bytedance.android.live.screenrotate.rotate.ScreenRotateContext;
import com.bytedance.android.live.user.UserContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.progressbar.utils.LivePlaybackContext;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrModeAudienceTetris;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.CommentServiceWidget;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.widget.CountdownTaskWidget;
import com.bytedance.android.livesdk.widget.LiveGuidePageViewModel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class AActionS571S0100000_3 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() throws JSONException {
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
        }
    }

    public static final void run$14(AActionS571S0100000_3 aActionS571S0100000_3) {
        ((ManyAnimator.Controller) aActionS571S0100000_3.l0).LIZ();
    }

    public static final void run$15(AActionS571S0100000_3 aActionS571S0100000_3) {
        ((ManyAnimator.Controller) aActionS571S0100000_3.l0).LIZ();
    }

    public static final void run$16(AActionS571S0100000_3 aActionS571S0100000_3) {
        ((ManyAnimator.Controller) aActionS571S0100000_3.l0).LIZ();
    }

    public static final void run$21(AActionS571S0100000_3 aActionS571S0100000_3) {
        ((C070R) aActionS571S0100000_3.l0).c = false;
    }

    public static final void run$22(AActionS571S0100000_3 aActionS571S0100000_3) {
        ((Function0) aActionS571S0100000_3.l0).invoke();
    }

    public static final void run$4(AActionS571S0100000_3 aActionS571S0100000_3) {
        ((ManyAnimator.Controller) aActionS571S0100000_3.l0).LIZ();
    }

    public static final void run$1(AActionS571S0100000_3 aActionS571S0100000_3) {
        Function0<Unit> countDownCallback = ((OpenControlBottomDialog) aActionS571S0100000_3.l0).getCountDownCallback();
        if (countDownCallback != null) {
            countDownCallback.invoke();
        }
    }

    public static final void run$10(AActionS571S0100000_3 aActionS571S0100000_3) {
        UIUtils.setViewVisibility(((VrModeAudienceTetris) aActionS571S0100000_3.l0).C, 8);
    }

    public static final void run$11(AActionS571S0100000_3 aActionS571S0100000_3) {
        ((LiveVrContext) aActionS571S0100000_3.l0).c.clear();
    }

    public static final void run$2(AActionS571S0100000_3 aActionS571S0100000_3) {
        C1641206Nz c1641206Nz = (C1641206Nz) aActionS571S0100000_3.l0;
        c1641206Nz.c = null;
        c1641206Nz.b.clear();
    }

    public static final void run$3(AActionS571S0100000_3 aActionS571S0100000_3) {
        ((C07LC) aActionS571S0100000_3.l0).e.clear();
    }

    public static final void run$0(AActionS571S0100000_3 aActionS571S0100000_3) {
        AnchorBizPanelViewModel anchorBizPanelViewModel = (AnchorBizPanelViewModel) aActionS571S0100000_3.l0;
        Disposable disposable = anchorBizPanelViewModel.k;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = anchorBizPanelViewModel.l;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        anchorBizPanelViewModel.j.clear();
    }

    public static final void run$13(AActionS571S0100000_3 aActionS571S0100000_3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear 回调");
        sb.append(((C1641106Ny) aActionS571S0100000_3.l0).hashCode());
        ALogger.i("InteractionContext", StringBuilderCache.release(sb));
    }

    public static final void run$5(AActionS571S0100000_3 aActionS571S0100000_3) {
        NoTouchRecyclerView noTouchRecyclerView = ((LiveRoomAudienceWidget) aActionS571S0100000_3.l0).j;
        if (noTouchRecyclerView != null && noTouchRecyclerView.getAlpha() != 1.0f) {
            noTouchRecyclerView.setAlpha(1.0f);
        }
    }

    public static final void run$7(AActionS571S0100000_3 aActionS571S0100000_3) throws JSONException {
        ((UserContext) aActionS571S0100000_3.l0).Zk1().LJ(true);
        ((UserContext) aActionS571S0100000_3.l0).d.clear();
    }

    public static final void run$8(AActionS571S0100000_3 aActionS571S0100000_3) {
        LottieAnimationView lottieAnimationView = ((C07HD) aActionS571S0100000_3.l0).c;
        if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
            lottieAnimationView.cancelAnimation();
        }
    }

    public static final void run$12(AActionS571S0100000_3 aActionS571S0100000_3) {
        ViewModel value;
        C1640606Nt c1640606Nt;
        InterfaceC1162704Zy<InterfaceC1563005xR> interfaceC1162704ZyZk1;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epNm1;
        RoomContext roomContextLg = ((CommentServiceWidget) aActionS571S0100000_3.l0).Lg();
        if (roomContextLg != null && (interfaceC1702406epNm1 = roomContextLg.nm1()) != null) {
            value = interfaceC1702406epNm1.getValue();
        } else {
            value = null;
        }
        if ((value instanceof C1640606Nt) && (c1640606Nt = (C1640606Nt) value) != null && (interfaceC1162704ZyZk1 = c1640606Nt.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(null);
        }
    }

    public static final void run$18(AActionS571S0100000_3 aActionS571S0100000_3) {
        PaidRoomTempWatchAbility paidRoomTempWatchAbility = (PaidRoomTempWatchAbility) aActionS571S0100000_3.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("complete temp watch! total watch ");
        sb.append(((PaidRoomTempWatchAbility) aActionS571S0100000_3.l0).g);
        sb.append(" second!");
        paidRoomTempWatchAbility.LIZ(StringBuilderCache.release(sb));
        ((PaidRoomTempWatchAbility) aActionS571S0100000_3.l0).LIZIZ(2);
    }

    public static final void run$20(AActionS571S0100000_3 aActionS571S0100000_3) {
        ALogger.d("LiveGuidePage", "viewModel onCleared");
        Disposable disposable = ((LiveGuidePageViewModel) aActionS571S0100000_3.l0).e;
        if (disposable != null) {
            disposable.dispose();
        }
        ((LiveGuidePageViewModel) aActionS571S0100000_3.l0).b.clear();
        ((LiveGuidePageViewModel) aActionS571S0100000_3.l0).onCleared();
    }

    public static final void run$6(AActionS571S0100000_3 aActionS571S0100000_3) {
        ScreenRotateContext screenRotateContext = (ScreenRotateContext) aActionS571S0100000_3.l0;
        C07VK c07vk = screenRotateContext.f;
        ((ArrayList) c07vk.LIZ).clear();
        c07vk.LIZIZ.clear();
        C1EMI c1emi = C1EMI.LIZ;
        ScreenRotateMonitor screenRotateMonitor = screenRotateContext.g;
        if (screenRotateMonitor != null) {
            screenRotateMonitor.release();
        }
        ((ConcurrentHashMap) screenRotateContext.h).clear();
    }

    public static final void run$17(AActionS571S0100000_3 aActionS571S0100000_3) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJJII;
        IMessageManager value;
        C07JV c07jvDl1 = ((MultiCameraLinkedRoomContext) aActionS571S0100000_3.l0).dl1();
        if (c07jvDl1 != null && (interfaceC1702406epLJJII = c07jvDl1.LJJII()) != null && (value = interfaceC1702406epLJJII.getValue()) != null) {
            value.removeMessageListener((MultiCameraLinkedRoomContext) aActionS571S0100000_3.l0);
        }
        ((MultiCameraLinkedRoomContext) aActionS571S0100000_3.l0).g.clear();
        Disposable disposable = ((MultiCameraLinkedRoomContext) aActionS571S0100000_3.l0).h;
        if (disposable != null) {
            disposable.dispose();
        }
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), ((MultiCameraLinkedRoomContext) aActionS571S0100000_3.l0).i);
        MultiCameraLinkedRoomContext multiCameraLinkedRoomContext = (MultiCameraLinkedRoomContext) aActionS571S0100000_3.l0;
        if (multiCameraLinkedRoomContext.f.booleanValue()) {
            AnonymousClass0701.LJJIFFI().LIZLLL(multiCameraLinkedRoomContext.b, multiCameraLinkedRoomContext);
            MutableLiveData<Boolean> mutableLiveDataLJFF = AnonymousClass0701.LJJIFFI().LJFF();
            if (mutableLiveDataLJFF != null) {
                mutableLiveDataLJFF.removeObserver(multiCameraLinkedRoomContext.k);
            }
            NextLiveData<Boolean> nextLiveDataLIZJ = AnonymousClass0701.LJJIFFI().LIZJ();
            if (nextLiveDataLIZJ != null) {
                nextLiveDataLIZJ.removeObserver(multiCameraLinkedRoomContext.k);
            }
        }
    }

    public static final void run$9(AActionS571S0100000_3 aActionS571S0100000_3) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> stopped;
        IPlayerProgressService iPlayerProgressServiceLLILL;
        ((LivePlaybackContext) aActionS571S0100000_3.l0).g.clear();
        IMessageManager iMessageManagerLJ = C1461740o25.LJ(((LivePlaybackContext) aActionS571S0100000_3.l0).b);
        if (iMessageManagerLJ != null) {
            iMessageManagerLJ.removeMessageListener(MessageType.LIVE_PLAY_BACK_SIGNAL.getIntType(), (LivePlaybackContext) aActionS571S0100000_3.l0);
        }
        C06Z7 c06z7 = (C06Z7) ServiceManager.getService(C06Z7.class);
        if (c06z7 != null && (iPlayerProgressServiceLLILL = c06z7.LLILL(((LivePlaybackContext) aActionS571S0100000_3.l0).b)) != null) {
            iPlayerProgressServiceLLILL.removeProgressChangeListener((C06XX) ((LivePlaybackContext) aActionS571S0100000_3.l0).f.getValue());
        }
        ILivePlayerClient iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(DataCenterExtensionsKt.room(((LivePlaybackContext) aActionS571S0100000_3.l0).b).getRoomId(), false).player();
        if (iLivePlayerClientPlayer != null && (eventHub = iLivePlayerClientPlayer.getEventHub()) != null && (stopped = eventHub.getStopped()) != null) {
            stopped.removeObserver((Observer) ((LivePlaybackContext) aActionS571S0100000_3.l0).h.getValue());
        }
    }

    public static final void run$19(AActionS571S0100000_3 aActionS571S0100000_3) {
        String str;
        Observable<JSONObject> observableRetry;
        Observable<JSONObject> observableSubscribeOn;
        Observable<JSONObject> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        CountdownTaskWidget countdownTaskWidget = (CountdownTaskWidget) aActionS571S0100000_3.l0;
        if (countdownTaskWidget.a) {
            ALogger.i("CountdownTaskWidget", "countdown finished. start to report");
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str2 = countdownTaskWidget.b;
            String str3 = countdownTaskWidget.d;
            if (str3 != null && str3.length() != 0) {
                str = countdownTaskWidget.d;
            } else {
                str = "任务已完成";
            }
            String str4 = countdownTaskWidget.e;
            JSONObject jSONObject = countdownTaskWidget.f;
            countdownTaskWidget.clear();
            Observable<JSONObject> observableDoActionWithToken = ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).doActionWithToken(str2, strValueOf, str4, jSONObject);
            if (observableDoActionWithToken == null || (observableRetry = observableDoActionWithToken.retry(2L)) == null || (observableSubscribeOn = observableRetry.subscribeOn(Schedulers.io())) == null || (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null || (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(countdownTaskWidget.autoDispose())) == null || interfaceC918970Zue.LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS129S1100000_3(str, countdownTaskWidget, 18), 621), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(546), 621)) == null) {
                ALogger.e("CountdownTaskWidget", "doActionWithToken return null");
                return;
            }
            return;
        }
        ALogger.i("CountdownTaskWidget", "countdown finished but task is invalid");
    }

    public AActionS571S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
