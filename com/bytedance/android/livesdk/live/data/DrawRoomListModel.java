package com.bytedance.android.livesdk.live.data;

import X.C04QB;
import X.C0B2E;
import X.C1486070ofK;
import X.C1713006gX;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C279670Aqw;
import X.C288390BBy;
import X.C917970Zt2;
import X.C941030aUE;
import X.InterfaceC1485280oe3;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.util.Pair;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.feature.config.LivePostClientSequenceConfig;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.live.data.DrawRoomListModel;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DrawRoomListModel {
    public static String LJ(List list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append(list.get(i).toString());
                if (i < list.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static void LJIIIIZZ(FeedItem feedItem) {
        Room room;
        int i = feedItem.type;
        if (i == 1 || i == 2) {
            C0B2E c0b2e = feedItem.item;
            if (!(c0b2e instanceof Room) || (room = (Room) c0b2e) == null) {
                return;
            }
            room.setLog_pb(feedItem.logPb);
            User owner = room.getOwner();
            if (owner != null) {
                owner.setLogPb(feedItem.logPb);
            }
            room.setRequestId(feedItem.resId);
            room.isFromRecommendCard = feedItem.isRecommendCard;
            room.liveReason = feedItem.liveReason;
            room.pullType = feedItem.pullType;
        }
    }

    public final Observable<Pair<List<FeedItem>, FeedExtra>> LJIIIZ(C279670Aqw c279670Aqw) {
        C1713006gX.LIZLLL().getClass();
        FeedApi feedApi = (FeedApi) LiveClient.get().getService(FeedApi.class);
        LivePostClientSequenceConfig value = C917970Zt2.LJII.getValue();
        Observable<C288390BBy<FeedItem, FeedExtra>> observableFeed = feedApi.feed(c279670Aqw.LIZ, c279670Aqw.LIZIZ, c279670Aqw.LIZJ, c279670Aqw.LIZLLL, c279670Aqw.LJ, c279670Aqw.LJFF, c279670Aqw.LJI, c279670Aqw.LJII, c279670Aqw.LJIIIIZZ, c279670Aqw.LJIIIZ, c279670Aqw.LJIIJ, c279670Aqw.LJIIJJI, c279670Aqw.LJIIL, c279670Aqw.LJIILIIL, c279670Aqw.LJIILJJIL, c279670Aqw.LJIILL);
        if (value.getFeedRequestEnable() && value.feedRequestPostEnable()) {
            observableFeed = feedApi.feedPost(c279670Aqw.LIZ, c279670Aqw.LIZIZ, c279670Aqw.LIZJ, c279670Aqw.LIZLLL, c279670Aqw.LJ, c279670Aqw.LJFF, c279670Aqw.LJI, c279670Aqw.LJII, c279670Aqw.LJIIIIZZ, c279670Aqw.LJIIIZ, c279670Aqw.LJIIJ, c279670Aqw.LJIIJJI, c279670Aqw.LJIIL, c279670Aqw.LJIILJJIL, "enable", "enable", c279670Aqw.LJIILL);
        }
        Observable<Pair<List<FeedItem>, FeedExtra>> observableDoOnNext = observableFeed.map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(245), 37)).doOnNext(new AConsumerS94S0100000_6((Function1) new ALambdaS478S0200000_5(c279670Aqw, this, 44), 394));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    public final Observable LJFF(long j, String sourceKey, String enterSource) {
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        C1713006gX.LIZLLL().getClass();
        Observable observableDoOnNext = ((FeedApi) LiveClient.get().getService(FeedApi.class)).feed(sourceKey, enterSource, 1L, 1, j, 2L, "cache").map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(244), 37)).doOnNext(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 210), 394));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    public final Observable LIZJ(String enterFromMerge, String enterMethod, List roomIds) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        Intrinsics.checkNotNullParameter(roomIds, "roomIds");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(enterFromMerge);
        sb.append('_');
        sb.append(enterMethod);
        String strRelease = StringBuilderCache.release(sb);
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(roomIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService == null || (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) == null || (currentUserIdStr = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        C1713006gX.LIZLLL().getClass();
        Observable observableDoOnNext = ((FeedApi) LiveClient.get().getService(FeedApi.class)).feed(1, 1L, strRelease, currentUserIdStr, strJoinToString$default, strRelease, enterFromMerge, enterMethod).map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(242), 37)).doOnNext(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 208), 394));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    public static Observable LIZIZ(long j, List roomIds, String anchorId, String unreadExtra) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(unreadExtra, "unreadExtra");
        Intrinsics.checkNotNullParameter(roomIds, "roomIds");
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<Object>> observableCollectUnreadRequest = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).collectUnreadRequest(j, anchorId, unreadExtra, LJ(roomIds));
        Intrinsics.checkNotNullExpressionValue(observableCollectUnreadRequest, "collectUnreadRequest(...)");
        return observableCollectUnreadRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[PHI: r2
      0x0027: PHI (r2v5 java.lang.String) = (r2v0 java.lang.String), (r2v7 java.lang.String) binds: [B:9:0x0025, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<android.util.Pair<java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>, com.bytedance.android.live.base.model.feed.FeedExtra>> LIZLLL(boolean r20, long r21, long r23, long r25, long r27, long r29, boolean r31) {
        /*
            r19 = this;
            r18 = r31
            r16 = r29
            r12 = r25
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r4 = r1.getFilter(r0)
            java.lang.String r3 = ""
            if (r4 == 0) goto L24
            java.util.Map r1 = r4.getMap()
            if (r1 == 0) goto L24
            java.lang.String r0 = "enter_from_merge"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L27
        L24:
            r2 = r3
            if (r4 == 0) goto L38
        L27:
            java.util.Map r1 = r4.getMap()
            if (r1 == 0) goto L38
            java.lang.String r0 = "enter_method"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L38
            r3 = r0
        L38:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r0 = 95
            r1.append(r0)
            r1.append(r3)
            java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r0 = 45
            r1.append(r0)
            r1.append(r3)
            java.lang.String r11 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r20 != 0) goto L86
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r0 == 0) goto Ldf
            X.0B36 r0 = r0.getLiveOntologyRecord()
            if (r0 == 0) goto Ldf
            boolean r1 = r0.LJ()
            r0 = 1
            if (r1 != r0) goto Ldf
            X.0AoH r1 = X.C278020AoH.LJIILL()
            boolean r0 = r1.LIZ
            if (r0 == 0) goto Ldd
            X.0AoI r0 = r1.LIZIZ
            if (r0 == 0) goto Ldd
            java.lang.String r9 = r0.LIZ
        L81:
            java.lang.String r0 = "getEnterKey(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
        L86:
            X.06gX r0 = X.C1713006gX.LIZLLL()
            r0.getClass()
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.live.core.feed.FeedApi> r0 = com.bytedance.android.live.core.feed.FeedApi.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.live.core.feed.FeedApi r0 = (com.bytedance.android.live.core.feed.FeedApi) r0
            r1 = 1
            java.lang.String r10 = "loadmore"
            if (r20 != 0) goto La5
            r12 = 0
            r16 = 0
            r18 = 0
        La5:
            r14 = r27
            r5 = r23
            r3 = r21
            r7 = r1
            io.reactivex.Observable r3 = r0.feed(r1, r3, r5, r7, r9, r10, r11, r12, r14, r16, r18)
            r0 = 243(0xf3, float:3.4E-43)
            kotlin.jvm.internal.AFLambdaS358S0000000_6 r2 = kotlin.jvm.internal.AFLambdaS358S0000000_6.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS358S0000000_6 r2 = (kotlin.jvm.internal.AFLambdaS358S0000000_6) r2
            Y.AFunctionS440S0100000_6 r1 = new Y.AFunctionS440S0100000_6
            r0 = 37
            r1.<init>(r2, r0)
            io.reactivex.Observable r3 = r3.map(r1)
            kotlin.jvm.internal.ALambdaS889S0100000_5 r2 = new kotlin.jvm.internal.ALambdaS889S0100000_5
            r0 = 209(0xd1, float:2.93E-43)
            r1 = r19
            r2.<init>(r1, r0)
            Y.AConsumerS94S0100000_6 r1 = new Y.AConsumerS94S0100000_6
            r0 = 394(0x18a, float:5.52E-43)
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.doOnNext(r1)
            java.lang.String r0 = "doOnNext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Ldd:
            r9 = 0
            goto L81
        Ldf:
            java.lang.String r9 = "drawer_hot_drawer_cover"
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.data.DrawRoomListModel.LIZLLL(boolean, long, long, long, long, long, boolean):io.reactivex.Observable");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[PHI: r3
      0x0024: PHI (r3v9 java.lang.String) = (r3v0 java.lang.String), (r3v11 java.lang.String) binds: [B:9:0x0022, B:7:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[PHI: r3
      0x0034: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v9 java.lang.String), (r3v9 java.lang.String) binds: [B:9:0x0022, B:11:0x0028, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C279670Aqw LIZ(long r33, java.lang.String r35, long r36, java.lang.String r38, java.lang.String r39, java.util.List r40, java.util.HashMap r41, long r42, java.lang.String r44, long r45, int r47, java.lang.String r48, boolean r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.live.data.DrawRoomListModel.LIZ(long, java.lang.String, long, java.lang.String, java.lang.String, java.util.List, java.util.HashMap, long, java.lang.String, long, int, java.lang.String, boolean):X.0Aqw");
    }

    public final Observable<Pair<List<FeedItem>, FeedExtra>> LJI(final long j, final String reqFrom, final long j2, final String anchorId, final String url, final List<Long> list, final HashMap<String, Object> feedValue, final long j3, final String str, final long j4, final int i, final String str2, final boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(feedValue, "feedValue");
        if (z2) {
            Observable<Pair<List<FeedItem>, FeedExtra>> observableConcatMap = Observable.create(new ObservableOnSubscribe() { // from class: X.0Aqx
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C279670Aqw> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    DrawRoomListModel drawRoomListModel = this.LIZ;
                    long j5 = j;
                    String str3 = reqFrom;
                    long j6 = j2;
                    String str4 = anchorId;
                    String str5 = url;
                    List<Long> list2 = list;
                    HashMap<String, Object> map = feedValue;
                    long j7 = j3;
                    String str6 = str;
                    long j8 = j4;
                    int i2 = i;
                    String str7 = str2;
                    boolean z3 = z;
                    drawRoomListModel.getClass();
                    it.onNext(DrawRoomListModel.LIZ(j5, str3, j6, str4, str5, list2, map, j7, str6, j8, i2, str7, z3));
                }
            }).subscribeOn(Schedulers.io()).concatMap(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 629), 37));
            Intrinsics.checkNotNullExpressionValue(observableConcatMap, "concatMap(...)");
            return observableConcatMap;
        }
        return LJIIIZ(LIZ(j, reqFrom, j2, anchorId, url, list, feedValue, j3, str, j4, i, str2, z));
    }
}
