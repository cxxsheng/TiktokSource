package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.abtest.IMOneWayCFSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UnderAgeDialogServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestCloseFriendOpenPush;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.PushBannerApi;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15IG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IG implements ByteXGenericLifecycleObserver {
    public final Context a;
    public final LifecycleOwner b;
    public final SessionInfo c;
    public final ListLogicApi d;
    public final PushBannerApi e;
    public final PanelApi f;
    public final String g;
    public C15IH h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        ListLogicApi listLogicApi;
        C15IH c15ih = this.h;
        if (c15ih != null && (listLogicApi = this.d) != null) {
            listLogicApi.unregisterMessageListener(c15ih);
        }
        this.b.getLifecycle().removeObserver(this);
    }

    public final boolean LIZ() {
        boolean z;
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        PushGuideScene pushGuideScene = PushGuideScene.CHAT;
        DefaultIMOpenPushService.LJIILIIL().LIZ();
        pushGuideManager.getClass();
        if (!PushGuideManager.LIZLLL("chat_from_close_friend", true, pushGuideScene, false)) {
            return false;
        }
        PushBannerApi pushBannerApi = this.e;
        if (pushBannerApi != null && pushBannerApi.isShowing()) {
            z = true;
        } else {
            z = false;
        }
        SessionInfo sessionInfo = this.c;
        DefaultIMOpenPushService.LJIILIIL().LIZ();
        if (C20535615Hb.LIZIZ(z, sessionInfo, false)) {
            return false;
        }
        PanelApi panelApi = this.f;
        if (panelApi == null || !panelApi.isPanelLift()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0uc1, X.15IH] */
    public C15IG(Context context, LifecycleOwner lifecycleOwner, SessionInfo sessionInfo, ListLogicApi listLogicApi, PushBannerApi pushBannerApi, PanelApi panelApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = context;
        this.b = lifecycleOwner;
        this.c = sessionInfo;
        this.d = listLogicApi;
        this.e = pushBannerApi;
        this.f = panelApi;
        this.g = "CloseFriendGuidePushManager";
        lifecycleOwner.getLifecycle().addObserver(this);
        if ((((Number) AbTestCloseFriendOpenPush.LIZ.getValue()).intValue() & 1) == 1 && !IMOneWayCFSettings.LIZ()) {
            ?? r0 = new InterfaceC1714660uc1() { // from class: X.15IH
                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onDelMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onLoadOlderMessage(List list) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onLoading() {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onRecallMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onSendMessage(Message message) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void onUpdateMessage(List list) {
                }

                @Override // X.InterfaceC1714660uc1
                public final /* synthetic */ void queryMessage(List list, String str) {
                }

                @Override // X.InterfaceC1714660uc1
                public final void newMessageArrive(List<Message> list, int i) {
                    ArrayList arrayList;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (Object obj : list) {
                            Message message = (Message) obj;
                            if (message.getMsgType() == 137 && C1731290v2q.LIZJ(message) == 13701) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (C1748690vUu.LIZIZ(arrayList)) {
                        final C15IG c15ig = this.a;
                        if (!c15ig.LIZ()) {
                            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
                            pushGuideManager.getClass();
                            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("chat_from_close_friend");
                            if (pushGuideLJIIJ != null) {
                                PushGuideManager.LJIILJJIL(pushGuideManager, pushGuideLJIIJ, "show_failed", null, null, null, null, null, 124);
                                return;
                            }
                            return;
                        }
                        ThreadUtils.LIZJ(2000L, new Runnable() { // from class: X.15IK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                UnderAgeDialogServiceLogic underAgeDialogServiceLogic;
                                if (c15ig.LIZ()) {
                                    Context context2 = c15ig.a;
                                    if (context2 != null && (underAgeDialogServiceLogic = (UnderAgeDialogServiceLogic) RipsDslKt.getRipsService(context2, UnderAgeDialogServiceLogic.class, RipsScene.ChatRoom)) != null) {
                                        underAgeDialogServiceLogic.LJIJI(11);
                                        return;
                                    }
                                    return;
                                }
                                IMLog.LIZIZ(c15ig.g, "panel is lift , so the dialog will open next in");
                            }
                        });
                    }
                }
            };
            this.h = r0;
            if (listLogicApi != 0) {
                listLogicApi.registerMessageListener(r0, false);
            }
        }
    }
}
