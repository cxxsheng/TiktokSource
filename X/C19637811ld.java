package X;

import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19637811ld extends WidgetEffect {
    public final C19660911pM d;
    public C19619511ig e;

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc A[PHI: r4
      0x00bc: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:15:0x0039, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC19675411rh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC19618211iT r15) throws org.json.JSONException {
        /*
            r14 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r0 = r15 instanceof X.C0QSS
            if (r0 == 0) goto Lb8
            X.11ig r0 = r14.e
            if (r0 != 0) goto L17
            X.11l3 r0 = X.C19634211l3.LIZIZ
            X.11iX r0 = r14.useConstant(r0)
            X.11ig r0 = (X.C19619511ig) r0
            r14.e = r0
        L17:
            X.0QSS r15 = (X.C0QSS) r15
            int r7 = r15.LIZIZ
            X.11pM r0 = r14.d
            java.lang.String r1 = r15.LIZ
            java.util.Map<java.lang.String, com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent<? extends com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps>> r0 = r0.LIZLLL
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent r0 = (com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent) r0
            r3 = 0
            if (r0 == 0) goto Lc6
            java.lang.String r5 = r0.LIZ
        L2e:
            X.11ig r0 = r14.e
            java.lang.String r8 = ""
            if (r0 == 0) goto L38
            java.lang.String r4 = r0.LIZ
            if (r4 != 0) goto Lbc
        L38:
            r4 = r8
            if (r0 != 0) goto Lbc
            r2 = r3
        L3c:
            r6 = 1
            if (r7 == 0) goto Lb9
            if (r7 != r6) goto L43
            java.lang.String r8 = "game_detail_block_exposure"
        L43:
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLiveService r0 = r0.getLiveService()
            com.bytedance.android.gamecp.host_api.model.Room r0 = r0.LIZJ()
            if (r0 == 0) goto L79
            java.lang.Long r0 = r0.getRoomId()
            if (r0 == 0) goto L79
            java.lang.String r1 = r0.toString()
            if (r1 == 0) goto L79
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L79
            java.lang.String r0 = "room_id"
            X.C1232870i4w.LIZIZ(r13, r0, r1)
        L79:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostUserService r0 = r0.getUserService()
            X.11mL r0 = r0.user()
            if (r0 == 0) goto L99
            java.lang.String r1 = r0.getCurrentUserId()
            if (r1 == 0) goto L99
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r6 = r6 ^ r0
            if (r6 == 0) goto L99
            java.lang.String r0 = "user_id"
            X.C1232870i4w.LIZIZ(r13, r0, r1)
        L99:
            if (r5 == 0) goto La0
            java.lang.String r0 = "id"
            X.C1232870i4w.LIZIZ(r13, r0, r5)
        La0:
            java.lang.String r0 = "game_id"
            X.C1232870i4w.LIZIZ(r13, r0, r4)
            if (r3 == 0) goto Lac
            java.lang.String r0 = "video_id"
            X.C1232870i4w.LIZIZ(r13, r0, r3)
        Lac:
            java.lang.String r0 = "promoter_id"
            X.C1232870i4w.LIZIZ(r13, r0, r2)
            com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor$EventModule r9 = com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor.EventModule.GAME_PROMOTE
            com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor$EventType r10 = com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor.EventType.BUSSINESS_API_CALL
            com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor.LIZIZ(r8, r9, r10, r11, r12, r13)
        Lb8:
            return
        Lb9:
            java.lang.String r8 = "game_detail_block_click"
            goto L43
        Lbc:
            java.lang.String r3 = r0.LJIIL
            java.lang.String r2 = r0.LJIIJJI
            if (r2 != 0) goto L3c
            java.lang.String r2 = r0.LIZLLL
            goto L3c
        Lc6:
            r5 = r3
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19637811ld.LIZ(X.11iT):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19637811ld(C19660911pM componentFactory, Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = componentFactory;
    }
}
