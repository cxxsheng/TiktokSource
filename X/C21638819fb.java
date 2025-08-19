package X;

/* renamed from: X.19fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21638819fb {
    public InterfaceC21638619fZ LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public C21639019fd LIZLLL;
    public String LJ;

    public final void LIZ(C21639019fd c21639019fd) {
        if (c21639019fd.equals(this.LIZLLL) && this.LIZIZ > 0 && this.LIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
            InterfaceC21638619fZ interfaceC21638619fZ = this.LIZ;
            if (interfaceC21638619fZ != null) {
                interfaceC21638619fZ.LLJJ(String.valueOf(jCurrentTimeMillis));
            }
            this.LIZLLL = null;
            this.LIZIZ = 0L;
            this.LIZJ = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDetailPageEvent(X.C21639019fd r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.LIZIZ
            r3.append(r0)
            r2 = 44
            r3.append(r2)
            java.lang.String r0 = r7.LIZ
            r3.append(r0)
            r1 = 65292(0xff0c, float:9.1494E-41)
            r3.append(r1)
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r0 = r7.LIZLLL
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r7.LIZJ
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r7.LJ
            r3.append(r0)
            r0 = 64
            r3.append(r0)
            X.19fZ r0 = r6.LIZ
            if (r0 == 0) goto Lc2
            int r0 = r0.hashCode()
        L40:
            r3.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "FeedAnchorStayTime"
            X.C21641219fz.LIZIZ(r0, r1)
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r0 = r7.LIZLLL
            int[] r1 = X.C21638919fc.LIZ
            int r0 = r0.ordinal()
            r2 = r1[r0]
            r1 = 1
            if (r2 == r1) goto Lb9
            r0 = 2
            r3 = 0
            if (r2 == r0) goto Lab
            r0 = 3
            if (r2 == r0) goto La8
            r0 = 4
            if (r2 == r0) goto La1
            r0 = 5
            if (r2 != r0) goto Lc5
            X.19fd r2 = r6.LIZLLL
            if (r2 == 0) goto L9f
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r1 = r2.LIZLLL
        L6c:
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r0 = com.ss.android.ugc.aweme.feed.core.event.DetailPageState.OPEN_LIFECYCLE
            if (r1 == r0) goto L78
            if (r2 == 0) goto L74
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r3 = r2.LIZLLL
        L74:
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r0 = com.ss.android.ugc.aweme.feed.core.event.DetailPageState.OPEN_LIFECYCLE_CLICK
            if (r3 != r0) goto L7b
        L78:
            r6.LIZ(r7)
        L7b:
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r1 = r7.LIZLLL
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r0 = com.ss.android.ugc.aweme.feed.core.event.DetailPageState.CLOSE_LIFECYCLE
            if (r1 == r0) goto L85
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r0 = com.ss.android.ugc.aweme.feed.core.event.DetailPageState.CLOSE_EVENT
            if (r1 != r0) goto L8d
        L85:
            X.19fd r0 = r6.LIZLLL
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L9e
        L8d:
            X.19fd r0 = new X.19fd
            java.lang.String r1 = r7.LIZ
            java.lang.String r2 = r7.LIZIZ
            java.lang.String r3 = r7.LIZJ
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r4 = r7.LIZLLL
            java.lang.String r5 = r7.LJ
            r0.<init>(r1, r2, r3, r4, r5)
            r6.LIZLLL = r0
        L9e:
            return
        L9f:
            r1 = r3
            goto L6c
        La1:
            long r0 = java.lang.System.currentTimeMillis()
            r6.LIZIZ = r0
            goto L7b
        La8:
            r6.LIZJ = r1
            goto L7b
        Lab:
            X.19fd r0 = r6.LIZLLL
            if (r0 == 0) goto Lb1
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r3 = r0.LIZLLL
        Lb1:
            com.ss.android.ugc.aweme.feed.core.event.DetailPageState r0 = com.ss.android.ugc.aweme.feed.core.event.DetailPageState.OPEN_EVENT
            if (r3 != r0) goto L7b
            r6.LIZ(r7)
            goto L7b
        Lb9:
            r6.LIZJ = r1
            long r0 = java.lang.System.currentTimeMillis()
            r6.LIZIZ = r0
            goto L7b
        Lc2:
            r0 = 0
            goto L40
        Lc5:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21638819fb.onDetailPageEvent(X.19fd):void");
    }
}
