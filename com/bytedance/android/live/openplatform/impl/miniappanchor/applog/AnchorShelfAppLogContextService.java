package com.bytedance.android.live.openplatform.impl.miniappanchor.applog;

import X.AbstractC1461890o2K;
import X.AbstractC1465370o7w;
import X.C1461930o2O;
import X.C1461940o2P;
import X.C1462200o2p;
import X.C1469740oEz;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnchorShelfAppLogContextService extends AbstractC1465370o7w {
    public final void reportWhenEndLive() {
        reportShelfAuditResultEndLive();
        reportShelfBindResultEndLive();
        AbstractC1461890o2K.d.getClass();
        ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
        if (shelfInfoLIZIZ != null) {
            tryReportCoexistStatusChanged(shelfInfoLIZIZ, shelfInfoLIZIZ, false);
        }
    }

    private final void reportShelfAuditResultEndLive() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        String strLJIILLIIL;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null) {
            for (ShelfCardInfo shelfCardInfo : list) {
                if (shelfCardInfo.LJJJJ(1) && (strLJIILLIIL = shelfCardInfo.LJIILLIIL()) != null && !StringsKt__StringsKt.isBlank(strLJIILLIIL)) {
                    ((AnchorMiniAppAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniAppAppLogContextService.class)).reportPageShelfAuditResult(shelfCardInfo);
                }
            }
        }
    }

    private final void reportShelfBindResultEndLive() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        String str;
        String schema;
        JSONObject jSONObjectLIZIZ;
        String strOptString;
        ShelfCardInfo shelfCardInfo;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = value.a;
            String str2 = "";
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            JSONObject jSONObject = SchemaInfo.LJIILL;
            List<ShelfCardInfo> list = value.b;
            if (list != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                schema = shelfCardInfo.getSchema();
            } else {
                schema = null;
            }
            SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(schema);
            if (schemaInfoLIZ != null && (jSONObjectLIZIZ = schemaInfoLIZ.LIZIZ()) != null && (strOptString = jSONObjectLIZIZ.optString("enter_position")) != null) {
                str2 = strOptString;
            }
            anchorMiniAppAppLogContextService.reportAnchorExitBindSuccess(str, str2, "end_live", "app");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorShelfAppLogContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reportPageShelfSubmitAudit(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r11) {
        /*
            r10 = this;
            java.lang.String r0 = "shelfInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r0 = r11.b
            if (r0 == 0) goto Lca
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r0.iterator()
        L12:
            boolean r0 = r7.hasNext()
            r4 = 1
            if (r0 == 0) goto L34
            java.lang.Object r6 = r7.next()
            r5 = r6
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r5 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo) r5
            long r3 = r5.getCardId()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L30
            boolean r0 = r5.LJJJJI()
            if (r0 == 0) goto L12
        L30:
            r8.add(r6)
            goto L12
        L34:
            java.util.Iterator r9 = r8.iterator()
        L38:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lca
            java.lang.Object r6 = r9.next()
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r6 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo) r6
            com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext r1 = r10.getOpenPlatformContext()
            java.lang.Class<com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService> r0 = com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService.class
            X.0o7w r3 = r1.LIZIZ(r0)
            com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService r3 = (com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService) r3
            java.lang.String r0 = r6.LJIILLIIL()
            if (r0 == 0) goto Lc8
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto Lc8
            r0 = 0
        L5d:
            java.lang.String r5 = "1"
            java.lang.String r8 = "2"
            java.lang.String r7 = "0"
            if (r0 != 0) goto Lbf
            boolean r0 = r6.LJJJIL(r4)
            if (r0 == 0) goto Lbd
            java.util.List r0 = r6.LJIL()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            if (r0 == 0) goto Lbb
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto Lbb
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
        L83:
            java.lang.String r0 = r6.LJIJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbd
            boolean r0 = r6.LJJIL()
            if (r0 == 0) goto Lc6
        L93:
            r2 = r8
        L94:
            java.lang.String r0 = r6.LJIIZILJ()
            if (r0 == 0) goto La0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto La7
        La0:
            boolean r0 = r6.LJJIZ()
            if (r0 == 0) goto Lb9
            r5 = r8
        La7:
            java.lang.String r1 = r6.LJIILJJIL()
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo r0 = r11.a
            if (r0 == 0) goto Lb3
            java.lang.String r0 = r0.a
            if (r0 != 0) goto Lb5
        Lb3:
            java.lang.String r0 = ""
        Lb5:
            r3.reportPageShelfSubmitAudit(r2, r5, r1, r0)
            goto L38
        Lb9:
            r5 = r7
            goto La7
        Lbb:
            r1 = 0
            goto L83
        Lbd:
            r2 = r5
            goto L94
        Lbf:
            boolean r0 = r6.LJJIL()
            if (r0 == 0) goto Lc6
            goto L93
        Lc6:
            r2 = r7
            goto L94
        Lc8:
            r0 = 1
            goto L5d
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorShelfAppLogContextService.reportPageShelfSubmitAudit(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo):void");
    }

    public final void reportAddShelfPageSuccess(boolean z, ShelfInfo shelfInfo) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        String str3 = "";
        String strLIZJ = "auto";
        if (!z) {
            if (shelfInfo.e == 1) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniAppAppLogContextService.class);
                if (!shelfInfo.q) {
                    strLIZJ = shelfInfo.LIZJ();
                }
                ShelfMicroAppInfo shelfMicroAppInfo = shelfInfo.a;
                if (shelfMicroAppInfo != null && (str2 = shelfMicroAppInfo.a) != null) {
                    str3 = str2;
                }
                anchorMiniAppAppLogContextService.reportAddShelfPageSuccess(strLIZJ, false, str3, "app");
                return;
            }
            return;
        }
        AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniAppAppLogContextService.class);
        if (!shelfInfo.q) {
            strLIZJ = shelfInfo.LIZJ();
        }
        ShelfMicroAppInfo shelfMicroAppInfo2 = shelfInfo.a;
        if (shelfMicroAppInfo2 != null && (str = shelfMicroAppInfo2.a) != null) {
            str3 = str;
        }
        anchorMiniAppAppLogContextService2.reportAddShelfPageSuccess(strLIZJ, true, str3, "app");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tryReportCoexistStatusChanged(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r18, com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r19, boolean r20) {
        /*
            r17 = this;
            r7 = r18
            boolean r0 = X.C1469960oFL.LIZJ(r7)
            r6 = r19
            if (r0 != 0) goto L79
            boolean r0 = X.C1469960oFL.LIZJ(r6)
            if (r0 == 0) goto L79
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
        L12:
            if (r8 == 0) goto L93
            if (r6 != 0) goto L77
            r5 = r7
        L17:
            com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext r1 = r17.getOpenPlatformContext()
            java.lang.Class<com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService> r0 = com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService.class
            X.0o7w r9 = r1.LIZIZ(r0)
            com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService r9 = (com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService) r9
            boolean r10 = r8.booleanValue()
            java.lang.String r15 = ""
            if (r5 == 0) goto L33
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo r0 = r5.a
            if (r0 == 0) goto L33
            java.lang.String r11 = r0.a
            if (r11 != 0) goto L34
        L33:
            r11 = r15
        L34:
            r1 = 1
            if (r5 == 0) goto L73
            boolean r0 = r5.q
            if (r0 != r1) goto L6e
            java.lang.String r12 = "auto"
            if (r5 == 0) goto L74
        L3f:
            long r0 = r5.d
            r3 = 0
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L74
            java.lang.String r14 = "app"
        L49:
            boolean r0 = r8.booleanValue()
            if (r0 != 0) goto L53
            if (r7 != r6) goto L66
            java.lang.String r15 = "end_live"
        L53:
            if (r5 == 0) goto L63
            java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r0 = r5.b
            if (r0 == 0) goto L63
            int r16 = r0.size()
        L5d:
            r13 = r20
            r9.reportCoexistStatusChangedStart(r10, r11, r12, r13, r14, r15, r16)
            return
        L63:
            r16 = 0
            goto L5d
        L66:
            if (r6 != 0) goto L6b
            java.lang.String r15 = "mp_first"
            goto L53
        L6b:
            java.lang.String r15 = "mp_after"
            goto L53
        L6e:
            java.lang.String r12 = r5.LIZJ()
            goto L3f
        L73:
            r12 = r15
        L74:
            java.lang.String r14 = "live_assistant"
            goto L49
        L77:
            r5 = r6
            goto L17
        L79:
            boolean r0 = X.C1469960oFL.LIZJ(r7)
            if (r0 == 0) goto L88
            boolean r0 = X.C1469960oFL.LIZJ(r6)
            if (r0 != 0) goto L88
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            goto L12
        L88:
            boolean r0 = X.C1469960oFL.LIZJ(r7)
            if (r0 == 0) goto L93
            if (r7 != r6) goto L93
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            goto L12
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorShelfAppLogContextService.tryReportCoexistStatusChanged(com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo, com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo, boolean):void");
    }
}
