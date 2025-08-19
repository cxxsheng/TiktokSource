package X;

import android.content.Context;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449140nhl implements InterfaceC1521610pae {
    public static final C1449150nhm LIZIZ = new Function3<Context, AbstractBridge, LatchProcessOptions, InterfaceC1521610pae>() { // from class: X.0nhm
        @Override // kotlin.jvm.functions.Function3
        public final InterfaceC1521610pae invoke(Context context, AbstractBridge abstractBridge, LatchProcessOptions latchProcessOptions) {
            Context context2 = context;
            AbstractBridge bridge = abstractBridge;
            LatchProcessOptions options = latchProcessOptions;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(bridge, "bridge");
            Intrinsics.checkNotNullParameter(options, "options");
            return new C1449140nhl(context2, bridge, options);
        }
    };
    public final C1429980nCr LIZ;

    @Override // X.InterfaceC1521610pae
    public final void release() {
        this.LIZ.release();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f A[PHI: r2
      0x009f: PHI (r2v4 java.lang.Boolean) = (r2v2 java.lang.Boolean), (r2v7 java.lang.Boolean) binds: [B:27:0x009c, B:12:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1449140nhl(android.content.Context r14, com.bytedance.ies.web.jsbridge2.AbstractBridge r15, com.bytedance.android.latch.LatchProcessOptions r16) throws org.json.JSONException {
        /*
            r13 = this;
            java.lang.String r0 = "context"
            r8 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "bridgeImpl"
            r9 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "options"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r13.<init>()
            X.0nCr r0 = new X.0nCr
            r0.<init>()
            r13.LIZ = r0
            com.bytedance.android.annie.bridge.JSBridgeManager r6 = new com.bytedance.android.annie.bridge.JSBridgeManager
            r2 = 0
            r6.<init>(r2)
            r0.a = r6
            X.0nhn r3 = new X.0nhn
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.LJFF
            java.lang.String r0 = "enableRegisterXBridge"
            r3.<init>(r1, r0)
            X.0nCr r7 = r13.LIZ
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            r11 = 0
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZ
            java.lang.String r0 = r3.LIZIZ
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            kotlin.reflect.KClass r4 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Class r0 = java.lang.Integer.TYPE
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            java.lang.String r3 = "1"
            if (r0 == 0) goto L6c
            if (r1 == 0) goto L58
            goto L5a
        L58:
            r1 = r2
            goto L62
        L5a:
            int r0 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Exception -> La1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> La1
        L62:
            boolean r0 = r1 instanceof java.lang.Boolean     // Catch: java.lang.Exception -> La1
            if (r0 == 0) goto L67
            r2 = r1
        L67:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> La1
            if (r2 != 0) goto L9f
            goto Lab
        L6c:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L89
            if (r1 == 0) goto Lab
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L83
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto Lab
        L83:
            java.lang.String r0 = "0"
            kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            goto Lab
        L89:
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lab
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L9a
            r2 = r1
        L9a:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 != 0) goto L9f
            goto Lab
        L9f:
            r5 = r2
            goto Lab
        La1:
            r4 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.b.a.ann.ly.se.lat.lat9"
            java.lang.String r0 = "<i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r2, r3)
        Lab:
            boolean r0 = r5.booleanValue()
            if (r0 == 0) goto Lc9
            java.lang.String r12 = "all"
        Lb3:
            r6.LIZIZ(r7, r8, r9, r10, r11, r12)
            java.lang.Class<X.02jb> r1 = X.InterfaceC712802jb.class
            java.lang.String r0 = "host"
            X.02Xl r1 = com.bytedance.android.annie.Annie.LJIIIZ(r1, r0)
            X.02jb r1 = (X.InterfaceC712802jb) r1
            X.0nCr r0 = r13.LIZ
            r1.LJLLI(r0)
            r6.getJSBridge2()
            return
        Lc9:
            java.lang.String r12 = "none"
            goto Lb3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1449140nhl.<init>(android.content.Context, com.bytedance.ies.web.jsbridge2.AbstractBridge, com.bytedance.android.latch.LatchProcessOptions):void");
    }
}
