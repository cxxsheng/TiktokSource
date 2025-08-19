package com.bytedance.android.anniex.detect.detection;

import X.C0LTV;
import X.InterfaceC547680LTf;
import android.graphics.Bitmap;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public final class PartialBlankDetectionStep implements C0LTV {
    public final long LIZ;
    public final Function3<Bitmap, InterfaceC547680LTf, Continuation<? super Unit>, Object> LIZIZ;

    public static List LIZIZ(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i);
                if (jSONArrayOptJSONArray != null) {
                    StringBuilder sb = new StringBuilder();
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        sb.append(jSONArrayOptJSONArray.optInt(i2));
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    arrayList.add(sb.toString());
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartialBlankDetectionStep(long j, Function3<? super Bitmap, ? super InterfaceC547680LTf, ? super Continuation<? super Unit>, ? extends Object> checker) {
        Intrinsics.checkNotNullParameter(checker, "checker");
        this.LIZ = j;
        this.LIZIZ = checker;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    @Override // X.C0LTV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0LTX r14, kotlin.coroutines.Continuation<? super X.C0IUD> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$1
            if (r0 == 0) goto Lab
            r9 = r15
            com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$1 r9 = (com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lab
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r1 = r9.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            java.lang.String r8 = "AnnieXBlankDetect"
            r7 = 0
            r6 = 2
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 == r2) goto L54
            if (r0 != r6) goto Lb2
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            return r1
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r1 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r0 = "开启半白屏检测"
            r1.getClass()
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger.LIZIZ(r8, r0, r7, r7)
            kotlinx.coroutines.CompletableDeferred r3 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r7, r2, r7)
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = r13.LIZ
            com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$duration$1$1 r11 = new com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$duration$1$1
            r11.<init>(r13, r14, r3, r7)
            r9.L$0 = r14
            r9.L$1 = r3
            r9.J$0 = r4
            r9.label = r2
            java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r0, r11, r9)
            if (r1 != r10) goto L61
            return r10
        L54:
            long r4 = r9.J$0
            java.lang.Object r3 = r9.L$1
            kotlinx.coroutines.CompletableDeferred r3 = (kotlinx.coroutines.CompletableDeferred) r3
            java.lang.Object r14 = r9.L$0
            X.0LTX r14 = (X.C0LTX) r14
            kotlin.ResultKt.throwOnFailure(r1)
        L61:
            if (r1 != 0) goto L79
            X.0IUF r12 = new X.0IUF
            com.bytedance.android.anniex.detect.FailureStage r11 = com.bytedance.android.anniex.detect.FailureStage.PartialBlankDetection
            r1 = 1004(0x3ec, float:1.407E-42)
            java.lang.String r0 = "PartialBlankDetection timeout"
            r12.<init>(r1, r0, r11)
            X.0LTc r0 = r14.LIZIZ
            r0.LJIIIZ = r2
            boolean r0 = r3.complete(r12)
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L79:
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r4
            X.0LTc r4 = r14.LIZIZ
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r1)
            r4.LJIIJ = r0
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r5 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "半白屏检测结束，检测耗时为 ："
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r5.getClass()
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger.LIZIZ(r8, r0, r7, r7)
            r9.L$0 = r7
            r9.L$1 = r7
            r9.label = r6
            java.lang.Object r1 = r3.await(r9)
            if (r1 != r10) goto L28
            return r10
        Lab:
            com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$1 r9 = new com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep$execute$1
            r9.<init>(r13, r15)
            goto L12
        Lb2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep.LIZ(X.0LTX, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
