package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelAtUserParam;
import com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.business.previewmerge.PreviewLocalLifeEnterParser;
import com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey$PreviewRightBottomCard$ExplainCard;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1184704dW implements IRoomLifecycleObserver, IRoomInteractionLifecycleObserver {
    public final Context a;
    public final RoomSession b;
    public final Bundle c;
    public final DataCenter d;
    public final Bundle e;
    public volatile boolean f;
    public final ArrayList<InterfaceC1184804dX> g;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return IRoomLifecycleObserver.DefaultImpls.businessTypeV2(this);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomInteractionLifecycleObserver
    public final void onInteractionCreated(Room room) {
        Long lValueOf;
        Bundle bundle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInteractionCreated  roomId=");
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.i("PreviewMergeEnterObserver_", StringBuilderCache.release(sb));
        if (room != null) {
            Iterator<InterfaceC1184804dX> it = this.g.iterator();
            while (it.hasNext()) {
                InterfaceC1184804dX next = it.next();
                Bundle bundle2 = this.c.getBundle("MERGE_WIDGET_ENTER_BUNDLE");
                if (bundle2 != null && (bundle = bundle2.getBundle(next.LIZ().getName())) != null) {
                    next.LIZLLL(this.a, room, bundle, this.c, this.b);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(room, "room");
        if (!this.f) {
            this.f = true;
            Iterator<InterfaceC1184804dX> it = this.g.iterator();
            while (it.hasNext()) {
                InterfaceC1184804dX next = it.next();
                Bundle bundle2 = this.c.getBundle("MERGE_WIDGET_ENTER_BUNDLE");
                if (bundle2 != null && (bundle = bundle2.getBundle(next.LIZ().getName())) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRoomFirstGet_preload   ");
                    sb.append(next.LIZ().getName());
                    sb.append("   roomid = ");
                    sb.append(room.getId());
                    ALogger.i("PreviewMergeEnterObserver_", StringBuilderCache.release(sb));
                    next.LIZJ(this.a, room, bundle, this.c, this.b);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Bundle bundle;
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        if (!this.f) {
            this.f = true;
            Iterator<InterfaceC1184804dX> it = this.g.iterator();
            while (it.hasNext()) {
                InterfaceC1184804dX next = it.next();
                Bundle bundle3 = this.c.getBundle("MERGE_WIDGET_ENTER_BUNDLE");
                if (bundle3 != null && (bundle2 = bundle3.getBundle(next.LIZ().getName())) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRoomFirstGet   ");
                    sb.append(next.LIZ().getName());
                    sb.append("   roomid = ");
                    sb.append(room.getId());
                    ALogger.i("PreviewMergeEnterObserver_", StringBuilderCache.release(sb));
                    next.LIZJ(this.a, room, bundle2, this.c, this.b);
                }
            }
        }
        Iterator<InterfaceC1184804dX> it2 = this.g.iterator();
        while (it2.hasNext()) {
            InterfaceC1184804dX next2 = it2.next();
            Bundle bundle4 = this.c.getBundle("MERGE_WIDGET_ENTER_BUNDLE");
            if (bundle4 != null && (bundle = bundle4.getBundle(next2.LIZ().getName())) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRoomEnter  ");
                sb2.append(next2.LIZ().getName());
                sb2.append("   roomid = ");
                sb2.append(room.getId());
                ALogger.i("PreviewMergeEnterObserver_", StringBuilderCache.release(sb2));
                next2.LIZIZ(this.a, room, bundle, this.c, this.b);
            }
        }
    }

    public C1184704dW(Context context, RoomSession roomSession, Bundle args, DataCenter dataCenter, Bundle parentArgs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(parentArgs, "parentArgs");
        this.a = context;
        this.b = roomSession;
        this.c = args;
        this.d = dataCenter;
        this.e = parentArgs;
        ArrayList<InterfaceC1184804dX> arrayList = new ArrayList<>();
        arrayList.add(new InterfaceC1184804dX() { // from class: X.0r2c
            public final EnterKey.PreviewComment LIZ = EnterKey.PreviewComment.INSTANCE;

            @Override // X.InterfaceC1184804dX
            public final EnterKey LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZIZ(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                ALogger.i("PreviewCommentEnterParser", "onRoomEnter");
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZLLL(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInteractionCreated roomId=");
                sb.append(Long.valueOf(room.getRoomId()));
                ALogger.i("PreviewCommentEnterParser", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZJ(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                ALogger.i("PreviewCommentEnterParser", "onRoomPreload");
                ALogger.i("PreviewCommentEnterParser", "parseComment");
                boolean z = businessArgs.getBoolean("emoji_display", false);
                DataCenter dataCenter2 = roomSession2.LJI;
                Object obj = null;
                String str = null;
                if (dataCenter2 != null && C079C.LIZJ(dataCenter2, true)) {
                    OpenCommentPanelEvent.CommentCallback.Adapter adapter = new OpenCommentPanelEvent.CommentCallback.Adapter();
                    if (z) {
                        str = "emoji";
                    }
                    OpenCommentPanelEvent openCommentPanelEvent = new OpenCommentPanelEvent(null, false, "preview", "preview", adapter, null, 0, new OpenCommentPanelAtUserParam(0), "", str, System.currentTimeMillis(), false, null);
                    openCommentPanelEvent.setFromPreview(true);
                    ALogger.i("PreviewCommentEnterParser", "parseComment ready");
                    dataCenter2.lambda$put$1("cmd_show_comment_input_dialog_from_preview", openCommentPanelEvent);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseComment 不符合条件");
                DataCenter dataCenter3 = roomSession2.LJI;
                if (dataCenter3 != null) {
                    obj = dataCenter3.get("data_is_portrait", (String) null);
                }
                sb.append(obj);
                ALogger.i("PreviewCommentEnterParser", StringBuilderCache.release(sb));
            }
        });
        arrayList.add(new InterfaceC1184804dX() { // from class: X.0s4f
            public final EnterKey.PreviewToolbar.ShoppingCart LIZ = EnterKey.PreviewToolbar.ShoppingCart.INSTANCE;

            @Override // X.InterfaceC1184804dX
            public final /* synthetic */ void LIZJ(Context context2, Room room, Bundle bundle, Bundle bundle2, RoomSession roomSession2) {
                C1617070s4c.LIZIZ(context2, room, bundle, bundle2, roomSession2);
            }

            @Override // X.InterfaceC1184804dX
            public final /* synthetic */ void LIZLLL(Context context2, Room room, Bundle bundle, Bundle bundle2, RoomSession roomSession2) {
                C1617070s4c.LIZ(context2, room, bundle, bundle2, roomSession2);
            }

            @Override // X.InterfaceC1184804dX
            public final EnterKey LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZIZ(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
                if (iHostCommerceServiceLive != null) {
                    iHostCommerceServiceLive.setEnterRoomInfo(context2, this.LIZ.getName(), businessArgs);
                }
            }
        });
        arrayList.add(new InterfaceC1184804dX() { // from class: X.0s4e
            public final EnterKey$PreviewRightBottomCard$ExplainCard LIZ = EnterKey$PreviewRightBottomCard$ExplainCard.INSTANCE;

            @Override // X.InterfaceC1184804dX
            public final /* synthetic */ void LIZJ(Context context2, Room room, Bundle bundle, Bundle bundle2, RoomSession roomSession2) {
                C1617070s4c.LIZIZ(context2, room, bundle, bundle2, roomSession2);
            }

            @Override // X.InterfaceC1184804dX
            public final /* synthetic */ void LIZLLL(Context context2, Room room, Bundle bundle, Bundle bundle2, RoomSession roomSession2) {
                C1617070s4c.LIZ(context2, room, bundle, bundle2, roomSession2);
            }

            @Override // X.InterfaceC1184804dX
            public final EnterKey LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZIZ(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
                if (iHostCommerceServiceLive != null) {
                    iHostCommerceServiceLive.setEnterRoomInfo(context2, this.LIZ.getName(), businessArgs);
                }
            }
        });
        arrayList.add(new InterfaceC1184804dX() { // from class: X.0s4d
            public final EnterKey.PreviewToolbar.Gift LIZ = EnterKey.PreviewToolbar.Gift.INSTANCE;

            @Override // X.InterfaceC1184804dX
            public final void LIZIZ(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
            }

            @Override // X.InterfaceC1184804dX
            public final /* synthetic */ void LIZJ(Context context2, Room room, Bundle bundle, Bundle bundle2, RoomSession roomSession2) {
                C1617070s4c.LIZIZ(context2, room, bundle, bundle2, roomSession2);
            }

            @Override // X.InterfaceC1184804dX
            public final EnterKey LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZLLL(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                Bundle bundle = new Bundle();
                bundle.putString("gift_show_from", "icon_feed");
                ((IGiftCoreService) ServiceManager.LJIIJ(IGiftCoreService.class)).openGiftDialog(0, 0L, bundle, "", -1L);
            }
        });
        arrayList.add(new PreviewLocalLifeEnterParser(dataCenter));
        arrayList.add(new InterfaceC1184804dX() { // from class: X.0s4b
            public final C1617160s4l LIZ = C1617160s4l.LIZIZ;

            @Override // X.InterfaceC1184804dX
            public final EnterKey LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZLLL(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                C1617070s4c.LIZ(context2, room, businessArgs, playFragmentBundle, roomSession2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInteractionCreated: ");
                sb.append(room.getRoomId());
                ALogger.i("PreviewGameCpEnterParser", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZIZ(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                IGameCpLiveService gameCpLiveService;
                String strLIZ;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomEnter: ");
                sb.append(room.getId());
                sb.append("\nbusinessArgs: ");
                sb.append(businessArgs);
                ALogger.i("PreviewGameCpEnterParser", StringBuilderCache.release(sb));
                if (!businessArgs.containsKey("unique_key")) {
                    DataCenter dataCenter2 = roomSession2.LJI;
                    if (dataCenter2 != null) {
                        strLIZ = DataCenterExtensionsKt.LIZ(Long.valueOf(room.getId()), dataCenter2);
                    } else {
                        strLIZ = null;
                    }
                    businessArgs.putString("unique_key", strLIZ);
                }
                if (!businessArgs.containsKey("source")) {
                    businessArgs.putString("source", "DEFAULT");
                }
                IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
                if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
                    gameCpLiveService.injectPreviewData(businessArgs);
                }
            }

            @Override // X.InterfaceC1184804dX
            public final void LIZJ(Context context2, Room room, Bundle businessArgs, Bundle playFragmentBundle, RoomSession roomSession2) {
                ICurrentInteractionUiAction currentInteractionUiAction;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(businessArgs, "businessArgs");
                Intrinsics.checkNotNullParameter(playFragmentBundle, "playFragmentBundle");
                Intrinsics.checkNotNullParameter(roomSession2, "roomSession");
                C1617070s4c.LIZIZ(context2, room, businessArgs, playFragmentBundle, roomSession2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomFirstGet: ");
                sb.append(room.getId());
                ALogger.i("PreviewGameCpEnterParser", StringBuilderCache.release(sb));
                IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
                if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
                    currentInteractionUiAction.showInteractionMask(String.valueOf(room.getId()));
                }
                businessArgs.putString("room_id", String.valueOf(room.getId()));
            }
        });
        this.g = arrayList;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f = false;
        this.c.remove("MERGE_WIDGET_ENTER_BUNDLE");
        this.c.remove("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY");
        this.e.remove("MERGE_WIDGET_ENTER_BUNDLE");
        this.e.remove("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observer onRoomExitV2  ");
        sb.append(Intrinsics.areEqual(this.c, this.e));
        sb.append("  ");
        sb.append(this.c.hashCode());
        sb.append("  ");
        sb.append(this.e.hashCode());
        sb.append("   roomid = ");
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.i("PreviewMergeEnterObserver_", StringBuilderCache.release(sb));
        this.d.lambda$put$1("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY", null);
        this.d.lambda$put$1("IS_MERGE_WIDGET_ENTER", Boolean.FALSE);
    }
}
