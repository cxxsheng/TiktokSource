package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.gameguess.api.PredictorGuessApi;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* renamed from: X.06pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1770706pq implements C078W, Observer<KVData> {
    public final Context a;
    public DataCenter b;
    public View c;
    public TextView d;
    public InterfaceC1771006pt e;
    public CountDownTimer f;
    public ViewGroup g;
    public boolean h;
    public final CompositeDisposable i;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public final RedDot q() {
        return C1770006pj.LJIIJ;
    }

    public final void LIZIZ() {
        Room room = (Room) this.b.get("data_room", (String) null);
        if (room != null) {
            PredictorGuessApi predictorGuessApi = (PredictorGuessApi) LiveClient.get().getService(PredictorGuessApi.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(room.getId());
            sb.append("");
            Observable<C12M5<C2516809mt>> observableRequestIsGameRoomByMergeTag = predictorGuessApi.requestIsGameRoomByMergeTag(StringBuilderCache.release(sb), ((Boolean) this.b.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue(), PredictorGuessApi.LIZIZ);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableRequestIsGameRoomByMergeTag.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(this, 503), new AConsumerS91S0100000_3(this, BuildConfig.VERSION_CODE));
            CompositeDisposable compositeDisposable = this.i;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    public final void LIZLLL(long j) {
        TextView textView = this.d;
        if (textView != null && j > 0) {
            textView.setVisibility(0);
            final long j2 = j * 1000;
            CountDownTimer countDownTimer = new CountDownTimer(j2) { // from class: X.06pr
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        TextView textView2 = this.LIZ.d;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                            this.LIZ.d.setText("");
                        }
                        C1770706pq c1770706pq = this.LIZ;
                        InterfaceC1771006pt interfaceC1771006pt = c1770706pq.e;
                        if (interfaceC1771006pt != null) {
                            c1770706pq.LIZLLL(((C1771106pu) interfaceC1771006pt).LIZ());
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j3) {
                    TextView textView2 = this.LIZ.d;
                    if (textView2 != null) {
                        textView2.setText(TimeUtil.LIZ(j3 / 1000));
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(countDownTimer);
            this.f = countDownTimer.start();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1770706pq.class.getName());
            LIZ(this, view);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            key.getClass();
            if (!key.equals("data_predictor_more_entrance_shwo")) {
                if (key.equals("data_predictor_info_change") && this.e != null) {
                    CountDownTimer countDownTimer = this.f;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                        this.f = null;
                    }
                    TextView textView = this.d;
                    if (textView != null) {
                        textView.setVisibility(8);
                        this.d.setText("");
                    }
                    LIZLLL(((C1771106pu) this.e).LIZ());
                    return;
                }
                return;
            }
            LIZJ(this.b);
        }
    }

    public static void LIZJ(DataCenter dataCenter) {
        if (dataCenter != null) {
            Room room = (Room) dataCenter.get("data_room", (String) null);
            boolean zBooleanValue = ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
            if (room != null) {
                HashMap map = new HashMap();
                map.put("anchor_id", room.getOwnerUserIdString());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(room.getId());
                sb.append("");
                map.put("room_id", StringBuilderCache.release(sb));
                map.put("enter_from", "interaction");
                if (((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_prediction_entrance_show", map, new Object[0]);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(!zBooleanValue ? 1 : 0);
                sb2.append("");
                map.put("liveroom_orientation", StringBuilderCache.release(sb2));
                C2359291HGy.LIZLLL().sendLog("livesdk_user_prediction_entrance_show", map, new Object[0]);
            }
        }
    }

    public C1770706pq(Context context, CompositeDisposable compositeDisposable) {
        this.a = context;
        this.i = compositeDisposable;
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        dataCenter.removeObserver(this);
        CountDownTimer countDownTimer = this.f;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f = null;
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(8);
            this.d.setText("");
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, textView2);
            }
            this.d = null;
        }
    }

    public static void LIZ(C1770706pq c1770706pq, View view) {
        String simpleName;
        c1770706pq.getClass();
        if (!((IUserService) ServiceManager.getService(IUserService.class)).user().isLogin()) {
            Disposable disposableSubscribe = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).login(view.getContext(), MiddlewareLoginParams.builder().build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(c1770706pq, 502), new C694602gf());
            CompositeDisposable compositeDisposable = c1770706pq.i;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        } else {
            c1770706pq.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1770706pq.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gam38.to.ToolbarPredictorBehavior", "com_bytedance_android_livesdk_gameguess_toolbar_ToolbarPredictorBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        TextView textView;
        TextView textView2 = this.d;
        if (textView2 != null) {
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, textView2);
            }
            this.d = null;
        }
        this.c = view;
        this.b = dataCenter;
        boolean zBooleanValue = ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.FALSE)).booleanValue();
        this.h = zBooleanValue;
        View view2 = this.c;
        if (view2 != null && this.a != null) {
            if (!zBooleanValue) {
                this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.icon).getParent();
            } else {
                this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dj);
            }
            if (this.g != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(26.0f), C1621630sBy.LIZJ(10.0f));
                if (this.h) {
                    layoutParams.setMargins(0, C1621630sBy.LIZJ(4.0f), C1621630sBy.LIZJ(16.0f), 0);
                }
                layoutParams.addRule(10);
                layoutParams.addRule(21);
                TextView textView3 = new TextView(this.a);
                this.d = textView3;
                textView3.setBackgroundResource(R.drawable.__res_0x7f08721f);
                this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f0623a8));
                this.d.setTextSize(1, 7.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
                this.d.setVisibility(8);
                this.d.setGravity(17);
                ViewGroup viewGroup2 = this.g;
                if (viewGroup2 != null && (textView = this.d) != null) {
                    viewGroup2.addView(textView);
                }
            }
        }
        InterfaceC1771006pt interfaceC1771006pt = this.e;
        if (interfaceC1771006pt != null) {
            LIZLLL(((C1771106pu) interfaceC1771006pt).LIZ());
        }
        dataCenter.observe("data_predictor_info_change", this);
        dataCenter.observe("data_predictor_more_entrance_shwo", this);
        LIZJ(dataCenter);
    }
}
