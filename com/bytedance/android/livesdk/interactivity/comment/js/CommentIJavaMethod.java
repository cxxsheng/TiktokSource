package com.bytedance.android.livesdk.interactivity.comment.js;

import com.bytedance.ies.web.jsbridge.IJavaMethod;

/* loaded from: classes27.dex */
public final class CommentIJavaMethod implements IJavaMethod {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void call(com.bytedance.ies.web.jsbridge.JsMsg r18, org.json.JSONObject r19) {
        /*
            r17 = this;
            r0 = r18
            if (r0 == 0) goto Lc2
            r1 = r19
            if (r1 == 0) goto Lc2
            org.json.JSONObject r5 = r0.params
            if (r5 == 0) goto Lc2
            java.lang.String r0 = "sender"
            java.lang.String r2 = r5.optString(r0)
            java.lang.String r0 = "lottery"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Lb6
            com.bytedance.android.livesdk.event.ISendCommentEvent$Sender r8 = com.bytedance.android.livesdk.event.ISendCommentEvent.Sender.Lottery
        L1c:
            java.lang.String r0 = "args"
            org.json.JSONObject r3 = r5.optJSONObject(r0)
            if (r3 == 0) goto L40
            java.util.Iterator r2 = r3.keys()
            java.lang.String r0 = "keys(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            kotlin.sequences.Sequence r2 = kotlin.sequences.SequencesKt.asSequence(r2)
            com.bytedance.android.livesdk.interactivity.comment.js.CommentIJavaMethod$asMap$1 r0 = new com.bytedance.android.livesdk.interactivity.comment.js.CommentIJavaMethod$asMap$1
            r0.<init>()
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r2, r0)
            java.util.Map r9 = kotlin.collections.MapsKt.toMap(r0)
            if (r9 != 0) goto L44
        L40:
            java.util.Map r9 = kotlin.collections.MapsKt.emptyMap()
        L44:
            java.lang.String r0 = "type"
            java.lang.String r4 = r5.optString(r0)
            java.lang.String r0 = "text"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            java.lang.String r3 = "optString(...)"
            java.lang.String r2 = "content"
            if (r0 == 0) goto L9a
            com.bytedance.android.livesdk.event.SendTextEvent r6 = new com.bytedance.android.livesdk.event.SendTextEvent
            java.lang.String r7 = r5.optString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
            r10 = 0
            r13 = 56
            r12 = 0
            r11 = r10
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
        L67:
            com.bytedance.android.livesdk.rxbus.RxBus r4 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            java.lang.Class<com.bytedance.android.livesdk.event.SendCommentResult> r0 = com.bytedance.android.livesdk.event.SendCommentResult.class
            io.reactivex.Observable r3 = r4.LIZIZ(r0)
            kotlin.jvm.internal.ALambdaS906S0100000_22 r2 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 234(0xea, float:3.28E-43)
            r2.<init>(r6, r0)
            X.0r4H r0 = new X.0r4H
            r0.<init>(r2)
            io.reactivex.Observable r0 = r3.filter(r0)
            io.reactivex.Maybe r3 = r0.firstElement()
            kotlin.jvm.internal.ALambdaS903S0100000_19 r2 = new kotlin.jvm.internal.ALambdaS903S0100000_19
            r0 = 48
            r2.<init>(r1, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 306(0x132, float:4.29E-43)
            r1.<init>(r2, r0)
            r3.subscribe(r1)
            r4.LIZ(r6)
            return
        L9a:
            java.lang.String r0 = "barrage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lba
            com.bytedance.android.livesdk.event.SendBarrageEvent r6 = new com.bytedance.android.livesdk.event.SendBarrageEvent
            java.lang.String r11 = r5.optString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r3)
            r12 = 0
            r15 = 0
            r10 = r6
            r13 = r8
            r14 = r9
            r16 = r15
            r10.<init>(r11, r12, r13, r14, r15, r16)
            goto L67
        Lb6:
            com.bytedance.android.livesdk.event.ISendCommentEvent$Sender r8 = com.bytedance.android.livesdk.event.ISendCommentEvent.Sender.Unknown
            goto L1c
        Lba:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "unsupported comment type"
            r1.<init>(r0)
            throw r1
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.js.CommentIJavaMethod.call(com.bytedance.ies.web.jsbridge.JsMsg, org.json.JSONObject):void");
    }
}
