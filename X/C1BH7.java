package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.exp.C2ChunkNewHeaderExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.FallCardStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1BH7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BH7 {
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Throwable] */
    public static final <T> SsResponse<FeedItemList> LIZ(final Call<C1290650ja8> call, final T t2, final InterfaceC1291400jbL<T> interfaceC1291400jbL) {
        Intrinsics.checkNotNullParameter(call, "<this>");
        final C1231910i3O c1231910i3O = new C1231910i3O();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Task.callInBackground(new Callable() { // from class: X.0jbI
            /* JADX WARN: Type inference failed for: r2v2, types: [X.0jbJ] */
            /* JADX WARN: Type inference failed for: r5v0, types: [T, java.lang.Throwable] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    final SsResponse<C1290650ja8> ssResponseExecute = call.execute();
                    final C1290650ja8 c1290650ja8Body = ssResponseExecute.body();
                    Intrinsics.checkNotNull(c1290650ja8Body);
                    final CountDownLatch countDownLatch2 = countDownLatch;
                    final C1231910i3O c1231910i3O2 = c1231910i3O;
                    final Ref.ObjectRef<SsResponse<FeedItemList>> objectRef3 = objectRef;
                    final Ref.ObjectRef<Throwable> objectRef4 = objectRef2;
                    final InterfaceC1291400jbL<T> interfaceC1291400jbL2 = interfaceC1291400jbL;
                    final T t3 = t2;
                    final ?? r2 = new InterfaceC1291300jbB() { // from class: X.0jbJ
                        @Override // X.InterfaceC1291300jbB
                        public final void LIZ(Map<String, String> extraMap) {
                            Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                            if (countDownLatch2.getCount() > 0) {
                                countDownLatch2.countDown();
                            }
                            C1231910i3O c1231910i3O3 = c1231910i3O2;
                            c1231910i3O3.LJI = extraMap;
                            ThreadUtils.runOnUiThread(new RunnableC1291390jbK(interfaceC1291400jbL2, t3, c1231910i3O3));
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC1291300jbB
                        public final void onFailed(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            if (countDownLatch2.getCount() > 0) {
                                objectRef4.element = e;
                                countDownLatch2.countDown();
                            }
                            C1231910i3O c1231910i3O3 = c1231910i3O2;
                            c1231910i3O3.LJFF = e;
                            ThreadUtils.runOnUiThread(new RunnableC1291390jbK(interfaceC1291400jbL2, t3, c1231910i3O3));
                            CrashlyticsWrapper.logException(e);
                        }

                        /* JADX WARN: Type inference failed for: r0v17, types: [T, com.bytedance.retrofit2.SsResponse] */
                        @Override // X.InterfaceC1291300jbB
                        public final void LIZIZ(FeedItemList chunk) {
                            LogPbBean logPb;
                            Intrinsics.checkNotNullParameter(chunk, "chunk");
                            chunk.setProvider(c1290650ja8Body.LIZ());
                            ArrayList arrayList = null;
                            if (countDownLatch2.getCount() > 0) {
                                C1231910i3O c1231910i3O3 = c1231910i3O2;
                                c1231910i3O3.LIZLLL = chunk;
                                c1231910i3O3.LIZIZ = System.currentTimeMillis();
                                List<Aweme> items = chunk.getItems();
                                if (items != null) {
                                    arrayList = new ArrayList(items);
                                }
                                objectRef3.element = SsResponse.success(chunk, ssResponseExecute.raw());
                                countDownLatch2.countDown();
                                if (arrayList != null) {
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        Aweme aweme = (Aweme) it.next();
                                        aweme.putOtherParams("pre_item_from", chunk.getProvider());
                                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                                        if (iAwemeServiceLJIJI != null) {
                                            iAwemeServiceLJIJI.LLIIIZ(aweme);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            C1231910i3O c1231910i3O4 = c1231910i3O2;
                            c1231910i3O4.LJ = chunk;
                            c1231910i3O4.LIZJ = System.currentTimeMillis();
                            String requestId = chunk.getRequestId();
                            if (requestId == null && ((logPb = chunk.getLogPb()) == null || (requestId = logPb.getImprId()) == null)) {
                                requestId = "";
                            }
                            List<Aweme> items2 = chunk.getItems();
                            if (items2 != null) {
                                for (Aweme aweme2 : items2) {
                                    FallCardStruct fallCardStruct = aweme2.fallCardStruct;
                                    if (fallCardStruct == null || !fallCardStruct.isTidy) {
                                        aweme2.setRequestId(requestId);
                                        IAwemeService iAwemeServiceLJIJI2 = AwemeService.LJIJI();
                                        if (iAwemeServiceLJIJI2 != null) {
                                            iAwemeServiceLJIJI2.LLIIIZ(aweme2);
                                        }
                                    }
                                }
                            }
                            C1972707hK.LIZ.LJII(chunk.getLogPb(), requestId);
                        }
                    };
                    Intrinsics.checkNotNullParameter(c1290650ja8Body, "<this>");
                    c1290650ja8Body.enable();
                    final Ref.IntRef intRef = new Ref.IntRef();
                    c1290650ja8Body.subscribe(new NetXChunkObserver<C1291100jar>() { // from class: X.0jbA
                        @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                        public final void onComplete() {
                            r2.LIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("stream_size", String.valueOf(intRef.element))));
                        }

                        @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                        public final void onDowngrade(NetXChunk netXChunk) {
                            C1291100jar chunk = (C1291100jar) netXChunk;
                            Intrinsics.checkNotNullParameter(chunk, "chunk");
                            onNext(chunk);
                        }

                        @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                        public final void onFailed(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            r2.onFailed(e);
                        }

                        @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                        public final void onNext(C1291100jar chunk) {
                            Intrinsics.checkNotNullParameter(chunk, "chunk");
                            FeedItemList feedItemList = (FeedItemList) chunk.autoConvert(chunk.getDefaultGson(), FeedItemList.class);
                            if (feedItemList != null) {
                                r2.LIZIZ(feedItemList);
                            } else {
                                onFailed(new NullPointerException("chunk is null"));
                            }
                        }

                        @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                        public final NetXChunk createChunk(int i, InputStream stream, String str, Map extra) {
                            Intrinsics.checkNotNullParameter(stream, "stream");
                            Intrinsics.checkNotNullParameter(extra, "extra");
                            intRef.element = stream.available();
                            return new C1291100jar(i, stream, str, extra);
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2.api.C2RecommendApiExtKt$baseExecuteChunk$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    if (countDownLatch.getCount() > 0) {
                        objectRef2.element = th;
                        countDownLatch.countDown();
                    }
                    C1231910i3O c1231910i3O3 = c1231910i3O;
                    c1231910i3O3.LJFF = th;
                    ThreadUtils.runOnUiThread(new RunnableC1291390jbK(interfaceC1291400jbL, t2, c1231910i3O3));
                }
                return Unit.INSTANCE;
            }
        });
        try {
            if (countDownLatch.getCount() > 0 && !countDownLatch.await(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, TimeUnit.MILLISECONDS)) {
                throw new Exception("CountDownLatch await timeout");
            }
        } catch (Throwable 
        /*  JADX ERROR: Method code generation error
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
            	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:369)
            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:332)
            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
            */
        /*
            java.lang.String r0 = "<this>"
            r4 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0i3O r7 = new X.0i3O
            r7.<init>()
            java.util.concurrent.CountDownLatch r5 = new java.util.concurrent.CountDownLatch
            r0 = 1
            r5.<init>(r0)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            X.0jbI r3 = new X.0jbI
            r9 = r11
            r10 = r10
            r3.<init>()
            bolts.Task.callInBackground(r3)
            long r3 = r5.getCount()     // Catch: java.lang.Throwable -> L42
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L5a
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L42
            r0 = 300000(0x493e0, double:1.482197E-318)
            boolean r0 = r5.await(r0, r2)     // Catch: java.lang.Throwable -> L42
            if (r0 != 0) goto L5a
            java.lang.Exception r1 = new java.lang.Exception     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = "CountDownLatch await timeout"
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L42
            throw r1     // Catch: java.lang.Throwable -> L42
        L42:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.c2.api.c2r8"
            java.lang.String r2 = "baseExecuteChunk"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r7.LJFF = r4
            X.0jbK r0 = new X.0jbK
            r0.<init>(r9, r10, r7)
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
            r6.element = r4
        L5a:
            T r0 = r6.element
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 != 0) goto L65
            T r0 = r8.element
            com.bytedance.retrofit2.SsResponse r0 = (com.bytedance.retrofit2.SsResponse) r0
            return r0
        L65:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BH7.LIZ(com.bytedance.retrofit2.Call, java.lang.Object, X.0jbL):com.bytedance.retrofit2.SsResponse");
    }

    public static final Call<FeedItemList> LIZJ(C2RecommendApi c2RecommendApi, C1BH6 requestParams, String eventType) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(c2RecommendApi, "<this>");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Integer numValueOf3 = Integer.valueOf(requestParams.a);
        Long l = requestParams.d;
        Long l2 = requestParams.e;
        Integer num = requestParams.f;
        Integer num2 = requestParams.g;
        String str = requestParams.h;
        Double d = requestParams.i;
        Integer num3 = requestParams.k;
        Lazy<Integer> lazy = requestParams.n;
        if (lazy != null) {
            numValueOf = Integer.valueOf(lazy.getValue().intValue());
        } else {
            numValueOf = requestParams.l;
        }
        Lazy<Integer> lazy2 = requestParams.o;
        if (lazy2 != null) {
            numValueOf2 = Integer.valueOf(lazy2.getValue().intValue());
        } else {
            numValueOf2 = requestParams.f4600m;
        }
        return c2RecommendApi.fetchC2RecommendListPost(numValueOf3, l, l2, num, num2, str, d, num3, numValueOf, numValueOf2, requestParams.p, requestParams.q, requestParams.r, requestParams.s, requestParams.f4601t, requestParams.u, requestParams.v, requestParams.w, requestParams.y, requestParams.z, requestParams.x, requestParams.D, requestParams.E, requestParams.F, requestParams.G, requestParams.A, requestParams.j, requestParams.H, requestParams.I, C921503cA.LIZ(new C921203c7(eventType, requestParams)), requestParams.B, requestParams.C);
    }

    public static final Call<C1290650ja8> LIZIZ(C2RecommendApi c2RecommendApi, C1BH6 requestParams, String eventType) {
        Boolean bool;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(c2RecommendApi, "<this>");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Boolean bool2 = Boolean.TRUE;
        requestParams.N = bool2;
        requestParams.T = bool2;
        Boolean bool3 = null;
        if (((Boolean) C2ChunkNewHeaderExp.LIZ.getValue()).booleanValue()) {
            bool = bool2;
        } else {
            bool = null;
            bool3 = bool2;
        }
        Integer numValueOf3 = Integer.valueOf(requestParams.a);
        Long l = requestParams.d;
        Long l2 = requestParams.e;
        Integer num = requestParams.f;
        Integer num2 = requestParams.g;
        String str = requestParams.h;
        Double d = requestParams.i;
        Integer num3 = requestParams.k;
        Lazy<Integer> lazy = requestParams.n;
        if (lazy != null) {
            numValueOf = Integer.valueOf(lazy.getValue().intValue());
        } else {
            numValueOf = requestParams.l;
        }
        Lazy<Integer> lazy2 = requestParams.o;
        if (lazy2 != null) {
            numValueOf2 = Integer.valueOf(lazy2.getValue().intValue());
        } else {
            numValueOf2 = requestParams.f4600m;
        }
        return c2RecommendApi.fetchC2RecommendListChunk("enable", bool3, bool, numValueOf3, l, l2, num, num2, str, d, num3, numValueOf, numValueOf2, requestParams.p, requestParams.q, requestParams.r, requestParams.s, requestParams.f4601t, requestParams.u, requestParams.v, requestParams.w, requestParams.y, requestParams.z, requestParams.x, requestParams.D, requestParams.E, requestParams.F, requestParams.G, requestParams.A, requestParams.j, requestParams.H, requestParams.I, C921503cA.LIZ(new C921203c7(eventType, requestParams)), requestParams.B, requestParams.C);
    }
}
