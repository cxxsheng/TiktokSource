package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.disposables.Disposable;

/* renamed from: X.173B, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C173B {
    public IBattleConfigSetting LIZ;
    public InterfaceC1095710eVi LIZIZ;
    public Disposable LIZJ;
    public IRoom LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:56:0x00de A[PHI: r3
      0x00de: PHI (r3v1 int) = (r3v0 int), (r3v4 int), (r3v4 int), (r3v4 int) binds: [B:18:0x0040, B:27:0x005c, B:29:0x0064, B:31:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r19, X.C173C r20) {
        /*
            r18 = this;
            java.lang.String r0 = "playMode"
            r8 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r10 = r18
            io.reactivex.disposables.Disposable r0 = r10.LIZJ
            if (r0 == 0) goto L10
            r0.dispose()
        L10:
            r1 = 0
            r10.LIZJ = r1
            X.16ig r0 = X.C20901916k2.LJIJJLI()
            r3 = 1
            r15 = 0
            if (r0 == 0) goto L35
            long r4 = r0.LIZ()
            int r0 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r0 != 0) goto L35
            X.16k1 r0 = X.C20901916k2.LJIIJ()
            if (r0 == 0) goto L35
            X.16kA r2 = r0.M1()
            if (r2 == 0) goto L35
            java.lang.String r0 = "changeMultiPkModeTab"
            r2.LIZIZ(r0)
        L35:
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r0 = com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode.TEAM_PK
            if (r8 != r0) goto Le0
            r12 = 2
        L3a:
            com.bytedance.android.livesdk.link.model.IBattleConfigSetting r2 = r10.LIZ
            X.172p r4 = X.C20901916k2.LJJI()
            if (r4 == 0) goto Lde
            X.04Zy r0 = r4.Zk1()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r0.getValue()
            X.1730 r0 = (X.AnonymousClass1730) r0
            if (r0 == 0) goto L58
            com.bytedance.android.livesdk.link.model.IMultiPKModeInfo r0 = r0.LIZ
            if (r0 == 0) goto L58
            int r3 = r0.getModeTab()
        L58:
            X.04Zy r0 = r4.Zk1()
            if (r0 == 0) goto Lde
            java.lang.Object r0 = r0.getValue()
            X.1730 r0 = (X.AnonymousClass1730) r0
            if (r0 == 0) goto Lde
            com.bytedance.android.livesdk.link.model.IMultiPKModeInfo r0 = r0.LIZ
            if (r0 == 0) goto Lde
            com.bytedance.android.livesdk.link.model.IBattleConfigSetting r0 = X.C210077172q.LIZ(r0)
        L6e:
            r9 = r20
            if (r3 != r12) goto L7d
            boolean r0 = X.C210080172t.LIZ(r0, r2)
            if (r0 == 0) goto L7d
            if (r9 == 0) goto L7d
            r9.onSuccess()
        L7d:
            if (r2 == 0) goto Ldb
            java.lang.String r17 = X.C637402Tx.LIZIZ(r2)
        L83:
            long r6 = java.lang.System.currentTimeMillis()
            X.16xM r0 = X.InterfaceC20981816wv.LIZ
            X.16wv r11 = X.C20954316sU.LIZ(r0)
            X.16ig r0 = X.C20901916k2.LJIJJLI()
            if (r0 == 0) goto Ld8
            long r13 = r0.LIZ()
        L97:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r10.LIZLLL
            if (r0 == 0) goto L9f
            long r15 = r0.getRoomId()
        L9f:
            io.reactivex.Observable r2 = r11.LJJIIZ(r12, r13, r15, r17)
            if (r2 == 0) goto Ld5
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r4 = r2.compose(r0)
            if (r4 == 0) goto Ld5
            Y.AObjectS1S0300100_43 r5 = new Y.AObjectS1S0300100_43
            r11 = 4
            r5.<init>(r6, r8, r9, r10, r11)
            Y.AConsumerS130S0100000_43 r3 = new Y.AConsumerS130S0100000_43
            r0 = 767(0x2ff, float:1.075E-42)
            r3.<init>(r5, r0)
            Y.AObjectS2S0200100_43 r2 = new Y.AObjectS2S0200100_43
            r16 = 16
            r11 = r2
            r12 = r8
            r13 = r9
            r14 = r6
            r11.<init>(r12, r13, r14, r16)
            Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
            r0 = 768(0x300, float:1.076E-42)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
        Ld5:
            r10.LIZJ = r1
            return
        Ld8:
            r13 = 0
            goto L97
        Ldb:
            java.lang.String r17 = ""
            goto L83
        Lde:
            r0 = r1
            goto L6e
        Le0:
            r12 = 1
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C173B.LIZ(com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode, X.173C):void");
    }
}
