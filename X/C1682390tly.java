package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682390tly {
    public static boolean LIZJ(Aweme aweme) {
        if (aweme != null && aweme.getFollowStatus() == 0 && !Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
            C1682400tlz.LIZ.getClass();
            if (C1682400tlz.LJIIJ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x003d, code lost:
    
        r3 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(X.InterfaceC1682360tlv r10, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r11, boolean r12, int r13) {
        /*
            java.lang.String r0 = "awemeList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            X.0tm2 r0 = X.C1682440tm3.LIZ
            int r7 = r0.LJ()
            r6 = 1
            int r7 = r7 - r6
            int r5 = r0.LIZ()
            int r5 = r5 - r6
            int r5 = r5 * r13
            r8 = r11
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            int r4 = r8.size()
            java.util.Iterator r9 = r8.iterator()
            r1 = 0
            r3 = 0
        L20:
            boolean r0 = r9.hasNext()
            r2 = -1
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r9.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            int r0 = r0.getSource()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C1023980ce1.LIZ(r0)
            if (r0 == 0) goto Lf8
            if (r3 != r2) goto L3e
        L3d:
            r3 = r4
        L3e:
            if (r3 != 0) goto L5a
            int r2 = r10.LJI(r11, r4, r12, r7)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 全是历史，insertIndex="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZIZ(r0)
        L59:
            return r2
        L5a:
            java.util.List r1 = r8.subList(r1, r3)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L85
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L85
        L6b:
            int r2 = r10.LJI(r11, r4, r12, r5)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 未读全是未关注熟人，insertIndex="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZIZ(r0)
            return r2
        L85:
            java.util.Iterator r1 = r1.iterator()
        L89:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            boolean r0 = r10.LIZLLL(r0)
            if (r0 != 0) goto L89
            int r1 = X.AnonymousClass0183.LIZ
            r0 = 2
            if (r1 != r0) goto Lda
            if (r3 == r4) goto La3
            r6 = 0
        La3:
            int r2 = r10.LJI(r11, r3, r6, r5)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 策略2&有未读，insertIndex="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "  indexOfHistory = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " insertIndexOfUnread = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " listSize = "
            r1.append(r0)
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZIZ(r0)
            return r2
        Lda:
            if (r3 == r4) goto Lf2
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 策略1&有未读，insertIndex="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZIZ(r0)
            return r3
        Lf2:
            boolean r0 = X.C012J.LIZ
            if (r0 == 0) goto L59
            r2 = 5
            return r2
        Lf8:
            int r3 = r3 + 1
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1682390tly.LIZ(X.0tlv, java.util.List, boolean, int):int");
    }

    public static int LIZIZ(InterfaceC1682360tlv interfaceC1682360tlv, List<? extends Aweme> awemeList, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            if (!interfaceC1682360tlv.LIZLLL((Aweme) ((ArrayList) awemeList).get(i4)) && (i3 = i3 + 1) == i2) {
                return i4 + 1;
            }
        }
        if (z) {
            return -1;
        }
        return i;
    }
}
