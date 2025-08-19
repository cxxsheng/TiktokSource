package Y;

import X.AbstractC1959207f9;
import X.AnonymousClass0701;
import X.C0XNL;
import X.C1438100nPx;
import X.C1440650nU4;
import X.C1486070ofK;
import X.C1487610oho;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C18573079c;
import X.C1958807f5;
import X.C2359291HGy;
import X.C2572809vv;
import X.C500380Jd3;
import X.InterfaceC1485280oe3;
import X.InterfaceC1958407f1;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.discovery.LiveSceneWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotLayerWidget;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class ACListenerS1S1200000_3 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S1200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1200000_3.class.getName());
            LIZ$0(aCListenerS1S1200000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S1200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1200000_3.class.getName());
            LIZ$1(aCListenerS1S1200000_3, view);
        }
    }

    public static final void onClick$2(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS1S1200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1200000_3.class.getName());
            LIZ$2(aCListenerS1S1200000_3, view);
        }
    }

    public static final void onClick$4(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS1S1200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1200000_3.class.getName());
            LIZ$3(aCListenerS1S1200000_3, view);
        }
    }

    public static final void onClick$5(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS1S1200000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1200000_3.class.getName());
            LIZ$4(aCListenerS1S1200000_3, view);
        }
    }

    public static void LIZ$2(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) {
        if (!TextUtils.isEmpty(aCListenerS1S1200000_3.s0)) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(((C18573079c) aCListenerS1S1200000_3.l1).LIZ, aCListenerS1S1200000_3.s0);
        }
        C18573079c c18573079c = (C18573079c) aCListenerS1S1200000_3.l1;
        Map map = (Map) aCListenerS1S1200000_3.l2;
        c18573079c.getClass();
        C18573079c.LIZ("livesdk_fan_group_pop_click", map);
        C18573079c c18573079c2 = (C18573079c) aCListenerS1S1200000_3.l1;
        C1438100nPx c1438100nPx = c18573079c2.LJIIIIZZ;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        String simpleName = null;
        c18573079c2.LJIIIIZZ = null;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1200000_3.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.MoreBehaviorBubbleHelper$showAnchorFansGroupPopup$1", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_MoreBehaviorBubbleHelper$showAnchorFansGroupPopup$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$3(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) throws JSONException {
        long awemeUserId;
        C1487610oho c1487610oho = (C1487610oho) aCListenerS1S1200000_3.l1;
        C2572809vv c2572809vv = (C2572809vv) aCListenerS1S1200000_3.l2;
        String str = aCListenerS1S1200000_3.s0;
        if (c1487610oho.isViewValid()) {
            if (!TextUtils.isEmpty(c2572809vv.getTraceId())) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("trace_id", c2572809vv.getTraceId());
                    IUser currentUser = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUser();
                    MobLogger mobLoggerWith = MobLogger.with(c1487610oho.context);
                    if (currentUser == null) {
                        awemeUserId = 0;
                    } else {
                        awemeUserId = UserIdCompat.CC.toAwemeUserId(currentUser.getIdString());
                    }
                    mobLoggerWith.send("click_roompush", "", awemeUserId, c1487610oho.d.getId(), jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.roo4", "lam9ropusmes1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            String source = c2572809vv.getSource();
            HashMap map = new HashMap();
            map.put("anchor_id", c1487610oho.d.getOwnerUserIdString());
            map.put("room_id", String.valueOf(c1487610oho.d.getId()));
            map.put(PushMessageHelper.MESSAGE_TYPE, source);
            C2359291HGy.LIZLLL().sendLog("livesdk_bottom_message_click", map, new Object[0]);
            c1487610oho.onClickEvent(str, c2572809vv.getActionContent());
        }
    }

    public static void LIZ$0(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) throws Resources.NotFoundException {
        String string;
        Resources resources;
        aCListenerS1S1200000_3.getClass();
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        String simpleName = null;
        if (!interfaceC1485280oe3User.isLogin() && ((IBannerInRoom) aCListenerS1S1200000_3.l1).getActionType() == 1) {
            Context context = ((LiveSceneWidget) aCListenerS1S1200000_3.l2).context;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
            builder.setSource("live");
            builder.setFromType(-1);
            interfaceC1485280oe3User.login(context, builder.build()).compose(((LiveSceneWidget) aCListenerS1S1200000_3.l2).getAutoUnbindTransformer()).subscribe(new LiveEmptyObserver());
        } else {
            LiveSceneWidget liveSceneWidget = (LiveSceneWidget) aCListenerS1S1200000_3.l2;
            Context context2 = liveSceneWidget.context;
            IBannerInRoom iBannerInRoom = (IBannerInRoom) aCListenerS1S1200000_3.l1;
            Intrinsics.checkNotNull(iBannerInRoom);
            int actionType = iBannerInRoom.getActionType();
            if (actionType != 1) {
                if (actionType != 2) {
                    if (actionType == 3) {
                        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                        Intrinsics.checkNotNull(context2);
                        iBaseBrowserService.buildFullScreenWebPage(context2, iBannerInRoom.getSchemaUrl()).setTitle(iBannerInRoom.getTitle()).jump();
                    }
                } else {
                    C1440650nU4 c1440650nU4 = new C1440650nU4(iBannerInRoom.getSchemaUrl());
                    c1440650nU4.LIZLLL(MiPushMessage.KEY_TITLE, iBannerInRoom.getTitle());
                    Uri uri = Uri.parse(c1440650nU4.LJ());
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context2, uri);
                }
            } else if (((Boolean) liveSceneWidget.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                ToastUtil.centerToast(R.string.__res_0x7f115343);
            } else if (!C1606010rmm.LIZIZ.user().hasLivePermission()) {
                ToastUtil.centerToast(R.string.__res_0x7f115366);
            } else {
                liveSceneWidget.Ig("null");
                LiveDialog.Builder builder2 = new LiveDialog.Builder(liveSceneWidget.context, 4);
                Context context3 = liveSceneWidget.context;
                if (context3 != null && (resources = context3.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f115364);
                } else {
                    string = null;
                }
                builder2.LIZ.LIZLLL = string;
                builder2.LIZIZ(0, R.string.__res_0x7f11535b, new ACListenerS239S0200000_3(liveSceneWidget, iBannerInRoom, 3));
                builder2.LIZIZ(1, R.string.__res_0x7f11920c, new ACListenerS532S0100000_3(liveSceneWidget, 3));
                builder2.LJII();
            }
            ((LiveSceneWidget) aCListenerS1S1200000_3.l2).Jg("livesdk_activity_entrance_click", aCListenerS1S1200000_3.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1200000_3.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.LiveSceneWidget$showScene$2$1", "com_bytedance_android_live_room_discovery_LiveSceneWidget$showScene$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) {
        String simpleName;
        IRoom iRoom;
        IRoomAuthStatus roomAuthStatus;
        DataCenter dataCenter = ((AbstractC1959207f9) aCListenerS1S1200000_3.l1).b;
        if ((dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || (roomAuthStatus = iRoom.getRoomAuthStatus()) == null || !roomAuthStatus.isDisableShare()) && !PadConfigUtils.LIZJ()) {
            AnonymousClass0701.LJIIL().logQuickRecordShareDialogClick();
            HashMap<String, String> mapGenerateShareLogParams = AnonymousClass0701.LJIIL().generateShareLogParams(((AbstractC1959207f9) aCListenerS1S1200000_3.l1).b, "screencat");
            if (mapGenerateShareLogParams == null) {
                mapGenerateShareLogParams = new HashMap<>();
            }
            mapGenerateShareLogParams.put("content_type", "screencat");
            mapGenerateShareLogParams.put("vs_screen_type", "landscape");
            InterfaceC1958407f1 interfaceC1958407f1LJIIL = AnonymousClass0701.LJIIL();
            Context context = ((AbstractC1959207f9) aCListenerS1S1200000_3.l1).a;
            CollectionItem collectionItem = new CollectionItem();
            collectionItem.setLocalVideoPath(aCListenerS1S1200000_3.s0);
            collectionItem.setLocalPreviewTopTitle("已保存至本地");
            interfaceC1958407f1LJIIL.launchMatchShare(context, true, new MatchShareParam("screencat", "", "", CollectionsKt__CollectionsKt.arrayListOf(collectionItem), (VideoViewParams) aCListenerS1S1200000_3.l2, (IRoom) ((AbstractC1959207f9) aCListenerS1S1200000_3.l1).b.get("data_room"), null, ((AbstractC1959207f9) aCListenerS1S1200000_3.l1).i, "", null, 0, new PublishParam("3", C500380Jd3.LIZ(), 4, 0), "screencat", mapGenerateShareLogParams, false, 0L));
        }
        ((AbstractC1959207f9) aCListenerS1S1200000_3.l1).LJIIIZ(false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.rec.pre.QuickRecordBasePresenter$showRecordShareDialog$1$1$1$recordPreviewWindow$1", "com_bytedance_android_livesdk_chatroom_ui_record_presenter_QuickRecordBasePresenter$showRecordShareDialog$1$1$1$recordPreviewWindow$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) {
        boolean z;
        String simpleName;
        IRoomAuthStatus roomAuthStatus;
        aCListenerS1S1200000_3.getClass();
        AnonymousClass0701.LJIIL().logQuickShotShareDialogClick();
        IRoom iRoom = ((C1958807f5) aCListenerS1S1200000_3.l1).f;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.isDisableShare()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Bitmap bitmap = (Bitmap) aCListenerS1S1200000_3.l2;
            if (bitmap != null) {
                ((C1958807f5) aCListenerS1S1200000_3.l1).Ig(bitmap);
            }
            HashMap<String, String> mapGenerateShareLogParams = AnonymousClass0701.LJIIL().generateShareLogParams(((C1958807f5) aCListenerS1S1200000_3.l1).dataCenter, "screenshot");
            if (mapGenerateShareLogParams == null) {
                mapGenerateShareLogParams = new HashMap<>();
            }
            mapGenerateShareLogParams.put("picture_number", ProfileManager.VERSION);
            mapGenerateShareLogParams.put("content_type", "screenshot");
            if (((C1958807f5) aCListenerS1S1200000_3.l1).context instanceof FragmentActivity) {
                InterfaceC1958407f1 interfaceC1958407f1LJIIL = AnonymousClass0701.LJIIL();
                Context context = ((C1958807f5) aCListenerS1S1200000_3.l1).context;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                CollectionItem collectionItem = new CollectionItem();
                collectionItem.setLocalImagePath(aCListenerS1S1200000_3.s0);
                collectionItem.setLocalPreviewTopTitle("已保存至本地");
                ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(collectionItem);
                VideoViewParams videoViewParams = ((C1958807f5) aCListenerS1S1200000_3.l1).d;
                if (videoViewParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                    videoViewParams = null;
                }
                IRoom iRoom2 = ((C1958807f5) aCListenerS1S1200000_3.l1).f;
                String string = Uri.parse(aCListenerS1S1200000_3.s0).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                MatchShareParam matchShareParam = new MatchShareParam("screenshot", "", "", arrayListArrayListOf, videoViewParams, iRoom2, null, 0L, "", null, 0, new PublishParam(string, "2", 4, 0), "screenshot", mapGenerateShareLogParams, false, 0L);
                CollectionItem collectionItem2 = new CollectionItem();
                collectionItem2.setLocalImagePath(aCListenerS1S1200000_3.s0);
                collectionItem2.setLocalPreviewTopTitle("已保存至本地");
                interfaceC1958407f1LJIIL.showShareDialog(fragmentActivity, matchShareParam, collectionItem2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1200000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.PortraitQuickShotLayerWidget$playBtnExtendAnim$4$1$1", "com_bytedance_android_livesdk_chatroom_widget_PortraitQuickShotLayerWidget$playBtnExtendAnim$4$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS1S1200000_3 aCListenerS1S1200000_3, View view) {
        boolean z;
        IRoomAuthStatus roomAuthStatus;
        aCListenerS1S1200000_3.getClass();
        AnonymousClass0701.LJIIL().logQuickShotShareDialogClick();
        IRoom iRoom = ((LandscapeQuickShotLayerWidget) aCListenerS1S1200000_3.l1).f;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.isDisableShare()) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (!z) {
            ((LandscapeQuickShotLayerWidget) aCListenerS1S1200000_3.l1).Ig((Bitmap) aCListenerS1S1200000_3.l2);
            HashMap<String, String> mapGenerateShareLogParams = AnonymousClass0701.LJIIL().generateShareLogParams(((LandscapeQuickShotLayerWidget) aCListenerS1S1200000_3.l1).dataCenter, "screenshot");
            if (mapGenerateShareLogParams == null) {
                mapGenerateShareLogParams = new HashMap<>();
            }
            mapGenerateShareLogParams.put("picture_number", ProfileManager.VERSION);
            mapGenerateShareLogParams.put("content_type", "screenshot");
            InterfaceC1958407f1 interfaceC1958407f1LJIIL = AnonymousClass0701.LJIIL();
            Context context = ((LandscapeQuickShotLayerWidget) aCListenerS1S1200000_3.l1).context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            CollectionItem collectionItem = new CollectionItem();
            String str = aCListenerS1S1200000_3.s0;
            Bitmap bitmap = (Bitmap) aCListenerS1S1200000_3.l2;
            collectionItem.setLocalImagePath(str);
            collectionItem.setLocalPreviewTopTitle("已保存至本地");
            collectionItem.setLocalImagePreviewBitmap(bitmap);
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(collectionItem);
            VideoViewParams videoViewParams = ((LandscapeQuickShotLayerWidget) aCListenerS1S1200000_3.l1).d;
            if (videoViewParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                videoViewParams = null;
            }
            IRoom iRoom2 = ((LandscapeQuickShotLayerWidget) aCListenerS1S1200000_3.l1).f;
            String string = Uri.parse(aCListenerS1S1200000_3.s0).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC1958407f1LJIIL.launchMatchShare(context, true, new MatchShareParam("screenshot", "", "", arrayListArrayListOf, videoViewParams, iRoom2, null, 0L, "", null, 0, new PublishParam(string, "2", 4, 0), "screenshot", mapGenerateShareLogParams, false, ((LandscapeQuickShotLayerWidget) aCListenerS1S1200000_3.l1).h));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1200000_3.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.lan.LandscapeQuickShotLayerWidget$playBtnExtendAnim$4$1$1", "com_bytedance_android_livesdk_chatroom_widget_landscape_LandscapeQuickShotLayerWidget$playBtnExtendAnim$4$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S1200000_3(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj2;
        this.l2 = obj;
        this.s0 = str;
    }
}
