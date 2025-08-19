package com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui;

import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LiveByteCastUIEventHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(68));

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.ies.sdk.widgets.DataCenter r4, java.lang.String r5) {
        /*
            java.lang.String r3 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            X.06HH r0 = X.C1641006Nx.h
            r0.getClass()
            X.06Nx r0 = X.C06HH.LIZ()
            if (r0 == 0) goto L36
            X.04Zt r0 = r0.Zk1()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L36
        L28:
            java.lang.String r0 = "is_screencasting"
            r2.put(r0, r1)
            r2.put(r3, r5)
            java.lang.String r0 = "castsdk_mobile_screen_cast_intercept"
            LJ(r0, r4, r2)
            return
        L36:
            r1 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper.LIZLLL(com.bytedance.ies.sdk.widgets.DataCenter, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r3 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            X.075P r0 = X.C075P.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L49
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            X.06HH r0 = X.C1641006Nx.h
            r0.getClass()
            X.06Nx r0 = X.C06HH.LIZ()
            if (r0 == 0) goto L4a
            X.04Zt r0 = r0.Zk1()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L4a
        L36:
            java.lang.String r0 = "is_casting"
            r2.put(r0, r1)
            r2.put(r3, r4)
            java.lang.String r0 = "from"
            r2.putOpt(r0, r5)
            java.lang.String r1 = "livesdk_castsdk_mobile_fetch_url_start"
            r0 = 0
            LJ(r1, r0, r2)
        L49:
            return
        L4a:
            r1 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper.LIZJ(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.ies.sdk.widgets.DataCenter r9, org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper.LIZ(com.bytedance.ies.sdk.widgets.DataCenter, org.json.JSONObject):void");
    }

    public static void LJ(String str, DataCenter dataCenter, JSONObject jSONObject) {
        LiveCastSourceUIDepend liveCastSourceUIDepend = LiveByteCastUIManager.LIZLLL;
        if (liveCastSourceUIDepend != null) {
            liveCastSourceUIDepend.appendLogExtra(jSONObject);
        }
        LIZ(dataCenter, jSONObject);
        ILiveCastSourceUIManager iLiveCastSourceUIManager = (ILiveCastSourceUIManager) LIZ.getValue();
        if (iLiveCastSourceUIManager != null) {
            iLiveCastSourceUIManager.sendCastSDKLog(str, jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r4, boolean r5, long r6, int r8, java.lang.String r9, X.C941030aUE r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper.LIZIZ(java.lang.String, boolean, long, int, java.lang.String, X.0aUE, java.lang.String):void");
    }
}
