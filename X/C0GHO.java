package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GHO {
    public static final int LIZ(AiPortraitModelListResponse aiPortraitModelListResponse) {
        Integer dailyRemainingCreateTimesImpl;
        Intrinsics.checkNotNullParameter(aiPortraitModelListResponse, "<this>");
        AiPortraitUserModelStruct modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl();
        if (modelInfoImpl != null && (dailyRemainingCreateTimesImpl = modelInfoImpl.getDailyRemainingCreateTimesImpl()) != null) {
            return dailyRemainingCreateTimesImpl.intValue();
        }
        return -1;
    }

    public static final List<AiPortraitModelStruct> LIZJ(AiPortraitModelListResponse aiPortraitModelListResponse) {
        Intrinsics.checkNotNullParameter(aiPortraitModelListResponse, "<this>");
        AiPortraitUserModelStruct modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl();
        if (modelInfoImpl != null) {
            return modelInfoImpl.getModelListImpl();
        }
        return null;
    }

    public static final int LIZLLL(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return R.drawable.__res_0x7f08036b;
            }
            if (num.intValue() == 1) {
                return R.drawable.__res_0x7f08036a;
            }
            return R.drawable.__res_0x7f08036c;
        }
        return R.drawable.__res_0x7f08036c;
    }

    public static final int LJFF(AiPortraitModelListResponse aiPortraitModelListResponse) {
        Integer remainingCreateTimesImpl;
        Intrinsics.checkNotNullParameter(aiPortraitModelListResponse, "<this>");
        AiPortraitUserModelStruct modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl();
        if (modelInfoImpl != null && (remainingCreateTimesImpl = modelInfoImpl.getRemainingCreateTimesImpl()) != null) {
            return remainingCreateTimesImpl.intValue();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[PHI: r0
      0x0041: PHI (r0v15 com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) = 
      (r0v5 com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct)
      (r0v29 com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct)
     binds: [B:18:0x003f, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct LIZIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            r4 = 0
            if (r0 == 0) goto L2d
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto L2d
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc4
            java.lang.Object r0 = r2.next()
            r1 = r0
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r1 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r1
            boolean r1 = r1.getIsDefaultImpl()
            if (r1 == 0) goto L16
        L29:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            if (r0 != 0) goto L41
        L2d:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            if (r0 == 0) goto L86
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto L86
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            if (r0 == 0) goto L86
        L41:
            int r1 = r0.getTaskStatusImpl()
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitFailed
            int r0 = r0.getValue()
            if (r1 != r0) goto L86
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            if (r0 == 0) goto Lc2
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto Lc2
            java.util.Iterator r3 = r0.iterator()
        L5d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            int r2 = r0.getTaskStatusImpl()
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitFailed
            int r0 = r0.getValue()
            if (r2 == r0) goto L5d
        L76:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r1 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r1
        L78:
            com.bytedance.keva.Keva r0 = X.C0GJP.LIZ
            if (r1 == 0) goto L80
            java.lang.String r4 = r1.getModeIdImpl()
        L80:
            X.C0GJP.LJI(r4)
            return r1
        L84:
            r1 = r4
            goto L76
        L86:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            if (r0 == 0) goto Lad
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto Lad
            java.util.Iterator r2 = r0.iterator()
        L96:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc0
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            boolean r0 = r0.getIsDefaultImpl()
            if (r0 == 0) goto L96
        La9:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r1 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r1
            if (r1 != 0) goto L78
        Lad:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            if (r0 == 0) goto Lc2
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto Lc2
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r1 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r1
            goto L78
        Lc0:
            r1 = r4
            goto La9
        Lc2:
            r1 = r4
            goto L78
        Lc4:
            r0 = r4
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GHO.LIZIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse):com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095 A[PHI: r3
      0x0095: PHI (r3v6 com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) = 
      (r3v3 com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct)
      (r3v14 com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct)
     binds: [B:36:0x0093, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct LJ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            r4 = 0
            if (r0 == 0) goto L41
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto L41
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le2
            java.lang.Object r3 = r2.next()
            r0 = r3
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            java.lang.String r1 = r0.getModeIdImpl()
            java.lang.String r0 = X.C0GJP.LIZLLL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L16
        L31:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r3 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r3
            if (r3 == 0) goto L41
            int r1 = r3.getTaskStatusImpl()
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitFailed
            int r0 = r0.getValue()
            if (r1 != r0) goto Ld7
        L41:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            if (r0 == 0) goto L68
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto L68
            java.util.Iterator r1 = r0.iterator()
        L51:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Le0
            java.lang.Object r3 = r1.next()
            r0 = r3
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            boolean r0 = r0.getIsDefaultImpl()
            if (r0 == 0) goto L51
        L64:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r3 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r3
            if (r3 != 0) goto L95
        L68:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            if (r0 == 0) goto Lde
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto Lde
            java.util.Iterator r2 = r0.iterator()
        L78:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ldc
            java.lang.Object r3 = r2.next()
            r0 = r3
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            int r1 = r0.getTaskStatusImpl()
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitFailed
            int r0 = r0.getValue()
            if (r1 == r0) goto L78
        L91:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r3 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r3
            if (r3 == 0) goto Lcc
        L95:
            int r1 = r3.getTaskStatusImpl()
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitFailed
            int r0 = r0.getValue()
            if (r1 != r0) goto Lcc
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct r0 = r5.getModelInfoImpl()
            if (r0 == 0) goto Lda
            java.util.List r0 = r0.getModelListImpl()
            if (r0 == 0) goto Lda
            java.util.Iterator r2 = r0.iterator()
        Lb1:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld8
            java.lang.Object r3 = r2.next()
            r0 = r3
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r0
            int r1 = r0.getTaskStatusImpl()
            com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum r0 = com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum.AiPortraitFailed
            int r0 = r0.getValue()
            if (r1 == r0) goto Lb1
        Lca:
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r3 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct) r3
        Lcc:
            com.bytedance.keva.Keva r0 = X.C0GJP.LIZ
            if (r3 == 0) goto Ld4
            java.lang.String r4 = r3.getModeIdImpl()
        Ld4:
            X.C0GJP.LJIIIIZZ(r4)
        Ld7:
            return r3
        Ld8:
            r3 = r4
            goto Lca
        Lda:
            r3 = r4
            goto Lcc
        Ldc:
            r3 = r4
            goto L91
        Lde:
            r3 = r4
            goto Lcc
        Le0:
            r3 = r4
            goto L64
        Le2:
            r3 = r4
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GHO.LJ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse):com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct");
    }
}
