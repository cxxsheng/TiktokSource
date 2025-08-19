package com.bytedance.android.gamecp.business.gamedetail.component.tab;

import X.C19660511pI;
import X.C19660911pM;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameTabComponent extends GameDetailComponent<C19660511pI> {
    public final C19660911pM LJIIJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameTabComponent(C19660911pM componentFactory) {
        super("tab_navi");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.LJIIJ = componentFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r21, int r22, org.json.JSONObject r23) {
        /*
            r20 = this;
            java.lang.String r9 = "children"
            r14 = 0
            r5 = r23
            if (r5 == 0) goto L9d
            org.json.JSONArray r0 = r5.optJSONArray(r9)
        Lb:
            java.lang.String r8 = "style"
            r4 = 1
            if (r0 == 0) goto La0
            java.util.List r0 = X.C19643411mX.LIZLLL(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r13 = r0.iterator()
        L1f:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r10 = r13.next()
            org.json.JSONObject r10 = (org.json.JSONObject) r10
            java.lang.String r11 = "class"
            java.lang.String r7 = r10.optString(r11)
            if (r7 == 0) goto L1f
            java.lang.String r0 = "id"
            java.lang.String r6 = r10.optString(r0)
            if (r6 == 0) goto L1f
            java.lang.String r0 = "metadata"
            org.json.JSONObject r1 = r10.optJSONObject(r0)
            if (r1 == 0) goto L1f
            java.lang.String r0 = "tab_name"
            java.lang.String r3 = r1.optString(r0)
            if (r3 == 0) goto L1f
            org.json.JSONArray r0 = r10.optJSONArray(r9)
            if (r0 == 0) goto L96
            java.util.List r0 = X.C19643411mX.LIZLLL(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r12 = r0.iterator()
        L5b:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r10 = r12.next()
            r0 = r10
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            org.json.JSONObject r1 = r0.optJSONObject(r8)
            if (r1 == 0) goto L92
            java.lang.String r0 = "float_type"
            java.lang.String r1 = r1.optString(r0)
        L74:
            java.lang.String r0 = "bottom"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5b
        L7c:
            org.json.JSONObject r10 = (org.json.JSONObject) r10
            if (r10 == 0) goto L96
            X.11pJ r1 = new X.11pJ
            java.lang.String r0 = r10.optString(r11)
            r1.<init>(r0, r10, r4)
        L89:
            X.11pK r0 = new X.11pK
            r0.<init>(r6, r3, r7, r1)
            r2.add(r0)
            goto L1f
        L92:
            r1 = r14
            goto L74
        L94:
            r10 = r14
            goto L7c
        L96:
            X.11pJ r1 = new X.11pJ
            r0 = 6
            r1.<init>(r0)
            goto L89
        L9d:
            r0 = r14
            goto Lb
        La0:
            r2 = r14
        La1:
            if (r5 == 0) goto Lb8
            org.json.JSONObject r1 = r5.optJSONObject(r8)
            if (r1 == 0) goto Lb8
            java.lang.String r0 = "hide_tab"
            boolean r1 = r1.optBoolean(r0)
        Laf:
            if (r2 == 0) goto Lba
            boolean r0 = r2.isEmpty()
            if (r0 != r4) goto Lba
            return r14
        Lb8:
            r1 = 0
            goto Laf
        Lba:
            X.11pI r14 = new X.11pI
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r15 = X.C19643411mX.LIZIZ(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r17 = 1
            java.lang.Boolean r19 = java.lang.Boolean.valueOf(r1)
            java.lang.String r16 = "tab_game_detail"
            r18 = r2
            r14.<init>(r15, r16, r17, r18, r19)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.sve_core.PureWidget<X.C19660511pI> LIZ(X.C19664911q0 r5, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r6, androidx.fragment.app.FragmentManager r7, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C19660511pI>, kotlin.Unit> r8) {
        /*
            r4 = this;
            X.11iX r3 = r4.LJII
            boolean r0 = r3 instanceof X.C19626811jr
            if (r0 == 0) goto L29
            X.11jr r3 = (X.C19626811jr) r3
        L8:
            com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget r2 = new com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            if (r3 == 0) goto L27
            boolean r0 = r3.LJII()
            r1 = 1
            if (r0 != r1) goto L27
        L16:
            X.11pM r0 = r4.LJIIJ
            r2.<init>(r5, r3, r1, r0)
            r0 = 129(0x81, float:1.81E-43)
            kotlin.jvm.internal.AFLambdaS397S0000000_39 r0 = kotlin.jvm.internal.AFLambdaS397S0000000_39.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS397S0000000_39 r0 = (kotlin.jvm.internal.AFLambdaS397S0000000_39) r0
            r2.Eh(r0)
            return r2
        L27:
            r1 = 0
            goto L16
        L29:
            r3 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabComponent.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
    }
}
