package com.bytedance.android.livesdk.chatroom.ui.framework.widget.util;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.chatroom.ui.framework.widget.util.BlackFrameDetectionUtil$isBitmapMostlyBlack$1", f = "BlackFrameDetectionUtil.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {170}, m = "invokeSuspend", n = {"$this$runBlocking", "sample", "splitLines", "partWidth", "partHeight", "i", "j"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4"})
/* loaded from: classes45.dex */
public final class BlackFrameDetectionUtil$isBitmapMostlyBlack$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ int $sampleSize;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public int I$4;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlackFrameDetectionUtil$isBitmapMostlyBlack$1(Bitmap bitmap, int i, Continuation<? super BlackFrameDetectionUtil$isBitmapMostlyBlack$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$sampleSize = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BlackFrameDetectionUtil$isBitmapMostlyBlack$1 blackFrameDetectionUtil$isBitmapMostlyBlack$1 = new BlackFrameDetectionUtil$isBitmapMostlyBlack$1(this.$bitmap, this.$sampleSize, continuation);
        blackFrameDetectionUtil$isBitmapMostlyBlack$1.L$0 = obj;
        return blackFrameDetectionUtil$isBitmapMostlyBlack$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[Catch: Exception -> 0x00ab, TRY_ENTER, TryCatch #0 {Exception -> 0x00ab, blocks: (B:23:0x0092, B:24:0x0095, B:26:0x009d, B:28:0x00a3, B:19:0x005d, B:29:0x00a6), top: B:36:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:23:0x0092, B:24:0x0095, B:26:0x009d, B:28:0x00a3, B:19:0x005d, B:29:0x00a6), top: B:36:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3 A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:23:0x0092, B:24:0x0095, B:26:0x009d, B:28:0x00a3, B:19:0x005d, B:29:0x00a6), top: B:36:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6 A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:23:0x0092, B:24:0x0095, B:26:0x009d, B:28:0x00a3, B:19:0x005d, B:29:0x00a6), top: B:36:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005a -> B:18:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008f -> B:24:0x0095). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.framework.widget.util.BlackFrameDetectionUtil$isBitmapMostlyBlack$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
