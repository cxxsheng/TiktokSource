package com.bytedance.android.anniex.lite.task;

import X.C1528010pky;
import X.C1528120pl9;
import X.C1528150plC;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2", f = "AnnieXLynxModelPreloadTask.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {40, MotionEventCompat.AXIS_GENERIC_12, MotionEventCompat.AXIS_GENERIC_14, 49}, m = "invokeSuspend", n = {"loadStateModel", "preTaskModel", "schemaModelUnion", "loadStateModel", "preTaskModel", "schemaModelUnion", "loadStateModel", "preTaskModel"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes26.dex */
public final class AnnieXLynxModelPreloadTask$work$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1528010pky $input;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C1528120pl9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLynxModelPreloadTask$work$2(C1528010pky c1528010pky, C1528120pl9 c1528120pl9, Continuation<? super AnnieXLynxModelPreloadTask$work$2> continuation) {
        super(2, continuation);
        this.$input = c1528010pky;
        this.this$0 = c1528120pl9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnieXLynxModelPreloadTask$work$2(this.$input, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$2", f = "AnnieXLynxModelPreloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<SchemaModelUnion, Boolean, Continuation<? super SchemaModelUnion>, Object> {
        public /* synthetic */ Object L$0;
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        public final Object invoke(SchemaModelUnion schemaModelUnion, boolean z, Continuation<? super SchemaModelUnion> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = schemaModelUnion;
            anonymousClass2.Z$0 = z;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(SchemaModelUnion schemaModelUnion, Boolean bool, Continuation<? super SchemaModelUnion> continuation) {
            return invoke(schemaModelUnion, bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                if (!this.Z$0) {
                    return null;
                }
                return obj2;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* renamed from: com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$3, reason: invalid class name */
    public static final class AnonymousClass3<T> implements FlowCollector {
        public final /* synthetic */ C1528120pl9 a;
        public final /* synthetic */ C1528150plC b;

        public AnonymousClass3(C1528120pl9 c1528120pl9, C1528150plC c1528150plC) {
            this.a = c1528120pl9;
            this.b = c1528150plC;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(com.bytedance.ies.bullet.service.schema.SchemaModelUnion r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$3$emit$1
                if (r0 == 0) goto L92
                r4 = r13
                com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$3$emit$1 r4 = (com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$3$emit$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L92
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r7 = 2
                r6 = 1
                if (r0 == 0) goto L28
                if (r0 == r6) goto La1
                if (r0 != r7) goto L99
                kotlin.ResultKt.throwOnFailure(r1)
            L25:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L28:
                kotlin.ResultKt.throwOnFailure(r1)
                if (r12 == 0) goto L25
                X.0pl9 r10 = r11.a
                X.0plC r5 = r11.b
                com.bytedance.ies.bullet.service.schema.ISchemaData r0 = r12.LIZ
                java.util.Map r1 = r0.getQueryItems()
                java.lang.String r0 = "url"
                java.lang.Object r0 = r1.get(r0)
                java.lang.String r0 = (java.lang.String) r0
                if (r0 == 0) goto L47
                android.net.Uri r9 = android.net.Uri.parse(r0)
                if (r9 != 0) goto L49
            L47:
                android.net.Uri r9 = android.net.Uri.EMPTY
            L49:
                X.0pkQ r8 = X.C1527670pkQ.LIZ
                X.0pkv r0 = r10.LIZ
                java.lang.String r2 = r0.LIZIZ
                java.lang.String r0 = "schema"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
                X.0pkv r0 = r10.LIZ
                java.lang.String r1 = r0.LIZJ
                com.lynx.tasm.TemplateData r0 = r0.LJ
                r8.getClass()
                com.bytedance.android.anniex.model.AnnieXLynxModel r2 = X.C1527670pkQ.LIZIZ(r9, r0, r2, r1)
                java.lang.String r0 = "flow_page_cache_param"
                java.lang.String r0 = com.bytedance.ies.bullet.service.router.RouterServiceKt.getQueryParameterSafely(r9, r0)
                if (r0 == 0) goto L7f
                boolean r0 = com.bytedance.ies.bullet.service.base.IConditionCallKt.enableWebcastLitePageGlobalPropsFix()
                if (r0 == 0) goto L7f
                kotlinx.coroutines.flow.SharedFlow<java.util.Map<java.lang.String, java.lang.Object>> r1 = r5.LJIIIIZZ
                X.0plA r0 = new X.0plA
                r0.<init>()
                r4.label = r6
                java.lang.Object r0 = r1.collect(r0, r4)
                if (r0 != r3) goto La4
                return r3
            L7f:
                r4.label = r7
                kotlinx.coroutines.flow.MutableStateFlow<com.bytedance.android.anniex.model.AnnieXLynxModel> r0 = r5.LIZLLL
                java.lang.Object r1 = r0.emit(r2, r4)
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r1 == r0) goto L8f
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
            L8f:
                if (r1 != r3) goto L25
                return r3
            L92:
                com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$3$emit$1 r4 = new com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2$3$emit$1
                r4.<init>(r11, r13)
                goto L12
            L99:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            La1:
                kotlin.ResultKt.throwOnFailure(r1)
            La4:
                kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.task.AnnieXLynxModelPreloadTask$work$2.AnonymousClass3.emit(com.bytedance.ies.bullet.service.schema.SchemaModelUnion, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
