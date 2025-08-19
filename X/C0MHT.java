package X;

import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0MHT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHT extends AbstractC570130MHo {
    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.CHECK_PERMISSION;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        if (r0 != null) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[PHI: r2
      0x0042: PHI (r2v4 java.lang.String) = (r2v1 java.lang.String), (r2v6 java.lang.String) binds: [B:33:0x0081, B:18:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096 A[PHI: r2
      0x0096: PHI (r2v2 java.lang.String) = 
      (r2v1 java.lang.String)
      (r2v4 java.lang.String)
      (r2v4 java.lang.String)
      (r2v4 java.lang.String)
      (r2v4 java.lang.String)
     binds: [B:33:0x0081, B:35:0x0084, B:37:0x0088, B:39:0x0090, B:41:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC570130MHo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0MHC r5, java.lang.Object r6) {
        /*
            r4 = this;
            java.lang.String r0 = "flowContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof X.C0MHB
            r2 = 0
            if (r0 == 0) goto L33
            X.0MHB r5 = (X.C0MHB) r5
        Lc:
            com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LIZ
            r3 = 1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LJIIIIZZ(r3)
            if (r0 == 0) goto L35
            X.0MHr r2 = r4.LIZ
            if (r2 == 0) goto L32
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag r0 = com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag.CHECK_PERMISSION
            java.lang.String r0 = r0.getValue()
            r1.append(r0)
            java.lang.String r0 = ", config ActivityInvalid"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZIZ(r4, r0)
        L32:
            return
        L33:
            r5 = r2
            goto Lc
        L35:
            boolean r0 = r6 instanceof java.lang.String
            if (r0 == 0) goto L9f
            r1 = r6
        L3a:
            if (r5 == 0) goto L81
            java.lang.String r0 = r5.LJ
            if (r0 == 0) goto L6b
            java.lang.String r2 = r5.LJ
        L42:
            java.lang.String r0 = r5.LJ
            if (r0 == 0) goto L84
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r2)
        L4e:
            if (r0 != 0) goto La1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag r0 = com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag.CHECK_PERMISSION
            java.lang.String r0 = r0.getValue()
            r1.append(r0)
            java.lang.String r0 = ", no conversation"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            LIZJ(r4, r5, r0)
            return
        L6b:
            if (r5 == 0) goto L81
            java.util.HashMap<java.lang.String, X.0MHe> r0 = r5.LJIIIZ
            if (r0 == 0) goto L81
            java.lang.Object r0 = r0.get(r1)
            X.0MHe r0 = (X.C570030MHe) r0
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = r0.LIZ
            if (r0 == 0) goto L81
            java.lang.String r2 = X.C1841960xvL.LIZIZ(r0)
        L81:
            if (r5 == 0) goto L96
            goto L42
        L84:
            if (r5 == 0) goto L96
            java.util.HashMap<java.lang.String, X.0MHe> r0 = r5.LJIIIZ
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.get(r1)
            X.0MHe r0 = (X.C570030MHe) r0
            if (r0 == 0) goto L96
            com.bytedance.im.core.model.Conversation r0 = r0.LIZLLL
            if (r0 != 0) goto La1
        L96:
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r2)
            goto L4e
        L9f:
            r1 = r2
            goto L3a
        La1:
            boolean r2 = r0.isGroupChat()
            java.lang.String r1 = r0.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LJIIJ(r1, r2, r3, r3)
            if (r0 != 0) goto Lcf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag r0 = com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag.CHECK_PERMISSION
            java.lang.String r0 = r0.getValue()
            r1.append(r0)
            java.lang.String r0 = ", chat unAvailable"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            LIZJ(r4, r5, r0)
        Lce:
            return
        Lcf:
            X.0MHr r0 = r4.LIZ
            if (r0 == 0) goto Lce
            r0.LIZ(r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MHT.LIZIZ(X.0MHC, java.lang.Object):void");
    }

    public static void LIZJ(C0MHT c0mht, C0MHB c0mhb, String str) {
        InterfaceC570150MHq handler;
        Function0<Unit> handler2;
        c0mht.getClass();
        if (c0mhb != null) {
            STAIModelResult sTAIModelResult = c0mhb.LJII;
            if (sTAIModelResult != null && (handler2 = sTAIModelResult.getHandler()) != null) {
                handler2.invoke();
            }
            if (c0mhb != null) {
                STAIModelResult sTAIModelResult2 = c0mhb.LJII;
                if (sTAIModelResult2 != null) {
                    sTAIModelResult2.setHandler(null);
                }
                STShootResult sTShootResult = c0mhb.LJI;
                if (sTShootResult != null && (handler = sTShootResult.getHandler()) != null) {
                    handler.onApiError(new Throwable(str));
                }
                STShootResult sTShootResult2 = c0mhb.LJI;
                if (sTShootResult2 != null) {
                    sTShootResult2.setHandler(null);
                }
                HashMap<String, C570030MHe> map = c0mhb.LJIIIZ;
                if (map != null) {
                    TypeIntrinsics.asMutableMap(map).remove(null);
                }
            }
        }
        InterfaceC570160MHr interfaceC570160MHr = c0mht.LIZ;
        if (interfaceC570160MHr != null) {
            interfaceC570160MHr.LIZIZ(c0mht, str);
        }
    }
}
