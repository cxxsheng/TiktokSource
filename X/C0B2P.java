package X;

import X.C0B2P;
import X.C2359291HGy;
import X.C274780Aj3;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LiveGameNewTagAbUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedPageFragment;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.EntryType;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.bytedance.android.livesdkapi.drawer.ILiveDoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2P, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B2P implements ILiveDrawerParentAction {
    public C2284211EMe LIZ;
    public WeakReference<LiveDrawerFeedPageFragment> LIZIZ;

    @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction
    public final void closeLoading() {
        LiveDrawerFeedPageFragment liveDrawerFeedPageFragment;
        WeakReference<LiveDrawerFeedPageFragment> weakReference = this.LIZIZ;
        if (weakReference != null && (liveDrawerFeedPageFragment = weakReference.get()) != null) {
            liveDrawerFeedPageFragment.showLoading(false);
        }
    }

    @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction
    public final void showLoading() {
        LiveDrawerFeedPageFragment liveDrawerFeedPageFragment;
        WeakReference<LiveDrawerFeedPageFragment> weakReference = this.LIZIZ;
        if (weakReference != null && (liveDrawerFeedPageFragment = weakReference.get()) != null) {
            liveDrawerFeedPageFragment.showLoading(true);
        }
    }

    public static Map LIZJ() {
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        linkedHashMap.put("drawer_page", enterFromMerge);
        linkedHashMap.put("pull_type", "");
        linkedHashMap.put("is_preview", C279740Ar3.LIZIZ(false));
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0037 A[PHI: r0
      0x0037: PHI (r0v8 java.lang.String) = (r0v7 java.lang.String), (r0v10 java.lang.String) binds: [B:20:0x0032, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ() {
        /*
            r3 = this;
            X.1EMe r0 = r3.LIZ
            r2 = 0
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.LJIIIZ()
        L9:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r1 = ""
            if (r0 != 0) goto L1c
            X.1EMe r0 = r3.LIZ
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.LJIIIZ()
            if (r0 != 0) goto L37
        L1b:
            return r1
        L1c:
            X.1EMe r0 = r3.LIZ
            if (r0 == 0) goto L24
            java.lang.String r2 = r0.LJ()
        L24:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L38
            X.1EMe r0 = r3.LIZ
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.LJ()
            if (r0 != 0) goto L37
            return r1
        L35:
            r0 = r2
            goto L9
        L37:
            return r0
        L38:
            java.lang.String r1 = "drawer_hot"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0B2P.LIZIZ():java.lang.String");
    }

    @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction
    public final ILiveDoubleBallSwipeRefreshLayout createRefreshLayout(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ILiveDoubleBallSwipeRefreshLayout(context) { // from class: X.1EUV
            public final DoubleBallSwipeRefreshLayout LIZ;

            @Override // com.bytedance.android.livesdkapi.drawer.ILiveDoubleBallSwipeRefreshLayout
            public final ViewGroup getView() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.livesdkapi.drawer.ILiveDoubleBallSwipeRefreshLayout
            public final boolean isRefreshing() {
                return this.LIZ.c;
            }

            @Override // com.bytedance.android.livesdkapi.drawer.ILiveDoubleBallSwipeRefreshLayout
            public final void setEnabledPull(boolean z) {
                this.LIZ.setEnabled(z);
            }

            @Override // com.bytedance.android.livesdkapi.drawer.ILiveDoubleBallSwipeRefreshLayout
            public final void setRefreshing(boolean z) {
                this.LIZ.setRefreshing(z);
            }

            @Override // com.bytedance.android.livesdkapi.drawer.ILiveDoubleBallSwipeRefreshLayout
            public final void setOnRefreshListener(final ILiveDoubleBallSwipeRefreshLayout.OnRefreshListener onRefreshListener) {
                this.LIZ.setOnRefreshListener(new C1EUQ() { // from class: X.1EUb
                    @Override // X.C1EUQ
                    public final void onRefresh() {
                        ILiveDoubleBallSwipeRefreshLayout.OnRefreshListener onRefreshListener2 = onRefreshListener;
                        if (onRefreshListener2 != null) {
                            onRefreshListener2.onRefresh();
                        }
                    }
                });
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ = new DoubleBallSwipeRefreshLayout(context, null);
            }
        };
    }

    public static Room LIZLLL(String str) {
        try {
            return (Room) GsonHelper.get().fromJson(str, Room.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.dra5.liv255", "paro", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveDrawerParentAction", "room结构解析失败");
            return null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction
    public final void enterRoom(String roomStruct, Bundle enterExtra) {
        LiveDrawerFeedPageFragment liveDrawerFeedPageFragment;
        Context context;
        String strLJ;
        long jLJIIJJI;
        String enterFromMerge;
        String strLJIIIZ;
        String str;
        String string;
        int iLJIILIIL;
        Long l;
        String string2;
        C0B36 liveOntologyRecord;
        Intrinsics.checkNotNullParameter(roomStruct, "roomStruct");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        Room roomLIZLLL = LIZLLL(roomStruct);
        if (roomLIZLLL == null) {
            ALogger.e("LiveDrawerParentAction", "room结构为空，进房失败");
            return;
        }
        if (!roomLIZLLL.isPullUrlValid()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("room.isPullUrlValid为");
            sb.append(roomLIZLLL.isPullUrlValid());
            sb.append("进房失败");
            ALogger.e("LiveDrawerParentAction", StringBuilderCache.release(sb));
            return;
        }
        WeakReference<LiveDrawerFeedPageFragment> weakReference = this.LIZIZ;
        if (weakReference != null && (liveDrawerFeedPageFragment = weakReference.get()) != null && (context = liveDrawerFeedPageFragment.getContext()) != null) {
            if (!NetworkUtils.isNetworkAvailable(context)) {
                C1478810oTc.LIZ(context, R.string.__res_0x7f1196ce);
                ALogger.e("LiveDrawerParentAction", "无网络，进房失败");
                return;
            }
            String str2 = "";
            roomLIZLLL.setRequestId(enterExtra.getString("request_id", ""));
            String requestId = roomLIZLLL.getRequestId();
            Intrinsics.checkNotNullExpressionValue(requestId, "getRequestId(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("{\"impr_id\":\"");
            sb2.append(requestId);
            sb2.append("\"}");
            String strRelease = StringBuilderCache.release(sb2);
            roomLIZLLL.setLog_pb(strRelease);
            enterExtra.putString("log_pb", strRelease);
            Map<? extends String, ? extends String> mapLIZJ = LIZJ();
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(LiveDrawerLog.class);
            if (filter != null && filter.getMap() != null) {
                filter.getMap().putAll(mapLIZJ);
                LiveDrawerLog liveDrawerLog = new LiveDrawerLog();
                liveDrawerLog.setRoomId(roomLIZLLL.getId());
                filter.setData(liveDrawerLog);
            }
            enterExtra.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            C2284211EMe c2284211EMe = this.LIZ;
            if (c2284211EMe == null || (strLJ = c2284211EMe.LJ()) == null) {
                strLJ = "";
            }
            enterExtra.putString("source", strLJ);
            Bundle bundle = new Bundle();
            bundle.putString("live_source", "live_small_picture");
            bundle.putString("subtab", strLJ);
            bundle.putString("pull_type", "");
            enterExtra.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle);
            enterExtra.putInt("live.intent.extra.ITEM_TYPE", 1);
            enterExtra.putString("enter_from", "live");
            C2284211EMe c2284211EMe2 = this.LIZ;
            if (c2284211EMe2 != null) {
                jLJIIJJI = c2284211EMe2.LJIIJJI();
            } else {
                jLJIIJJI = 0;
            }
            enterExtra.putLong("live.intent.extra.USER_FROM", jLJIIJJI);
            enterExtra.putString("enter_from_merge", LIZIZ());
            String str3 = roomLIZLLL.itemExplicitInfo;
            if (str3 == null) {
                str3 = "";
            }
            enterExtra.putString("live_recommend_info", str3);
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
                enterFromMerge = "";
            }
            enterExtra.putString("drawer_page", enterFromMerge);
            C2284211EMe c2284211EMe3 = this.LIZ;
            if (c2284211EMe3 == null || (strLJIIIZ = c2284211EMe3.LJIIIZ()) == null) {
                strLJIIIZ = "";
            }
            Bundle bundleLIZJ = C072Y.LIZJ(roomLIZLLL, strLJIIIZ, enterExtra);
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ != null && c1486130ofQ.action() != null) {
                ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(ILiveRoomService.class);
                if (iLiveRoomService != null) {
                    iLiveRoomService.recordEnterStart(EntryType.FEED);
                }
                if (roomLIZLLL.getAutoCover() == 1) {
                    str = "autocover";
                } else {
                    str = "other";
                }
                enterExtra.putString("cover_type", str);
                ImageModel imageModel = roomLIZLLL.operationLabel;
                if (imageModel == null || (string = Integer.valueOf(imageModel.getImageType()).toString()) == null) {
                    string = "";
                }
                enterExtra.putString("enter_room_operation_label", string);
                Bundle bundle2 = enterExtra.getBundle("live.intent.extra.EXTRA_COMMON_LOG");
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                bundleLIZJ.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
                if (enterExtra.containsKey("is_from_match_room")) {
                    bundleLIZJ.putBoolean("is_from_match_room", enterExtra.getBoolean("is_from_match_room", false));
                }
                if (enterExtra.containsKey("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME")) {
                    bundleLIZJ.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", enterExtra.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", 0L));
                }
                if (enterExtra.containsKey("live.intent.extra.ENTER_ROOM_IDS")) {
                    bundleLIZJ.putLongArray("live.intent.extra.ENTER_ROOM_IDS", enterExtra.getLongArray("live.intent.extra.ENTER_ROOM_IDS"));
                }
                bundleLIZJ.putAll(ArgumentsBuilder.LIZJ(roomLIZLLL));
                VerticalTypeInfo verticalTypeInfo = roomLIZLLL.mVerticalTypeInfo;
                if (verticalTypeInfo != null && (l = verticalTypeInfo.tagId) != null && (string2 = l.toString()) != null) {
                    str2 = string2;
                }
                bundleLIZJ.putString("tag_id", str2);
                if (bundleLIZJ.get("live.intent.extra.USER_ID") == null) {
                    bundleLIZJ.putString("live.intent.extra.USER_ID", roomLIZLLL.getOwnerUserIdString());
                }
                bundleLIZJ.putString("enter_from_user_id", roomLIZLLL.getOwnerUserIdString());
                bundleLIZJ.putBoolean("live.intent.extra.FROM_NEW_STYLE", true);
                bundleLIZJ.putBoolean("live.intent.extra.LIVE_FROM_DRAWER", true);
                bundleLIZJ.putString("enter_from_live_source", "live_square");
                bundleLIZJ.putString("live.intent.extra.WINDOW_MODE", "small_picture");
                UrlBuilder urlBuilder = new UrlBuilder("/webcast/feed/");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(LIZIZ());
                sb3.append("_drawer_cover");
                urlBuilder.addParam("source_key", StringBuilderCache.release(sb3));
                urlBuilder.addParam("inner_from_drawer", 1);
                urlBuilder.addParam("need_map", 1);
                C2284211EMe c2284211EMe4 = this.LIZ;
                long jLJFF = -1;
                if (c2284211EMe4 != null && c2284211EMe4.LJFF() >= 0) {
                    C2284211EMe c2284211EMe5 = this.LIZ;
                    if (c2284211EMe5 != null) {
                        jLJFF = c2284211EMe5.LJFF();
                    }
                    urlBuilder.addParam("tab_id", jLJFF);
                }
                if (enterExtra.containsKey("ecom_drawer_extra")) {
                    String string3 = enterExtra.getString("ecom_drawer_extra");
                    if (!TextUtils.isEmpty(string3)) {
                        urlBuilder.addParam("ecom_drawer_extra", string3);
                    }
                }
                String strBuild = urlBuilder.build();
                Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
                bundleLIZJ.putString("live.intent.extra.FEED_URL", strBuild);
                C2284211EMe c2284211EMe6 = this.LIZ;
                if (c2284211EMe6 != null) {
                    iLJIILIIL = c2284211EMe6.LJIILIIL();
                } else {
                    iLJIILIIL = 0;
                }
                bundleLIZJ.putInt("live.intent.extra.DRAWER_JUMP_FROM", iLJIILIIL);
                bundleLIZJ.putString("extra_live_new_room_back_source", "jump_source_square_drawer");
                C0B3N.LIZIZ(context, enterExtra);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && C286110B3e.LIZ()) {
                    bundleLIZJ.putBoolean("live.intent.extra.is_game_live", LiveGameNewTagAbUtil.isGameRoom(roomLIZLLL));
                    boolean zBooleanValue = roomContextLIZLLL.LJJJJZI().getValue().booleanValue();
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                    bundleLIZJ.putInt("live.intent.extra.SCREEN_ORIENTATION", zBooleanValue ? 1 : 0);
                }
                C1606010rmm.LIZIZ.action().startLive(context, roomLIZLLL.getId(), bundleLIZJ);
                RxBus.LIZJ().LIZ(new C1EMA(0));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:137:0x032c  */
    @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logEvent(java.lang.String r19, java.lang.String r20, java.util.Map<java.lang.String, java.lang.String> r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0B2P.logEvent(java.lang.String, java.lang.String, java.util.Map):void");
    }

    @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction
    public final Disposable LIZ(long j, final Function1 callback, final String ownerId, final String requestId, final String enterMethod) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposableSubscribe = ((DislikeApi) LiveClient.get().getService(DislikeApi.class)).dislikeRoomForDouyin(j, ownerId, requestId, "", LIZIZ(), enterMethod).map(new AFunctionS440S0100000_6(AFLambdaS355S0000000_3.get$arr$(463), 33)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<DislikeResult, Unit>() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.LiveDrawerParentAction$dislikeCard$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DislikeResult dislikeResult) {
                callback.invoke(Boolean.valueOf(((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).isEnablePersonalRecommend()));
                C0B2P c0b2p = this;
                String str = enterMethod;
                String str2 = ownerId;
                String str3 = requestId;
                String strLIZIZ = c0b2p.LIZIZ();
                HashMap map = new HashMap();
                map.put("enter_from_merge", strLIZIZ);
                map.put("enter_method", str);
                map.put("action_type", "click");
                map.put("request_page", "long_press");
                map.put("event_page", "live_cover");
                str2.toString();
                map.put("to_user_id", str2);
                map.putAll(C0B2P.LIZJ());
                map.put("request_id", str3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{\"impr_id\":\"");
                sb.append(str3);
                sb.append("\"}");
                map.put("log_pb", StringBuilderCache.release(sb));
                C2359291HGy.LIZLLL().sendLog("livesdk_dislike", map, C274780Aj3.class, Room.class, LiveAdLog.inst(), ReportPkParamLog.Companion.generateFromCompat(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal().d0()));
                return Unit.INSTANCE;
            }
        }, 328), new AConsumerS94S0100000_6((Function1) AFLambdaS354S0000000_2.get$arr$(55), 328));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
