package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722010uns extends C1723870uqs {
    public static final /* synthetic */ int LJIILIIL = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722010uns(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIZILJ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r6, java.lang.String r7) throws org.json.JSONException {
        /*
            r5 = 0
            if (r6 == 0) goto L12
            java.lang.String r1 = r6.getConversationId()
        L7:
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r3 = r0.LJII(r1)
            if (r3 != 0) goto L14
            return r5
        L12:
            r1 = r5
            goto L7
        L14:
            if (r7 == 0) goto L1e
            int r0 = r7.length()     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L1e
            r0 = 0
            goto L1f
        L1e:
            r0 = 1
        L1f:
            if (r0 == 0) goto L22
            goto L28
        L22:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4e
            r2.<init>(r7)     // Catch: java.lang.Exception -> L4e
            goto L2d
        L28:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4e
            r2.<init>()     // Catch: java.lang.Exception -> L4e
        L2d:
            java.lang.String r0 = "conversation_id"
            r2.put(r0, r1)     // Catch: java.lang.Exception -> L4e
            java.lang.String r1 = "chat_type"
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJLIIIJJIZ(r3)     // Catch: java.lang.Exception -> L4e
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L4e
            java.lang.String r1 = "from_uid"
            java.lang.String r0 = X.C0FQE.LIZ()     // Catch: java.lang.Exception -> L4e
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L4e
            java.lang.String r1 = "group_chat_owner_id"
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJJZ(r3)     // Catch: java.lang.Exception -> L4e
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L4e
            goto L5b
        L4e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.inp.pa.cha1.ActionMicroGameChannel"
            java.lang.String r2 = "buildLogParams"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r2 = r5
        L5b:
            if (r2 == 0) goto L61
            java.lang.String r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
        L61:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1722010uns.LJIIZILJ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:5:0x000b, B:9:0x0015, B:11:0x0026, B:12:0x002a, B:14:0x002f, B:17:0x0037), top: B:22:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:5:0x000b, B:9:0x0015, B:11:0x0026, B:12:0x002a, B:14:0x002f, B:17:0x0037), top: B:22:0x000b }] */
    @Override // X.C1723870uqs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILLIIL(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r7, java.util.Map r8) {
        /*
            r6 = this;
            java.lang.String r5 = X.C1723700uqb.LIZ(r7, r8)
            r4 = 0
            r3 = 0
            java.lang.String r2 = "bdp_log"
            if (r5 == 0) goto L13
            r0 = 2
            boolean r1 = kotlin.text.StringsKt.contains$default(r5, r2, r3, r0, r4)     // Catch: java.lang.Exception -> L3b
            r0 = 1
            if (r1 != r0) goto L13
            r3 = 1
        L13:
            if (r3 == 0) goto L2f
            android.net.Uri r1 = X.C18D7.LJ(r5)     // Catch: java.lang.Exception -> L3b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L3b
            java.lang.String r0 = com.bytedance.ies.bullet.service.router.RouterServiceKt.getQueryParameterSafely(r1, r2)     // Catch: java.lang.Exception -> L3b
            java.lang.String r0 = LJIIZILJ(r7, r0)     // Catch: java.lang.Exception -> L3b
            if (r0 == 0) goto L2a
            android.net.Uri r1 = X.C601502Gc.LIZIZ(r1, r2, r0)     // Catch: java.lang.Exception -> L3b
        L2a:
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Exception -> L3b
            return r5
        L2f:
            java.lang.String r0 = LJIIZILJ(r7, r4)     // Catch: java.lang.Exception -> L3b
            if (r0 == 0) goto L60
            if (r5 == 0) goto L60
            com.im.infra.utils.IMExtKt.LIZ(r5, r2, r0)     // Catch: java.lang.Exception -> L3b
            return r5
        L3b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.inp.pa.cha1.ActionMicroGameChannel"
            java.lang.String r2 = "getSchemaInternal"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ERROR
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "buildLogParams error: "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
        L60:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1722010uns.LJIILLIIL(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, java.util.Map):java.lang.String");
    }
}
