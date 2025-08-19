package X;

import android.app.Activity;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$openRecordWithChallenge$1;

/* renamed from: X.0G9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415140G9l {
    public static final C415140G9l LIZ = new C415140G9l();

    public static void LIZ(Activity activity, String str, String str2) {
        CoroutinesUtilsKt.LJIIJJI(new ChallengeRecordUtils$openRecordWithChallenge$1(str, activity, str2, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(android.app.Activity r12, java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            r8 = r12
            r9 = r14
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$performOpenRecordWithChallenge$1
            if (r0 == 0) goto L74
            r4 = r15
            com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$performOpenRecordWithChallenge$1 r4 = (com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$performOpenRecordWithChallenge$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 2
            r1 = 1
            r10 = 0
            if (r0 == 0) goto L2b
            if (r0 == r1) goto L50
            if (r0 != r2) goto L7a
            kotlin.ResultKt.throwOnFailure(r5)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r5)
            if (r8 != 0) goto L33
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            if (r9 != 0) goto L38
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L38:
            r0 = 0
            r7 = r13
            X.0kq0 r6 = com.ss.android.ugc.aweme.challenge.api.ChallengeApiUtils.LIZ(r0, r7, r10, r0)
            com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$performOpenRecordWithChallenge$challengeDetail$1 r5 = new com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$performOpenRecordWithChallenge$challengeDetail$1
            r5.<init>(r6, r7, r8, r9, r10)
            r4.L$0 = r8
            r4.L$1 = r9
            r4.label = r1
            java.lang.Object r5 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LIZJ(r4, r5)
            if (r5 != r3) goto L5b
            return r3
        L50:
            java.lang.Object r9 = r4.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r4.L$0
            android.app.Activity r8 = (android.app.Activity) r8
            kotlin.ResultKt.throwOnFailure(r5)
        L5b:
            com.ss.android.ugc.aweme.challenge.model.ChallengeDetail r5 = (com.ss.android.ugc.aweme.challenge.model.ChallengeDetail) r5
            if (r5 == 0) goto L82
            com.ss.android.ugc.aweme.discover.model.Challenge r1 = r5.getChallenge()
            if (r1 == 0) goto L82
            com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion r0 = com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils.LIZ
            r4.L$0 = r10
            r4.L$1 = r10
            r4.label = r2
            java.lang.Object r0 = r0.LIZJ(r8, r1, r9, r4)
            if (r0 != r3) goto L28
            return r3
        L74:
            com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$performOpenRecordWithChallenge$1 r4 = new com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$performOpenRecordWithChallenge$1
            r4.<init>(r11, r15)
            goto L14
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C415140G9l.LIZIZ(android.app.Activity, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
