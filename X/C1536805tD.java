package X;

import Y.ACListenerS532S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.ADListenerS697S0100000_3;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.GuideRoomQuitDialog;
import com.bytedance.android.livesdk.chatroom.ui.LiveTabRecomDialog;
import com.bytedance.android.livesdk.chatroom.ui.QuitRoomWithTaskDialog;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.closeroom.CloseRoomInterceptList;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.LiveAdTrackUtil;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.05tD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1536805tD extends MiddlewareRoomWidget implements InterfaceC1551505va, WeakHandler.IHandler, Observer<KVData> {
    public static boolean g;
    public InterfaceC1540405tn a;
    public final CopyOnWriteArrayList<InterfaceC1525205rL> b = new CopyOnWriteArrayList<>();
    public boolean c;
    public CommonAlertDialog d;
    public final WeakHandler e;
    public final CompositeDisposable f;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1551505va
    public final List<InterfaceC1525205rL> Ug0() {
        return this.b;
    }

    public final Room getRoom() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return DataCenterExtensionsKt.room(dataCenter);
        }
        return null;
    }

    public C1536805tD() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "RoomCloseInterceptorWidget_<init>_weakHandler");
        this.e = weakHandler;
        this.f = new CompositeDisposable();
    }

    public final boolean isPortraitView() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.isAudiencePortrait()) {
            return true;
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1551505va.class);
        }
        this.f.dispose();
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
        this.b.clear();
        this.a = null;
        this.d = null;
        this.c = false;
    }

    public final void Ig() {
        final Room room;
        InterfaceC1540405tn interfaceC1540405tn;
        final C04R9 c04r9MN;
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if ((middlewareRoomContext instanceof RoomContext) && middlewareRoomContext != null && (room = getRoom()) != null && (interfaceC1540405tn = this.a) != null && (c04r9MN = interfaceC1540405tn.MN()) != null) {
            C078C value = middlewareRoomContext.Il1().getValue();
            if (value != null && value.f6(EXTERNAL_CONFIG_TYPE.Guide, "leaveRetainGuide")) {
                return;
            }
            if (!C04WQ.LIZ) {
                C04WQ.LIZ = true;
                this.b.add(new InterfaceC1525205rL() { // from class: X.05tH
                    @Override // X.InterfaceC1525205rL
                    public final CloseRoomInterceptList config() {
                        return CloseRoomInterceptList.DEFAULT;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
                    @Override // X.InterfaceC1525205rL
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean o9(java.lang.Runnable r11, boolean r12) {
                        /*
                            Method dump skipped, instructions count: 298
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1537205tH.o9(java.lang.Runnable, boolean):boolean");
                    }
                });
            }
            this.b.add(new InterfaceC1525205rL() { // from class: X.05sw
                @Override // X.InterfaceC1525205rL
                public final CloseRoomInterceptList config() {
                    return CloseRoomInterceptList.DEFAULT;
                }

                @Override // X.InterfaceC1525205rL
                public final boolean o9(final Runnable afterInterceptRunnable, boolean z) {
                    final C1536805tD c1536805tD;
                    final Room room2;
                    InterfaceC1540405tn interfaceC1540405tn2;
                    final C04R9 c04r9MN2;
                    Room room3;
                    InterfaceC1540405tn interfaceC1540405tn3;
                    String str;
                    String str2;
                    Intrinsics.checkNotNullParameter(afterInterceptRunnable, "afterInterceptRunnable");
                    if (z) {
                        return false;
                    }
                    if (LiveFlavorUtils.isDouyin) {
                        C1536805tD c1536805tD2 = this.a;
                        Room room4 = c1536805tD2.getRoom();
                        if (!C1536805tD.g && room4 != null && C1143804Sr.LIZIZ(room4.getRoomId())) {
                            Context context = c1536805tD2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            LiveTabRecomDialog liveTabRecomDialog = new LiveTabRecomDialog(context, room4);
                            IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(liveTabRecomDialog, new ADListenerS697S0100000_3(afterInterceptRunnable, 14));
                            liveTabRecomDialog.setCancelable(false);
                            liveTabRecomDialog.setCanceledOnTouchOutside(false);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveTabRecomDialog);
                            liveTabRecomDialog.log(-1);
                            C1536805tD.g = true;
                        } else {
                            C1536805tD c1536805tD3 = this.a;
                            c1536805tD3.getClass();
                            if (C1536805tD.g) {
                                return false;
                            }
                            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                            String strRelease = "";
                            if (filter != null && (filter instanceof C274770Aj2)) {
                                AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
                                if (!abstractC1816306xC.LIZ.containsKey("enter_from_merge") || (str = abstractC1816306xC.LIZ.get("enter_from_merge")) == null) {
                                    str = "";
                                }
                                if (abstractC1816306xC.LIZ.containsKey("enter_method") && (str2 = abstractC1816306xC.LIZ.get("enter_method")) != null) {
                                    strRelease = str2;
                                }
                                if (!TextUtils.isEmpty(strRelease)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str);
                                    sb.append('_');
                                    sb.append(strRelease);
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    strRelease = str;
                                }
                            }
                            C1284604td c1284604td = C1284604td.LIZ;
                            if (c1284604td.getValue().LJ == null) {
                                return false;
                            }
                            String[] strArr = c1284604td.getValue().LJ;
                            if (!Arrays.asList(Arrays.copyOf(strArr, strArr.length)).contains(strRelease)) {
                                return false;
                            }
                            Context context2 = c1536805tD3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            GuideRoomQuitDialog guideRoomQuitDialog = new GuideRoomQuitDialog(context2);
                            if (guideRoomQuitDialog.isLoaded()) {
                                return false;
                            }
                            IPerfToolsService iPerfToolsService2 = C935140aKj.LIZ;
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(guideRoomQuitDialog, new ADListenerS697S0100000_3(afterInterceptRunnable, 13));
                            guideRoomQuitDialog.setCancelable(false);
                            guideRoomQuitDialog.setCanceledOnTouchOutside(false);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(guideRoomQuitDialog);
                            C1536805tD.g = true;
                        }
                        return true;
                    }
                    if (this.a.c && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin() && !room.getOwner().isFollowing() && SystemClock.elapsedRealtime() - c04r9MN.LIZ() > 30000) {
                        C1536805tD c1536805tD4 = this.a;
                        DataCenter dataCenter = c1536805tD4.dataCenter;
                        if ((dataCenter != null && (room3 = DataCenterExtensionsKt.room(dataCenter)) != null && room3.isMediaRoom() && ((interfaceC1540405tn3 = c1536805tD4.a) == null || !interfaceC1540405tn3.LP0())) || (room2 = (c1536805tD = this.a).getRoom()) == null || (interfaceC1540405tn2 = c1536805tD.a) == null || (c04r9MN2 = interfaceC1540405tn2.MN()) == null) {
                            return false;
                        }
                        final long id = room2.getId();
                        final String idStr = room2.getOwner().getIdStr();
                        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                        final String labels = room2.getLabels();
                        Intrinsics.checkNotNullExpressionValue(labels, "getLabels(...)");
                        LiveDialog.Builder builder = new LiveDialog.Builder(c1536805tD.getContext(), 0);
                        builder.LIZ.LJIIJ = true;
                        builder.LJI(R.string.__res_0x7f11a199);
                        builder.LJFF(R.string.__res_0x7f11a377);
                        builder.LIZIZ(0, R.string.__res_0x7f11a376, new DialogInterface.OnClickListener() { // from class: X.05su
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
                                String idString;
                                InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
                                FollowParams.BuilderForKt builderForKt = new FollowParams.BuilderForKt();
                                builderForKt.setUserId(idStr);
                                FollowParams.BuilderForKt builderForKt2 = builderForKt;
                                builderForKt2.setRequestId(room2.getRequestId());
                                builderForKt2.setEnterLiveSource("live_detail");
                                builderForKt2.setFromLabel("live");
                                builderForKt2.setRoomId(id);
                                builderForKt2.setRoomLabels(labels);
                                Observable<C1485210odw> observableFollow = interfaceC1485280oe3LJIIIIZZ.follow(builderForKt2.build());
                                final C1536805tD c1536805tD5 = c1536805tD;
                                observableFollow.subscribe(new LiveEmptyObserver<C1485210odw>() { // from class: X.05sv
                                    @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                        c1536805tD5.f.add(d);
                                    }
                                });
                                String idString2 = null;
                                if (DouPlusUtil.LIZJ(c1536805tD.dataCenter) && room2.author() != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        IUser iUserAuthor = room2.author();
                                        if (iUserAuthor != null) {
                                            idString = iUserAuthor.getIdString();
                                        } else {
                                            idString = null;
                                        }
                                        jSONObject.put("anchor_id", idString);
                                        jSONObject.put("room_id", String.valueOf(room2.getId()));
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.r.RoomCloseInterceptorWidget$showPlayCloseFollowDialog$liveDialog$1", "ocl", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject);
                                    ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                                    if (iLiveDouPlusService != null) {
                                        Mob.Extra extraObtain = Mob.Extra.obtain();
                                        extraObtain.putAdExtra(jSONObject);
                                        extraObtain.putAll(DouPlusUtil.LJ(c1536805tD.dataCenter));
                                        iLiveDouPlusService.logEvent(true, "live_ad", "follow", extraObtain.map());
                                    }
                                }
                                if (DouPlusUtil.LIZLLL(c1536805tD.dataCenter) && room2.author() != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        IUser iUserAuthor2 = room2.author();
                                        if (iUserAuthor2 != null) {
                                            idString2 = iUserAuthor2.getIdString();
                                        }
                                        jSONObject2.put("anchor_id", idString2);
                                        jSONObject2.put("room_id", String.valueOf(room2.getId()));
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.fra1.w.r.RoomCloseInterceptorWidget$showPlayCloseFollowDialog$liveDialog$1", "ocl", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                    LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject2);
                                    ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                                    if (iLiveDouPlusService2 != null) {
                                        Mob.Extra extraObtain2 = Mob.Extra.obtain();
                                        extraObtain2.putAdExtra(jSONObject2);
                                        extraObtain2.putAll(DouPlusUtil.LJFF(c1536805tD.dataCenter));
                                        iLiveDouPlusService2.logEvent(true, "live_ad", "follow", extraObtain2.map());
                                    }
                                    LiveAdTrackUtil.trackAutoEnterAdClickEvent(c1536805tD.dataCenter, jSONObject2);
                                }
                                dialogInterface.dismiss();
                                afterInterceptRunnable.run();
                                c04r9MN2.LJJ();
                                c1536805tD.getClass();
                            }
                        });
                        builder.LIZIZ(1, R.string.__res_0x7f11a373, new ACListenerS532S0100000_3(afterInterceptRunnable, 6));
                        LiveDialog liveDialogLIZ = builder.LIZ();
                        Intrinsics.checkNotNullExpressionValue(liveDialogLIZ, "create(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLIZ);
                        return true;
                    }
                    this.a.getClass();
                    return false;
                }
            });
            this.b.add(new InterfaceC1525205rL() { // from class: X.05sx
                @Override // X.InterfaceC1525205rL
                public final CloseRoomInterceptList config() {
                    return CloseRoomInterceptList.DEFAULT;
                }

                @Override // X.InterfaceC1525205rL
                public final boolean o9(Runnable runnable, boolean z) {
                    InterfaceC1540405tn interfaceC1540405tn2;
                    FragmentActivity fragmentActivityIi;
                    InterfaceC1540405tn interfaceC1540405tn3;
                    FragmentManager fragmentManagerOx;
                    Pair<String, String> pair;
                    IHostBusiness iHostBusiness;
                    Room room2 = this.a.getRoom();
                    if (room2 == null || (interfaceC1540405tn2 = this.a.a) == null || (fragmentActivityIi = interfaceC1540405tn2.ii()) == null || (interfaceC1540405tn3 = this.a.a) == null || (fragmentManagerOx = interfaceC1540405tn3.ox()) == null || (pair = C1760506oC.a.get(fragmentActivityIi)) == null) {
                        return false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(room2.getId());
                    sb.append("");
                    if (Intrinsics.areEqual(StringBuilderCache.release(sb), pair.first) && Intrinsics.areEqual("reward", pair.second) && LiveFlavorUtils.isDylite && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(room2.getId());
                        sb2.append("");
                        DialogFragment dialogFragmentShowRewardDetainmentDialog = iHostBusiness.showRewardDetainmentDialog(fragmentActivityIi, StringBuilderCache.release(sb2), null, runnable);
                        if (dialogFragmentShowRewardDetainmentDialog != null) {
                            dialogFragmentShowRewardDetainmentDialog.show(fragmentManagerOx, "RewardDetainment");
                            return true;
                        }
                    }
                    return false;
                }
            });
            if (LiveFlavorUtils.isDylite && C1869207Dr.LIZ()) {
                this.b.add(new InterfaceC1525205rL() { // from class: X.05sy
                    @Override // X.InterfaceC1525205rL
                    public final CloseRoomInterceptList config() {
                        return CloseRoomInterceptList.DEFAULT;
                    }

                    @Override // X.InterfaceC1525205rL
                    public final boolean o9(Runnable afterInterceptRunnable, boolean z) {
                        Intrinsics.checkNotNullParameter(afterInterceptRunnable, "afterInterceptRunnable");
                        if (this.a.getRoom() != null && C1869207Dr.LIZJ()) {
                            Context context = this.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new QuitRoomWithTaskDialog(context, this.a.e, afterInterceptRunnable));
                            return true;
                        }
                        return false;
                    }
                });
            }
            this.b.add(new InterfaceC1525205rL() { // from class: X.05t6
                @Override // X.InterfaceC1525205rL
                public final CloseRoomInterceptList config() {
                    return CloseRoomInterceptList.DEFAULT;
                }

                @Override // X.InterfaceC1525205rL
                public final boolean o9(Runnable runnable, boolean z) {
                    if (z || LinkPanelUtilKt.LJIILIIL(null)) {
                        return false;
                    }
                    if (C1469670oEs.LIZIZ(this.a.getContext()) && C1469670oEs.LIZ()) {
                        List<kotlin.Pair<IInnerFloatWindowSceneInterceptor, Integer>> list = C914140Zmr.LIZ;
                        C914140Zmr.LIZJ(true, null);
                        return true;
                    }
                    if (!LiveFlavorUtils.isDouyin || !C1469670oEs.LIZJ()) {
                        return false;
                    }
                    CommonAlertDialog commonAlertDialogLJ = C1469670oEs.LJ(this.a.getContext(), this.a.d);
                    if (commonAlertDialogLJ != null) {
                        this.a.d = commonAlertDialogLJ;
                    }
                    return true;
                }
            });
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        Bundle bundleD70;
        Bundle enterLiveExtra;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = null;
        if (componentContext != null) {
            interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(componentContext);
        }
        this.a = interfaceC1540405tnLIZIZ;
        if (interfaceC1540405tnLIZIZ != null && (bundleD70 = interfaceC1540405tnLIZIZ.D70()) != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundleD70)) != null) {
            enterLiveExtra.getLong("live.intent.extra.ENTER_LIVE_TIME", 0L);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_widget_loaded", this);
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1525705rQ.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 315));
        LayerContext componentContext2 = getComponentContext();
        if (componentContext2 != null && (interfaceC1572905z2LIZ = componentContext2.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1551505va.class, this);
        }
    }

    public final void onEvent(C1525705rQ c1525705rQ) {
        C04R9 c04r9MN;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && (c04r9MN = interfaceC1540405tn.MN()) != null) {
            if (c1525705rQ.LIZIZ != 2 && SystemClock.elapsedRealtime() - c04r9MN.LIZ() > InterfaceC1448280ngN.LIZIZ.getValue().longValue() * 1000) {
                return;
            }
            this.c = c1525705rQ.LIZ;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1445020nb7 ability;
        InterfaceC1558405wh interfaceC1558405whLJII;
        InterfaceC1525205rL interfaceC1525205rLDN;
        InterfaceC1562005xH interfaceC1562005xHLJIIIIZZ;
        InterfaceC1558405wh interfaceC1558405whLJII2;
        InterfaceC1525205rL interfaceC1525205rLDN2;
        InterfaceC1562005xH interfaceC1562005xHLJIIIIZZ2;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0()) {
            LiveMode liveMode = null;
            if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1836833765 && key.equals("cmd_widget_loaded") && C1536305t8.LIZ(kVData)) {
                InterfaceC1540405tn interfaceC1540405tn2 = this.a;
                if (interfaceC1540405tn2 != null && interfaceC1540405tn2.LP0()) {
                    InterfaceC1540405tn interfaceC1540405tn3 = this.a;
                    if (interfaceC1540405tn3 != null) {
                        liveMode = interfaceC1540405tn3.getLiveMode();
                    }
                    if (liveMode != LiveMode.MEDIA || !C1537505tK.LIZ.getValue().booleanValue()) {
                        LayerContext componentContext = getComponentContext();
                        if (componentContext != null && (interfaceC1562005xHLJIIIIZZ2 = C1572805z1.LJIIIIZZ(componentContext)) != null && !this.b.contains(interfaceC1562005xHLJIIIIZZ2)) {
                            this.b.add(0, interfaceC1562005xHLJIIIIZZ2);
                        }
                        LayerContext componentContext2 = getComponentContext();
                        if (componentContext2 != null && (interfaceC1558405whLJII2 = C1572805z1.LJII(componentContext2)) != null && (interfaceC1525205rLDN2 = interfaceC1558405whLJII2.DN()) != null && !this.b.contains(interfaceC1525205rLDN2)) {
                            this.b.add(interfaceC1525205rLDN2);
                        }
                    }
                    Ig();
                    return;
                }
                InterfaceC1540405tn interfaceC1540405tn4 = this.a;
                if (interfaceC1540405tn4 != null) {
                    liveMode = interfaceC1540405tn4.getLiveMode();
                }
                if (liveMode != LiveMode.MEDIA) {
                    LayerContext componentContext3 = getComponentContext();
                    if (componentContext3 != null && (interfaceC1562005xHLJIIIIZZ = C1572805z1.LJIIIIZZ(componentContext3)) != null && !this.b.contains(interfaceC1562005xHLJIIIIZZ)) {
                        this.b.add(0, interfaceC1562005xHLJIIIIZZ);
                    }
                    LayerContext componentContext4 = getComponentContext();
                    if (componentContext4 != null && (interfaceC1558405whLJII = C1572805z1.LJII(componentContext4)) != null && (interfaceC1525205rLDN = interfaceC1558405whLJII.DN()) != null && !this.b.contains(interfaceC1525205rLDN)) {
                        this.b.add(interfaceC1525205rLDN);
                    }
                    LayerContext componentContext5 = getComponentContext();
                    if (componentContext5 != null && (interfaceC1572905z2LIZ = componentContext5.LIZ()) != null && (ability = interfaceC1572905z2LIZ.getAbility(InterfaceC1538605tV.class)) != null && !this.b.contains(ability)) {
                        this.b.add(ability);
                    }
                }
                Ig();
            }
        }
    }

    @Override // X.InterfaceC1551505va
    public final boolean interceptCloseRoom(Runnable runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Iterator<InterfaceC1525205rL> it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            if (it.next().o9(runnable, z)) {
                return true;
            }
        }
        return false;
    }
}
