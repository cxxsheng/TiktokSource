package X;

import com.ss.android.ugc.aweme.feed.cache.FeedCacheLiveStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i8K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234970i8K {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(FeedItemList feedItemList, int i) {
        boolean z;
        List<Aweme> arrayList;
        if (feedItemList.getItems() == null) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList(feedItemList.getItems());
        if (arrayList2.isEmpty()) {
            z = false;
        } else {
            Iterator it = arrayList2.iterator();
            z = false;
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Aweme aweme = (Aweme) next;
                if (!aweme.isLive() && !aweme.isAd()) {
                    User author = aweme.getAuthor();
                    if (author != null && author.isLive()) {
                        FeedCacheLiveStatusHelper.LIZ.getClass();
                        if (FeedCacheLiveStatusHelper.LIZ() == 2) {
                            User author2 = aweme.getAuthor();
                            Intrinsics.checkNotNull(author2);
                            author2.roomId = 0L;
                            User author3 = aweme.getAuthor();
                            Intrinsics.checkNotNull(author3);
                            author3.liveStatus = 0L;
                            User author4 = aweme.getAuthor();
                            Intrinsics.checkNotNull(author4);
                            author4.roomData = "";
                        }
                    }
                } else {
                    it.remove();
                    z = true;
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2.subList(0, Math.min(arrayList2.size(), i));
        } else {
            arrayList = new ArrayList<>();
        }
        feedItemList.setItems(arrayList);
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.FeedItemList LIZIZ(int r28, int r29) {
        /*
            X.01bN<V> r0 = new java.util.concurrent.Callable() { // from class: X.01bN
                static {
                    /*
                        X.01bN r0 = new X.01bN
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.01bN<V>) X.01bN.a X.01bN
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC407001bN.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC407001bN.<init>():void");
                }

                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        r8 = this;
                        org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1d
                        r2.<init>()     // Catch: java.lang.Exception -> L1d
                        java.lang.String r1 = "is_success"
                        r0 = 1
                        r2.put(r1, r0)     // Catch: java.lang.Exception -> L1d
                        java.lang.String r1 = "cache_feed_request"
                        java.lang.String r3 = "com.ss.android.ugc.aweme.feed.cache.loader.FeedLoadHelper"
                        java.lang.String r4 = "com.ss.android.ugc.aweme.feed.cache.loader.FeedLoadHelper$statFeedRequest$1"
                        java.lang.String r5 = "call"
                        java.lang.String r6 = "()Ljava/lang/Object;"
                        java.lang.String r7 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.appLogNewUtilsOnEventV3(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L1d
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L1d
                        return r0
                    L1d:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Exception"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.f.ca.loa.FeedLoadHelper$statFeedRequest$1"
                        java.lang.String r0 = "cal"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        r0 = 0
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC407001bN.call():java.lang.Object");
                }
            }
            bolts.Task.callInBackground(r0)
            kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig.LJIIIIZZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r5 = 1
            int r4 = r0 + 1
            r15 = 0
            r9 = 0
            r3 = r15
            r0 = 0
        L18:
            int r2 = r0 + 1
            if (r0 >= r4) goto Lc1
            com.ss.android.ugc.aweme.feed.cache.IFeedApi r8 = com.ss.android.ugc.aweme.feed.FeedApiService.createIFeedApibyMonsterPlugin(r9)     // Catch: java.lang.Exception -> L8a
            r6 = 0
            r10 = 0
            java.lang.String r19 = ""
            android.os.Bundle r1 = new android.os.Bundle     // Catch: java.lang.Exception -> L8a
            r1.<init>()     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "cache_pb"
            r1.putBoolean(r0, r5)     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "ignore_relieve"
            r1.putBoolean(r0, r5)     // Catch: java.lang.Exception -> L8a
            r17 = r29
            r14 = r28
            r12 = r10
            r16 = r15
            r18 = r9
            r20 = r15
            r21 = r15
            r22 = r10
            r24 = r15
            r25 = r1
            r26 = r9
            r27 = r15
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = r8.fetchFeedList(r9, r10, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27)     // Catch: java.lang.Exception -> L8a
            X.C1234940i8H.LIZ(r3)     // Catch: java.lang.Exception -> L8a
            if (r3 == 0) goto L9f
            java.util.List r0 = r3.getItems()     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L9f
            java.util.List r0 = r3.getItems()     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L9f
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> L8a
            if (r0 != 0) goto L9f
            X.0aPr r1 = X.C938320aPr.LIZIZ     // Catch: java.lang.Exception -> L8a
            r0 = 9
            r1.LIZIZ(r3, r0)     // Catch: java.lang.Exception -> L8a
            r3.setPreloadAds(r15)     // Catch: java.lang.Exception -> L8a
            r3.setPreloadAwemes(r15)     // Catch: java.lang.Exception -> L8a
            boolean r0 = LIZ(r3, r14)     // Catch: java.lang.Exception -> L88
            if (r2 <= r5) goto L7a
            r6 = 1
        L7a:
            if (r0 == 0) goto L7e
            r1 = 3
            goto L7f
        L7e:
            r1 = 0
        L7f:
            X.01bO r0 = new X.01bO     // Catch: java.lang.Exception -> L88
            r0.<init>()     // Catch: java.lang.Exception -> L88
            bolts.Task.callInBackground(r0)     // Catch: java.lang.Exception -> L88
            goto Lcb
        L88:
            r8 = move-exception
            goto L8b
        L8a:
            r8 = move-exception
        L8b:
            java.lang.String r7 = "c.s.a.u.aw.f.ca.loa.fee98"
            java.lang.String r6 = "getFeedFromServer$common_feed_release"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r6, r1, r0)
            int r0 = X.C2178201A6l.LIZIZ(r8, r15)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            goto La0
        L9f:
            r8 = r15
        La0:
            if (r3 == 0) goto Lc6
            r7 = 1
        La3:
            if (r2 <= r5) goto Lc4
            r6 = 1
        La6:
            if (r7 == 0) goto Lc2
            r1 = 2
        La9:
            X.01bO r0 = new X.01bO
            r0.<init>()
            bolts.Task.callInBackground(r0)
            if (r7 == 0) goto Lc8
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.FeedCacheEmptyDataNotRetryAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc8
        Lc1:
            return r3
        Lc2:
            r1 = 1
            goto La9
        Lc4:
            r6 = 0
            goto La6
        Lc6:
            r7 = 0
            goto La3
        Lc8:
            r0 = r2
            goto L18
        Lcb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1234970i8K.LIZIZ(int, int):com.ss.android.ugc.aweme.feed.model.FeedItemList");
    }
}
