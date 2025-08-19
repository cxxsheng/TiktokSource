package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.room.RoomHookMethodMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Gid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344121Gid implements ILiveMergeRoomController {
    public final String a;
    public final String b;
    public final List<? extends ILiveRoomController> c;
    public final List<? extends ILiveRoomController> d;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final String businessType() {
        return "delegate";
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onActivityCreated() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityCreated#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onActivityCreated();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onCreate() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onCreate();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() throws JSONException {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onDestroy();
        }
        Boolean bool = RoomHookMethodMonitor.LIZIZ;
        C929700aBx.LIZ().LIZ("ttlive_room_controller_apm");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroyView() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroyView#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onDestroyView();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEnterRoomPrepared#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onEnterRoomPrepared();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onExitRoom#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onExitRoom();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onP0WidgetLoadFinished() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onP0WidgetLoadFinished#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            Boolean bool = RoomHookMethodMonitor.LIZIZ;
            C929700aBx.LIZ().LIZIZ("onP0WidgetLoadFinished", iLiveRoomController.businessType());
            iLiveRoomController.onP0WidgetLoadFinished();
            C929700aBx.LIZ().LIZJ("onP0WidgetLoadFinished", iLiveRoomController.businessType());
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onPause() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPause#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            if (iLiveRoomController instanceof ILiveMergeRoomController) {
                ((ILiveMergeRoomController) iLiveRoomController).onPause();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onResume() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            if (iLiveRoomController instanceof ILiveMergeRoomController) {
                ((ILiveMergeRoomController) iLiveRoomController).onResume();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStart() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStart#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onStart();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStop() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStop#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onStop();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWidgetLoadFinished#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            Boolean bool = RoomHookMethodMonitor.LIZIZ;
            C929700aBx.LIZ().LIZIZ("onWidgetLoadFinished", iLiveRoomController.businessType());
            iLiveRoomController.onWidgetLoadFinished();
            C929700aBx.LIZ().LIZJ("onWidgetLoadFinished", iLiveRoomController.businessType());
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZ(IRoomEventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRoomEventHubAttached#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.LIZ(eventHub);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZIZ(InterfaceC2344361Gj1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewHandlerAttached#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append("，uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.LIZIZ(handler);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZJ(InterfaceC19703311wC messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessageHandlerAttached#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.LIZJ(messageHandler);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFunctionHandlerAttached#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.LIZLLL(functionHandler);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onContextAttached#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append("，uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onContextAttached(context);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificViewAttached(String viewClassName) {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSpecificViewAttached#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            Boolean bool = RoomHookMethodMonitor.LIZIZ;
            C929700aBx.LIZ().LIZIZ("onSpecificViewAttached", iLiveRoomController.businessType());
            iLiveRoomController.onSpecificViewAttached(viewClassName);
            C929700aBx.LIZ().LIZJ("onSpecificViewAttached", iLiveRoomController.businessType());
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSpecificWidgetLoadFinished#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            Boolean bool = RoomHookMethodMonitor.LIZIZ;
            C929700aBx.LIZ().LIZIZ("onSpecificWidgetLoadFinished", iLiveRoomController.businessType());
            iLiveRoomController.onSpecificWidgetLoadFinished(widgetClassName);
            C929700aBx.LIZ().LIZJ("onSpecificWidgetLoadFinished", iLiveRoomController.businessType());
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJFF(IRoomState state) {
        String roomId;
        String requestId;
        String logPb;
        String anchorName;
        String title;
        ImageModel imageModel;
        StreamUrl streamUrl;
        String strLJI;
        ImageModel imageModel2;
        Intrinsics.checkNotNullParameter(state, "state");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRoomStatusChanged#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.LJFF(state);
        }
        C2344141Gif value = LiveConfigSettingKeys.ROOM_CONTENT_FILTER_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C2344141Gif c2344141Gif = value;
        Intrinsics.checkNotNullParameter(c2344141Gif, "<this>");
        boolean zIsPortrait = state.isPortrait();
        if (c2344141Gif.LJII()) {
            roomId = state.getRoomId();
        } else {
            roomId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String roomAnchorId = state.getRoomAnchorId();
        int streamType = state.getStreamType();
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Bundle bundle = new Bundle();
        Map mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        String strLIZ = "";
        if (!c2344141Gif.LJI()) {
            requestId = "";
        } else {
            requestId = state.getRequestId();
        }
        if (!c2344141Gif.LJFF()) {
            logPb = "";
        } else {
            logPb = state.getLogPb();
        }
        if (!c2344141Gif.LIZJ()) {
            anchorName = "";
        } else {
            anchorName = state.getAnchorName();
        }
        if (!c2344141Gif.LJIIIZ()) {
            title = "";
        } else {
            title = state.getTitle();
        }
        if (c2344141Gif.LJ()) {
            imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, state.getCover());
        } else {
            imageModel = new ImageModel();
        }
        if (c2344141Gif.LJIIIIZZ()) {
            streamUrl = (StreamUrl) ModelUtilsKt.LIZ(StreamUrl.class, state.getStreamUrl());
        } else {
            streamUrl = new StreamUrl();
        }
        String strLJFF = "0";
        if (!c2344141Gif.LJIIJ()) {
            strLJI = "0";
        } else {
            strLJI = state.LJI();
        }
        if (c2344141Gif.LIZ()) {
            strLJFF = state.LJFF();
        }
        if (c2344141Gif.LIZLLL()) {
            imageModel2 = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, state.getContentLabel());
        } else {
            imageModel2 = new ImageModel();
        }
        if (c2344141Gif.LIZIZ()) {
            strLIZ = state.LIZ();
        }
        Map mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
        RoomState roomState = new RoomState(0, false, zIsPortrait, roomId, roomAnchorId, "", false, false, AFLambdaS298S0000000_2.get$arr$(95), AFLambdaS348S0000000_50.get$arr$(241), streamType, mapEmptyMap, bundle, 0, mapEmptyMap2, AFLambdaS348S0000000_50.get$arr$(242), AFLambdaS348S0000000_50.get$arr$(243), AFLambdaS323S0000000_25.get$arr$(24), null, null, requestId, logPb, anchorName, title, imageModel, streamUrl, strLJI, strLJFF, imageModel2, strLIZ, state.LJ(), mapEmptyMap3);
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) it.next()).LJFF(roomState);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJII(Context context, IRoomState iRoomState) {
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLiveFinished#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.LJII(context, iRoomState);
        }
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            ((ILiveRoomController) it.next()).LJII(context, iRoomState);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJ(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z3 = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSpecificBehaviorLoad#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.LJ(behaviorClassName, z, z2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        for (ILiveRoomController iLiveRoomController : this.c) {
            boolean z3 = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSpecificBehaviorUnload#");
            sb.append(iLiveRoomController.businessType());
            sb.append('#');
            sb.append(iLiveRoomController.hashCode());
            sb.append(", uniqueKey = ");
            sb.append(this.b);
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            iLiveRoomController.onSpecificBehaviorUnload(behaviorClassName, z, z2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificBehaviorLoad(String behaviorClassName, boolean z, boolean z2, String extraData) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        LJ(behaviorClassName, z, z2);
    }

    public C2344121Gid(String roomId, Set<? extends InterfaceC1461290o1M> normalProvider, Set<? extends InterfaceC1461290o1M> superProvider, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(normalProvider, "normalProvider");
        Intrinsics.checkNotNullParameter(superProvider, "superProvider");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = roomId;
        this.b = uniqueKey;
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.d = CollectionsKt__CollectionsKt.emptyList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(superProvider, 10));
        Iterator<T> it = superProvider.iterator();
        while (it.hasNext()) {
            arrayList.add(((ILiveRoomControllerProvider) it.next()).getController(this.a, this.b));
        }
        this.c = arrayList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(normalProvider, 10));
        Iterator<T> it2 = normalProvider.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ILiveRoomControllerProvider) it2.next()).getController(this.a, this.b));
        }
        this.d = arrayList2;
    }
}
