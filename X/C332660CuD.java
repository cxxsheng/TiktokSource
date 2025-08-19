package X;

import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332660CuD extends AbstractC327660Cm9<C332350Cti> {
    public final AnchorV4VM a;

    public C332660CuD(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C332350Cti> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        C332350Cti.LJ.getClass();
        return CheckParamResult.Companion.normalResult(C332320Ctf.LIZ(map));
    }

    @Override // X.AbstractC327660Cm9, com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ca A[PHI: r25
      0x01ca: PHI (r25v2 int) = (r25v1 int), (r25v16 int) binds: [B:106:0x01c6, B:54:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d0 A[PHI: r21 r25
      0x01d0: PHI (r21v1 java.lang.String) = (r21v0 java.lang.String), (r21v13 java.lang.String) binds: [B:109:0x01cc, B:57:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r25v3 int) = (r25v2 int), (r25v15 int) binds: [B:109:0x01cc, B:57:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d6 A[PHI: r21 r22 r25
      0x01d6: PHI (r21v2 java.lang.String) = (r21v1 java.lang.String), (r21v12 java.lang.String) binds: [B:112:0x01d2, B:60:0x00fa] A[DONT_GENERATE, DONT_INLINE]
      0x01d6: PHI (r22v1 java.lang.Boolean) = (r22v0 java.lang.Boolean), (r22v11 java.lang.Boolean) binds: [B:112:0x01d2, B:60:0x00fa] A[DONT_GENERATE, DONT_INLINE]
      0x01d6: PHI (r25v4 int) = (r25v3 int), (r25v14 int) binds: [B:112:0x01d2, B:60:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01dc A[PHI: r21 r22 r23 r25
      0x01dc: PHI (r21v3 java.lang.String) = (r21v2 java.lang.String), (r21v11 java.lang.String) binds: [B:115:0x01d8, B:63:0x0104] A[DONT_GENERATE, DONT_INLINE]
      0x01dc: PHI (r22v2 java.lang.Boolean) = (r22v1 java.lang.Boolean), (r22v10 java.lang.Boolean) binds: [B:115:0x01d8, B:63:0x0104] A[DONT_GENERATE, DONT_INLINE]
      0x01dc: PHI (r23v1 java.lang.Integer) = (r23v0 java.lang.Integer), (r23v9 java.lang.Integer) binds: [B:115:0x01d8, B:63:0x0104] A[DONT_GENERATE, DONT_INLINE]
      0x01dc: PHI (r25v5 int) = (r25v4 int), (r25v13 int) binds: [B:115:0x01d8, B:63:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e2 A[PHI: r21 r22 r23 r24 r25
      0x01e2: PHI (r21v4 java.lang.String) = (r21v3 java.lang.String), (r21v10 java.lang.String) binds: [B:118:0x01de, B:66:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r22v3 java.lang.Boolean) = (r22v2 java.lang.Boolean), (r22v9 java.lang.Boolean) binds: [B:118:0x01de, B:66:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r23v2 java.lang.Integer) = (r23v1 java.lang.Integer), (r23v8 java.lang.Integer) binds: [B:118:0x01de, B:66:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r24v1 java.util.List<java.lang.String>) = (r24v0 java.util.List<java.lang.String>), (r24v7 java.util.List<java.lang.String>) binds: [B:118:0x01de, B:66:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r25v6 int) = (r25v5 int), (r25v12 int) binds: [B:118:0x01de, B:66:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e8 A[PHI: r21 r22 r23 r24 r25 r27
      0x01e8: PHI (r21v5 java.lang.String) = (r21v4 java.lang.String), (r21v9 java.lang.String) binds: [B:121:0x01e4, B:69:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r22v4 java.lang.Boolean) = (r22v3 java.lang.Boolean), (r22v8 java.lang.Boolean) binds: [B:121:0x01e4, B:69:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r23v3 java.lang.Integer) = (r23v2 java.lang.Integer), (r23v7 java.lang.Integer) binds: [B:121:0x01e4, B:69:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r24v2 java.util.List<java.lang.String>) = (r24v1 java.util.List<java.lang.String>), (r24v6 java.util.List<java.lang.String>) binds: [B:121:0x01e4, B:69:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r25v7 int) = (r25v6 int), (r25v11 int) binds: [B:121:0x01e4, B:69:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r27v2 java.lang.String) = (r27v1 java.lang.String), (r27v6 java.lang.String) binds: [B:121:0x01e4, B:69:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ee A[PHI: r21 r22 r23 r24 r25 r26 r27
      0x01ee: PHI (r21v6 java.lang.String) = (r21v5 java.lang.String), (r21v8 java.lang.String) binds: [B:124:0x01ea, B:72:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r22v5 java.lang.Boolean) = (r22v4 java.lang.Boolean), (r22v7 java.lang.Boolean) binds: [B:124:0x01ea, B:72:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r23v4 java.lang.Integer) = (r23v3 java.lang.Integer), (r23v6 java.lang.Integer) binds: [B:124:0x01ea, B:72:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r24v3 java.util.List<java.lang.String>) = (r24v2 java.util.List<java.lang.String>), (r24v5 java.util.List<java.lang.String>) binds: [B:124:0x01ea, B:72:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r25v8 int) = (r25v7 int), (r25v10 int) binds: [B:124:0x01ea, B:72:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r26v2 java.lang.Integer) = (r26v1 java.lang.Integer), (r26v4 java.lang.Integer) binds: [B:124:0x01ea, B:72:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r27v3 java.lang.String) = (r27v2 java.lang.String), (r27v5 java.lang.String) binds: [B:124:0x01ea, B:72:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0200 A[PHI: r16
      0x0200: PHI (r16v1 boolean) = (r16v0 boolean), (r16v3 boolean), (r16v3 boolean) binds: [B:131:0x01fc, B:27:0x008f, B:35:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0194  */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r38, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r39, java.lang.Object r40, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r41, com.bytedance.android.ecom.arch.slice.action.ExecuteContext r42) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C332660CuD.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.action.ExecuteContext):void");
    }
}
