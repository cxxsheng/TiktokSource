package X;

/* renamed from: X.0cWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019560cWt {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        if (r1 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (r6.g.LJJLIIIJJI().getValue() == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        r8.invoke(java.lang.Boolean.FALSE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        if (r1 != null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
    
        r3 = new kotlin.jvm.internal.Ref.BooleanRef();
        r4 = io.reactivex.Observable.create(X.C5702024b.LIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a8, code lost:
    
        if (r5 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.LIZ(r5, com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.Type.LIBRA);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b0, code lost:
    
        if (r0 != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.LIZ(r5, com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.Type.SETTINGS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b8, code lost:
    
        if (r0 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ba, code lost:
    
        r0 = r0.LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00be, code lost:
    
        io.reactivex.Observable.merge(r4.delay(r0, java.util.concurrent.TimeUnit.MILLISECONDS).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()), io.reactivex.Observable.create(new Y.AOSubscribeS771S0100000_23(r6, 2))).subscribe(new X.C020H(r7, r3, r8), new X.C020I<>(r3, r8, r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ef, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f0, code lost:
    
        r0 = com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay.DEFAULT;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r6, final java.lang.String r7, final kotlin.jvm.functions.Function1 r8) {
        /*
            java.lang.String r0 = "ditoViewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r6.A
            java.lang.String r0 = "poi_bundle"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.poi.model.PoiBundle
            r2 = 0
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.poi.model.PoiBundle r1 = (com.ss.android.ugc.aweme.poi.model.PoiBundle) r1
            if (r1 == 0) goto L9b
            java.lang.String r5 = r1.bizCode
        L1d:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r6.A
            java.lang.String r0 = "PoiDetailNewPageParams"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof X.C1913900znN
            if (r0 == 0) goto L99
            X.0znN r1 = (X.C1913900znN) r1
        L2b:
            if (r1 == 0) goto L97
            boolean r1 = r1.LIZ()
        L31:
            if (r7 == 0) goto Lf3
            if (r5 == 0) goto Lf3
            com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment$Type r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.Type.LIBRA
            X.0cWu r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.LIZ(r5, r0)
            if (r0 != 0) goto L46
            com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment$Type r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.Type.SETTINGS
            X.0cWu r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.LIZ(r5, r0)
            if (r0 != 0) goto L46
            r0 = r2
        L46:
            if (r1 == 0) goto L78
            if (r0 == 0) goto Lf3
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto Lf3
            java.util.Iterator r2 = r0.iterator()
        L54:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf3
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r0 == 0) goto L54
            if (r1 == 0) goto Lf3
        L66:
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r6.g
            X.0zqf r0 = r0.LJJLIIIJJI()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L9d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r8.invoke(r0)
            return
        L78:
            if (r0 == 0) goto Lf3
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto Lf3
            java.util.Iterator r2 = r0.iterator()
        L84:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf3
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r0 == 0) goto L84
            if (r1 == 0) goto Lf3
            goto L66
        L97:
            r1 = 0
            goto L31
        L99:
            r1 = r2
            goto L2b
        L9b:
            r5 = r2
            goto L1d
        L9d:
            kotlin.jvm.internal.Ref$BooleanRef r3 = new kotlin.jvm.internal.Ref$BooleanRef
            r3.<init>()
            X.024b<T> r0 = new io.reactivex.ObservableOnSubscribe() { // from class: X.024b
                static {
                    /*
                        X.024b r0 = new X.024b
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.024b<T>) X.024b.LIZ X.024b
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C5702024b.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C5702024b.<init>():void");
                }

                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(io.reactivex.ObservableEmitter<java.lang.String> r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "emitter"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        java.lang.String r0 = "兜底"
                        r2.onNext(r0)
                        r2.onComplete()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C5702024b.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }
            io.reactivex.Observable r4 = io.reactivex.Observable.create(r0)
            if (r5 == 0) goto Lf0
            com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment$Type r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.Type.LIBRA
            X.0cWu r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.LIZ(r5, r0)
            if (r0 != 0) goto Lba
            com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment$Type r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.Type.SETTINGS
            X.0cWu r0 = com.bytedance.locallife.poi.dito.util.PoiViewLazyLoadExperiment.LIZ(r5, r0)
            if (r0 == 0) goto Lf0
        Lba:
            long r0 = r0.LIZJ()
        Lbe:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.Observable r1 = r4.delay(r0, r2)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r2 = r1.observeOn(r0)
            Y.AOSubscribeS771S0100000_23 r1 = new Y.AOSubscribeS771S0100000_23
            r0 = 2
            r1.<init>(r6, r0)
            io.reactivex.Observable r0 = io.reactivex.Observable.create(r1)
            io.reactivex.Observable r2 = io.reactivex.Observable.merge(r2, r0)
            X.020H r1 = new X.020H
            r1.<init>()
            X.020I r0 = new X.020I
            r0.<init>()
            r2.subscribe(r1, r0)
            return
        Lf0:
            r0 = 3000(0xbb8, double:1.482E-320)
            goto Lbe
        Lf3:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r8.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1019560cWt.LIZ(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
