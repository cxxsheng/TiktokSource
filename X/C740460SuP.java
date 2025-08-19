package X;

import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740460SuP extends AbstractC429590GmA<InfiniAutoEnhanceInfo> {
    public final Function1<InfiniAutoEnhanceInfo, Object> LIZ;

    @Override // X.AbstractC429590GmA
    public final Function1<InfiniAutoEnhanceInfo, Object> LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C740460SuP(Function1<? super InfiniAutoEnhanceInfo, ? extends Object> impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = impl;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    @Override // X.AbstractC429590GmA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r15) {
        /*
            r14 = this;
            java.lang.String r0 = "draft"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo r8 = new com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo
            r2 = 0
            r11 = 1
            java.lang.String r12 = ""
            com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniHDRLensNightInfo r0 = new com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniHDRLensNightInfo
            java.lang.String r1 = ""
            r3 = r1
            r4 = r2
            r5 = r2
            r6 = r2
            r7 = r2
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9 = r2
            r10 = r2
            r13 = r0
            r8.<init>(r9, r10, r11, r12, r13)
            com.ss.ugc.aweme.AwemeDraftModel r0 = r15.LJJIJ()
            com.ss.ugc.aweme.creative.VideoModel r0 = r0.getVideo()
            if (r0 == 0) goto L43
            boolean r1 = r0.getAutoEnhanceOn()
            r0 = 1
            if (r1 != r0) goto L43
        L2e:
            r8.setOn(r0)
            com.ss.ugc.aweme.AwemeDraftModel r0 = r15.LJJIJ()
            com.ss.ugc.aweme.creative.VideoModel r0 = r0.getVideo()
            if (r0 == 0) goto L3f
            int r2 = r0.getAutoEnhanceType()
        L3f:
            r8.setType(r2)
            return r8
        L43:
            r0 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C740460SuP.LIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):java.lang.Object");
    }
}
