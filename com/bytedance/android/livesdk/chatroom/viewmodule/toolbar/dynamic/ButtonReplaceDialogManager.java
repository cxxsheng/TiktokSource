package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import X.AbstractC1460180nzZ;
import X.C1888507Lc;
import X.C637580Osr;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ButtonReplaceDialogManager {
    public final DataCenter LIZ;
    public final int LIZIZ;
    public final ArrayList<AbstractC1460180nzZ> LIZJ;
    public NewToolbarDataManager LIZLLL;
    public final String LJ;
    public final Lazy LJFF;

    public static boolean LIZJ(C1888507Lc c1888507Lc) {
        if (C637580Osr.LIZ()) {
            int i = c1888507Lc.LIZ;
            if (i == 6 || i == 9) {
                return true;
            }
            return false;
        }
        return false;
    }

    public ButtonReplaceDialogManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = 0;
        this.LIZJ = new ArrayList<>();
        this.LJ = Constants.ACCEPT_TIME_SEPARATOR_SP;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(39));
        LIZLLL(CollectionsKt__CollectionsKt.arrayListOf(5), new ALambdaS861S0100000_30(this, 672));
        LIZLLL(CollectionsKt__CollectionsKt.arrayListOf(3), AFLambdaS328S0000000_30.get$arr$(383));
        LIZLLL(CollectionsKt__CollectionsKt.arrayListOf(6), AFLambdaS328S0000000_30.get$arr$(384));
    }

    public static boolean LIZ(int i, List list) {
        if (list != null) {
            for (Object obj : list) {
                if (((C1888507Lc) obj).LIZ == i) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL(final List<Integer> target, final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZJ.add(new AbstractC1460180nzZ(target, action) { // from class: X.0nzY
            public final /* synthetic */ Function0<Unit> LIZIZ;

            @Override // X.AbstractC1460180nzZ
            public final void LIZ() {
                this.LIZIZ.invoke();
            }

            {
                this.LIZIZ = action;
                Intrinsics.checkNotNullParameter(target, "list");
                this.LIZ.addAll(target);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(long r19, X.C1888507Lc r21, X.C1888507Lc r22, X.InterfaceC1460300nzl r23) {
        /*
            r18 = this;
            X.04YG r4 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r11 = r18
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r11.LIZ
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r4, r3, r1, r0)
            if (r0 == 0) goto L52
            X.06ep r0 = r0.ul1()
            if (r0 == 0) goto L52
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L52
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L2c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r1.next()
            X.07Lc r0 = (X.C1888507Lc) r0
            int r0 = r0.LIZ
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.add(r0)
            goto L2c
        L42:
            java.lang.String r3 = r11.LJ
            r4 = 0
            r6 = 0
            r9 = 62
            r5 = r4
            r7 = r4
            r8 = r4
            r10 = r4
            java.lang.String r2 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r2 != 0) goto L54
        L52:
            java.lang.String r2 = ""
        L54:
            java.lang.String r5 = ""
            X.06gX r0 = X.C1713006gX.LIZLLL()
            r0.getClass()
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.business.stateservice.api.StateServiceApi> r0 = com.bytedance.android.livesdk.business.stateservice.api.StateServiceApi.class
            java.lang.Object r1 = r1.getService(r0)
            com.bytedance.android.livesdk.business.stateservice.api.StateServiceApi r1 = (com.bytedance.android.livesdk.business.stateservice.api.StateServiceApi) r1
            r13 = r22
            int r0 = r13.LIZ
            java.lang.String r6 = java.lang.String.valueOf(r0)
            r15 = r19
            r1 = r1
            r3 = r15
            io.reactivex.Observable r1 = r1.switchFunction(r2, r3, r5, r6)
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r3 = r1.compose(r0)
            kotlin.jvm.internal.ALambdaS108S0400000_30 r1 = new kotlin.jvm.internal.ALambdaS108S0400000_30
            r9 = 7
            r12 = r21
            r14 = r23
            r4 = r1
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r4.<init>(r5, r6, r7, r8, r9)
            Y.AConsumerS117S0100000_30 r2 = new Y.AConsumerS117S0100000_30
            r0 = 480(0x1e0, float:6.73E-43)
            r2.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS7S0400100_30 r10 = new kotlin.jvm.internal.ALambdaS7S0400100_30
            r17 = 2
            r10.<init>(r11, r12, r13, r14, r15, r17)
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 480(0x1e0, float:6.73E-43)
            r1.<init>(r10, r0)
            r3.subscribe(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ButtonReplaceDialogManager.LIZIZ(long, X.07Lc, X.07Lc, X.0nzl):void");
    }
}
