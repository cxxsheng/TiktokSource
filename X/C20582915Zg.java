package X;

import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.15Zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20582915Zg {
    public static final C20582915Zg LIZ = new C20582915Zg();
    public static final C20583115Zi LIZIZ = new CommonFakeStore<C20583015Zh>() { // from class: X.15Zi
        public final String LIZIZ = "im_consecutive_chat_fake_server_control";
        public final C20583215Zj LIZJ = new TypeToken<C20583015Zh>() { // from class: X.15Zj
        };

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final String LIZIZ() {
            return this.LIZIZ;
        }

        @Override // com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore
        public final TypeToken<C20583015Zh> LIZJ() {
            return this.LIZJ;
        }
    };

    public static long LIZ(List list) {
        Iterator it = list.iterator();
        long jMax = 0;
        while (it.hasNext()) {
            jMax = Math.max(jMax, C1749990vX0.LIZJ(((C15NO) it.next()).LIZIZ()));
        }
        return jMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r16, X.C20582515Zc r17, java.util.List r18, kotlin.coroutines.Continuation r19) {
        /*
            r15 = this;
            r8 = r16
            r10 = r17
            r3 = r19
            r11 = r18
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$1
            if (r0 == 0) goto Lbc
            r4 = r3
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$1 r4 = (com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbc
            int r2 = r2 - r1
            r4.label = r2
        L1a:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 2
            r2 = 1
            if (r0 == 0) goto L5e
            if (r0 == r2) goto L72
            if (r0 != r5) goto Lc4
            long r12 = r4.J$0
            java.lang.Object r9 = r4.L$3
            X.15Zh r9 = (X.C20583015Zh) r9
            java.lang.Object r11 = r4.L$2
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r10 = r4.L$1
            com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore r10 = (com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore) r10
            java.lang.Object r8 = r4.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L3f:
            kotlin.coroutines.CoroutineContext r0 = r4.getContext()
            kotlinx.coroutines.CoroutineScope r0 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            r14 = 0
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$2 r7 = new com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$2
            r7.<init>(r8, r9, r10, r11, r12, r14)
            r4 = 3
            r1 = r14
            r2 = r14
            r3 = r7
            r5 = r14
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
        L55:
            boolean r0 = r9.LIZIZ()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L5e:
            kotlin.ResultKt.throwOnFailure(r1)
            X.15Zi r0 = X.C20582915Zg.LIZIZ
            r4.L$0 = r8
            r4.L$1 = r10
            r4.L$2 = r11
            r4.label = r2
            java.lang.Object r1 = r0.LIZ(r8, r4)
            if (r1 != r3) goto L81
            return r3
        L72:
            java.lang.Object r11 = r4.L$2
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r10 = r4.L$1
            com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore r10 = (com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore) r10
            java.lang.Object r8 = r4.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L81:
            r9 = r1
            X.15Zh r9 = (X.C20583015Zh) r9
            if (r9 != 0) goto L8d
            X.15Zh r9 = new X.15Zh
            r0 = 0
            r9.<init>(r0, r2)
        L8d:
            long r12 = X.C1737530vCu.LIZJ()
            long r0 = r9.LIZLLL()
            long r6 = r12 - r0
            X.0b3w r0 = com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeParams.LIZ()
            long r1 = r0.LJII()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto L55
            X.15Zi r1 = X.C20582915Zg.LIZIZ
            X.15Zh r0 = X.C20583015Zh.LIZ(r9, r12)
            r4.L$0 = r8
            r4.L$1 = r10
            r4.L$2 = r11
            r4.L$3 = r9
            r4.J$0 = r12
            r4.label = r5
            java.lang.Object r0 = r1.LJFF(r8, r0, r4)
            if (r0 != r3) goto L3f
            return r3
        Lbc:
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$1 r4 = new com.ss.android.ugc.aweme.im.streak.fake.process.FakeValidChecker$serverControlEnabled$1
            r0 = r15
            r4.<init>(r0, r3)
            goto L1a
        Lc4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20582915Zg.LIZIZ(java.lang.String, X.15Zc, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
