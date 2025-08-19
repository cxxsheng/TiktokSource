package com.bytedance.android.livesdk.chatroom.recommenddialog;

import X.C07PZ;
import X.C1713006gX;
import X.C1777406qv;
import X.C1777706qy;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RecommendUserHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static C1777406qv LIZJ(C07PZ c07pz) {
        User user = (User) GsonProtectorUtils.fromJson(C1713006gX.LIZLLL().LIZJ(), c07pz.LIZ, User.class);
        C1777406qv c1777406qv = new C1777406qv();
        c1777406qv.LIZJ = user;
        c1777406qv.LIZLLL = new C1777706qy(c07pz.LIZIZ, c07pz.LIZJ, c07pz.LIZLLL, c07pz.LJ);
        return c1777406qv;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.ArrayList] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final io.reactivex.Observable<java.util.List<X.C1777406qv>> LIZ(X.C2488309iI r6) {
        /*
            java.lang.String r0 = "recommendUserMessage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.element = r0
            boolean r0 = r6.g
            r5 = 0
            if (r0 == 0) goto L97
            java.util.List<X.07PZ> r0 = r6.h
            if (r0 == 0) goto L50
            java.util.Iterator r3 = r0.iterator()
            r2 = r5
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.next()
            X.07PZ r0 = (X.C07PZ) r0
            X.06qv r1 = LIZJ(r0)
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L1f
            if (r2 != 0) goto L41
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            com.bytedance.android.live.base.model.user.User r0 = r1.LIZJ
            java.lang.String r0 = r0.getIdStr()
            r2.<init>(r0)
            goto L1f
        L41:
            java.lang.String r0 = ","
            r2.append(r0)
            com.bytedance.android.live.base.model.user.User r0 = r1.LIZJ
            java.lang.String r0 = r0.getIdStr()
            r2.append(r0)
            goto L1f
        L50:
            r2 = r5
        L51:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "getIdStrFromMessage: "
            r1.<init>(r0)
            if (r2 == 0) goto L5e
            java.lang.String r5 = r2.toString()
        L5e:
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "RecommendUserHelper"
            com.bytedance.common.utility.Logger.i(r0, r1)
            if (r2 == 0) goto L97
            X.06gX r0 = X.C1713006gX.LIZLLL()
            r0.getClass()
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi> r0 = com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi.class
            java.lang.Object r3 = r1.getService(r0)
            com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi r3 = (com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi) r3
            java.lang.String r2 = r2.toString()
            boolean r0 = com.bytedance.android.live.uikit.base.LiveFlavorUtils.isDouyin
            if (r0 == 0) goto L94
            java.lang.String r1 = "aweme_push_recommend_users"
        L89:
            r0 = 0
            io.reactivex.Observable r3 = r3.getLiveRoomId(r2, r1, r0)
            java.lang.String r0 = "getLiveRoomId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            goto La2
        L94:
            java.lang.String r1 = ""
            goto L89
        L97:
            X.07Pa<T> r0 = new io.reactivex.ObservableOnSubscribe() { // from class: X.07Pa
                static {
                    /*
                        X.07Pa r0 = new X.07Pa
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.07Pa<T>) X.07Pa.LIZ X.07Pa
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1898707Pa.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1898707Pa.<init>():void");
                }

                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(io.reactivex.ObservableEmitter<X.C941030aUE<com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData>> r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        X.0aUE r0 = new X.0aUE
                        r0.<init>()
                        r2.onNext(r0)
                        r2.onComplete()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1898707Pa.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }
            io.reactivex.Observable r3 = io.reactivex.Observable.create(r0)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        La2:
            kotlin.jvm.internal.ALambdaS476S0200000_3 r2 = new kotlin.jvm.internal.ALambdaS476S0200000_3
            r0 = 39
            r2.<init>(r6, r4, r0)
            Y.AFunctionS439S0100000_3 r1 = new Y.AFunctionS439S0100000_3
            r0 = 14
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.map(r1)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r0 = r1.observeOn(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.recommenddialog.RecommendUserHelper.LIZ(X.09iI):io.reactivex.Observable");
    }

    @JvmStatic
    public static final C1777406qv LIZIZ(String userId, List itemList) {
        String idStr;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(userId, "userId");
        ArrayList arrayList = new ArrayList();
        for (Object obj : itemList) {
            User user = ((C1777406qv) obj).LIZJ;
            if (user != null) {
                idStr = user.getIdStr();
            } else {
                idStr = null;
            }
            if (Intrinsics.areEqual(idStr, userId)) {
                arrayList.add(obj);
            }
        }
        return (C1777406qv) arrayList.get(0);
    }
}
