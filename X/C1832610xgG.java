package X;

import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import java.util.HashMap;

/* renamed from: X.0xgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832610xgG {
    public static final HashMap<String, GroupActionCheckResponse> LIZ = new HashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.Integer r10, java.lang.Integer r11, java.lang.String r12, kotlin.jvm.functions.Function2 r13) {
        /*
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            java.lang.String r5 = "base"
            X.0xgL[] r6 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZIZ()
            int r3 = r6.length
            r4 = 0
            r2 = 0
        L10:
            r7 = 0
            if (r2 >= r3) goto L66
            r1 = r6[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L63
            X.087S r0 = r1.LJFF()
            if (r0 == 0) goto L66
        L25:
            java.lang.Long r0 = r0.LIZ()
            if (r0 == 0) goto L8b
            long r5 = r0.longValue()
        L2f:
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r5 = r5 * r0
            if (r12 == 0) goto L60
            java.lang.Long r0 = com.im.infra.utils.IMExtKt.safeToLong(r12)
            if (r0 == 0) goto L60
            long r3 = r0.longValue()
        L3f:
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r3
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L8e
            boolean r0 = X.C1748690vUu.LIZ(r12)
            if (r0 == 0) goto L8e
            java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse> r1 = X.C1832610xgG.LIZ
            boolean r0 = r1.containsKey(r12)
            if (r0 == 0) goto L8e
            java.lang.Object r1 = r1.get(r12)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r13.invoke(r1, r0)
            return
        L60:
            r3 = 0
            goto L3f
        L63:
            int r2 = r2 + 1
            goto L10
        L66:
            X.0xgL[] r3 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZIZ()
            int r2 = r3.length
        L6b:
            if (r4 >= r2) goto L7f
            r1 = r3[r4]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L88
            X.087S r0 = r1.LJFF()
            if (r0 != 0) goto L25
        L7f:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            X.087S r0 = r0.LJFF()
            if (r0 == 0) goto L8b
            goto L25
        L88:
            int r4 = r4 + 1
            goto L6b
        L8b:
            r5 = 600(0x258, double:2.964E-321)
            goto L2f
        L8e:
            kotlin.jvm.internal.ALambdaS892S0100000_8 r1 = new kotlin.jvm.internal.ALambdaS892S0100000_8
            r0 = 194(0xc2, float:2.72E-43)
            r1.<init>(r13, r0)
            java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse> r0 = X.C1832610xgG.LIZ
            r0.clear()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.CoroutineScope r6 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateDataLoader$loadGroupPageData$1 r9 = new com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateDataLoader$loadGroupPageData$1
            r9.<init>(r1, r10, r11, r7)
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1832610xgG.LIZ(java.lang.Integer, java.lang.Integer, java.lang.String, kotlin.jvm.functions.Function2):void");
    }
}
