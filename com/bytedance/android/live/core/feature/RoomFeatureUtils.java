package com.bytedance.android.live.core.feature;

import X.C275980Akz;
import X.C789320Ur1;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes13.dex */
public final class RoomFeatureUtils {
    public static final Lazy LIZ;
    public static final C789320Ur1<String, DynamicDataRespItem> LIZIZ;
    public static Disposable LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(14));
        LIZ = lazy;
        LIZIZ = new C789320Ur1<>(((C275980Akz) lazy.getValue()).LIZ());
    }

    public static Map LIZ(long j) {
        LinkedHashMap linkedHashMap;
        Object next;
        Iterator it = CollectionsKt___CollectionsKt.toList(((ConcurrentHashMap) LIZIZ.LIZJ).values()).iterator();
        while (true) {
            linkedHashMap = null;
            if (it.hasNext()) {
                next = it.next();
                Long roomId = ((DynamicDataRespItem) next).getRoomId();
                if (roomId != null && roomId.longValue() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        DynamicDataRespItem dynamicDataRespItem = (DynamicDataRespItem) next;
        if (dynamicDataRespItem != null) {
            linkedHashMap = new LinkedHashMap();
            Map<String, Object> tone = dynamicDataRespItem.getTone();
            if (tone != null) {
                linkedHashMap.putAll(tone);
            }
            Map<String, Object> cae = dynamicDataRespItem.getCae();
            if (cae != null) {
                linkedHashMap.putAll(cae);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.List r22, final X.C783800Ui7 r23) throws java.lang.NumberFormatException {
        /*
            java.lang.String r0 = "list"
            r6 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto Ld9
            kotlin.Lazy r0 = com.bytedance.android.live.core.feature.RoomFeatureUtils.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0Akz r0 = (X.C275980Akz) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld9
            io.reactivex.disposables.Disposable r1 = com.bytedance.android.live.core.feature.RoomFeatureUtils.LIZJ
            if (r1 == 0) goto L28
            boolean r0 = r1.isDisposed()
            if (r0 != 0) goto L28
            r1.dispose()
        L28:
            java.lang.Class<com.bytedance.android.livesdkapi.api.IUtilsCommonService> r0 = com.bytedance.android.livesdkapi.api.IUtilsCommonService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.api.IUtilsCommonService r0 = (com.bytedance.android.livesdkapi.api.IUtilsCommonService) r0
            if (r0 == 0) goto L38
            java.lang.String r5 = r0.getBDNetWorkRequestTag()
            if (r5 != 0) goto L3a
        L38:
            java.lang.String r5 = ""
        L3a:
            java.lang.Class<com.bytedance.android.livesdkapi.api.IUtilsCommonService> r0 = com.bytedance.android.livesdkapi.api.IUtilsCommonService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.api.IUtilsCommonService r1 = (com.bytedance.android.livesdkapi.api.IUtilsCommonService) r1
            if (r1 == 0) goto Ld6
            java.lang.Class<com.bytedance.android.live.core.feature.RoomFeatureApi> r0 = com.bytedance.android.live.core.feature.RoomFeatureApi.class
            java.lang.Object r4 = r1.liveClientGetService(r0)
            com.bytedance.android.live.core.feature.RoomFeatureApi r4 = (com.bytedance.android.live.core.feature.RoomFeatureApi) r4
            if (r4 == 0) goto Ld6
            com.bytedance.android.live.core.feature.FeatureRequestBody r3 = new com.bytedance.android.live.core.feature.FeatureRequestBody
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r7 = r6.iterator()
            r1 = 0
        L5a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r6 = r7.next()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r6 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r6
            kotlin.Lazy r0 = com.bytedance.android.live.core.feature.RoomFeatureUtils.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0Akz r0 = (X.C275980Akz) r0
            int r0 = r0.LIZLLL()
            if (r1 >= r0) goto L99
            com.bytedance.android.live.core.feature.RoomInfoItem r8 = new com.bytedance.android.live.core.feature.RoomInfoItem
            java.lang.String r0 = r6.getAnchorId()
            if (r0 == 0) goto L96
            long r9 = java.lang.Long.parseLong(r0)
        L80:
            long r11 = r6.getRoomId()
            r13 = 0
            r15 = r13
            r17 = r13
            r19 = r13
            r21 = r13
            r8.<init>(r9, r11, r13, r15, r17, r19, r21)
            r2.add(r8)
            int r1 = r1 + 1
            goto L5a
        L96:
            r9 = 0
            goto L80
        L99:
            r3.<init>(r2)
            io.reactivex.Observable r1 = r4.getRoomFeature(r5, r3)
            if (r1 == 0) goto Ld6
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            if (r1 == 0) goto Ld6
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            if (r4 == 0) goto Ld6
            com.bytedance.android.live.core.feature.RoomFeatureUtils$requestRoomFeature$2 r1 = new com.bytedance.android.live.core.feature.RoomFeatureUtils$requestRoomFeature$2
            r0 = r23
            r1.<init>()
            Y.AConsumerS106S0100000_19 r3 = new Y.AConsumerS106S0100000_19
            r0 = 4
            r3.<init>(r1, r0)
            r0 = 44
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r2 = kotlin.jvm.internal.AFLambdaS377S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r2 = (kotlin.jvm.internal.AFLambdaS377S0000000_19) r2
            Y.AConsumerS106S0100000_19 r1 = new Y.AConsumerS106S0100000_19
            r0 = 4
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            goto Ld7
        Ld6:
            r0 = 0
        Ld7:
            com.bytedance.android.live.core.feature.RoomFeatureUtils.LIZJ = r0
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.feature.RoomFeatureUtils.LIZIZ(java.util.List, X.0Ui7):void");
    }
}
