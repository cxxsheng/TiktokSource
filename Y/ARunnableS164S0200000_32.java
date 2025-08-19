package Y;

import X.C0A1M;
import X.C0C7G;
import X.C1528005rn;
import X.C1528105ro;
import X.C1558305wg;
import X.C1578610r4a;
import X.C1592200rQV;
import X.C1593070rRu;
import X.C1593090rRw;
import X.C1593130rS0;
import X.C1593160rS3;
import X.C1593250rSC;
import X.C1599860rcr;
import X.C1604630rkY;
import X.C1610840ruZ;
import X.C1615670s2M;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C2536909q8;
import X.C274780Aj3;
import X.InterfaceC1591810rPs;
import X.InterfaceC1611690rvw;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IGameCPUserDownloadMessage;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.HighlevelNoMessageMonitorEnum;
import com.bytedance.android.livesdk.interactivity.enteranim.view.EnterAnimationView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ARunnableS164S0200000_32 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS164S0200000_32 aRunnableS164S0200000_32) {
        ((InterfaceC1611690rvw) aRunnableS164S0200000_32.l0).onSuccess((Bitmap) aRunnableS164S0200000_32.l1);
    }

    public static final void run$1(ARunnableS164S0200000_32 aRunnableS164S0200000_32) {
        C1615670s2M c1615670s2M = (C1615670s2M) aRunnableS164S0200000_32.l0;
        List list = (List) aRunnableS164S0200000_32.l1;
        synchronized (c1615670s2M.LIZJ) {
            c1615670s2M.LIZIZ.removeAll(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v4, types: [long] */
    public static final void run$2(ARunnableS164S0200000_32 aRunnableS164S0200000_32) throws NumberFormatException {
        long messageId;
        long j;
        C1610840ruZ c1610840ruZ = (C1610840ruZ) aRunnableS164S0200000_32.l0;
        C2536909q8 c2536909q8 = (C2536909q8) aRunnableS164S0200000_32.l1;
        c1610840ruZ.getClass();
        String schema = c2536909q8.getSchema();
        User user = c2536909q8.getUser();
        if (c2536909q8.getBaseMessage() == null) {
            messageId = 0;
        } else {
            messageId = c2536909q8.getBaseMessage().getMessageId();
        }
        String str = "LiveRoomNotifyWidget";
        if (c2536909q8.getBaseMessage() == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Message is null! ");
            sb.append(C2536909q8.class.getSimpleName());
            sb.append(": ");
            sb.append(c2536909q8.toString());
            ALogger.e("LiveRoomNotifyWidget", StringBuilderCache.release(sb));
        }
        int width = c1610840ruZ.c.getWidth();
        if (c1610840ruZ.f3495t.booleanValue() && width == 0) {
            c1610840ruZ.c.measure(0, 0);
            width = c1610840ruZ.c.getMeasuredWidth();
        }
        int iLJIIIIZZ = width + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c0e) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c0f);
        ViewGroup.LayoutParams layoutParams = c1610840ruZ.b.getLayoutParams();
        layoutParams.width = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c0d) + iLJIIIIZZ;
        if (!TextUtils.isEmpty(schema) && (c1610840ruZ.p.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c1610840ruZ.p.getLayoutParams();
            marginLayoutParams.leftMargin = iLJIIIIZZ;
            layoutParams.width += C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c0c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1610840ruZ.p, marginLayoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1610840ruZ.b, layoutParams);
        try {
            str = Long.parseLong(Uri.parse(schema).getQueryParameter("room_id"));
            j = str;
        } catch (NumberFormatException | UnsupportedOperationException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.not3.liv35", "oldosme", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invalid uri: ");
            sb2.append(schema);
            sb2.append("msgid");
            sb2.append(messageId);
            ALogger.e(str, StringBuilderCache.release(sb2));
            j = 0;
        }
        int iLJIILLIIL = c2536909q8.LJIILLIIL();
        int iLJIJ = (int) c2536909q8.LJIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1610840ruZ.a, new ACListenerS0S1302100_32(c1610840ruZ, schema, user, messageId, iLJIILLIIL, iLJIJ, c2536909q8, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1610840ruZ.c, new ACListenerS0S1302100_32(c1610840ruZ, schema, user, messageId, iLJIILLIIL, iLJIJ, c2536909q8, 1));
        if (c2536909q8.LJIILJJIL() != null) {
            c1610840ruZ.l = c2536909q8.LJIILJJIL().LIZIZ() * 1000;
        }
        c1610840ruZ.g.start();
        if (j != 0) {
            HashMap map = new HashMap();
            map.put("room_id", String.valueOf(j));
            map.put(PushMessageHelper.MESSAGE_TYPE, String.valueOf(iLJIILLIIL));
            map.put("enter_from_merge", "live_detail");
            map.put("enter_method", "top_message");
            map.put("top_message_type", "gift");
            map.putAll(C0C7G.LIZIZ(c1610840ruZ.d));
            map.put("live_type", C0C7G.LIZ(c1610840ruZ.d.getStreamType()));
            Uri uri = Uri.parse(schema);
            String queryParameter = uri.getQueryParameter("gift_id");
            if (!StringUtils.isEmpty(queryParameter)) {
                map.put("gift_id", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("anchor_id");
            if (!StringUtils.isEmpty(queryParameter2)) {
                map.put("anchor_id", queryParameter2);
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live_view";
            c274780Aj3.LIZIZ = "live_detail";
            c274780Aj3.LIZJ = "top_message";
            c274780Aj3.LJI = "click";
            c274780Aj3.LJFF = "core";
            iLiveLoggerLIZLLL.sendLog("livesdk_live_show", map, LiveShareLog.class, c274780Aj3, Room.class);
            return;
        }
        RxBus.LIZJ().LIZ(new C1528005rn(c2536909q8));
    }

    public static final void run$3(ARunnableS164S0200000_32 aRunnableS164S0200000_32) {
        ITextPieceUser userValue;
        IBaseUser user;
        long projectId;
        C0A1M value;
        C1593070rRu c1593070rRu = (C1593070rRu) aRunnableS164S0200000_32.l0;
        IMessage iMessage = (IMessage) aRunnableS164S0200000_32.l1;
        c1593070rRu.getClass();
        if (iMessage instanceof INotifyEffectMessage) {
            C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.NotifyReceiveCount);
            INotifyEffectMessage iNotifyEffectMessage = (INotifyEffectMessage) iMessage;
            if (iNotifyEffectMessage != null && c1593070rRu.isViewValid() && c1593070rRu.b != null) {
                int i = 0;
                if (iNotifyEffectMessage.getSceneConfig() != null && "donation".equals(iNotifyEffectMessage.getSceneConfig().getScene())) {
                    if (((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).isUserEnterMessage() && !iNotifyEffectMessage.currUserIsAnchor()) {
                        InterfaceC1591810rPs interfaceC1591810rPs = c1593070rRu.e;
                        if (interfaceC1591810rPs != null && interfaceC1591810rPs.Wa() != null && (value = c1593070rRu.e.Wa().getValue()) != null) {
                            projectId = value.getProjectId();
                        } else {
                            projectId = 0;
                        }
                        HashMap map = new HashMap();
                        map.put("project_id", String.valueOf(projectId));
                        MiddlewareLiveLogger.inst().sendLog("livesdk_user_welfare_donate_ongoing_show", map, C274780Aj3.class, IRoom.class);
                    } else {
                        C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.NotifyDropCount);
                        return;
                    }
                }
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                C1599860rcr c1599860rcr = new C1599860rcr(iNotifyEffectMessage, iMiddlewareUserService.user().getCurrentUserIdStr(), iMiddlewareUserService.user().getCurrentUser().getRealNickName(), iMiddlewareUserService.user().getCurrentUser().getAvatarUrl());
                if (iNotifyEffectMessage.getSceneConfig() != null && iNotifyEffectMessage.getSceneConfig().getPriority() != null) {
                    iNotifyEffectMessage.getSceneConfig().getPriority().longValue();
                }
                c1599860rcr.LIZ = "";
                if (iNotifyEffectMessage.getText() != null && iNotifyEffectMessage.getText().getPieces() != null && !iNotifyEffectMessage.getText().getPieces().isEmpty()) {
                    List<ITextPiece> pieces = iNotifyEffectMessage.getText().getPieces();
                    Intrinsics.checkNotNullParameter(pieces, "pieces");
                    int size = pieces.size();
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        ITextPiece iTextPiece = pieces.get(i);
                        if (iTextPiece != null && (userValue = iTextPiece.getUserValue()) != null && (user = userValue.getUser()) != null) {
                            if (!TextUtils.isEmpty(user.getIdString()) && !TextUtils.equals(user.getIdString(), "0")) {
                                c1599860rcr.LIZ = user.getIdString();
                            }
                        } else {
                            i++;
                        }
                    }
                }
                EnterAnimationView enterAnimationView = c1593070rRu.b;
                if (enterAnimationView.b) {
                    enterAnimationView.a.LIZJ(c1599860rcr);
                    return;
                }
                return;
            }
            C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.NotifyDropCount);
        }
    }

    public static final void run$4(ARunnableS164S0200000_32 aRunnableS164S0200000_32) {
        EnterAnimationView enterAnimationView;
        BaseEnterUserMessage baseEnterUserMessage;
        HandlerThread handlerThread;
        C1593070rRu c1593070rRu = (C1593070rRu) aRunnableS164S0200000_32.l0;
        KVData kVData = (KVData) aRunnableS164S0200000_32.l1;
        c1593070rRu.getClass();
        String key = kVData.getKey();
        key.getClass();
        switch (key.hashCode()) {
            case -2013637336:
                if (!key.equals("data_game_download_message")) {
                    return;
                }
                IGameCPUserDownloadMessage iGameCPUserDownloadMessage = (IGameCPUserDownloadMessage) kVData.getData();
                if (!c1593070rRu.isScreenPortrait() || iGameCPUserDownloadMessage == null || !c1593070rRu.isViewValid() || c1593070rRu.b == null) {
                    return;
                }
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                C1593130rS0 c1593130rS0 = new C1593130rS0(iMiddlewareUserService.user().getCurrentUserIdStr(), iMiddlewareUserService.user().getCurrentUser().getRealNickName(), iMiddlewareUserService.user().getCurrentUser().getAvatarUrl());
                c1593130rS0.LJIJ = iGameCPUserDownloadMessage.getUserNickName();
                c1593130rS0.LJIJJ = iGameCPUserDownloadMessage.getDownloadContent();
                c1593130rS0.LJIJJLI = iGameCPUserDownloadMessage.getGameName();
                c1593130rS0.LJIJI = iGameCPUserDownloadMessage.getDownloadCount();
                c1593130rS0.LJIL = iGameCPUserDownloadMessage.getFromType();
                EnterAnimationView enterAnimationView2 = c1593070rRu.b;
                if (!enterAnimationView2.b) {
                    return;
                }
                enterAnimationView2.a.LIZJ(c1593130rS0);
                return;
            case -1989081898:
                if (!key.equals("cmd_enter_widget_layout_change") || !(kVData.getData() instanceof C1528105ro)) {
                    return;
                }
                kVData.getData();
                c1593070rRu.Ig(((C1528105ro) kVData.getData()).LIZ);
                return;
            case -1540323875:
                if (!key.equals("cmd_pk_state_change")) {
                    return;
                }
                c1593070rRu.onLinkCrossRoomEvent();
                return;
            case -1477684366:
                if (!key.equals("cmd_data_interact_public_screen_height_change") || !(kVData.getData() instanceof C1558305wg)) {
                    return;
                }
                C1558305wg c1558305wg = (C1558305wg) kVData.getData();
                DataCenter dataCenter = c1593070rRu.dataCenter;
                if (dataCenter != null && ((Integer) dataCenter.get("cast_game_panel_height_change", (String) 0)).intValue() > 0) {
                    c1593070rRu.Ig(c1558305wg.LIZIZ);
                    return;
                } else {
                    c1593070rRu.Ig((c1558305wg.LIZ + c1558305wg.LIZIZ) - c1558305wg.LIZJ);
                    return;
                }
            case -407049065:
                if (!key.equals("data_member_message")) {
                    return;
                }
                if (InteractivityOpt.LIZJ) {
                    IMemberMessage message = (IMemberMessage) kVData.getData();
                    if (!c1593070rRu.isScreenPortrait() || c1593070rRu.Kg(message)) {
                        return;
                    }
                    C1593090rRw c1593090rRw = c1593070rRu.i;
                    c1593090rRw.getClass();
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (c1593090rRw.LJ == null || (handlerThread = c1593090rRw.LJFF) == null || !ThreadMethodProxy.isAlive(handlerThread)) {
                        HandlerThread handlerThreadLIZ = C1593250rSC.LIZ();
                        c1593090rRw.LJFF = handlerThreadLIZ;
                        WeakHandler weakHandler = new WeakHandler(handlerThreadLIZ.getLooper(), c1593090rRw.LIZLLL);
                        QmiHandler.setName2(weakHandler, "AsyncMessageProcessAdapter_getRendHandler");
                        c1593090rRw.LJ = weakHandler;
                    }
                    WeakHandler weakHandler2 = c1593090rRw.LJ;
                    Intrinsics.checkNotNull(weakHandler2);
                    Message.obtain(weakHandler2, 12345, message).sendToTarget();
                    return;
                }
                c1593070rRu.Lg((IMemberMessage) kVData.getData());
                return;
            case -344339112:
                if (!key.equals("mock_open_asset_message") || (baseEnterUserMessage = (BaseEnterUserMessage) kVData.getData()) == null || !(baseEnterUserMessage instanceof C1604630rkY)) {
                    return;
                }
                if (!c1593070rRu.isScreenPortrait()) {
                    ((C1604630rkY) baseEnterUserMessage).LJJ.onEnd();
                    return;
                } else {
                    c1593070rRu.b.LIZIZ(baseEnterUserMessage);
                    return;
                }
            case 265779148:
                if (!key.equals("cmd_enter_widget_visible_change") || !(kVData.getData() instanceof C1578610r4a)) {
                    return;
                }
                C1578610r4a c1578610r4a = (C1578610r4a) kVData.getData();
                int i = c1578610r4a.LIZ;
                boolean z = c1578610r4a.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateEnterAnimWidgetVisibility, source is ");
                sb.append(i);
                sb.append(", status is ");
                sb.append(z);
                ALogger.i("EnterAnimWidget", StringBuilderCache.release(sb));
                c1593070rRu.h.LIZ(i, c1593070rRu.containerView, z);
                return;
            case 294674590:
                if (!key.equals("data_keyboard_status_douyin")) {
                    return;
                }
                break;
            case 732248877:
                if (!key.equals("cmd_hide_enter_anim_until_next_anim") || !(kVData.getData() instanceof Boolean)) {
                    return;
                }
                c1593070rRu.h.LIZ(8, c1593070rRu.containerView, ((Boolean) kVData.getData()).booleanValue());
                c1593070rRu.l = ((Boolean) kVData.getData()).booleanValue();
                return;
            case 771158242:
                if (!key.equals("data_live_ecom_message") || !(kVData.getData() instanceof C1593160rS3)) {
                    return;
                }
                Object data = kVData.getData();
                System.currentTimeMillis();
                data.getClass();
                C1593160rS3 c1593160rS3 = (C1593160rS3) kVData.getData();
                if (c1593160rS3 == null || !c1593070rRu.isViewValid() || (enterAnimationView = c1593070rRu.b) == null || c1593160rS3.LJIJ <= 0 || !enterAnimationView.b) {
                    return;
                }
                enterAnimationView.a.LIZJ(c1593160rS3);
                return;
            case 1060055221:
                if (!key.equals("data_keyboard_status")) {
                    return;
                }
                break;
            default:
                return;
        }
        if (!c1593070rRu.isViewValid()) {
            return;
        }
        if ((!((Boolean) c1593070rRu.dataCenter.get("data_is_anchor")).booleanValue() && !c1593070rRu.isScreenPortrait()) || kVData.getData() == null || !(kVData.getData() instanceof Boolean)) {
            return;
        }
        c1593070rRu.h.LIZ(1, c1593070rRu.containerView, ((Boolean) kVData.getData()).booleanValue());
    }

    public ARunnableS164S0200000_32(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
