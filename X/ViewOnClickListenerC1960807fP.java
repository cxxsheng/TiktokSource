package X;

import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.AObjectS296S0100000_3;
import Y.ARunnableS145S0000000_3;
import Y.ARunnableS342S0100000_3;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Environment;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.model.BlankEvent;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragParentView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.widget.LiveRecordBackgroundDialog;
import com.bytedance.android.livesdk.config.LIVE_FANS_GROUP_GUIDE_SHARE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.record.ILiveRecordController;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.V3Utils$TYPE;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.07fP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ViewOnClickListenerC1960807fP extends LiveRecyclableWidget implements View.OnClickListener, WeakHandler.IHandler, DialogInterface.OnDismissListener, Observer<KVData>, InterfaceC1962707fi {
    public static boolean R;
    public View A;
    public TextView B;
    public TextView C;
    public View D;
    public View E;
    public long F;
    public boolean G;
    public View H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public RecordDragParentView f1275J;
    public C1963107fm K;
    public C1961607fX L;
    public C07AM N;
    public TextView a;
    public View b;
    public TextView c;
    public boolean d;
    public final boolean e;
    public WeakHandler f;
    public C1481360oXj g;
    public int h;
    public InterfaceC1962007fb k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1277m;
    public ILiveRecordController.IRecorderListener n;
    public boolean o;
    public long q;

    /* renamed from: t, reason: collision with root package name */
    public Room f1278t;
    public boolean u;
    public InterfaceC639450Ovs v;
    public Intent w;
    public View x;
    public boolean y;
    public View z;
    public int i = 5;
    public int j = 15;
    public boolean p = true;
    public int r = 576;
    public int s = 1024;
    public final AObjectS143S0100000_3 M = new AObjectS143S0100000_3(this, 93);

    /* renamed from: O, reason: collision with root package name */
    public final boolean f1276O = C07A6.LIZ.getValue().booleanValue();
    public final C1961107fS P = new C1961107fS(this);
    public final C1960907fQ Q = new C1960907fQ(this);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a198";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        boolean z;
        super.onStop();
        if (this.f1277m) {
            if (this.h >= this.i) {
                z = true;
            } else {
                z = false;
            }
            xh(z);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        Room room = (Room) this.dataCenter.get("data_room");
        this.f1278t = room;
        if (LiveFlavorUtils.isDouyin && this.e) {
            if (room == null || room.getStreamType() != LiveMode.THIRD_PARTY) {
                return R.layout.__res_0x7f0d428c;
            }
            return R.layout.__res_0x7f0d428b;
        }
        return R.layout.__res_0x7f0d428b;
    }

    public final void hide() {
        C1961607fX c1961607fX;
        C1963107fm c1963107fm = this.K;
        if (c1963107fm != null) {
            c1963107fm.LIZIZ();
        }
        C07F3.LIZLLL().LJFF();
        Jg(false);
        if (LiveFlavorUtils.isDouyin) {
            if (!this.G) {
                C1673506aA.LJFF().LIZ(ToolbarButton.RECORD.extended());
                C1673506aA.LJFF().LIZLLL(ToolbarButton.RECORD_LANDSCAPE, new C1797406u9(true));
            }
        } else {
            getDataCenter().lambda$put$1("data_screen_record_is_open", Boolean.FALSE);
        }
        C1713006gX.LIZLLL().LJ().LIZIZ(ILiveRecordService.RecordStatus.FINISH);
        RxBus.LIZJ().LIZ(new C063J(false));
        this.contentView.setVisibility(8);
        R = false;
        this.p = true;
        if (C1962107fc.LIZ.getValue().booleanValue() && (c1961607fX = this.L) != null) {
            LiveAccessibilityHelper.LJIIL(this.context, c1961607fX);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        xh(false);
        InterfaceC1962007fb interfaceC1962007fb = this.k;
        if (interfaceC1962007fb != null) {
            interfaceC1962007fb.dismissAllowingStateLoss();
        }
        getDataCenter().removeObserver("data_keyboard_status", this.M);
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
        if (!LiveFlavorUtils.isDouyin && !TextUtils.isEmpty(this.l)) {
            C1713006gX.LIZLLL().LJ().LJFF();
        }
        this.l = null;
        C07AM c07am = this.N;
        if (c07am != null) {
            DataCenter dataCenter = c07am.a;
            if (dataCenter != null) {
                dataCenter.removeObserver(c07am);
            }
            IMessageManager iMessageManager = c07am.d;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(c07am);
            }
            c07am.e.clear();
        }
    }

    public final void uh() {
        UIUtils.setViewVisibility(this.E, 0);
        UIUtils.setViewVisibility(this.x, 0);
        UIUtils.setViewVisibility(this.c, 0);
        UIUtils.setViewVisibility(this.b, 0);
        if (!this.G) {
            C1673506aA.LIZLLL().LJI(ExtendedToolbarButton.LIZ(ToolbarButton.RECORD_LANDSCAPE));
            C1673506aA.LIZLLL().LJI(ExtendedToolbarButton.LIZ(ToolbarButton.SWITCH_SCREEN_ORIENTATION));
            C1673506aA.LIZLLL().LJI(ExtendedToolbarButton.LIZ(ToolbarButton.RECORD_COMBINE));
        }
        View view = this.D;
        if (view != null) {
            view.setVisibility(0);
        }
        if (!isScreenPortrait()) {
            UIUtils.setViewVisibility(this.z, 0);
        }
        this.h = 0;
        this.f1277m = false;
        QmiHandler.removeMessages2(this.f, 2);
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("streamer_record");
    }

    public final void vh() {
        if (this.f1277m) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            wh();
            return;
        }
        if (C1646680sqN.LIZ.getValue().booleanValue()) {
            Activity activityLIZ = C1295704vQ.LIZ(this.context);
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            new C21244117y8(activityLIZ).LIZIZ(new InterfaceC1774330wAG() { // from class: X.07fY
                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... strArr) {
                    this.LIZ.wh();
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... strArr) {
                    ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP = this.LIZ;
                    if (!viewOnClickListenerC1960807fP.p) {
                        viewOnClickListenerC1960807fP.hide();
                    }
                }
            }, null, TokenCert.with("bpea-live_record_LiveRecordWidget"), "android.permission.RECORD_AUDIO");
        } else {
            Activity activityLIZ2 = C1295704vQ.LIZ(this.context);
            SettingKey<Boolean> settingKey2 = C0WW3.LIZ;
            C21244117y8 c21244117y8 = new C21244117y8(activityLIZ2);
            c21244117y8.LIZLLL = new ARunnableS145S0000000_3(3);
            c21244117y8.LJ = new ARunnableS145S0000000_3(4);
            c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.07fW
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... strArr) {
                    ViewOnClickListenerC1960807fP.th(V3Utils$TYPE.CLICK, "cancel");
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... strArr) {
                    this.LIZ.wh();
                }
            }, null, TokenCert.with("bpea-live_record_storage_LiveRecordWidget"), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO");
        }
    }

    public final void wh() {
        InterfaceC639450Ovs interfaceC639450Ovs;
        if (isViewValid() && !this.f1277m) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("record");
            sb.append(System.currentTimeMillis());
            sb.append(".mp4");
            this.l = C1952607e5.LIZJ(this.context, StringBuilderCache.release(sb));
            if (((float) ((Environment.getDataDirectory().getFreeSpace() * 1.0d) / 1048576.0d)) < 20.0f) {
                ToastUtil.centerToast(R.string.__res_0x7f11a43a);
                return;
            }
            if (this.l == null) {
                ToastUtil.centerToast(R.string.__res_0x7f11a437);
                uh();
                return;
            }
            Intent intentLIZ = C1713006gX.LIZLLL().LJ().LIZ();
            this.w = intentLIZ;
            if (intentLIZ == null) {
                startActivityForResult(C1962907fk.LIZ((MediaProjectionManager) this.context.getSystemService("media_projection")), 42342);
                return;
            }
            Intent intent = this.w;
            if (intent == null || (interfaceC639450Ovs = this.v) == null) {
                return;
            }
            this.f1277m = true;
            C1481360oXj c1481360oXj = new C1481360oXj(intent, this.context, interfaceC639450Ovs);
            this.g = c1481360oXj;
            c1481360oXj.LJ = this.P;
            ILiveRecordController.Config defaultConfig = c1481360oXj.getDefaultConfig();
            defaultConfig.havaVideo = true;
            defaultConfig.haveAudio = true;
            defaultConfig.useMediaMuxer = false;
            defaultConfig.videoWidth = this.r;
            defaultConfig.videoHeight = this.s;
            defaultConfig.videoBitrate = 2097152;
            defaultConfig.audioBitrate = 73728;
            defaultConfig.videoFps = 25;
            this.g.setConfig(defaultConfig);
            this.h = 0;
            try {
                ALogger.d("LiveRecordWidget", "call startRecord");
                this.g.startRecord(this.l);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.rec.liv264", "strecviwsdcarpe", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public void onEvent(ClearScreenEvent clearScreenEvent) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1960807fP.class.getName());
            Ig(this, view);
        }
    }

    public ViewOnClickListenerC1960807fP(boolean z) {
        this.e = z;
    }

    public static void Jg(boolean z) {
        IShareGuideService iShareGuideService;
        if (LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue() && (iShareGuideService = (IShareGuideService) C1713006gX.LIZLLL().LIZIZ().LIZ(IShareGuideService.class)) != null) {
            iShareGuideService.markShow(z);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        C1713006gX.LIZLLL().LJ().LIZIZ(ILiveRecordService.RecordStatus.FINISH);
        uh();
        if (!LiveFlavorUtils.isDouyin && !TextUtils.isEmpty(this.l)) {
            C1713006gX.LIZLLL().LJ().LJFF();
        }
        this.l = null;
        C07F3.LIZLLL().LJFF();
        Jg(false);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.f1278t = (Room) this.dataCenter.get("data_room");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveRecordWidget_onInit_mHandler");
        this.f = weakHandler;
        int iIntValue = new SSettingKey<Integer>() { // from class: X.07fa
        }.getValue().intValue();
        int iIntValue2 = new SSettingKey<Integer>() { // from class: X.07fZ
        }.getValue().intValue();
        if (iIntValue >= 1 && iIntValue <= iIntValue2) {
            this.i = iIntValue;
            this.j = iIntValue2;
        }
    }

    public static void Kg(boolean z) throws JSONException {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                str = "start";
            } else {
                str = "stop";
            }
            jSONObject.put("type", str);
            jSONObject.put("source", C1713006gX.LIZLLL().LJ().getSource());
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
            if (iBaseBrowserService != null) {
                iBaseBrowserService.sendEventToAllJsBridges("live.screenRecordStatus", jSONObject);
            }
            ALogger.i("LiveRecordWidget", "notifyRecordStatusChange success. isRecording=" + z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.rec.liv264", "norecstacha", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("LiveRecordWidget", "notifyRecordStatusChange error", e);
        }
    }

    public final void Lg(boolean z) {
        int i;
        int i2;
        this.u = !this.u;
        if (C1962107fc.LIZ.getValue().booleanValue()) {
            if (this.u) {
                LiveAccessibilityHelper.LJFF(this.c, C1621630sBy.LJJIII(R.string.__res_0x7f11a953));
            } else {
                LiveAccessibilityHelper.LJFF(this.c, C1621630sBy.LJJIII(R.string.__res_0x7f1193b5));
            }
        }
        C1713006gX.LIZLLL().LJ().LIZJ(this.u);
        TextView textView = this.c;
        if (this.u) {
            i = R.drawable.__res_0x7f086a17;
        } else {
            i = R.drawable.__res_0x7f086a16;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(0, i, 0, 0);
        View view = this.A;
        if (view != null) {
            if (this.u) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
        RxBus.LIZJ().LIZ(new C063J(this.u));
        if (z) {
            HashMap map = new HashMap();
            map.put("anchor_id", this.f1278t.author().getIdString());
            map.put("room_id", String.valueOf(this.f1278t.getId()));
            String str = "0";
            map.put("is_recording", "0");
            AdminRecordManager.LJIIIZ(map);
            if (!isScreenPortrait()) {
                str = ProfileManager.VERSION;
            }
            map.put("room_orientation", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_clear_button_click", map, new C274780Aj3());
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (!isViewValid()) {
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                long jUptimeMillis = SystemClock.uptimeMillis() - ((Long) message.obj).longValue();
                long jLongValue = ((Long) message.obj).longValue();
                long j = jUptimeMillis / 1000;
                int i2 = (int) j;
                this.h = i2;
                if (i2 >= this.j) {
                    this.f.sendEmptyMessage(1);
                }
                C1963107fm c1963107fm = this.K;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(String.format(Locale.getDefault(), "%02d", Long.valueOf(j / 60)));
                sb.append(String.format(Locale.getDefault(), ":%02d ", Long.valueOf(j % 60)));
                String time = StringBuilderCache.release(sb);
                c1963107fm.getClass();
                Intrinsics.checkNotNullParameter(time, "time");
                c1963107fm.LJIIIIZZ.setText(time);
                WeakHandler weakHandler = this.f;
                weakHandler.sendMessageDelayed(weakHandler.obtainMessage(2, Long.valueOf(jLongValue)), 300L);
                return;
            }
            return;
        }
        xh(true);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IMessageManager value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C07A5 c07a5LIZ;
        this.G = ((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
        DisplayMetrics displayMetricsLJIILL = C1621630sBy.LJIILL(C1295704vQ.LIZ(this.context));
        int i = displayMetricsLJIILL.heightPixels;
        int i2 = displayMetricsLJIILL.widthPixels;
        if (this.G) {
            this.r = 576;
            this.s = (int) (576 * (i / i2));
        } else {
            this.s = 576;
            this.r = (int) (576 * (i2 / i));
        }
        getDataCenter().observeForever("data_keyboard_status", this.M);
        registerRxBus(C1722006hz.class, new AConsumerS91S0100000_3(this, 364));
        registerRxBus(C1483580obJ.class, new AConsumerS91S0100000_3(this, 365));
        registerRxBus(C1644006Pb.class, new AConsumerS91S0100000_3(this, 366));
        registerRxBus(C804102yK.class, new AConsumerS91S0100000_3(this, 367));
        this.contentView.setVisibility(8);
        R = false;
        C07AM c07am = new C07AM(this.dataCenter, new AObjectS296S0100000_3(this, 6));
        this.N = c07am;
        if (C079C.LIZ(c07am.a, false)) {
            ALogger.i(c07am.c, "不监听");
            return;
        }
        if (UserSetting.LIZIZ()) {
            DataCenter dataCenter = c07am.a;
            if (dataCenter == null || (c07a5LIZ = C079X.LIZ(dataCenter)) == null) {
                return;
            }
            RxUtilKt.LIZIZ(c07a5LIZ.isAdmin().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(c07am, 560), 363)), c07am.e);
            RxUtilKt.LIZIZ(c07a5LIZ.gl0().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(c07am, c07a5LIZ, 72), 363)), c07am.e);
            return;
        }
        DataCenter dataCenter2 = c07am.a;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_user_in_room", c07am);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, c07am.a, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        } else {
            value = null;
        }
        c07am.d = value;
        if (value == null) {
            return;
        }
        value.addMessageListener(MessageType.ADMIN_PRIVILEGE_CHANGE.getIntType(), c07am);
    }

    public final void xh(boolean z) {
        String str;
        if (!isViewValid()) {
            return;
        }
        C07F3.LIZLLL().LIZ();
        hide();
        C1481360oXj c1481360oXj = this.g;
        if (c1481360oXj != null) {
            c1481360oXj.stopRecord();
        }
        C1713006gX.LIZLLL().LJ().LIZIZ(ILiveRecordService.RecordStatus.FINISH);
        if (z) {
            if (!FileUtils.checkFileExists(this.l)) {
                ALogger.e("LiveRecordWidget", "stopRecord, but file is not exit");
                ToastUtil.centerToast(R.string.__res_0x7f11a456);
                uh();
            } else if (!this.o) {
                HashMap map = new HashMap();
                map.put("room_id", String.valueOf(this.f1278t.getId()));
                map.put("anchor_id", this.f1278t.getOwner().getIdStr());
                map.put("time", String.valueOf(this.h));
                AdminRecordManager.LJIIIZ(map);
                if (isScreenPortrait()) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                map.put("room_orientation", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_time", map, new C274780Aj3());
                InterfaceC1962007fb interfaceC1962007fb = this.k;
                if (interfaceC1962007fb != null && interfaceC1962007fb.isDialogShowing()) {
                    return;
                }
                if (C1952607e5.LJFF(this.f1278t, this.e) || (this.f1276O && !this.e)) {
                    String str2 = this.l;
                    Rect rect = new Rect();
                    if (this.u) {
                        this.A.getGlobalVisibleRect(rect);
                    } else {
                        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
                        if (iMicRoomService != null && iMicRoomService.isMicRoom(this.f1278t)) {
                            if (getWidgetInfo(iMicRoomService.getMicRoomOfficialInfoWidget()) != null) {
                                rect = getWidgetInfo(iMicRoomService.getMicRoomOfficialInfoWidget()).getGlobalVisibleRect();
                            }
                        } else if (getWidgetInfo(((INavigationService) ServiceManager.getService(INavigationService.class)).getUserInfoWidget()) != null) {
                            rect = getWidgetInfo(((INavigationService) ServiceManager.getService(INavigationService.class)).getUserInfoWidget()).getGlobalVisibleRect();
                        }
                    }
                    DisplayMetrics displayMetricsLJIILL = C1621630sBy.LJIILL(C1295704vQ.LIZ(this.context));
                    float f = (this.s * 1.0f) / displayMetricsLJIILL.heightPixels;
                    float f2 = this.r * 1.0f;
                    float f3 = this.s * 1.0f;
                    RectF rectF = new RectF((rect.left * f) / f2, (rect.top * f) / f3, (rect.right * f) / f2, (rect.bottom * f) / f3);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rect:");
                    sb.append(rect);
                    sb.append(" rectF:");
                    sb.append(rectF);
                    sb.append(" zoom:");
                    sb.append(f);
                    sb.append(" height:");
                    sb.append(displayMetricsLJIILL.heightPixels);
                    sb.append(" width:");
                    sb.append(displayMetricsLJIILL.widthPixels);
                    sb.append(" vWidth:");
                    sb.append(this.r);
                    sb.append(" vHeight:");
                    sb.append(this.s);
                    ALogger.d("LiveRecordWidget", StringBuilderCache.release(sb));
                    this.k = LiveRecordPreviewDialog.newInstance(str2, rectF, this.Q, this.e, this.f1278t, this.G, this.dataCenter, this.r, this.s, this.F, System.currentTimeMillis(), this.u);
                    this.dataCenter.lambda$put$1("cmd_show_record_finished_dialog", new BlankEvent());
                } else {
                    this.k = new LiveRecordBackgroundDialog(C1295704vQ.LIZ(this.context), this.f1278t, this.Q, this.e, 1, this.l);
                }
                this.k.setOnDismissListener(this);
                TimonTransmit.android_view_View_postDelayed(this.contentView, new Runnable() { // from class: X.07fR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.uh();
                        if (!this.a.isViewValid()) {
                            return;
                        }
                        InterfaceC1962007fb interfaceC1962007fb2 = this.a.k;
                        if ((interfaceC1962007fb2 != null && interfaceC1962007fb2.isDialogShowing()) || C1713006gX.LIZLLL().LJ().isPreview()) {
                            return;
                        }
                        C1713006gX.LIZLLL().LJ().LIZIZ(ILiveRecordService.RecordStatus.PREVIEW);
                        Fragment fragmentFindFragmentByTag = ((FragmentActivity) this.a.context).getSupportFragmentManager().findFragmentByTag(InterfaceC1962007fb.class.getSimpleName());
                        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Fragment ");
                            sb2.append(fragmentFindFragmentByTag);
                            sb2.append(" already added.");
                            ALogger.e("LiveRecordWidget", StringBuilderCache.release(sb2));
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Show record share dialog ");
                        sb3.append(this.a.k);
                        ALogger.e("LiveRecordWidget", StringBuilderCache.release(sb3));
                        this.a.getClass();
                        ViewOnClickListenerC1960807fP.Jg(true);
                        ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP = this.a;
                        viewOnClickListenerC1960807fP.k.show(((FragmentActivity) viewOnClickListenerC1960807fP.context).getSupportFragmentManager(), InterfaceC1962007fb.class.getSimpleName());
                    }
                }, 100L);
            } else {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_live_auto_record_finish", this.l);
                    this.o = false;
                }
                uh();
            }
        } else {
            uh();
        }
        this.f1277m = false;
        if (Build.VERSION.SDK_INT >= 34) {
            this.w = null;
            C1713006gX.LIZLLL().LJ().LIZLLL(this.w);
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public static void th(V3Utils$TYPE v3Utils$TYPE, String str) {
        if (TextUtils.isEmpty("save")) {
            return;
        }
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(null)) {
            c274780Aj3.LIZLLL = null;
        }
        if (!TextUtils.isEmpty(str)) {
            c274780Aj3.LJI = str;
        }
        map.put("popup_type", "save");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        c274780Aj3.LIZ = UGCMonitor.TYPE_VIDEO;
        c274780Aj3.LJFF = v3Utils$TYPE.getType();
        iLiveLoggerLIZLLL.sendLog("system_popup", map, c274780Aj3);
    }

    public static void Ig(ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP, View view) {
        viewOnClickListenerC1960807fP.getClass();
        String str = "0";
        if (R.id.tv_cancel != view.getId() && R.id.f8__res_0x7f0a2c3e != view.getId()) {
            if (R.id._1xw_res_0x7f0ab583 == view.getId()) {
                viewOnClickListenerC1960807fP.Lg(true);
            } else if (R.id.nkj == view.getId()) {
                viewOnClickListenerC1960807fP.o = false;
                viewOnClickListenerC1960807fP.vh();
                HashMap map = new HashMap();
                map.put("anchor_id", viewOnClickListenerC1960807fP.f1278t.author().getIdString());
                map.put("room_id", String.valueOf(viewOnClickListenerC1960807fP.f1278t.getId()));
                AdminRecordManager.LJIIIZ(map);
                if (!viewOnClickListenerC1960807fP.isScreenPortrait()) {
                    str = ProfileManager.VERSION;
                }
                map.put("room_orientation", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_button_click", map, new C274780Aj3());
            }
        } else {
            viewOnClickListenerC1960807fP.hide();
            HashMap map2 = new HashMap();
            map2.put("anchor_id", viewOnClickListenerC1960807fP.f1278t.author().getIdString());
            map2.put("room_id", String.valueOf(viewOnClickListenerC1960807fP.f1278t.getId()));
            map2.put("is_recording", "0");
            AdminRecordManager.LJIIIZ(map2);
            if (!viewOnClickListenerC1960807fP.isScreenPortrait()) {
                str = ProfileManager.VERSION;
            }
            map2.put("room_orientation", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_cancel_click", map2, new C274780Aj3());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1960807fP.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.rec.liv264", "com_bytedance_android_livesdk_chatroom_viewmodule_record_LiveRecordWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        long jLIZ;
        if (i != 42342) {
            return;
        }
        if (i2 == 0) {
            ToastUtil.centerToast(R.string.__res_0x7f11a43c);
            uh();
            if (this.o || !this.p) {
                hide();
                return;
            }
            return;
        }
        this.w = intent;
        C1713006gX.LIZLLL().LJ().LIZLLL(intent);
        if (this.contentView != null) {
            C1962607fh value = C1962507fg.LIZ.getValue();
            if (Build.VERSION.SDK_INT >= value.LIZJ()) {
                jLIZ = value.LIZ();
            } else {
                jLIZ = 300;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live record first delay time = ");
            sb.append(jLIZ);
            ALogger.i("LiveRecordWidget", StringBuilderCache.release(sb));
            if (jLIZ <= 0) {
                if (!this.f1277m && isViewValid()) {
                    vh();
                    return;
                }
                return;
            }
            TimonTransmit.android_view_View_postDelayed(this.contentView, new ARunnableS342S0100000_3(this, 33), jLIZ);
        }
    }
}
