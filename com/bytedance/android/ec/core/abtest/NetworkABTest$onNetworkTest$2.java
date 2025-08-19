package com.bytedance.android.ec.core.abtest;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ec.core.abtest.NetworkABTest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2", f = "NetworkABTest.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10, MotionEventCompat.AXIS_GENERIC_13, 49}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class NetworkABTest$onNetworkTest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public int label;

    public NetworkABTest$onNetworkTest$2(Continuation<? super NetworkABTest$onNetworkTest$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkABTest$onNetworkTest$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2$1", f = "NetworkABTest.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
        public final /* synthetic */ Map<String, String> $getQuery;
        public final /* synthetic */ Map<String, String> $postBody;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Map<String, String> map, Map<String, String> map2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$getQuery = map;
            this.$postBody = map2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$getQuery, this.$postBody, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C00641(this.$getQuery, null), 3, null);
                return BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$postBody, null), 3, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @DebugMetadata(c = "com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2$1$1", f = "NetworkABTest.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Map<String, String> $getQuery;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00641(Map<String, String> map, Continuation<? super C00641> continuation) {
                super(2, continuation);
                this.$getQuery = map;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00641(this.$getQuery, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        NetworkABTest.API api = NetworkABTest.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("https://ecom.snssdk.com");
                        sb.append(NetworkABTest.LIZIZ().LIZLLL());
                        String strRelease = StringBuilderCache.release(sb);
                        Map<String, String> map = this.$getQuery;
                        this.label = 1;
                        if (api.getApi(strRelease, map, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.NetworkABTest$onNetworkTest$2$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return Unit.INSTANCE;
            }
        }

        @DebugMetadata(c = "com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2$1$2", f = "NetworkABTest.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Map<String, String> $postBody;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Map<String, String> map, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$postBody = map;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$postBody, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        NetworkABTest.API api = NetworkABTest.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("https://ecom.snssdk.com");
                        sb.append(NetworkABTest.LIZIZ().LJ());
                        String strRelease = StringBuilderCache.release(sb);
                        Map<String, String> map = this.$postBody;
                        this.label = 1;
                        if (api.postApi(strRelease, map, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.NetworkABTest$onNetworkTest$2$1$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r10
      0x0014: PHI (r10v2 java.lang.Object) = (r10v1 java.lang.Object), (r10v0 java.lang.Object) binds: [B:42:0x00b6, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r4 = 3
            r8 = 2
            r0 = 1
            if (r1 == 0) goto L15
            if (r1 == r0) goto L24
            if (r1 == r8) goto L4a
            if (r1 != r4) goto Lc3
            kotlin.ResultKt.throwOnFailure(r10)
        L14:
            return r10
        L15:
            kotlin.ResultKt.throwOnFailure(r10)
            r9.label = r0
            r0 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r9)
            if (r0 != r5) goto L27
            return r5
        L24:
            kotlin.ResultKt.throwOnFailure(r10)
        L27:
            X.091h r0 = com.bytedance.android.ec.core.abtest.NetworkABTest.LIZIZ()
            java.lang.Long r0 = r0.LIZ()
            r6 = 0
            if (r0 == 0) goto L4d
            long r2 = r0.longValue()
            r0 = 60
            long r2 = r2 - r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 <= 0) goto L4d
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            r9.label = r8
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r9)
            if (r0 != r5) goto L4d
            return r5
        L4a:
            kotlin.ResultKt.throwOnFailure(r10)
        L4d:
            X.091h r0 = com.bytedance.android.ec.core.abtest.NetworkABTest.LIZIZ()
            java.lang.Integer r0 = r0.LIZJ()
            r2 = 0
            if (r0 == 0) goto L77
            int r3 = r0.intValue()
        L5c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
        L61:
            int r0 = r1.length()
            if (r0 >= r3) goto L79
            int r0 = r1.length()
            if (r0 != 0) goto L73
            java.lang.String r0 = "z"
            r1.append(r0)
            goto L61
        L73:
            r1.append(r1)
            goto L61
        L77:
            r3 = 0
            goto L5c
        L79:
            int r0 = r1.length()
            if (r0 != r3) goto Lbb
            java.lang.String r1 = r1.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        L86:
            X.091h r0 = com.bytedance.android.ec.core.abtest.NetworkABTest.LIZIZ()
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb9
            int r0 = r0.intValue()
        L94:
            java.util.Map r3 = com.bytedance.android.ec.core.abtest.NetworkABTest.LIZ(r0, r1)
            X.091h r0 = com.bytedance.android.ec.core.abtest.NetworkABTest.LIZIZ()
            java.lang.Integer r0 = r0.LJFF()
            if (r0 == 0) goto La6
            int r2 = r0.intValue()
        La6:
            java.util.Map r2 = com.bytedance.android.ec.core.abtest.NetworkABTest.LIZ(r2, r1)
            com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2$1 r1 = new com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2$1
            r0 = 0
            r1.<init>(r3, r2, r0)
            r9.label = r4
            java.lang.Object r10 = kotlinx.coroutines.SupervisorKt.supervisorScope(r1, r9)
            if (r10 != r5) goto L14
            return r5
        Lb9:
            r0 = 0
            goto L94
        Lbb:
            java.lang.String r1 = r1.substring(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto L86
        Lc3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.abtest.NetworkABTest$onNetworkTest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
