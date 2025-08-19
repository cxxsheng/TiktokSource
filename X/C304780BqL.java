package X;

import Y.ACListenerS100S0300000_6;
import Y.ACListenerS16S0001000_6;
import Y.ACListenerS18S0210000_6;
import Y.ACListenerS201S0000000_6;
import Y.ACListenerS239S0200000_3;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS141S0300000_6;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS272S0200000_6;
import Y.AConsumerS94S0100000_6;
import Y.ARunnableS35S0101000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.AnchorFastMatchEntryApi;
import com.bytedance.android.live.broadcast.api.CoreRoomApi;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.AnchorFastMatchGuideDialog;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.BattleShellConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveHashTagUseInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;

/* renamed from: X.0BqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304780BqL extends AbstractC304870BqU implements Observer<KVData> {
    public final DataCenter b;
    public final InterfaceC304790BqM c;
    public C274780Aj3 d;
    public RoomCenterDialog e;
    public RoomCenterDialog f;
    public RoomCenterDialog g;
    public AnchorFastMatchGuideDialog h;
    public LiveDialog i;
    public Disposable j;
    public Disposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f1423m;
    public Disposable n;
    public Disposable o;
    public Disposable p;
    public Disposable q;
    public final InterfaceC1450420njp r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public Room f1424t;
    public final CompositeDisposable u;
    public final Queue<KVData> v;
    public long w;

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.f1424t = (Room) this.b.get("data_room");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        this.u.clear();
    }

    public final int Jg() {
        Object obj;
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            obj = dataCenter.get("data_member_count");
        } else {
            obj = null;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.n;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.p;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.q;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        QmiHandler.removeCallbacksAndMessages2(this.s, null);
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() throws JSONException {
        super.onResume();
        this.u.clear();
        this.u.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS94S0100000_6(this, 13)));
        while (!this.v.isEmpty()) {
            onChanged((KVData) ((LinkedList) this.v).poll());
        }
    }

    public final boolean Ig() {
        InterfaceC1450420njp interfaceC1450420njp;
        Room room = this.f1424t;
        if (room != null && room.getStreamType() == LiveMode.AUDIO && C07S2.LIZ.getValue().booleanValue() && (interfaceC1450420njp = this.r) != null && interfaceC1450420njp.broadcastFloatWindowManager() != null && this.r.broadcastFloatWindowManager().LIZJ() == 0 && LivePluginProperties.LIVE_BROADCAST_WINDOW_CLOSE_DIALOG_SHOW_COUNT.LIZ().intValue() < 3) {
            return true;
        }
        return false;
    }

    public final void uh(HashMap<String, String> map) {
        C2359291HGy.LIZLLL().sendLog("anchor_close_live_popup", map, this.d, new RemoveStagingFlagLog());
    }

    public final void Kg(HashMap<String, String> map) {
        final String str;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_take_detail";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZ = "live_take";
        iLiveLoggerLIZLLL.sendLog("anchor_close_live_cancel", map, c274780Aj3, new RemoveStagingFlagLog());
        MobLogger.with(getContext()).send("anchor_close_live_popup", "cancel", this.f1424t.getId(), 0L);
        if (map == null) {
            str = "";
        } else {
            str = map.get("popup_strategy");
        }
        this.p = ((CoreRoomApi) LiveClient.get().getService(CoreRoomApi.class)).anchorOffBlocking(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0BqN
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                String str2 = str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("offBlocking strategy succ: ");
                sb.append(str2);
                ALogger.i("LiveBroadcastFragment", StringBuilderCache.release(sb));
            }
        }, new AConsumerS176S0000000_6(2));
    }

    public final void wh(HashMap<String, String> map) {
        if (Jg() <= 0) {
            map.put("popup_strategy", "no_audience");
        } else {
            map.put("popup_strategy", "has_audience");
        }
        uh(map);
        C0BVD c0bvdLIZ = C0BVD.LIZ();
        Context context = getContext();
        c0bvdLIZ.getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        builder.LJI(R.string.__res_0x7f11b1e8);
        builder.LIZ.LIZLLL = this.c.jU();
        builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS242S0200000_6(map, this, 6));
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS242S0200000_6(map, this, 7));
        builder.LJII();
        IPerfToolsService iPerfToolsService = C304760BqJ.LIZ;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a8  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(com.bytedance.ies.sdk.widgets.KVData r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C304780BqL.onChanged(com.bytedance.ies.sdk.widgets.KVData):void");
    }

    public void onEvent(LiveEvent liveEvent) {
        boolean z;
        boolean z2;
        boolean zLLLF;
        boolean zLJJLI;
        String strLIZ;
        String inviteMode;
        int action = liveEvent.getAction();
        int i = 1;
        if (action != 6 && action != 8) {
            if (action != 49) {
                if (action != 68) {
                    if (action == 69) {
                        Lg(113, new HashMap());
                        this.b.observe("key_vip_broadcast_restart_state", this);
                        return;
                    }
                    return;
                }
                if (!C1447710nfS.LJFF()) {
                    return;
                }
                this.b.lambda$put$1("key_live_broadcast_hot_restart_state", 1);
                this.b.observe("key_live_broadcast_hot_restart_state", this);
                return;
            }
            if (liveEvent.getExtra() == null) {
                return;
            }
            int i2 = ((C1481430oXq) liveEvent.getMessage()).b;
            if (i2 == 12) {
                i = 106;
            } else if (i2 == 13) {
                i = 107;
            } else if (i2 == 14) {
                i = 108;
            }
            Lg(i, liveEvent.getExtra());
            return;
        }
        Bundle data = liveEvent.getData();
        String str = ProfileManager.VERSION;
        if (((IRoomService) ServiceManager.getService(IRoomService.class)).isRecording()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
            return;
        }
        try {
            if (C304730BqG.LIZ.getValue().LIZIZ()) {
                RoomContext roomContextXo1 = RoomContext.xo1(this.b);
                Objects.requireNonNull(roomContextXo1);
                if (roomContextXo1.Fn1().getValue().booleanValue()) {
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.end1", "obackpre6", "java/lang/Exception", ProfileManager.VERSION);
        }
        int iIntValue = ((Integer) this.b.get("data_link_state", (String) 0)).intValue();
        final HashMap<String, String> mapEE = this.c.EE();
        Room room = this.f1424t;
        if (room != null) {
            mapEE.put("anchor_id", room.getOwnerUserIdString());
            mapEE.put("live_type", C0C7G.LIZ(this.f1424t.getStreamType()));
        }
        String string = "click";
        if (data != null) {
            string = data.getString("action_type", "click");
        }
        C069R.LIZ(mapEE);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_take_detail";
        c274780Aj3.LJFF = string;
        c274780Aj3.LIZ = "live_take";
        this.d = c274780Aj3;
        long jCurrentTimeMillis = System.currentTimeMillis() - LivePluginProperties.LIVE_BROADCAST_PAGE_START_TIME.LIZ().longValue();
        ALogger.e("LiveBroadcastFragment", "onBackKeyPressed broadcast duration:" + jCurrentTimeMillis);
        Room room2 = this.f1424t;
        if (room2 != null && room2.visibilityRange == 11) {
            C0BVD c0bvdLIZ = C0BVD.LIZ();
            Context context = getContext();
            c0bvdLIZ.getClass();
            LiveDialog.Builder builder = new LiveDialog.Builder(context, 11);
            builder.LJI(R.string.__res_0x7f118f81);
            builder.LIZIZ(3, R.string.__res_0x7f118f7f, new ACListenerS239S0200000_3(this, mapEE, 1));
            builder.LIZIZ(4, R.string.__res_0x7f118f7e, new ACListenerS242S0200000_6(mapEE, this, 8));
            builder.LIZ.LJIIJJI = false;
            DataCenter dataCenter = this.b;
            if (dataCenter == null || !((Boolean) dataCenter.get("data_broadcast_has_preview_interact_tool", (String) Boolean.FALSE)).booleanValue()) {
                builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f118f80);
                builder.LIZIZ(2, R.string.__res_0x7f118f7d, new ACListenerS239S0200000_3(this, mapEE, 0));
            }
            builder.LJII();
            C1441520nVT.LJIIJJI();
            return;
        }
        if (C07NN.LIZLLL(this.b).ch() && (jCurrentTimeMillis / 1000) / 60 < 1) {
            if (Jg() <= 0) {
                mapEE.put("popup_strategy", "no_audience");
            } else {
                mapEE.put("popup_strategy", "has_audience");
            }
            uh(mapEE);
            HashMap map = new HashMap();
            boolean zCh = C07NN.LIZLLL(this.b).ch();
            if (!zCh) {
                str = "0";
            }
            map.put("is_paidlive", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_paidlive_short_live_time_popup_show", map, C274780Aj3.class, Room.class);
            C0BVD c0bvdLIZ2 = C0BVD.LIZ();
            Context context2 = getContext();
            c0bvdLIZ2.getClass();
            LiveDialog.Builder builder2 = new LiveDialog.Builder(context2, 4);
            builder2.LJFF(R.string.__res_0x7f11a053);
            builder2.LIZIZ(0, R.string.__res_0x7f11a052, new ACListenerS18S0210000_6(this, zCh, mapEE, 0));
            builder2.LIZIZ(1, R.string.__res_0x7f11a051, new ACListenerS18S0210000_6(this, zCh, mapEE, 1));
            builder2.LJII();
            return;
        }
        String inviteMode2 = null;
        BattleShellConfig shellConfig = null;
        if (C270180Abd.LIZ(iIntValue, 4)) {
            mapEE.put("popup_strategy", "pk_ing");
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null) {
                C0CMU pkServiceExternal = iLinkServiceExternal.getPkServiceExternal();
                if (pkServiceExternal != null) {
                    strLIZ = pkServiceExternal.LIZ();
                } else {
                    strLIZ = null;
                }
                if (!TextUtils.isEmpty(strLIZ)) {
                    mapEE.put("transform_reason", strLIZ);
                }
                if (pkServiceExternal != null) {
                    inviteMode = pkServiceExternal.getInviteMode();
                } else {
                    inviteMode = null;
                }
                if (!TextUtils.isEmpty(inviteMode)) {
                    mapEE.put("invite_mode", inviteMode);
                }
                mapEE.put("connection_type", iLinkServiceExternal.getMultiDataHolderExternal().rd());
            }
            uh(mapEE);
            InterfaceC304830BqQ interfaceC304830BqQU2 = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().U2();
            if (interfaceC304830BqQU2 != null) {
                zLLLF = interfaceC304830BqQU2.LLLF();
                zLJJLI = interfaceC304830BqQU2.LJJLI();
                shellConfig = interfaceC304830BqQU2.getShellConfig();
            } else {
                zLLLF = false;
                zLJJLI = false;
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a058);
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a059);
            SpannableString spannableString = new SpannableString(strLJJIII);
            if (zLLLF) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a063);
                spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11a062));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 18, 26, 18);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 28, spannableString.length(), 18);
            } else if (shellConfig != null && shellConfig.getType() > 0) {
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a05c, shellConfig.getName(), shellConfig.getName());
                strLJJIII2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a05d, shellConfig.getName());
                spannableString = new SpannableString(strLJJIIJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 17, 23, 18);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 24, spannableString.length(), 18);
            } else if (zLJJLI) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a048);
                spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11a047));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 18, 26, 18);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 28, spannableString.length(), 18);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 17, 23, 18);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 24, spannableString.length(), 18);
            }
            C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 3);
            C1456860nuD c1456860nuD = c1456850nuC.LIZ;
            c1456860nuD.LIZJ = R.layout.__res_0x7f0d3a62;
            c1456860nuD.LJI = spannableString;
            c1456860nuD.LJII = 17;
            c1456860nuD.LJIJJ = false;
            c1456850nuC.LIZLLL(strLJJIII2, new ACListenerS201S0000000_6(4));
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a05a);
            ACListenerS242S0200000_6 aCListenerS242S0200000_6 = new ACListenerS242S0200000_6(mapEE, this, 13);
            C1456860nuD c1456860nuD2 = c1456850nuC.LIZ;
            c1456860nuD2.LJIILJJIL = strLJJIII3;
            c1456860nuD2.LJIILL = aCListenerS242S0200000_6;
            c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11a05b), new ACListenerS201S0000000_6(5));
            RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
            this.f = roomCenterDialogLIZ;
            if (roomCenterDialogLIZ.isShowing()) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.f);
            return;
        }
        if (C270180Abd.LIZ(iIntValue, 64)) {
            mapEE.put("popup_strategy", "has_link_user");
            ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal2 != null) {
                C0CMU pkServiceExternal2 = iLinkServiceExternal2.getPkServiceExternal();
                if (pkServiceExternal2 != null) {
                    inviteMode2 = pkServiceExternal2.getInviteMode();
                }
                if (!TextUtils.isEmpty(inviteMode2)) {
                    mapEE.put("invite_mode", inviteMode2);
                }
            }
            uh(mapEE);
            vh(7, mapEE);
            return;
        }
        if (C270180Abd.LIZ(iIntValue, 256)) {
            mapEE.put("popup_strategy", "has_link_user");
            uh(mapEE);
            vh(17, mapEE);
            return;
        }
        if (Ig()) {
            mapEE.put("popup_strategy", "voice_live_support_mini_window");
            uh(mapEE);
            if (this.e == null) {
                C1456850nuC c1456850nuC2 = new C1456850nuC(getContext(), 3);
                c1456850nuC2.LIZ.LIZJ = R.layout.__res_0x7f0d3a9a;
                c1456850nuC2.LJII(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086905));
                c1456850nuC2.LIZ.LJIJJ = false;
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a065);
                ACListenerS242S0200000_6 aCListenerS242S0200000_62 = new ACListenerS242S0200000_6(mapEE, this, 11);
                C1456860nuD c1456860nuD3 = c1456850nuC2.LIZ;
                c1456860nuD3.LJIILJJIL = strLJJIII4;
                c1456860nuD3.LJIILL = aCListenerS242S0200000_62;
                c1456850nuC2.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11a064), new ACListenerS535S0100000_6(this, 9));
                c1456850nuC2.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11b1b4), new ACListenerS201S0000000_6(3));
                c1456850nuC2.LIZ.LJIL = R.style.__res_0x7f120c12;
                c1456850nuC2.LIZ.LJI = C1621630sBy.LJJIII(R.string.__res_0x7f11a050);
                this.e = c1456850nuC2.LIZ();
            }
            if (!this.e.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.e);
            }
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_BROADCAST_WINDOW_CLOSE_DIALOG_SHOW_COUNT;
            C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
            return;
        }
        int currentScene = ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene();
        if (currentScene != 5 && currentScene != 9 && currentScene != 8 && currentScene != 10) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            mapEE.put("popup_strategy", "fast_match");
            th(data, "start", mapEE);
            this.j = ((AnchorFastMatchEntryApi) LiveClient.get().getService(AnchorFastMatchEntryApi.class)).checkAnchorFastMatch(this.f1424t.getRoomId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS141S0300000_6(this, mapEE, data, 0), new AConsumerS272S0200000_6(this, mapEE, 3));
            AnchorFastMatchGuideDialog anchorFastMatchGuideDialog = this.h;
            if (anchorFastMatchGuideDialog == null || anchorFastMatchGuideDialog.isShowing()) {
                return;
            }
            this.f1423m = Observable.timer(new SSettingKey<Long>() { // from class: X.0BqO
            }.getValue().longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS272S0200000_6(this, mapEE, 2), new AConsumerS176S0000000_6(1));
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j = this.w;
        if (j != 0 && jCurrentTimeMillis2 - j <= 500) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.w = jCurrentTimeMillis2;
        if (z2) {
            return;
        }
        if (C304730BqG.LIZ.getValue().LIZ()) {
            th(data, "start", mapEE);
            if (Jg() <= 0) {
                mapEE.put("popup_strategy", "no_audience");
            } else {
                mapEE.put("popup_strategy", "has_audience");
            }
            final AtomicReference atomicReference = new AtomicReference("other");
            final C304710BqE c304710BqE = new C304710BqE(getContext(), this.f1424t, this.c.jU(), data, mapEE);
            C0BVD c0bvdLIZ3 = C0BVD.LIZ();
            Context context3 = getContext();
            c0bvdLIZ3.getClass();
            LiveDialog.Builder builder3 = new LiveDialog.Builder(context3, 4);
            builder3.LJI(R.string.__res_0x7f11a04d);
            builder3.LIZ.LJFF = c304710BqE;
            builder3.LIZ.LIZLLL = this.c.jU();
            builder3.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS100S0300000_6(this, atomicReference, mapEE, 2));
            builder3.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS100S0300000_6(this, atomicReference, mapEE, 3));
            builder3.LIZ.LJIIIIZZ = new DialogInterface.OnDismissListener() { // from class: X.0BqK
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    boolean zIsDisposed;
                    C304780BqL c304780BqL = this.d;
                    HashMap map2 = mapEE;
                    Object obj = atomicReference.get();
                    Disposable disposable = c304710BqE.c;
                    if (disposable != null) {
                        zIsDisposed = disposable.isDisposed();
                    } else {
                        zIsDisposed = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(!zIsDisposed);
                    c304780BqL.getClass();
                    map2.put("dismiss_type", obj);
                    map2.put("is_loading", boolValueOf.toString());
                    C2359291HGy.LIZLLL().sendLog("anchor_close_live_dialog_dismiss", map2, c304780BqL.d, new RemoveStagingFlagLog());
                }
            };
            builder3.LJII();
            IPerfToolsService iPerfToolsService = C304760BqJ.LIZ;
            return;
        }
        th(data, "start", mapEE);
        this.k = ((CoreRoomApi) LiveClient.get().getService(CoreRoomApi.class)).fetchEndingBlockingStrategy(this.f1424t.getRoomId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS141S0300000_6(this, mapEE, data, 1), new AConsumerS141S0300000_6(this, mapEE, data, 2));
        LiveDialog liveDialog = this.i;
        if (liveDialog == null || liveDialog.isShowing()) {
            return;
        }
        this.l = Observable.timer(C304720BqF.LIZ.getValue().intValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS272S0200000_6(this, mapEE, 1), new AConsumerS176S0000000_6(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Lg(int i, HashMap map) {
        String str;
        long id;
        String idStr;
        String str2;
        String creationId;
        String source;
        C07OW.LIZ(this.f1424t, map);
        AnchorVideoResolutionManager.LIZ.getClass();
        map.put("resolution", AnchorVideoResolutionManager.LIZLLL());
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_take_detail";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZ = "live_take";
        iLiveLoggerLIZLLL.sendLog("anchor_close_live_confirm", map, c274780Aj3, new RemoveStagingFlagLog());
        String id2 = null;
        if (((Boolean) C0C58.LJIIL().LIZIZ).booleanValue()) {
            this.s.postDelayed(new ARunnableS35S0101000_6(this, i, 0), 1000L);
        } else {
            if (this.c != null) {
                this.b.lambda$put$1("cmd_stop_live_broadcast", Integer.valueOf(i));
                ((C1450070njG) this.c).vV(i);
            }
            LiveBroadcastBaseMonitor.LJ(0, null, true);
            LiveBroadcastBaseMonitor.LJFF(null, i, 6);
            C1450620nk9.LIZJ(this.f1424t, 2);
        }
        HashMap map2 = new HashMap();
        if (Boolean.TRUE.equals(this.b.get("data_has_sticker_effective"))) {
            str = "use";
        } else {
            str = "unused";
        }
        map2.put("use_status", str);
        DataCenter dataCenter = this.b;
        if (dataCenter != null && this.f1424t != null) {
            LiveHashTagUseInfo liveHashTagUseInfo = (LiveHashTagUseInfo) dataCenter.get("data_hash_tag_use_info");
            LiveHashTag liveHashTag = (LiveHashTag) this.b.get("cmd_update_live_challenge", (String) null);
            if (liveHashTag != null) {
                id2 = liveHashTag.getId();
                source = liveHashTag.getSource();
                creationId = liveHashTag.getCreationId();
            } else {
                creationId = null;
                source = null;
            }
            C300680Bjj.LIZ(this.f1424t.getOwnerUserIdString(), this.f1424t.getId(), creationId, id2, source, liveHashTagUseInfo);
        }
        ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
        Room room = this.f1424t;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        map2.put("room_id", String.valueOf(id));
        C274780Aj3 c274780Aj32 = new C274780Aj3();
        c274780Aj32.LIZIZ = "anchor_live_ending";
        c274780Aj32.LJFF = "other";
        c274780Aj32.LIZ = "live_take";
        iLiveLoggerLIZLLL2.sendLog("pm_live_sticker_use", map2, c274780Aj32, new RemoveStagingFlagLog());
        HashMap map3 = new HashMap();
        PluginProperty<Integer> pluginProperty = LivePluginProperties.ANCHOR_GIVE_DANMAKU_TO_ADMIN;
        map3.put("barrage_status", pluginProperty.LIZ().toString());
        StringBuilder sb = StringBuilderCache.get();
        PluginProperty<Set<String>> pluginProperty2 = LivePluginProperties.ANCHOR_GIVE_DANMAKU_TO_ADMIN_COUNT;
        sb.append(pluginProperty2.LIZ().size());
        sb.append("");
        map3.put("barrage_authorized_cnt", StringBuilderCache.release(sb));
        C07OW.LIZ(this.f1424t, map3);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_overclick", map3, new C274780Aj3(), Room.class);
        C289910BHu.LJ(pluginProperty, 0);
        pluginProperty2.LIZ().clear();
        if (new SSettingKey<C304840BqR>() { // from class: X.0BqP
            {
                new C304840BqR();
                new C304840BqR();
            }
        }.getValue().LIZ() && C1770106pk.LIZ.getValue().booleanValue()) {
            HashMap map4 = new HashMap();
            map4.put("anchor_id", String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr()));
            Room room2 = this.f1424t;
            if (room2 == null) {
                idStr = "0";
            } else {
                idStr = room2.getIdStr();
            }
            map4.put("room_id", idStr);
            if (LivePluginProperties.LIVE_SETTING_ANCHOR_GIFT_OPEN_VALUE.LIZ().booleanValue()) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            map4.put("gift_effect_status", str2);
            map4.put("live_type", C0C7G.LIZ(this.f1424t.getStreamType()));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_gift_effect_status", map4, new Object[0]);
        }
    }

    public final void vh(int i, HashMap map) {
        boolean zPo0;
        boolean zRd0;
        String strLJJIII;
        SpannableString spannableString;
        if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJI() != null) {
            zPo0 = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJI().po0();
            zRd0 = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJI().Rd0();
        } else {
            zPo0 = false;
            zRd0 = false;
        }
        if (zPo0) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a063);
            spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11a062));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 18, 26, 18);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 28, spannableString.length(), 18);
        } else if (zRd0) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a048);
            spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11a047));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 18, 26, 18);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 28, spannableString.length(), 18);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a055);
            spannableString = new SpannableString(C1621630sBy.LJJIII(R.string.__res_0x7f11a054));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 17, 23, 18);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 24, spannableString.length(), 18);
        }
        C1456850nuC c1456850nuC = new C1456850nuC(getContext(), 3);
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LIZJ = R.layout.__res_0x7f0d3a62;
        c1456860nuD.LJI = spannableString;
        c1456860nuD.LJII = 17;
        c1456860nuD.LJIJJ = false;
        c1456850nuC.LIZLLL(strLJJIII, new ACListenerS16S0001000_6(i, 0));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a05a);
        ACListenerS242S0200000_6 aCListenerS242S0200000_6 = new ACListenerS242S0200000_6(map, this, 12);
        C1456860nuD c1456860nuD2 = c1456850nuC.LIZ;
        c1456860nuD2.LJIILJJIL = strLJJIII2;
        c1456860nuD2.LJIILL = aCListenerS242S0200000_6;
        c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11a05b), new ACListenerS201S0000000_6(2));
        RoomCenterDialog roomCenterDialogLIZ = c1456850nuC.LIZ();
        this.g = roomCenterDialogLIZ;
        if (roomCenterDialogLIZ.isShowing()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.g);
    }

    public C304780BqL(InterfaceC304790BqM interfaceC304790BqM, DataCenter dataCenter, InterfaceC1450420njp interfaceC1450420njp) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "EndingBlockWidget_<init>_mHandler");
        this.s = transmitHandler;
        this.u = new CompositeDisposable();
        this.v = new LinkedList();
        this.w = 0L;
        this.c = interfaceC304790BqM;
        this.b = dataCenter;
        this.r = interfaceC1450420njp;
        dataCenter.observeForever("cmd_exit_room", this);
        dataCenter.observeForever("cmd_finish_broadcast_confirm_click", this);
    }

    public final void th(Bundle bundle, String str, HashMap map) {
        if (bundle != null) {
            try {
                if (bundle.containsKey("time") && !str.equals("start")) {
                    map.put("interval_time", String.valueOf(System.currentTimeMillis() - bundle.getLong("time")));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.end1", "senactl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        map.put("action_type", str);
        map.put("is_new_ending_dialog", String.valueOf(C304730BqG.LIZ.getValue().LIZ()));
        C2359291HGy.LIZLLL().sendLog("anchor_close_live_action", map, this.d, new RemoveStagingFlagLog());
    }
}
