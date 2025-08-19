package X;

import Y.AComparatorS57S0000000_3;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.gameguess.api.PredictorGuessApi;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.06pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ViewOnClickListenerC1771206pv extends LiveRecyclableWidget implements OnMessageListener, Observer<KVData>, View.OnClickListener {
    public TextView a;
    public Room c;
    public C1770706pq e;
    public Disposable h;
    public List<C2429909Xi> b = new ArrayList();
    public IMessageManager d = null;
    public final CompositeDisposable f = new CompositeDisposable();
    public boolean g = false;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d439b;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Kg() {
        if (this.c != null) {
            PredictorGuessApi predictorGuessApi = (PredictorGuessApi) LiveClient.get().getService(PredictorGuessApi.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c.getId());
            sb.append("");
            Observable<C12M5<C2516809mt>> observableRequestIsGameRoomByMergeTag = predictorGuessApi.requestIsGameRoomByMergeTag(StringBuilderCache.release(sb), this.g, PredictorGuessApi.LIZ);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableRequestIsGameRoomByMergeTag.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(this, 671), new AConsumerS91S0100000_3(this, 672));
            CompositeDisposable compositeDisposable = this.f;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        List<C2429909Xi> list = this.b;
        if (list != null) {
            list.clear();
            this.b = null;
        }
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.g) {
            C1673506aA.LIZ().LJFF(this.e, ToolbarButton.PREDICTOR_GUESS);
            return;
        }
        C1673506aA.LIZ().LJFF(this.e, ToolbarButton.PREDICTOR_GUESS);
        C1673506aA.LIZLLL().LJFF(this.e, ToolbarButton.PREDICTOR_GUESS);
        TextView textView = this.a;
        if (textView != null) {
            textView.setText("");
        }
        this.dataCenter.removeObserver(this);
        this.dataCenter.lambda$put$1("data_predictor_entrance_can_show", Boolean.FALSE);
        this.dataCenter.lambda$put$1("data_predictor_banner_can_show", Boolean.TRUE);
    }

    public static void Jg(Object obj) {
        HashMap map = new HashMap();
        map.put("eventName", "predictor_page_reload");
        map.put("data", obj);
        ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).sendEventToAllJsBridges("H5_commonMessage", map);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1771206pv.class.getName());
            Ig(this, view);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        if (!((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.TRUE)).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.ufn);
            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.ufl);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.ufm);
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11ab4d);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C09W1 c09w1;
        List<C2445509bO> list;
        C09WL c09wl;
        List<C2445309bM> list2;
        if (iMessage instanceof BaseLiveMessage) {
            int i = C1771306pw.LIZ[((MessageType) ((BaseLiveMessage) iMessage).getMessageType()).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && !this.g && (list2 = (c09wl = (C09WL) iMessage).a) != null && list2.size() > 0) {
                        Jg(c09wl.a);
                        return;
                    }
                    return;
                }
                if (!this.g || (list = (c09w1 = (C09W1) iMessage).a) == null || list.size() <= 0) {
                    return;
                }
                Jg(c09w1.a);
                return;
            }
            List<C2429909Xi> list3 = ((C2429709Xg) iMessage).a;
            if (list3 == null) {
                return;
            }
            Lg(list3);
            if (this.g) {
                return;
            }
            this.containerView.getVisibility();
        }
    }

    public final void Lg(List<C2429909Xi> list) {
        C0AG8 c0ag8;
        boolean z = true;
        if (isViewValid() && list != null) {
            if (list.size() == 1 && list.get(0).LJ != 1 && list.get(0).LJ != 2 && list.get(0).LJ != 3) {
                list.remove(0);
            }
            this.b = list;
            if (list.size() > 0) {
                Collections.sort(list, new AComparatorS57S0000000_3(18));
            }
            Room room = this.c;
            if (room != null && (c0ag8 = room.quizExtra) != null) {
                c0ag8.LIZ = JsonUtil.toJSONString(list);
            }
            this.dataCenter.lambda$put$1("data_predictor_info_change", Boolean.TRUE);
        }
        List<C2429909Xi> list2 = this.b;
        if (list2 != null && list2.size() > 0) {
            for (C2429909Xi c2429909Xi : this.b) {
                if (c2429909Xi != null) {
                    long j = c2429909Xi.LJ;
                    if (j > 0 && j < 4) {
                        break;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        this.dataCenter.lambda$put$1("data_predictor_quiz_in_progress", Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Room room;
        C0AG8 c0ag8;
        String str;
        this.d = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.g = ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        this.c = (Room) this.dataCenter.get("data_room", (String) null);
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.GAME_GUESS_PREDICTOR_START_MESSAGE.getIntType(), this);
            this.d.addMessageListener(MessageType.PREDICTOR_ANCHOR_STATUS_MESSAGE.getIntType(), this);
            this.d.addMessageListener(MessageType.PREDICTOR_AUDIENCE_STATUS_MESSAGE.getIntType(), this);
        }
        C1771106pu c1771106pu = new C1771106pu(this);
        C1770706pq c1770706pq = new C1770706pq(this.context, this.f);
        this.e = c1770706pq;
        c1770706pq.e = c1771106pu;
        if (this.dataCenter != null && (room = this.c) != null && (c0ag8 = room.quizExtra) != null && (str = c0ag8.LIZ) != null) {
            try {
                List<C2429909Xi> list = (List) JsonUtil.parse(str, new TypeToken<List<C2429909Xi>>() { // from class: X.06px
                }.getType());
                if (list != null) {
                    Lg(list);
                }
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam38.w.gam84", "gqui4inf1fro", "java/lang/ClassCastException", ProfileManager.VERSION);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.gam38.w.gam84", "gqui4inf1fro", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (this.g) {
            C1673506aA.LIZ().LIZJ(this.e, ToolbarButton.PREDICTOR_GUESS);
            this.dataCenter.observe("data_predictor_panel_show", this);
            return;
        }
        UIUtils.setViewVisibility(this.containerView, 8);
        C1673506aA.LIZ().LIZJ(this.e, ToolbarButton.PREDICTOR_GUESS);
        C1673506aA.LIZLLL().LIZJ(this.e, ToolbarButton.PREDICTOR_GUESS);
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_predictor_entrance_can_show", this);
        dataCenter.observe("data_keyboard_status", this);
        this.dataCenter.lambda$put$1("data_predictor_entrance_can_show", Boolean.FALSE);
        isScreenPortrait();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.containerView, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0143  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1771206pv.onChanged(java.lang.Object):void");
    }

    public static void Ig(ViewOnClickListenerC1771206pv viewOnClickListenerC1771206pv, View view) {
        String simpleName;
        viewOnClickListenerC1771206pv.getClass();
        if (!((IUserService) ServiceManager.getService(IUserService.class)).user().isLogin()) {
            viewOnClickListenerC1771206pv.h = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).login(view.getContext(), MiddlewareLoginParams.builder().build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(viewOnClickListenerC1771206pv, 670), new C694602gf());
        } else {
            viewOnClickListenerC1771206pv.Kg();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1771206pv.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gam38.w.gam84", "com_bytedance_android_livesdk_gameguess_widget_GameGuessPredictorWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
