package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.record.ILiveRecordController;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* renamed from: X.06PP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06PP implements C078W, ILiveRecordController.IRecorderListener {
    public final Context a;
    public final Room b;
    public InterfaceC639450Ovs c;
    public final boolean d;
    public View e;
    public Disposable f;
    public boolean g;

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

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderInfo(int i, int i2, int i3) {
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderInfoError(int i, int i2, Exception exc) {
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderStarted() {
        this.g = false;
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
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

    public final boolean LIZIZ() {
        Context context = this.a;
        if (context == null || context.getResources().getConfiguration().orientation != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onStartRecorder() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (interfaceC639450Ovs != null && this.d) {
            if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                Object[] objArr = {"live record"};
                if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(-538161732);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.LJJJJL("live record");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C06PP.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
        if ((abstractC1128204Mr instanceof C1797406u9) && this.e != null) {
            this.g = ((C1797406u9) abstractC1128204Mr).LIZ;
        } else {
            if (!(abstractC1128204Mr instanceof C04MV)) {
                return;
            }
            LIZJ(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRecorderStoped(java.lang.String r13) {
        /*
            r12 = this;
            X.0Ovs r8 = r12.c
            r2 = 1
            if (r8 == 0) goto L46
            boolean r0 = r12.d
            if (r0 == 0) goto L46
            r4 = 9200013(0x8c618d, float:1.2891964E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            java.lang.String r1 = "live record"
            if (r0 != 0) goto L49
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r3 = 0
            r9[r3] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L49
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r11.<init>(r3, r0)
            r0 = -1209695517(0xffffffffb7e582e3, float:-2.7359876E-5)
            r11.setHashTokenValue(r0)
            r11.psm = r3
            r5 = 9200013(0x8c618d, float:1.2891964E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "stopAudioCapture"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L49
        L46:
            r12.g = r2
            return
        L49:
            r8.LJJJJLI(r1)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06PP.onRecorderStoped(java.lang.String):void");
    }

    public final void LIZJ(boolean z) {
        String str;
        String str2;
        if (this.c == null) {
            if (NewBroadcastSharedConfig.LIZ()) {
                ScopeManager scopeManager = ScopeManager.LIZ;
                BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
                scopeManager.getClass();
                if (ScopeManager.LJFF(companion, InterfaceC1409230mfO.class) != null) {
                    ((InterfaceC1409230mfO) ScopeManager.LJFF(companion, InterfaceC1409230mfO.class)).init();
                }
            } else {
                ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).init();
            }
            this.c = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getRecordLiveStream(this.a);
        }
        RxBus.LIZJ().LIZ(new C1644006Pb(this.c, this, false, 0L, z, "more_function"));
        HashMap map = new HashMap();
        map.put("anchor_id", String.valueOf(this.b.author().getIdString()));
        map.put("room_id", String.valueOf(this.b.getId()));
        AdminRecordManager.LJIIIZ(map);
        if (LIZIZ()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        if (LIZIZ()) {
            str2 = "more_function";
        } else {
            str2 = "button";
        }
        map.put("enter_way", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_screen_click", map, new C274780Aj3(), Room.class);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String str;
        this.e = view;
        HashMap map = new HashMap();
        AdminRecordManager.LJIIIZ(map);
        if (LIZIZ()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_record_button_show", map, Room.class, new C274780Aj3());
        this.g = true;
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderError(int i, Exception exc) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (interfaceC639450Ovs != null && this.d) {
            if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                Object[] objArr = {"live record"};
                if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(-1798482935);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.LJJJJLI("live record");
        }
    }

    public static void LIZ(C06PP c06pp, View view) {
        String simpleName;
        if (c06pp.g) {
            if (!((IUserService) ServiceManager.getService(IUserService.class)).user().isLogin()) {
                c06pp.f = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).login(view.getContext(), MiddlewareLoginParams.builder().build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(c06pp, 426), new C694602gf());
            } else {
                c06pp.LIZJ(false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c06pp.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarLiveRecordBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarLiveRecordBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C06PP(Context context, InterfaceC639450Ovs interfaceC639450Ovs, Room room) {
        boolean z;
        this.a = context;
        this.c = interfaceC639450Ovs;
        this.b = room;
        if (interfaceC639450Ovs == null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }
}
