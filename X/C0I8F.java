package X;

import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheVideoDurationLimit;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I8F, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8F implements C0I8G {
    public final int LIZ;
    public final Function1<Long, Boolean> LIZIZ;
    public final Function1<Aweme, String> LIZJ;

    public C0I8F() {
        this(null, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0I8F(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, int i) {
        int iIntValue;
        AFLambdaS363S0000000_10 aFLambdaS363S0000000_102;
        if ((i & 1) != 0) {
            iIntValue = ((Number) FeedCacheVideoDurationLimit.LIZ.getValue()).intValue();
        } else {
            iIntValue = 0;
        }
        if ((i & 2) != 0) {
            aFLambdaS363S0000000_102 = AFLambdaS363S0000000_10.get$arr$(34);
        } else {
            aFLambdaS363S0000000_102 = null;
        }
        this(iIntValue, aFLambdaS363S0000000_102, (i & 4) != 0 ? AFLambdaS363S0000000_10.get$arr$(35) : aFLambdaS363S0000000_10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        bolts.Task.callInBackground(new X.CallableC407401bR(-3));
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:18:0x0048, B:20:0x004e, B:21:0x006a, B:23:0x006e, B:30:0x0086), top: B:39:0x0048 }] */
    @Override // X.C0I8G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r2 = r5.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "limit: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "  duration: "
            r1.append(r0)
            r4 = 0
            if (r6 == 0) goto L44
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L44
            int r0 = r0.getDuration()
        L25:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheVideoDurationLimit.LIZ
            r0 = -1
            if (r2 <= r0) goto L46
            if (r6 == 0) goto L9c
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto L48
            int r0 = r0.getDuration()
            if (r0 <= r2) goto L46
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.invoke(r0)
            return
        L44:
            r0 = 0
            goto L25
        L46:
            if (r6 == 0) goto L9c
        L48:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L9c
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String> r0 = r5.LIZJ     // Catch: java.lang.Throwable -> L90
            java.lang.Object r3 = r0.invoke(r6)     // Catch: java.lang.Throwable -> L90
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L90
            kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig.LJIIIZ     // Catch: java.lang.Throwable -> L90
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L90
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L90
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L90
            int r2 = r0 + 1
            X.01bP<V> r0 = X.CallableC407201bP.a     // Catch: java.lang.Throwable -> L90
            bolts.Task.callInBackground(r0)     // Catch: java.lang.Throwable -> L90
            r0 = 0
        L6a:
            int r1 = r0 + 1
            if (r0 >= r2) goto L86
            java.lang.String r0 = r6.getAid()     // Catch: java.lang.Throwable -> L90
            boolean r0 = r5.LIZIZ(r3, r0)     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L79
            goto L7b
        L79:
            r0 = r1
            goto L6a
        L7b:
            X.01bQ<V> r0 = X.CallableC407301bQ.a     // Catch: java.lang.Throwable -> L92
            bolts.Task.callInBackground(r0)     // Catch: java.lang.Throwable -> L92
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.invoke(r0)
            return
        L86:
            X.01bR r1 = new X.01bR     // Catch: java.lang.Throwable -> L90
            r0 = -3
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L90
            bolts.Task.callInBackground(r1)     // Catch: java.lang.Throwable -> L90
            goto L9c
        L90:
            r1 = move-exception
            goto L94
        L92:
            r1 = move-exception
            r4 = 1
        L94:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r7.invoke(r0)
            throw r1
        L9c:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I8F.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r17, java.lang.String r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I8F.LIZIZ(java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0I8F(int i, Function1<? super Long, Boolean> downloadInterceptor, Function1<? super Aweme, String> videoUrlProvider) {
        Intrinsics.checkNotNullParameter(downloadInterceptor, "downloadInterceptor");
        Intrinsics.checkNotNullParameter(videoUrlProvider, "videoUrlProvider");
        this.LIZ = i;
        this.LIZIZ = downloadInterceptor;
        this.LIZJ = videoUrlProvider;
    }
}
