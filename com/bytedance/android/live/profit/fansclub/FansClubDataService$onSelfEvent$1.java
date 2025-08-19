package com.bytedance.android.live.profit.fansclub;

import X.AbstractC1635750sYk;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public /* synthetic */ class FansClubDataService$onSelfEvent$1 extends FunctionReferenceImpl implements Function1<AbstractC1635750sYk, Boolean> {
    public FansClubDataService$onSelfEvent$1(Object obj) {
        super(1, obj, FansClubDataService.class, "filterOthersEvent", "filterOthersEvent(Lcom/bytedance/android/live/profit/fansclub/FansClubEvent;)Z", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean invoke(X.AbstractC1635750sYk r8) {
        /*
            r7 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r5 = r7.receiver
            com.bytedance.android.live.profit.fansclub.FansClubDataService r5 = (com.bytedance.android.live.profit.fansclub.FansClubDataService) r5
            r5.getClass()
            boolean r0 = r8 instanceof X.C1635520sYN
            r6 = 0
            if (r0 == 0) goto L3b
            X.0sYN r8 = (X.C1635520sYN) r8
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r8.LIZ
            java.lang.String r0 = r0.getIdString()
            int r0 = r0.length()
            if (r0 <= 0) goto L36
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r8.LIZ
            java.lang.String r1 = r0.getIdString()
            X.0sjM r0 = r5.a
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            java.lang.String r0 = r0.getIdString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L36
        L35:
            r6 = 1
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L3b:
            boolean r0 = r8 instanceof X.C1635510sYM
            if (r0 == 0) goto L35
            X.0sYM r8 = (X.C1635510sYM) r8
            com.bytedance.android.livesdk.message.model.IEcomFansClubMessage$IUserInfo r0 = r8.LIZ
            if (r0 == 0) goto L50
            long r3 = r0.getUserId()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L50
            goto L36
        L50:
            com.bytedance.android.livesdk.message.model.IEcomFansClubMessage$IUserInfo r0 = r8.LIZ
            if (r0 == 0) goto L71
            long r0 = r0.getUserId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r0.toString()
        L60:
            X.0sjM r0 = r5.a
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            java.lang.String r0 = r0.getIdString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L36
            goto L35
        L71:
            r1 = 0
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.fansclub.FansClubDataService$onSelfEvent$1.invoke(X.0sYk):java.lang.Boolean");
    }
}
