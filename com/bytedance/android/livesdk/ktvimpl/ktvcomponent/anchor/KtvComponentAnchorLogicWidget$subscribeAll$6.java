package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor;

import com.bytedance.android.livesdk.message.model.OpenKSongEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public final /* synthetic */ class KtvComponentAnchorLogicWidget$subscribeAll$6 extends FunctionReferenceImpl implements Function1<OpenKSongEvent, Unit> {
    public KtvComponentAnchorLogicWidget$subscribeAll$6(Object obj) {
        super(1, obj, KtvComponentAnchorLogicWidget.class, "openKtvComponentFromInteract", "openKtvComponentFromInteract(Lcom/bytedance/android/livesdk/message/model/OpenKSongEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OpenKSongEvent openKSongEvent) {
        invoke2(openKSongEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[PHI: r9
      0x0057: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:19:0x0055, B:17:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(com.bytedance.android.livesdk.message.model.OpenKSongEvent r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r2 = r0.receiver
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget r2 = (com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget) r2
            r2.getClass()
            r10 = 0
            if (r17 == 0) goto L77
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r17.getMusicPanel()
        L10:
            r8 = 0
            if (r0 == 0) goto L74
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            if (r0 == 0) goto L74
            long r6 = r0.LJIILIIL()
        L1e:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r2.dataCenter
            java.lang.String r5 = X.C270760AcZ.LIZIZ(r0)
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r2.dataCenter
            java.lang.String r4 = X.C270760AcZ.LJ(r0)
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r2.dataCenter
            java.lang.String r3 = X.C270760AcZ.LIZ(r0)
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            java.lang.String r1 = "audience_sing"
            if (r0 > 0) goto L72
            java.lang.String r0 = "audience_empty"
        L38:
            com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJIJLIJ(r5, r4, r3, r0, r1)
            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.ktvapi.IKtvService r1 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r1
            com.bytedance.android.livesdk.ktvapi.KtvConflictScene r0 = com.bytedance.android.livesdk.ktvapi.KtvConflictScene.SCENE_KSONG
            boolean r0 = r1.requestConflictCheck(r0)
            if (r0 == 0) goto L71
            if (r17 == 0) goto L53
            java.lang.String r9 = r17.getSource()
            if (r9 != 0) goto L57
        L53:
            java.lang.String r9 = ""
            if (r17 == 0) goto L5b
        L57:
            com.bytedance.android.livesdk.message.model.MusicPanel r10 = r17.getMusicPanel()
        L5b:
            X.0Aaz r6 = new X.0Aaz
            r0 = 1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r13 = 0
            r15 = 192(0xc0, float:2.69E-43)
            r12 = r9
            r14 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r2.Kg(r6)
        L71:
            return
        L72:
            r0 = r1
            goto L38
        L74:
            r6 = 0
            goto L1e
        L77:
            r0 = r10
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget$subscribeAll$6.invoke2(com.bytedance.android.livesdk.message.model.OpenKSongEvent):void");
    }
}
