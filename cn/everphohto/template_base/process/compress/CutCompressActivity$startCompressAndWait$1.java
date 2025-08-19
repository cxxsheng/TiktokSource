package cn.everphohto.template_base.process.compress;

import X.C1112560ewt;
import X.C1113830eyw;
import android.content.Intent;
import android.os.SystemClock;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1", f = "CutCompressActivity.kt", i = {0}, l = {146}, m = "invokeSuspend", n = {"startPrepareTime"}, s = {"J$0"})
/* loaded from: classes19.dex */
public final class CutCompressActivity$startCompressAndWait$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CutSource $cutSource;
    public final /* synthetic */ String $cutZipMd5;
    public final /* synthetic */ C1112560ewt $data;
    public long J$0;
    public int label;
    public final /* synthetic */ CutCompressActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutCompressActivity$startCompressAndWait$1(CutSource cutSource, CutCompressActivity cutCompressActivity, String str, C1112560ewt c1112560ewt, Continuation<? super CutCompressActivity$startCompressAndWait$1> continuation) {
        super(2, continuation);
        this.$cutSource = cutSource;
        this.this$0 = cutCompressActivity;
        this.$cutZipMd5 = str;
        this.$data = c1112560ewt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CutCompressActivity$startCompressAndWait$1(this.$cutSource, this.this$0, this.$cutZipMd5, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1$2", f = "CutCompressActivity.kt", i = {0}, l = {167, 169}, m = "invokeSuspend", n = {"startCompressTime"}, s = {"J$0"})
    /* renamed from: cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CutSource $cutSource;
        public final /* synthetic */ C1112560ewt $data;
        public final /* synthetic */ Triple<ArrayList<MediaItem>, ArrayList<TextItem>, NLETemplateModel> $reverseFlagItems;
        public final /* synthetic */ long $startPrepareTime;
        public long J$0;
        public int label;
        public final /* synthetic */ CutCompressActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(C1112560ewt c1112560ewt, CutCompressActivity cutCompressActivity, Triple<? extends ArrayList<MediaItem>, ? extends ArrayList<TextItem>, ? extends NLETemplateModel> triple, long j, CutSource cutSource, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$data = c1112560ewt;
            this.this$0 = cutCompressActivity;
            this.$reverseFlagItems = triple;
            this.$startPrepareTime = j;
            this.$cutSource = cutSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$data, this.this$0, this.$reverseFlagItems, this.$startPrepareTime, this.$cutSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1$2$1", f = "CutCompressActivity.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C1112560ewt $compressResult;
            public final /* synthetic */ CutSource $cutSource;
            public final /* synthetic */ long $startCompressTime;
            public final /* synthetic */ long $startPrepareTime;
            public int label;
            public final /* synthetic */ CutCompressActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C1112560ewt c1112560ewt, CutCompressActivity cutCompressActivity, long j, long j2, CutSource cutSource, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$compressResult = c1112560ewt;
                this.this$0 = cutCompressActivity;
                this.$startCompressTime = j;
                this.$startPrepareTime = j2;
                this.$cutSource = cutSource;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$compressResult, this.this$0, this.$startCompressTime, this.$startPrepareTime, this.$cutSource, continuation);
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
                    if (this.$compressResult != null && this.this$0.f == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("compress finish : cost = ");
                        sb.append(SystemClock.uptimeMillis() - this.$startCompressTime);
                        sb.append("ms");
                        C1113830eyw.LIZLLL("cutui_Compress", StringBuilderCache.release(sb));
                        long jUptimeMillis = SystemClock.uptimeMillis() - this.$startPrepareTime;
                        long j = this.this$0.c;
                        if (jUptimeMillis < j) {
                            this.label = 1;
                            if (DelayKt.delay(j - jUptimeMillis, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (!this.this$0.isFinishing()) {
                            CutCompressActivity cutCompressActivity = this.this$0;
                            Intent intent = new Intent();
                            CutCompressActivity cutCompressActivity2 = this.this$0;
                            CutSource cutSource = this.$cutSource;
                            long j2 = this.$startPrepareTime;
                            intent.putExtra("cut_compress_error", cutCompressActivity2.g);
                            intent.putExtra("cut_compress_code", cutCompressActivity2.f);
                            intent.putExtra("cut_compress_source", cutSource.a);
                            intent.putExtra("cut_compress_time", SystemClock.uptimeMillis() - j2);
                            cutCompressActivity.setResult(0, intent);
                            this.this$0.finish();
                        }
                        return Unit.INSTANCE;
                    }
                }
                C1112560ewt c1112560ewt = this.$compressResult;
                Intent intent2 = new Intent();
                c1112560ewt.LIZ(intent2);
                intent2.putExtra("cut_compress_time", SystemClock.uptimeMillis() - this.$startPrepareTime);
                intent2.putExtra("cut_compress_progress", this.this$0.e);
                intent2.putExtra("cut_template_aspect_ratio", this.this$0.j);
                intent2.putExtra("cut_template_width", this.this$0.k);
                intent2.putExtra("cut_template_height", this.this$0.l);
                CutCompressActivity cutCompressActivity3 = this.this$0;
                if (cutCompressActivity3.i) {
                    cutCompressActivity3.setResult(-1, intent2);
                    cutCompressActivity3.finish();
                } else {
                    cutCompressActivity3.h = intent2;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x00f2 A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r18v1, types: [kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r24v1, types: [com.ss.android.ugc.cut_ui.ItemCrop] */
        /* JADX WARN: Type inference failed for: r25v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r26v1, types: [java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r31) {
            /*
                Method dump skipped, instructions count: 580
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            r8 = r14
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r3 = r13
            int r0 = r3.label
            r5 = 0
            java.lang.String r4 = "cutui_Compress"
            r6 = 1
            if (r0 == 0) goto L59
            if (r0 != r6) goto Lc1
            long r9 = r3.J$0
            kotlin.ResultKt.throwOnFailure(r8)
        L15:
            kotlin.Triple r8 = (kotlin.Triple) r8
        L17:
            if (r8 != 0) goto L8a
            cn.everphohto.template_base.process.compress.CutCompressActivity r0 = r3.this$0
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L56
            cn.everphohto.template_base.process.compress.CutCompressActivity r6 = r3.this$0
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            cn.everphohto.template_base.process.compress.CutCompressActivity r7 = r3.this$0
            com.ss.android.ugc.cut_ui.CutSource r2 = r3.$cutSource
            java.lang.String r1 = r7.g
            java.lang.String r0 = "cut_compress_error"
            r4.putExtra(r0, r1)
            int r1 = r7.f
            java.lang.String r0 = "cut_compress_code"
            r4.putExtra(r0, r1)
            if (r2 == 0) goto L3e
            java.lang.String r5 = r2.a
        L3e:
            java.lang.String r0 = "cut_compress_source"
            r4.putExtra(r0, r5)
            long r1 = android.os.SystemClock.uptimeMillis()
            long r1 = r1 - r9
            java.lang.String r0 = "cut_compress_time"
            r4.putExtra(r0, r1)
            r0 = 0
            r6.setResult(r0, r4)
            cn.everphohto.template_base.process.compress.CutCompressActivity r0 = r3.this$0
            r0.finish()
        L56:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L59:
            kotlin.ResultKt.throwOnFailure(r8)
            long r9 = android.os.SystemClock.uptimeMillis()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "prepare start : source = "
            r1.append(r0)
            com.ss.android.ugc.cut_ui.CutSource r0 = r3.$cutSource
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1113830eyw.LIZLLL(r4, r0)
            com.ss.android.ugc.cut_ui.CutSource r2 = r3.$cutSource
            if (r2 == 0) goto L88
            cn.everphohto.template_base.process.compress.CutCompressActivity r1 = r3.this$0
            java.lang.String r0 = r3.$cutZipMd5
            r3.J$0 = r9
            r3.label = r6
            java.lang.Object r8 = r1.Y3(r2, r0, r3)
            if (r8 != r7) goto L15
            return r7
        L88:
            r8 = r5
            goto L17
        L8a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "prepare finish : cost = "
            r2.<init>(r0)
            long r0 = android.os.SystemClock.uptimeMillis()
            long r0 = r0 - r9
            r2.append(r0)
            java.lang.String r0 = "ms"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            X.C1113830eyw.LIZLLL(r4, r0)
            kotlinx.coroutines.GlobalScope r0 = kotlinx.coroutines.GlobalScope.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            r12 = 0
            cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1$2 r5 = new cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1$2
            X.0ewt r6 = r3.$data
            cn.everphohto.template_base.process.compress.CutCompressActivity r7 = r3.this$0
            com.ss.android.ugc.cut_ui.CutSource r11 = r3.$cutSource
            r5.<init>(r6, r7, r8, r9, r11, r12)
            r4 = 2
            r2 = r12
            r3 = r5
            r5 = r12
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.everphohto.template_base.process.compress.CutCompressActivity$startCompressAndWait$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
