package X;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.0IRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC470790IRm implements Runnable {
    public static final RunnableC470790IRm a = new RunnableC470790IRm();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C19946012uF.LIZ(new Runnable() { // from class: X.0IRk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (C409260FuT c409260FuTPoll = C470720IRf.LJFF.poll(); c409260FuTPoll != null; c409260FuTPoll = C470720IRf.LJFF.poll()) {
                    final SolariaNearLineRequestBody body = c409260FuTPoll.LIZJ;
                    Intrinsics.checkNotNullParameter(body, "body");
                    C19946012uF.LIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLine$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new AnonymousClass1(body, null), 3, null);
                        }

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLine$1$1", f = "SolariaNearLineRequest.kt", i = {}, l = {MotionEventCompat.AXIS_TILT}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLine$1$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public final /* synthetic */ SolariaNearLineRequestBody $body;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(SolariaNearLineRequestBody solariaNearLineRequestBody, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$body = solariaNearLineRequestBody;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$body, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i != 0) {
                                    if (i == 1) {
                                        ResultKt.throwOnFailure(obj);
                                    } else {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    ResultKt.throwOnFailure(obj);
                                    Flow flowFlowOn = FlowKt.flowOn(FlowKt.flow(new SolariaNearLineRequest$requestNearLineInner$1(this.$body, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                                    final SolariaNearLineRequestBody solariaNearLineRequestBody = this.$body;
                                    FlowCollector flowCollector = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002c: CONSTRUCTOR (r1v2 'flowCollector' kotlinx.coroutines.flow.FlowCollector) = 
                                          (r0v3 'solariaNearLineRequestBody' com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody A[DONT_INLINE])
                                         A[DECLARE_VAR, MD:(com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody):void (m)] (LINE:17039404) call: X.0IaZ.<init>(com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody):void type: CONSTRUCTOR in method: com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLine$1.1.invokeSuspend(java.lang.Object):java.lang.Object, file: classes54.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: X.0IaZ, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 21 more
                                        */
                                    /*
                                        this = this;
                                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                        int r0 = r5.label
                                        r3 = 1
                                        if (r0 == 0) goto L11
                                        if (r0 != r3) goto L38
                                        kotlin.ResultKt.throwOnFailure(r6)
                                    Le:
                                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                        return r0
                                    L11:
                                        kotlin.ResultKt.throwOnFailure(r6)
                                        com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody r2 = r5.$body
                                        com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLineInner$1 r1 = new com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLineInner$1
                                        r0 = 0
                                        r1.<init>(r2, r0)
                                        kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.flow(r1)
                                        kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                                        kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.flowOn(r1, r0)
                                        X.0IaZ r1 = new X.0IaZ
                                        com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody r0 = r5.$body
                                        r1.<init>(r0)
                                        r5.label = r3
                                        java.lang.Object r0 = r2.collect(r1, r5)
                                        if (r0 != r4) goto Le
                                        return r4
                                    L38:
                                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                        r1.<init>(r0)
                                        throw r1
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequest$requestNearLine$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                }
                            }
                        });
                    }
                }
            });
        }
    }
