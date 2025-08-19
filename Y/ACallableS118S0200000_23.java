package Y;

import X.C0IJF;
import X.C1006000cB1;
import X.C1006140cBF;
import X.C1019130cWC;
import X.C1019150cWE;
import X.C704302iE;
import X.C984160bbn;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyEnterWithUndertakeInterceptor;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.component.FeedBehaviorEventComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ACallableS118S0200000_23 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS118S0200000_23 aCallableS118S0200000_23) {
        NearbyEnterWithUndertakeInterceptor nearbyEnterWithUndertakeInterceptor = (NearbyEnterWithUndertakeInterceptor) aCallableS118S0200000_23.l0;
        NearbyPageType nearbyPageType = (NearbyPageType) aCallableS118S0200000_23.l1;
        nearbyEnterWithUndertakeInterceptor.getClass();
        NearbyEnterWithUndertakeInterceptor.LIZ(nearbyPageType);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS118S0200000_23 aCallableS118S0200000_23) {
        NearbyByteSyncManager nearbyByteSyncManager = NearbyByteSyncManager.LIZ;
        return Boolean.valueOf(NearbyByteSyncManager.LJ(0L, (Context) aCallableS118S0200000_23.l0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCallableS118S0200000_23.l1)));
    }

    public static final Object call$3(ACallableS118S0200000_23 aCallableS118S0200000_23) {
        MsgUploadManager.LIZ.LIZIZ((Context) aCallableS118S0200000_23.l0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((C984160bbn) aCallableS118S0200000_23.l1).LIZ));
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS118S0200000_23 aCallableS118S0200000_23) {
        if (((Map) aCallableS118S0200000_23.l0) == null) {
            ((C1019130cWC) aCallableS118S0200000_23.l1).LIZ.LIZ();
        } else {
            ((C1019130cWC) aCallableS118S0200000_23.l1).LIZ.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS118S0200000_23 aCallableS118S0200000_23) {
        List list;
        UpdatePackage updatePackage;
        Map map = (Map) aCallableS118S0200000_23.l0;
        if (map != null && map.containsKey(((C1019150cWE) aCallableS118S0200000_23.l1).LIZJ) && (list = (List) ((Map) aCallableS118S0200000_23.l0).get(((C1019150cWE) aCallableS118S0200000_23.l1).LIZJ)) != null && !list.isEmpty() && (updatePackage = (UpdatePackage) list.get(0)) != null) {
            updatePackage.getFullPackage();
        }
        ((C1019150cWE) aCallableS118S0200000_23.l1).LIZ.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS118S0200000_23 aCallableS118S0200000_23) {
        C1006000cB1 c1006000cB1 = (C1006000cB1) aCallableS118S0200000_23.l0;
        FeedItemList feedItemList = (FeedItemList) aCallableS118S0200000_23.l1;
        c1006000cB1.getClass();
        if (feedItemList != null && feedItemList.size() != 0) {
            FeedItemList feedItemList2 = new FeedItemList();
            String strLJIIJJI = C1006140cBF.LJIIJJI();
            String strLIZJ = C1006140cBF.LIZJ();
            if (TextUtils.isEmpty(strLJIIJJI)) {
                strLJIIJJI = strLIZJ;
            }
            feedItemList2.setCityCode(strLJIIJJI);
            feedItemList2.setMaxCursor(feedItemList.getMaxCursor());
            feedItemList2.setMinCursor(feedItemList.getMinCursor());
            feedItemList2.setCursor(feedItemList.getCursor());
            feedItemList2.setHasMore(1);
            feedItemList2.setPoiClassInfoStructList(feedItemList.getPoiClassInfoStructList());
            feedItemList2.poiOpTabStructs = feedItemList.poiOpTabStructs;
            ArrayList arrayList = new ArrayList();
            for (Aweme aweme : feedItemList.getItems()) {
                if (!aweme.isLive() && aweme.getAwemeType() != 104) {
                    arrayList.add(aweme);
                }
                if (arrayList.size() >= 6) {
                    break;
                }
            }
            feedItemList2.setItems(arrayList);
            C0IJF.LJIIL().LJIIJ(c1006000cB1.getContext(), feedItemList2, "nearby_aweme");
        }
        return null;
    }

    public static final Object call$4(ACallableS118S0200000_23 aCallableS118S0200000_23) {
        ((FeedBehaviorEventComponent) aCallableS118S0200000_23.l0).LJL(Math.max(((InterfaceC1659530tB6) aCallableS118S0200000_23.l1).feedDataContext().getItemCount(), ((FeedBehaviorEventComponent) aCallableS118S0200000_23.l0).LJJZ()));
        FeedBehaviorEventComponent feedBehaviorEventComponent = (FeedBehaviorEventComponent) aCallableS118S0200000_23.l0;
        C704302iE c704302iE = feedBehaviorEventComponent.k;
        KProperty<?>[] kPropertyArr = FeedBehaviorEventComponent.n;
        int iIntValue = ((Number) c704302iE.LIZ(kPropertyArr[0])).intValue();
        int iLJJZ = ((FeedBehaviorEventComponent) aCallableS118S0200000_23.l0).LJJZ();
        if (iIntValue != 0 || iLJJZ != 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("event_type", feedBehaviorEventComponent.getEventType());
            eventMapBuilderNewBuilder.appendParam("distance_to_last_aweme", iIntValue);
            eventMapBuilderNewBuilder.appendParam("is_main_activity", feedBehaviorEventComponent.LJJLIIJ() instanceof IMainActivity ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("max_aweme_list_size", iLJJZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_recall", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.FeedBehaviorEventComponent", "com.ss.android.ugc.aweme.feed.component.FeedBehaviorEventComponent", "mobAwemeRecallEvent", "(II)V", "0");
        }
        FeedBehaviorEventComponent feedBehaviorEventComponent2 = (FeedBehaviorEventComponent) aCallableS118S0200000_23.l0;
        feedBehaviorEventComponent2.k.LIZIZ(feedBehaviorEventComponent2, kPropertyArr[0], 0);
        ((FeedBehaviorEventComponent) aCallableS118S0200000_23.l0).LJL(0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$5(Y.ACallableS118S0200000_23 r7) {
        /*
            java.lang.String r5 = "NearbyFeedModel"
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.util.Map r0 = X.C2122708De.LIZ(r0)
            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r0)
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LIZLLL
            r2.putAll(r0)
            java.lang.Object r0 = r7.l1
            X.0cFS r0 = (X.C1008750cFS) r0
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory r0 = r0.a
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider r1 = r0.LJIIL()
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            io.reactivex.Observable r0 = r1.LJIIIZ(r0)
            if (r0 == 0) goto L5a
            java.lang.Object r6 = r0.blockingFirst()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r6
        L31:
            java.lang.Object r0 = r7.l1
            X.0cFS r0 = (X.C1008750cFS) r0
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory r0 = r0.a
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider r1 = r0.LJIIL()
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            int r0 = r0.LIZ
            r1.LJ(r6, r0)
            if (r6 == 0) goto L7f
            java.util.List r0 = r6.getItems()
            if (r0 == 0) goto L7f
            java.util.List r0 = r6.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= 0) goto L7f
            goto L72
        L5a:
            X.0cFZ r0 = com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi r1 = X.C1008820cFZ.LIZIZ
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.lang.String r0 = r0.LIZJ
            io.reactivex.Observable r0 = r1.getCommonApi(r0, r2)
            java.lang.Object r6 = r0.blockingFirst()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r6
            goto L31
        L72:
            java.lang.Object r0 = r7.l0     // Catch: java.lang.Throwable -> L8c
            X.0cFa r0 = (X.C1008830cFa) r0     // Catch: java.lang.Throwable -> L8c
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L8c
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r5, r1)     // Catch: java.lang.Throwable -> L8c
            goto L9e
        L7f:
            java.lang.Object r0 = r7.l1
            X.0cFS r0 = (X.C1008750cFS) r0
            r0.getClass()
            X.0hkS<V> r0 = new java.util.concurrent.Callable() { // from class: X.0hkS
                static {
                    /*
                        X.0hkS r0 = new X.0hkS
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0hkS<V>) X.0hkS.a X.0hkS
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220170hkS.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220170hkS.<init>():void");
                }

                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        r6 = this;
                        org.json.JSONObject r5 = new org.json.JSONObject
                        r5.<init>()
                        java.lang.String r2 = "openudid"
                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: org.json.JSONException -> L38
                        android.content.Context r0 = r0.getApplicationContext()     // Catch: org.json.JSONException -> L38
                        android.content.ContentResolver r1 = r0.getContentResolver()     // Catch: org.json.JSONException -> L38
                        java.lang.String r0 = "android_id"
                        java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(r1, r0)     // Catch: org.json.JSONException -> L38
                        r5.put(r2, r0)     // Catch: org.json.JSONException -> L38
                        java.lang.String r0 = X.C1290670jaA.LIZ     // Catch: org.json.JSONException -> L38
                        boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> L38
                        if (r0 != 0) goto L29
                        java.lang.String r1 = "did"
                        java.lang.String r0 = X.C1290670jaA.LIZ     // Catch: org.json.JSONException -> L38
                        r5.put(r1, r0)     // Catch: org.json.JSONException -> L38
                    L29:
                        java.lang.String r1 = "event"
                        java.lang.String r0 = "feed_banned"
                        r5.put(r1, r0)     // Catch: org.json.JSONException -> L38
                        java.lang.String r1 = "scene"
                        java.lang.String r0 = "feed"
                        r5.put(r1, r0)     // Catch: org.json.JSONException -> L38
                        goto L47
                    L38:
                        r4 = move-exception
                        java.lang.String r3 = "org/json/JSONException"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.f.pla1.com.fu.tem.dat.CommonFeedFetchModel$reportDataEmpty$1"
                        java.lang.String r0 = "cal"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    L47:
                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                        android.content.Context r1 = r0.getApplicationContext()
                        java.lang.String r0 = "app_perf"
                        com.ss.android.common.applog.AppLog.recordMiscLog(r1, r0, r5)
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220170hkS.call():java.lang.Object");
                }
            }
            bolts.Task.callInBackground(r0)
            goto L9e
        L8c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.pla1.com.fu.tem.dat.CommonFeedFetchModel$fetchList$realRequestCallable$1"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r1 = 6
            java.lang.String r0 = "end commit to fetchList log error,should never happen!"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r5, r0)
        L9e:
            java.lang.Object r0 = r7.l1
            X.0cFS r0 = (X.C1008750cFS) r0
            java.util.List<X.0cFY<com.ss.android.ugc.aweme.feed.model.FeedItemList, X.0cFa>> r0 = r0.d
            java.lang.Object r4 = r7.l0
            X.0cFa r4 = (X.C1008830cFa) r4
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        Lad:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r1 = r3.next()
            int r0 = r2 + 1
            if (r2 >= 0) goto Lbe
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        Lbe:
            X.0cFY r1 = (X.InterfaceC1008810cFY) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r1.LIZ(r6, r4)
            r2 = r0
            goto Lad
        Lc8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS118S0200000_23.call$5(Y.ACallableS118S0200000_23):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$6(Y.ACallableS118S0200000_23 r7) {
        /*
            java.lang.String r5 = "NearbyFeedModel"
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.util.Map r0 = X.C2122708De.LIZ(r0)
            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r0)
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LIZLLL
            r2.putAll(r0)
            java.lang.Object r0 = r7.l1
            X.0cFT r0 = (X.C1008760cFT) r0
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory r0 = r0.a
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider r1 = r0.LJIIL()
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            io.reactivex.Observable r0 = r1.LJIIIZ(r0)
            if (r0 == 0) goto L54
            java.lang.Object r6 = r0.blockingFirst()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r6
        L31:
            java.lang.Object r0 = r7.l1
            X.0cFT r0 = (X.C1008760cFT) r0
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory r0 = r0.a
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider r0 = r0.LJIIL()
            r0.LJIILJJIL(r6)
            if (r6 == 0) goto L79
            java.util.List r0 = r6.getItems()
            if (r0 == 0) goto L79
            java.util.List r0 = r6.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= 0) goto L79
            goto L6c
        L54:
            X.0cFZ r0 = com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi r1 = X.C1008820cFZ.LIZIZ
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.lang.String r0 = r0.LIZJ
            io.reactivex.Observable r0 = r1.getCommonApi(r0, r2)
            java.lang.Object r6 = r0.blockingFirst()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r6
            goto L31
        L6c:
            java.lang.Object r0 = r7.l0     // Catch: java.lang.Throwable -> L86
            X.0cFa r0 = (X.C1008830cFa) r0     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L86
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r5, r1)     // Catch: java.lang.Throwable -> L86
            goto L98
        L79:
            java.lang.Object r0 = r7.l1
            X.0cFT r0 = (X.C1008760cFT) r0
            r0.getClass()
            X.0hkQ<V> r0 = new java.util.concurrent.Callable() { // from class: X.0hkQ
                static {
                    /*
                        X.0hkQ r0 = new X.0hkQ
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0hkQ<V>) X.0hkQ.a X.0hkQ
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220150hkQ.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220150hkQ.<init>():void");
                }

                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        r5 = this;
                        org.json.JSONObject r3 = new org.json.JSONObject
                        r3.<init>()
                        java.lang.String r2 = "openudid"
                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: org.json.JSONException -> L38
                        android.content.Context r0 = r0.getApplicationContext()     // Catch: org.json.JSONException -> L38
                        android.content.ContentResolver r1 = r0.getContentResolver()     // Catch: org.json.JSONException -> L38
                        java.lang.String r0 = "android_id"
                        java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(r1, r0)     // Catch: org.json.JSONException -> L38
                        r3.put(r2, r0)     // Catch: org.json.JSONException -> L38
                        java.lang.String r0 = X.C1290670jaA.LIZ     // Catch: org.json.JSONException -> L38
                        boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> L38
                        if (r0 != 0) goto L29
                        java.lang.String r1 = "did"
                        java.lang.String r0 = X.C1290670jaA.LIZ     // Catch: org.json.JSONException -> L38
                        r3.put(r1, r0)     // Catch: org.json.JSONException -> L38
                    L29:
                        java.lang.String r1 = "event"
                        java.lang.String r0 = "feed_banned"
                        r3.put(r1, r0)     // Catch: org.json.JSONException -> L38
                        java.lang.String r1 = "scene"
                        java.lang.String r0 = "feed"
                        r3.put(r1, r0)     // Catch: org.json.JSONException -> L38
                        goto L47
                    L38:
                        r4 = move-exception
                        java.lang.String r3 = "org/json/JSONException"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.f.pla21.PlayletTabFeedFetchModel$reportDataEmpty$1"
                        java.lang.String r0 = "cal"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    L47:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220150hkQ.call():java.lang.Object");
                }
            }
            bolts.Task.callInBackground(r0)
            goto L98
        L86:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.pla21.PlayletTabFeedFetchModel$fetchList$realRequestCallable$1"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r1 = 6
            java.lang.String r0 = "end commit to fetchList log error,should never happen!"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r5, r0)
        L98:
            java.lang.Object r0 = r7.l1
            X.0cFT r0 = (X.C1008760cFT) r0
            java.util.List<X.0cFY<com.ss.android.ugc.aweme.feed.model.FeedItemList, X.0cFa>> r0 = r0.e
            java.lang.Object r4 = r7.l0
            X.0cFa r4 = (X.C1008830cFa) r4
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        La7:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r1 = r3.next()
            int r0 = r2 + 1
            if (r2 >= 0) goto Lb8
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        Lb8:
            X.0cFY r1 = (X.InterfaceC1008810cFY) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r1.LIZ(r6, r4)
            r2 = r0
            goto La7
        Lc2:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS118S0200000_23.call$6(Y.ACallableS118S0200000_23):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$8(Y.ACallableS118S0200000_23 r7) {
        /*
            java.lang.String r5 = "LiveSubMultiTabFeedFetchModel"
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.util.Map r0 = X.C2122708De.LIZ(r0)
            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r0)
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LIZLLL
            r2.putAll(r0)
            java.lang.Object r0 = r7.l1
            X.0cFR r0 = (X.C1008740cFR) r0
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory r0 = r0.a
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider r1 = r0.LJIIL()
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            io.reactivex.Observable r0 = r1.LJIIIZ(r0)
            if (r0 == 0) goto L54
            java.lang.Object r6 = r0.blockingFirst()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r6
        L31:
            java.lang.Object r0 = r7.l1
            X.0cFR r0 = (X.C1008740cFR) r0
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory r0 = r0.a
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider r0 = r0.LJIIL()
            r0.LJIILJJIL(r6)
            if (r6 == 0) goto L79
            java.util.List r0 = r6.getItems()
            if (r0 == 0) goto L79
            java.util.List r0 = r6.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= 0) goto L79
            goto L6c
        L54:
            X.0cFZ r0 = com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi r1 = X.C1008820cFZ.LIZIZ
            java.lang.Object r0 = r7.l0
            X.0cFa r0 = (X.C1008830cFa) r0
            java.lang.String r0 = r0.LIZJ
            io.reactivex.Observable r0 = r1.getCommonApi(r0, r2)
            java.lang.Object r6 = r0.blockingFirst()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r6 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r6
            goto L31
        L6c:
            java.lang.Object r0 = r7.l0     // Catch: java.lang.Throwable -> L86
            X.0cFa r0 = (X.C1008830cFa) r0     // Catch: java.lang.Throwable -> L86
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L86
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r5, r1)     // Catch: java.lang.Throwable -> L86
            goto L98
        L79:
            java.lang.Object r0 = r7.l1
            X.0cFR r0 = (X.C1008740cFR) r0
            r0.getClass()
            X.0hkR<V> r0 = new java.util.concurrent.Callable() { // from class: X.0hkR
                static {
                    /*
                        X.0hkR r0 = new X.0hkR
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0hkR<V>) X.0hkR.a X.0hkR
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220160hkR.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220160hkR.<init>():void");
                }

                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() throws org.json.JSONException {
                    /*
                        r6 = this;
                        org.json.JSONObject r5 = new org.json.JSONObject
                        r5.<init>()
                        java.lang.String r2 = "openudid"
                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: org.json.JSONException -> L38
                        android.content.Context r0 = r0.getApplicationContext()     // Catch: org.json.JSONException -> L38
                        android.content.ContentResolver r1 = r0.getContentResolver()     // Catch: org.json.JSONException -> L38
                        java.lang.String r0 = "android_id"
                        java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(r1, r0)     // Catch: org.json.JSONException -> L38
                        r5.put(r2, r0)     // Catch: org.json.JSONException -> L38
                        java.lang.String r0 = X.C1290670jaA.LIZ     // Catch: org.json.JSONException -> L38
                        boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> L38
                        if (r0 != 0) goto L29
                        java.lang.String r1 = "did"
                        java.lang.String r0 = X.C1290670jaA.LIZ     // Catch: org.json.JSONException -> L38
                        r5.put(r1, r0)     // Catch: org.json.JSONException -> L38
                    L29:
                        java.lang.String r1 = "event"
                        java.lang.String r0 = "feed_banned"
                        r5.put(r1, r0)     // Catch: org.json.JSONException -> L38
                        java.lang.String r1 = "scene"
                        java.lang.String r0 = "feed"
                        r5.put(r1, r0)     // Catch: org.json.JSONException -> L38
                        goto L47
                    L38:
                        r4 = move-exception
                        java.lang.String r3 = "org/json/JSONException"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.xt.new10.dat.LiveSubMultiTabFeedFetchModel$reportDataEmpty$1"
                        java.lang.String r0 = "cal"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    L47:
                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                        android.content.Context r1 = r0.getApplicationContext()
                        java.lang.String r0 = "app_perf"
                        com.ss.android.common.applog.AppLog.recordMiscLog(r1, r0, r5)
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1220160hkR.call():java.lang.Object");
                }
            }
            bolts.Task.callInBackground(r0)
            goto L98
        L86:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.xt.new10.dat.LiveSubMultiTabFeedFetchModel$fetchList$realRequestCallable$1"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r1 = 6
            java.lang.String r0 = "end commit to fetchList log error,should never happen!"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r5, r0)
        L98:
            java.lang.Object r0 = r7.l1
            X.0cFR r0 = (X.C1008740cFR) r0
            java.util.List<X.0cFX<com.ss.android.ugc.aweme.feed.model.FeedItemList, X.0cFa>> r0 = r0.f
            java.lang.Object r4 = r7.l0
            X.0cFa r4 = (X.C1008830cFa) r4
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        La7:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r1 = r3.next()
            int r0 = r2 + 1
            if (r2 >= 0) goto Lb8
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        Lb8:
            X.0cFX r1 = (X.InterfaceC1008800cFX) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r1.LIZ(r6, r4)
            r2 = r0
            goto La7
        Lc2:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS118S0200000_23.call$8(Y.ACallableS118S0200000_23):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS118S0200000_23 r11) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS118S0200000_23.call$1(Y.ACallableS118S0200000_23):java.lang.Object");
    }

    public ACallableS118S0200000_23(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
