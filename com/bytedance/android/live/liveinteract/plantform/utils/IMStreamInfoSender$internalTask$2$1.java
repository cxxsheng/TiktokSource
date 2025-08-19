package com.bytedance.android.live.liveinteract.plantform.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class IMStreamInfoSender$internalTask$2$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public IMStreamInfoSender$internalTask$2$1(Object obj) {
        super(1, obj, IMStreamInfoSender.class, "consumeInfo", "consumeInfo(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6 A[PHI: r0
      0x00c6: PHI (r0v8 java.lang.Long) = (r0v7 java.lang.Long), (r0v14 java.lang.Long) binds: [B:27:0x0073, B:34:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(long r13) {
        /*
            r12 = this;
            java.lang.Object r3 = r12.receiver
            com.bytedance.android.live.liveinteract.plantform.utils.IMStreamInfoSender r3 = (com.bytedance.android.live.liveinteract.plantform.utils.IMStreamInfoSender) r3
            java.util.LinkedList<com.bytedance.android.livesdk.chatroom.model.SyncStreamInfo> r4 = r3.LIZ
            monitor-enter(r4)
            java.util.LinkedList<com.bytedance.android.livesdk.chatroom.model.SyncStreamInfo> r0 = r3.LIZ     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L11
            goto Lcb
        L11:
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lcd
            r11.<init>()     // Catch: java.lang.Throwable -> Lcd
            int r2 = r3.LIZIZ     // Catch: java.lang.Throwable -> Lcd
        L18:
            java.util.LinkedList<com.bytedance.android.livesdk.chatroom.model.SyncStreamInfo> r0 = r3.LIZ     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lcd
            r0 = r0 ^ 1
            if (r0 == 0) goto L3e
            java.util.LinkedList<com.bytedance.android.livesdk.chatroom.model.SyncStreamInfo> r0 = r3.LIZ     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r1 = r0.peek()     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.android.livesdk.chatroom.model.SyncStreamInfo r1 = (com.bytedance.android.livesdk.chatroom.model.SyncStreamInfo) r1     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r1.getInfo()     // Catch: java.lang.Throwable -> Lcd
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Lcd
            int r2 = r2 - r0
            if (r2 <= 0) goto L3e
            r11.add(r1)     // Catch: java.lang.Throwable -> Lcd
            java.util.LinkedList<com.bytedance.android.livesdk.chatroom.model.SyncStreamInfo> r0 = r3.LIZ     // Catch: java.lang.Throwable -> Lcd
            r0.pollFirst()     // Catch: java.lang.Throwable -> Lcd
            goto L18
        L3e:
            monitor-exit(r4)
            int r0 = r11.size()
            if (r0 <= 0) goto Lcc
            com.bytedance.android.live.liveinteract.plantform.api.LinkApis r2 = r3.LJ
            r4 = 0
            if (r2 != 0) goto L6f
            X.0CIP r0 = X.C309360Bxj.LIZIZ()
            if (r0 == 0) goto Lcc
            X.06ep r0 = r0.LJIIL()
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r0.getValue()
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r0 = (com.ss.ugc.live.sdk.message.interfaces.IMessageManager) r0
            if (r0 == 0) goto Lcc
            X.12Ms r1 = new X.12Ms
            r1.<init>(r0)
            java.lang.Class<com.bytedance.android.live.liveinteract.plantform.api.LinkApis> r0 = com.bytedance.android.live.liveinteract.plantform.api.LinkApis.class
            java.lang.Object r2 = r1.LIZ(r0)
            com.bytedance.android.live.liveinteract.plantform.api.LinkApis r2 = (com.bytedance.android.live.liveinteract.plantform.api.LinkApis) r2
            r3.LJ = r2
            if (r2 == 0) goto Lcc
        L6f:
            com.bytedance.android.livesdk.chatroom.model.SyncStreamInfoReqBean r5 = new com.bytedance.android.livesdk.chatroom.model.SyncStreamInfoReqBean
            java.lang.Long r0 = r3.LJFF
            if (r0 != 0) goto Lc6
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L8f
            long r0 = r0.getRoomId()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
        L8f:
            r3.LJFF = r4
            r0 = r4
            if (r0 != 0) goto Lc6
            r6 = 0
        L96:
            int r8 = r3.LIZJ
            long r9 = com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil.currentTimeMillis()
            r5.<init>(r6, r8, r9, r11)
            io.reactivex.Observable r4 = r2.sendSyncStreamInfoRequest(r5)
            if (r4 == 0) goto Lcc
            r0 = 17
            kotlin.jvm.internal.AFLambdaS357S0000000_5 r1 = kotlin.jvm.internal.AFLambdaS357S0000000_5.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS357S0000000_5 r1 = (kotlin.jvm.internal.AFLambdaS357S0000000_5) r1
            Y.AConsumerS102S0100000_15 r3 = new Y.AConsumerS102S0100000_15
            r0 = 111(0x6f, float:1.56E-43)
            r3.<init>(r1, r0)
            com.bytedance.android.live.liveinteract.plantform.utils.IMStreamInfoSender$consumeInfo$3 r2 = new com.bytedance.android.live.liveinteract.plantform.utils.IMStreamInfoSender$consumeInfo$3
            r2.<init>()
            com.bytedance.android.live.liveinteract.plantform.utils.IMStreamInfoSender$consumeInfo$3 r2 = (com.bytedance.android.live.liveinteract.plantform.utils.IMStreamInfoSender$consumeInfo$3) r2
            Y.AConsumerS102S0100000_15 r1 = new Y.AConsumerS102S0100000_15
            r0 = 111(0x6f, float:1.56E-43)
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            return
        Lc6:
            long r6 = r0.longValue()
            goto L96
        Lcb:
            monitor-exit(r4)
        Lcc:
            return
        Lcd:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.utils.IMStreamInfoSender$internalTask$2$1.invoke(long):void");
    }
}
