package X;

import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0twg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689030twg extends C1693620u45 {
    @Override // X.C1693620u45
    public final C1693800u4N dl1() {
        return new C1693800u4N(this) { // from class: X.0u4A
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1693800u4N
            public final C1693980u4f LIZ(XReadableMap xReadableMap) {
                if (xReadableMap == null) {
                    return new C1693950u4c();
                }
                C1693950u4c c1693950u4c = new C1693950u4c();
                c1693950u4c.LIZIZ = xReadableMap.getString("container_id");
                c1693950u4c.LIZLLL = xReadableMap.getString("content_id");
                c1693950u4c.LIZ = xReadableMap.getString("a_id");
                c1693950u4c.LIZJ = xReadableMap.getInt("video_type");
                return c1693950u4c;
            }
        };
    }

    @Override // X.C1693620u45
    public final C1693680u4B el1() {
        return new C1693680u4B(this) { // from class: X.0u4H
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "listener");
            }

            @Override // X.C1693680u4B
            public final C1693640u47 LIZ(XReadableMap xReadableMap) {
                if (xReadableMap == null) {
                    return new C1693890u4W();
                }
                C1693890u4W c1693890u4W = new C1693890u4W();
                c1693890u4W.LIZ = xReadableMap.getInt("status");
                c1693890u4W.LIZIZ = xReadableMap.getString("a_id");
                c1693890u4W.LJIIZILJ = xReadableMap.getString("content_id");
                c1693890u4W.LIZLLL = xReadableMap.getInt("order_type");
                c1693890u4W.LIZJ = xReadableMap.getInt("video_type");
                c1693890u4W.LJ = xReadableMap.getString("container_id");
                XReadableArray array = xReadableMap.getArray("unlock_episodes");
                List arrayList = null;
                if (array != null) {
                    arrayList = array.toList();
                }
                if (!(arrayList instanceof List) || arrayList == null) {
                    arrayList = new ArrayList();
                }
                c1693890u4W.LJFF = arrayList;
                c1693890u4W.LJIILLIIL = xReadableMap.getString("order_id");
                c1693890u4W.LJIJ = xReadableMap;
                return c1693890u4W;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    @Override // X.C1681230tk6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cl1(com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo.LVideoPaymentRefreshVM$queryAweme$1
            if (r0 == 0) goto L76
            r3 = r15
            com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo.LVideoPaymentRefreshVM$queryAweme$1 r3 = (com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo.LVideoPaymentRefreshVM$queryAweme$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L76
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r5 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L43
            if (r0 != r2) goto L7d
            kotlin.ResultKt.throwOnFailure(r5)
        L23:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            if (r5 == 0) goto L7c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.payment.experiment.FeedPaymentLoadDataAvailableExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
            boolean r0 = X.C1693090u3E.LJIIJ(r5)
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            r0.LLIIIZ(r5)
        L42:
            return r5
        L43:
            kotlin.ResultKt.throwOnFailure(r5)
            X.0945 r5 = new X.0945
            if (r13 == 0) goto L72
            java.lang.String r6 = X.C1695730u7U.LJIIZILJ(r13)
            java.lang.String r7 = X.C1695730u7U.LJIJJLI(r13)
            java.lang.String r8 = r13.getAid()
        L56:
            java.lang.String r9 = X.C1695730u7U.LJIIIIZZ(r13)
            java.lang.String r10 = X.C1695730u7U.LJIIIZ(r13)
            r11 = 908(0x38c, float:1.272E-42)
            r5.<init>(r6, r7, r8, r9, r10, r11)
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = r0.get()
            r3.label = r2
            java.lang.Object r5 = r0.LJJIFFI(r5, r3)
            if (r5 != r4) goto L23
            return r4
        L72:
            r6 = r1
            r7 = r1
            r8 = r1
            goto L56
        L76:
            com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo.LVideoPaymentRefreshVM$queryAweme$1 r3 = new com.ss.android.ugc.aweme.payment.feedrefresh.business.lvideo.LVideoPaymentRefreshVM$queryAweme$1
            r3.<init>(r12, r15)
            goto L12
        L7c:
            return r1
        L7d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1689030twg.cl1(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
