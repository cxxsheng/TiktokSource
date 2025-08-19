package com.bytedance.android.livesdk.chatroom.ui.behavior;

import X.AbstractC1128204Mr;
import X.C04QB;
import X.C04YG;
import X.C078W;
import X.C0C7H;
import X.C0XNL;
import X.C1486070ofK;
import X.C1756906nc;
import X.C1803806vB;
import X.C1803906vC;
import X.C18474075h;
import X.C1888507Lc;
import X.C2407881J7v;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import X.InterfaceC1876707Go;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.ui.LandscapeSwitchVideoQualityDialog;
import com.bytedance.android.livesdk.chatroom.utils.uhdLogin.UhdLoginManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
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
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public final class ToolbarVideoQualityBehavior implements C078W, Observer<KVData> {
    public final Context a;
    public final Room b;
    public final boolean c;
    public final View.OnClickListener d;
    public View e;
    public DataCenter f;
    public C18474075h g;
    public boolean h;
    public final CompositeDisposable i;
    public final Lazy j;
    public final AObjectS143S0100000_3 k;
    public boolean l;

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
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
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

    public final void LIZJ() {
        LifecycleOwner lifecycleOwner;
        MutableLiveData<Integer> abrSwitch;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        IRoomEventHub eventHub = null;
        if (currentClient != null) {
            eventHub = currentClient.getEventHub();
        }
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (lifecycleOwner = currentClient2.getLifecycleOwner()) != null && eventHub != null && (abrSwitch = eventHub.getAbrSwitch()) != null) {
            abrSwitch.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 86));
        }
    }

    public final void LIZLLL() {
        List<LiveCoreSDKData.Quality> qualityList;
        Object next;
        String str;
        String currentResolution;
        IBaseStreamUrl iBaseStreamUrlLJJI;
        List<? extends IQuality> qualityList2;
        Object next2;
        String name;
        TextView textView;
        String currentResolution2;
        String string;
        String string2;
        TextView textView2;
        AudienceVideoResolutionManager.LIZ.getClass();
        View view = null;
        if (AudienceVideoResolutionManager.LJIILIIL()) {
            str = "自动";
        } else {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(this.f)) {
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
                if (interfaceC1876707GoLJIIJJI2 != null && (iBaseStreamUrlLJJI = interfaceC1876707GoLJIIJJI2.LJJI(this.f)) != null && (qualityList2 = iBaseStreamUrlLJJI.getQualityList()) != null) {
                    Iterator<T> it = qualityList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            String sdkKey = ((IQuality) next2).getSdkKey();
                            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                            if (currentClient != null) {
                                currentResolution2 = currentClient.getCurrentResolution();
                            } else {
                                currentResolution2 = null;
                            }
                            if (TextUtils.equals(sdkKey, currentResolution2)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    IQuality iQuality = (IQuality) next2;
                    if (iQuality != null && (name = iQuality.getName()) != null) {
                        View view2 = this.e;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("view");
                            view2 = null;
                        }
                        if ((view2 instanceof TextView) && (textView = (TextView) view2) != null) {
                            textView.setText(name);
                        }
                        LJ(name);
                        return;
                    }
                    return;
                }
                return;
            }
            StreamUrl streamUrl = this.b.getStreamUrl();
            if (streamUrl != null && (qualityList = streamUrl.getQualityList()) != null) {
                Iterator<T> it2 = qualityList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        String str2 = ((LiveCoreSDKData.Quality) next).sdkKey;
                        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
                        if (currentClient2 != null) {
                            currentResolution = currentClient2.getCurrentResolution();
                        } else {
                            currentResolution = null;
                        }
                        if (TextUtils.equals(str2, currentResolution)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) next;
                if (quality == null || (str = quality.name) == null) {
                    return;
                }
            } else {
                return;
            }
        }
        if (str.length() != 0) {
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view3 = null;
            }
            CharSequence text = ((TextView) view3).getText();
            String str3 = "";
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            if (Intrinsics.areEqual(string, str)) {
                return;
            }
            View view4 = this.e;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view4 = null;
            }
            if ((view4 instanceof TextView) && (textView2 = (TextView) view4) != null) {
                textView2.setText(str);
            }
            LJ(str);
            View view5 = this.e;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view5 = null;
            }
            View view6 = this.e;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
            } else {
                view = view6;
            }
            CharSequence text2 = ((TextView) view).getText();
            if (text2 != null && (string2 = text2.toString()) != null) {
                str3 = string2;
            }
            LiveAccessibilityHelper.LIZIZ(view5, str3, true);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarVideoQualityBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    public final boolean LIZ(Room room) {
        Set<String> qualities;
        List<LiveCoreSDKData.Quality> qualityList;
        IBaseStreamUrl iBaseStreamUrlLJJI;
        Intrinsics.checkNotNullParameter(room, "room");
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(this.f)) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI2 != null && (iBaseStreamUrlLJJI = interfaceC1876707GoLJIIJJI2.LJJI(this.f)) != null) {
                if (iBaseStreamUrlLJJI.isMultiPullDataValid()) {
                    List<? extends IQuality> qualityList2 = iBaseStreamUrlLJJI.getQualityList();
                    if (qualityList2 != null && qualityList2.size() > 1) {
                        return true;
                    }
                    return false;
                }
                Set<String> qualities2 = iBaseStreamUrlLJJI.getQualities();
                if (qualities2 != null && qualities2.size() > 1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (room.isMultiPullDataValid()) {
            StreamUrl streamUrl = room.getStreamUrl();
            if (streamUrl != null && (qualityList = streamUrl.getQualityList()) != null && qualityList.size() > 1) {
                return true;
            }
            return false;
        }
        StreamUrl streamUrl2 = room.getStreamUrl();
        if (streamUrl2 != null && (qualities = streamUrl2.getQualities()) != null && qualities.size() > 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kvData = (KVData) obj;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        if (!TextUtils.isEmpty(kvData.getKey())) {
            String key = kvData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1477198303) {
                if (iHashCode != 64125084) {
                    if (iHashCode == 161190806 && key.equals("cmd_switch_resolution_success")) {
                        LIZLLL();
                        return;
                    }
                    return;
                }
                if (!key.equals("data_video_resolution_degrade")) {
                    return;
                }
                LIZLLL();
                return;
            }
            if (!key.equals("data_switch_resolution_by_cast_screen")) {
                return;
            }
            LIZLLL();
        }
    }

    public final void LJ(String str) {
        TextView textView;
        String currentResolution;
        View view = this.e;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        if ((view instanceof TextView) && (textView = (TextView) view) != null) {
            if (!Intrinsics.areEqual(str, "fhd")) {
                ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient != null) {
                    currentResolution = currentClient.getCurrentResolution();
                } else {
                    currentResolution = null;
                }
                if (!Intrinsics.areEqual(currentResolution, "fhd")) {
                    textView.getPaint().setShader(null);
                    return;
                }
            }
            textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getPaint().getTextSize() * textView.getText().length(), 0.0f, ArraysKt___ArraysKt.toIntArray(new Integer[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFCA7E")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFEECC")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFCE95"))}), ArraysKt___ArraysKt.toFloatArray(new Float[]{Float.valueOf(0.0f), Float.valueOf(0.67f), Float.valueOf(1.0f)}), Shader.TileMode.CLAMP));
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        DataCenter dataCenter2 = this.f;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        this.f = null;
        C18474075h c18474075h = this.g;
        if (c18474075h != null) {
            C0C7H.LJIIJ().LJIIIZ(c18474075h);
        }
        this.i.clear();
    }

    public static void LIZIZ(ToolbarVideoQualityBehavior toolbarVideoQualityBehavior, View view) {
        boolean z;
        boolean z2;
        ListenLiveStatus listenLiveStatus;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C04QB hostService;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        InterfaceC1162204Zt<Room> room;
        Room value;
        boolean z3;
        StreamUrl streamUrl;
        StreamUrl streamUrl2;
        StreamUrl streamUrl3;
        List<LiveCoreSDKData.Quality> qualityList;
        toolbarVideoQualityBehavior.getClass();
        HashMap<Integer, C2407881J7v> map = UhdLoginManager.LIZ;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        String simpleName = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            if (value.isMergeVSRoom() || (((streamUrl = value.getStreamUrl()) != null && streamUrl.getVPassDefault()) || value.isVrRoom() || value.isPaidRoom() || (streamUrl2 = value.getStreamUrl()) == null || !streamUrl2.isMultiPullDataValid() || (streamUrl3 = value.getStreamUrl()) == null || (qualityList = streamUrl3.getQualityList()) == null)) {
                z3 = true;
                booleanRef.element = z3;
            } else {
                Iterator<T> it = qualityList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) next;
                    if (quality != null && Intrinsics.areEqual(quality.name, "蓝光")) {
                        if (next != null) {
                            z3 = false;
                        }
                    }
                }
                z3 = true;
                booleanRef.element = z3;
            }
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) != null && !interfaceC1702306eoIsAnchor.getValue().booleanValue() && (hostService = TTLiveSDKContext.getHostService()) != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && interfaceC1485280oe3LJIIIIZZ.isLogin()) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = !UhdLoginManager.LIZJ.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Check result for uhd force login: roomFiltered: ");
        sb.append(booleanRef.element);
        sb.append(", userFiltered: ");
        sb.append(z);
        sb.append(", configFiltered: ");
        sb.append(z4);
        ALogger.i("UhdLoginTimerManager", StringBuilderCache.release(sb));
        if (!booleanRef.element && !z && !z4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            try {
                ((ILoginGuideService) ServiceManager.LJIIJ(ILoginGuideService.class)).intercept(new C1803806vB(new C1803906vC(LoginGuideScene.LiveDefinitionBubble.INSTANCE)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.uh.uhd", "gutlog", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("UhdLoginTimerManager", e.getMessage());
            }
        } else if (!toolbarVideoQualityBehavior.h) {
            DataCenter dataCenter = toolbarVideoQualityBehavior.f;
            if (dataCenter != null && (listenLiveStatus = (ListenLiveStatus) dataCenter.get("cmd_change_listen_live_status")) != null && listenLiveStatus.isOpen()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a073);
            } else {
                toolbarVideoQualityBehavior.d.onClick(view);
                LandscapeSwitchVideoQualityDialog landscapeSwitchVideoQualityDialog = new LandscapeSwitchVideoQualityDialog(toolbarVideoQualityBehavior.a, toolbarVideoQualityBehavior.b, toolbarVideoQualityBehavior.f);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(landscapeSwitchVideoQualityDialog, new DialogInterface.OnDismissListener() { // from class: X.06vS
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        RxBus.LIZJ().LIZ(new C1805406vR());
                    }
                });
                if (!landscapeSwitchVideoQualityDialog.isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(landscapeSwitchVideoQualityDialog);
                }
                AudienceVideoResolutionManager.LJIILL();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(toolbarVideoQualityBehavior.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.beh.ToolbarVideoQualityBehavior", "com_bytedance_android_livesdk_chatroom_ui_behavior_ToolbarVideoQualityBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb A[PHI: r0
      0x00bb: PHI (r0v85 java.lang.String) = (r0v23 java.lang.String), (r0v24 java.lang.String), (r0v93 java.lang.String) binds: [B:136:0x025e, B:39:0x00b9, B:35:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.075h] */
    @Override // X.C078W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLIL(android.view.View r10, com.bytedance.ies.sdk.widgets.DataCenter r11) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarVideoQualityBehavior.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    public ToolbarVideoQualityBehavior(Context context, Room mRoom, boolean z, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.a = context;
        this.b = mRoom;
        this.c = z;
        this.d = onClickListener;
        this.i = new CompositeDisposable();
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(175));
        this.k = new AObjectS143S0100000_3(this, 85);
    }
}
