package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C04MV;
import X.C06PW;
import X.C078W;
import X.C07BA;
import X.C0C7G;
import X.C0XNL;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C1644006Pb;
import X.C1673506aA;
import X.C1768806pX;
import X.C1768906pY;
import X.C1769006pZ;
import X.C1769206pb;
import X.C1797406u9;
import X.C1888507Lc;
import X.C2294081Ek7;
import X.C2294091Ek8;
import X.C2294211EkK;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1768706pW;
import X.InterfaceC1769506pe;
import X.InterfaceC2294141EkD;
import X.InterfaceC2294171EkG;
import X.InterfaceC639450Ovs;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.audiencerecord.LiveAudienceBacktrackPreviewDialog;
import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.android.livesdk.chatroom.liverecord.RecordEntranceDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarAudienceRecordBehavior;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarAudienceRecordBehavior implements C078W, InterfaceC2294171EkG {
    public final FragmentActivity a;
    public final boolean b;
    public final InterfaceC639450Ovs c;
    public final boolean d;
    public InterfaceC2294141EkD e;
    public InterfaceC1769506pe f;
    public DataCenter g;
    public Room h;
    public LiveCircleProgressView i;
    public ImageView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f6387m;
    public boolean n;
    public Disposable o;
    public final Lazy p;
    public final C1769006pZ q;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.InterfaceC2294171EkG
    public final void onProgressChange(float f) {
    }

    @Override // X.InterfaceC2294171EkG
    public final void onStatusChange(BacktrackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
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
    public final boolean showRedDot() {
        Boolean boolLIZ = LivePluginProperties.LIVE_SHOW_AUDIENCE_RECORD_COMBINE_RED_DOT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    public final void LIZIZ() {
        if (this.p.getValue() == null) {
            return;
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        InterfaceC639450Ovs interfaceC639450Ovs = (InterfaceC639450Ovs) this.p.getValue();
        Intrinsics.checkNotNull(interfaceC639450Ovs);
        rxBusLIZJ.LIZ(new C1644006Pb(interfaceC639450Ovs, new C06PW() { // from class: X.06PX
            @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
            public final void onRecorderStarted() {
                this.a.n = false;
            }

            @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
            public final void onStartRecorder() {
                InterfaceC637920OtP interfaceC637920OtP = (InterfaceC637920OtP) this.a.p.getValue();
                if (interfaceC637920OtP != null && this.a.d) {
                    if (!HeliosOptimize.shouldSkip(9200012, interfaceC637920OtP)) {
                        Object[] objArr = {"live record"};
                        if (!HeliosOptimize.shouldSkip(9200012, interfaceC637920OtP, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                            extraInfo.setHashTokenValue(2104337545);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC637920OtP, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    interfaceC637920OtP.LJJJJL("live record");
                }
            }

            @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
            public final void onRecorderStoped(String str) {
                ToolbarAudienceRecordBehavior toolbarAudienceRecordBehavior = this.a;
                toolbarAudienceRecordBehavior.n = true;
                InterfaceC637920OtP interfaceC637920OtP = (InterfaceC637920OtP) toolbarAudienceRecordBehavior.p.getValue();
                if (interfaceC637920OtP != null && this.a.d) {
                    if (!HeliosOptimize.shouldSkip(9200013, interfaceC637920OtP)) {
                        Object[] objArr = {"live record"};
                        if (!HeliosOptimize.shouldSkip(9200013, interfaceC637920OtP, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                            extraInfo.setHashTokenValue(1432803760);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC637920OtP, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    interfaceC637920OtP.LJJJJLI("live record");
                }
            }

            @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
            public final void onRecorderError(int i, Exception exc) {
                InterfaceC637920OtP interfaceC637920OtP = (InterfaceC637920OtP) this.a.p.getValue();
                if (interfaceC637920OtP != null && this.a.d) {
                    if (!HeliosOptimize.shouldSkip(9200013, interfaceC637920OtP)) {
                        Object[] objArr = {"live record"};
                        if (!HeliosOptimize.shouldSkip(9200013, interfaceC637920OtP, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                            extraInfo.setHashTokenValue(844016342);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC637920OtP, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    interfaceC637920OtP.LJJJJLI("live record");
                }
            }
        }, false, 0L, false, "more_function"));
    }

    public final void LIZJ() {
        LiveMode streamType;
        Object next;
        if (!this.n) {
            ToastUtil.centerToast(R.string.__res_0x7f11ab2f);
        }
        InterfaceC1769506pe interfaceC1769506pe = this.f;
        Intrinsics.checkNotNull(interfaceC1769506pe);
        switch (C2294211EkK.LIZ[interfaceC1769506pe.LIZ().ordinal()]) {
            case 1:
            case 2:
            case 3:
                List listLIZIZ = C1769206pb.LIZIZ(C1769206pb.LIZ, this.b, this.h);
                C1768806pX c1768806pX = RecordEntranceDialog.Companion;
                FragmentActivity fragmentActivity = this.a;
                C1769006pZ c1769006pZ = this.q;
                boolean z = this.b;
                c1768806pX.getClass();
                C1768806pX.LIZ(fragmentActivity, listLIZIZ, c1769006pZ, z);
                DataCenter dataCenter = this.g;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", new Object());
                }
                Iterator it = ((ArrayList) listLIZIZ).iterator();
                do {
                    streamType = null;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                } while (((C1768906pY) next).LIZ != 3);
                if (next != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Room room = this.h;
                    if (room != null) {
                        streamType = room.getStreamType();
                    }
                    linkedHashMap.put("live_type", C0C7G.LIZ(streamType));
                    C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_button_show", linkedHashMap, Room.class, C274780Aj3.class);
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
                DataCenter dataCenter2 = this.g;
                if (dataCenter2 != null) {
                    C2294081Ek7 c2294081Ek7 = LiveAudienceBacktrackPreviewDialog.Companion;
                    FragmentActivity fragmentActivity2 = this.a;
                    Intrinsics.checkNotNull(dataCenter2);
                    c2294081Ek7.getClass();
                    C2294081Ek7.LIZ(fragmentActivity2, dataCenter2);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarAudienceRecordBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (command instanceof C1797406u9) {
            this.n = ((C1797406u9) command).LIZ;
        } else {
            if (!(command instanceof C04MV)) {
                return;
            }
            LIZIZ();
        }
    }

    public static void LIZ(ToolbarAudienceRecordBehavior toolbarAudienceRecordBehavior, View view) {
        String simpleName;
        toolbarAudienceRecordBehavior.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "0";
        linkedHashMap.put("is_anchor", "0");
        if (!toolbarAudienceRecordBehavior.b) {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_landscape", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_combined_record_button_click", linkedHashMap, Room.class, C274780Aj3.class);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SHOW_AUDIENCE_RECORD_COMBINE_RED_DOT;
        if (pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        }
        UIUtils.setViewVisibility(toolbarAudienceRecordBehavior.f6387m, 4);
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            Intrinsics.checkNotNull(view);
            toolbarAudienceRecordBehavior.o = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).login(view.getContext(), MiddlewareLoginParams.builder().build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(toolbarAudienceRecordBehavior, 643), 400), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(417), 400));
        } else {
            toolbarAudienceRecordBehavior.LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarAudienceRecordBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAudienceRecordBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAudienceRecordBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) throws Throwable {
        C2294091Ek8 c2294091Ek8LIZLLL;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC2294141EkD interfaceC2294141EkD = (InterfaceC2294141EkD) dataCenter.get("data_audience_backtrace_service");
        this.e = interfaceC2294141EkD;
        if (interfaceC2294141EkD != null) {
            c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL();
        } else {
            c2294091Ek8LIZLLL = null;
        }
        this.f = c2294091Ek8LIZLLL;
        if (c2294091Ek8LIZLLL != null) {
            c2294091Ek8LIZLLL.LIZIZ(this);
        }
        this.h = (Room) dataCenter.get("data_room");
        this.g = dataCenter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.icon);
        if (viewGroup != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            if (this.b) {
                i = R.layout.__res_0x7f0d42e9;
            } else {
                i = R.layout.__res_0x7f0d42e8;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, true);
            this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lvs);
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.progress_view);
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.iq5);
            this.i = (LiveCircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.progress);
            this.f6387m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.red_dot);
            LiveCircleProgressView liveCircleProgressView = this.i;
            if (liveCircleProgressView != null) {
                liveCircleProgressView.setProgressColor(-1291845633);
                liveCircleProgressView.setCircleWidth(UtilityKotlinExtentionsKt.LJIIJ(2));
                liveCircleProgressView.setBgCircleWidth(UtilityKotlinExtentionsKt.LJIIJ(2));
                liveCircleProgressView.setBgCircleColor(436207615);
                liveCircleProgressView.setMaxProgress(100);
            }
            ImageView imageView = this.j;
            if (imageView != null) {
                Context contextLJI = C1621630sBy.LJI();
                if (this.b) {
                    i2 = R.drawable.__res_0x7f086b2a;
                } else if (LandscapeNewStyleUtils.LIZIZ()) {
                    i2 = R.drawable.__res_0x7f086b2c;
                } else {
                    i2 = R.drawable.__res_0x7f0868bd;
                }
                imageView.setImageDrawable(ContextCompat.getDrawable(contextLJI, i2));
            }
            UIUtils.setViewVisibility(this.j, 0);
            UIUtils.setViewVisibility(this.k, 4);
            UIUtils.setViewVisibility(this.l, 4);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "0";
        linkedHashMap.put("is_anchor", "0");
        if (!this.b) {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_landscape", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_combined_record_button_show", linkedHashMap, Room.class, C274780Aj3.class);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.06pZ] */
    public ToolbarAudienceRecordBehavior(FragmentActivity activity, boolean z, InterfaceC639450Ovs interfaceC639450Ovs, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = z;
        this.c = interfaceC639450Ovs;
        this.d = z2;
        this.n = true;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 290));
        this.q = new InterfaceC1768706pW() { // from class: X.06pZ
            @Override // X.InterfaceC1768706pW
            public final void LIZ(C1768906pY item, View itemView) {
                LiveMode streamType;
                Object obj;
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                int i = item.LIZ;
                if (i != 1) {
                    if (i == 3) {
                        ToolbarAudienceRecordBehavior toolbarAudienceRecordBehavior = this.LIZ;
                        InterfaceC1769506pe interfaceC1769506pe = toolbarAudienceRecordBehavior.f;
                        if (interfaceC1769506pe != null) {
                            switch (C2294211EkK.LIZ[interfaceC1769506pe.LIZ().ordinal()]) {
                                case 1:
                                case 2:
                                case 3:
                                    if (C1952607e5.LIZLLL(toolbarAudienceRecordBehavior.g)) {
                                        ToastUtil.centerToast(R.string.__res_0x7f11ab2f);
                                        break;
                                    } else {
                                        DataCenter dataCenter = toolbarAudienceRecordBehavior.g;
                                        Intrinsics.checkNotNull(dataCenter);
                                        dataCenter.lambda$put$1("cmd_save_back_record_preview_info", new Object());
                                        InterfaceC2294141EkD interfaceC2294141EkD = toolbarAudienceRecordBehavior.e;
                                        Intrinsics.checkNotNull(interfaceC2294141EkD);
                                        interfaceC2294141EkD.LIZIZ();
                                        break;
                                    }
                                case 4:
                                case 5:
                                case 6:
                                    DataCenter dataCenter2 = toolbarAudienceRecordBehavior.g;
                                    if (dataCenter2 != null) {
                                        C2294081Ek7 c2294081Ek7 = LiveAudienceBacktrackPreviewDialog.Companion;
                                        FragmentActivity fragmentActivity = toolbarAudienceRecordBehavior.a;
                                        Intrinsics.checkNotNull(dataCenter2);
                                        c2294081Ek7.getClass();
                                        C2294081Ek7.LIZ(fragmentActivity, dataCenter2);
                                        break;
                                    }
                                    break;
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Room room = toolbarAudienceRecordBehavior.h;
                        BacktrackState backtrackStateLIZ = null;
                        if (room != null) {
                            streamType = room.getStreamType();
                        } else {
                            streamType = null;
                        }
                        linkedHashMap.put("live_type", C0C7G.LIZ(streamType));
                        String str = "0";
                        if (toolbarAudienceRecordBehavior.b) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("room_orientation", obj);
                        InterfaceC1769506pe interfaceC1769506pe2 = toolbarAudienceRecordBehavior.f;
                        if (interfaceC1769506pe2 != null) {
                            backtrackStateLIZ = interfaceC1769506pe2.LIZ();
                        }
                        if (backtrackStateLIZ == BacktrackState.BACKTRACK_DOING) {
                            str = ProfileManager.VERSION;
                        }
                        linkedHashMap.put("is_record_status", str);
                        linkedHashMap.put("request_page", "live_room");
                        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_button_click", linkedHashMap, Room.class, C274780Aj3.class);
                        return;
                    }
                    return;
                }
                this.LIZ.LIZIZ();
            }
        };
    }
}
