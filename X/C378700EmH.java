package X;

import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.storage.model.ReadStrategy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0EmH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378700EmH {
    public static final /* synthetic */ int LIZ = 0;

    public static C378090ElI LIZIZ() {
        C377860Ekv c377860Ekv = new C377860Ekv("follow_count");
        ReadStrategy readStrategy = ReadStrategy.ErrorIfNotSync;
        Intrinsics.checkNotNullParameter(readStrategy, "<set-?>");
        c377860Ekv.LIZIZ = readStrategy;
        return (C378090ElI) C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LJ(new C378290Elc("follow_status", 2), c377860Ekv).commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(java.lang.String r8) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            int r4 = r0.getFriendCount()
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10cQ r0 = r0.abService()
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto Lac
            X.0ElI r7 = LIZIZ()
        L21:
            V r6 = r7.LIZ
            java.lang.Integer r6 = (java.lang.Integer) r6
            boolean r0 = r7.LIZIZ()
            if (r0 == 0) goto La8
            java.lang.String r5 = "local"
            if (r6 == 0) goto Laa
            int r3 = r6.intValue()
        L33:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get key:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", from:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " -> "
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            boolean r0 = r7.LIZIZ()
            if (r0 == 0) goto L90
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = ", local:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.append(r0)
        L6e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = ", remote:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.append(r0)
            java.lang.String r1 = r2.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "mutual_count"
            X.C382740Esn.LIZIZ(r0, r1)
            return r3
        L90:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = ", local error:"
            r1.append(r0)
            java.lang.String r0 = r7.LIZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.append(r0)
            goto L6e
        La8:
            java.lang.String r5 = "remote"
        Laa:
            r3 = r4
            goto L33
        Lac:
            X.0Er7 r1 = X.C381700Er7.LIZIZ
            com.ss.android.ugc.aweme.usercenter.model.ApiTable r0 = com.ss.android.ugc.aweme.usercenter.model.ApiTable.Follow
            X.0Emk r0 = r1.LIZIZ(r0)
            java.lang.Object r3 = r0.get()
            com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse r3 = (com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse) r3
            boolean r0 = r3.isSuccess()
            r1 = 0
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r3.getResult()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lcd
            int r1 = r0.intValue()
        Lcd:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            X.0ElI r7 = X.C377370Ek8.LIZIZ(r0)
            goto L21
        Ld7:
            com.ss.android.ugc.aweme.localize.storage.model.LocalizeException r2 = new com.ss.android.ugc.aweme.localize.storage.model.LocalizeException
            java.lang.Throwable r0 = r3.getThrowable()
            if (r0 == 0) goto Le5
            java.lang.String r1 = r0.getMessage()
            if (r1 != 0) goto Le7
        Le5:
            java.lang.String r1 = ""
        Le7:
            r0 = -1
            r2.<init>(r1, r0)
            X.0ElI r7 = X.C377370Ek8.LIZ(r2)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C378700EmH.LIZ(java.lang.String):int");
    }
}
