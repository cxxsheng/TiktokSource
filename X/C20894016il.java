package X;

import android.content.res.Resources;
import com.bytedance.android.live.revlink.impl.control.launchcontext.PkAnchorLaunchType;
import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkerEnterContent;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20894016il {
    public static C20870016et LIZIZ(int i, long j, AbstractC20871316f6 source, String str, ILinkerEnterContent iLinkerEnterContent) throws Resources.NotFoundException {
        int iLJJII;
        Intrinsics.checkNotNullParameter(source, "source");
        C20871616f9 c20871616f9 = new C20871616f9(j, source, iLinkerEnterContent, str);
        int iLJIL = C1621630sBy.LJIL();
        int iLJJI = C1621630sBy.LJJI();
        if (C21034117Cu.LIZIZ()) {
            iLJJII = 0;
        } else {
            iLJJII = C1621630sBy.LJJII();
        }
        return new C20870016et(null, c20871616f9, null, null, null, new C20870216ev(i, j, iLJJI + iLJJII, iLJIL, iLinkerEnterContent, null, c20871616f9, null, BalanceExecutionNormalLow.ID), 29);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[PHI: r11
      0x004d: PHI (r11v7 java.util.Map<java.lang.Long, java.lang.String>) = (r11v0 java.util.Map<java.lang.Long, java.lang.String>), (r11v8 java.util.Map<java.lang.Long, java.lang.String>) binds: [B:20:0x004b, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d A[PHI: r11
      0x005d: PHI (r11v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r11v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v7 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v7 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v7 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:20:0x004b, B:22:0x004f, B:24:0x0055, B:26:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065 A[PHI: r11 r12
      0x0065: PHI (r11v6 java.util.Map<java.lang.Long, java.lang.String>) = (r11v1 java.util.Map<java.lang.Long, java.lang.String>), (r11v7 java.util.Map<java.lang.Long, java.lang.String>) binds: [B:28:0x0063, B:26:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r12v5 java.util.Map<java.lang.Long, java.lang.String>) = (r12v0 java.util.Map<java.lang.Long, java.lang.String>), (r12v6 java.util.Map<java.lang.Long, java.lang.String>) binds: [B:28:0x0063, B:26:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075 A[PHI: r11 r12
      0x0075: PHI (r11v2 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r11v1 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v6 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v6 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v6 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:28:0x0063, B:30:0x0067, B:32:0x006d, B:34:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r12v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r12v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r12v5 java.util.Map<java.lang.Long, java.lang.String>)
      (r12v5 java.util.Map<java.lang.Long, java.lang.String>)
      (r12v5 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:28:0x0063, B:30:0x0067, B:32:0x006d, B:34:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d A[PHI: r11 r12 r13
      0x007d: PHI (r11v5 java.util.Map<java.lang.Long, java.lang.String>) = (r11v2 java.util.Map<java.lang.Long, java.lang.String>), (r11v6 java.util.Map<java.lang.Long, java.lang.String>) binds: [B:36:0x007b, B:34:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r12v4 java.util.Map<java.lang.Long, java.lang.String>) = (r12v1 java.util.Map<java.lang.Long, java.lang.String>), (r12v5 java.util.Map<java.lang.Long, java.lang.String>) binds: [B:36:0x007b, B:34:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r13v3 java.util.Map<java.lang.Long, java.lang.String>) = (r13v0 java.util.Map<java.lang.Long, java.lang.String>), (r13v4 java.util.Map<java.lang.Long, java.lang.String>) binds: [B:36:0x007b, B:34:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d A[PHI: r11 r12 r13
      0x008d: PHI (r11v3 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r11v2 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v5 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v5 java.util.Map<java.lang.Long, java.lang.String>)
      (r11v5 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:36:0x007b, B:38:0x007f, B:40:0x0085, B:42:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r12v2 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r12v1 java.util.Map<java.lang.Long, java.lang.String>)
      (r12v4 java.util.Map<java.lang.Long, java.lang.String>)
      (r12v4 java.util.Map<java.lang.Long, java.lang.String>)
      (r12v4 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:36:0x007b, B:38:0x007f, B:40:0x0085, B:42:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r13v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r13v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r13v3 java.util.Map<java.lang.Long, java.lang.String>)
      (r13v3 java.util.Map<java.lang.Long, java.lang.String>)
      (r13v3 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:36:0x007b, B:38:0x007f, B:40:0x0085, B:42:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6 A[PHI: r17
      0x00b6: PHI (r17v2 boolean) = (r17v0 boolean), (r17v3 boolean), (r17v3 boolean) binds: [B:64:0x00d7, B:52:0x00a6, B:58:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C20870016et LIZ(X.C20941616qR r24, X.C20906116ki r25, com.bytedance.android.livesdk.link.model.IClientAttachedInfo r26, com.bytedance.android.livesdk.link.model.IBattleAttachedInfo r27, java.lang.String r28) {
        /*
            X.16iL r15 = new X.16iL
            r7 = r28
            r6 = r27
            r5 = r26
            r0 = r25
            r1 = r24
            r2 = r15
            r3 = r1
            r4 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            X.16et r21 = new X.16et
            r16 = 0
            X.16ex r3 = new X.16ex
            if (r1 == 0) goto Lde
            int r4 = r1.LIZIZ()
        L1e:
            if (r1 == 0) goto L24
            java.lang.String r5 = r1.LIZJ
            if (r5 != 0) goto L26
        L24:
            java.lang.String r5 = ""
        L26:
            if (r1 == 0) goto Lda
            long r6 = r1.LIZ
        L2a:
            int r8 = X.C1621630sBy.LJJI()
            int r9 = X.C1621630sBy.LJIL()
            r1 = 0
            if (r0 == 0) goto L45
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r2 = r0.LJIILL
            if (r2 == 0) goto L45
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge r2 = r2.getMultiAnchorLinkMicRtcInfo()
            if (r2 == 0) goto L45
            java.util.Map r11 = r2.getPushStreamModeRTCMap()
            if (r11 != 0) goto L4d
        L45:
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            java.util.Map r11 = com.bytedance.revenue.platform.api.core.MapKt.kmpMapOf(r2)
            if (r0 == 0) goto L5d
        L4d:
            com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo r2 = r0.LJIILJJIL
            if (r2 == 0) goto L5d
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge r2 = r2.getMultiAnchorLiveCoreInfo()
            if (r2 == 0) goto L5d
            java.util.Map r12 = r2.getPushStreamModeLiveCoreMap()
            if (r12 != 0) goto L65
        L5d:
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            java.util.Map r12 = com.bytedance.revenue.platform.api.core.MapKt.kmpMapOf(r2)
            if (r0 == 0) goto L75
        L65:
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r2 = r0.LJIILL
            if (r2 == 0) goto L75
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge r2 = r2.getMultiAnchorLinkMicRtcInfo()
            if (r2 == 0) goto L75
            java.util.Map r13 = r2.getRtcInfoMap()
            if (r13 != 0) goto L7d
        L75:
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            java.util.Map r13 = com.bytedance.revenue.platform.api.core.MapKt.kmpMapOf(r2)
            if (r0 == 0) goto L8d
        L7d:
            com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo r2 = r0.LJIILJJIL
            if (r2 == 0) goto L8d
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge r2 = r2.getMultiAnchorLiveCoreInfo()
            if (r2 == 0) goto L8d
            java.util.Map r14 = r2.getLiveCoreExtInfoMap()
            if (r14 != 0) goto L93
        L8d:
            kotlin.Pair[] r1 = new kotlin.Pair[r1]
            java.util.Map r14 = com.bytedance.revenue.platform.api.core.MapKt.kmpMapOf(r1)
        L93:
            r1 = 1
            if (r0 == 0) goto Ld5
            boolean r2 = r0.LIZIZ()
            if (r2 != r1) goto Ld5
            r17 = 1
        L9e:
            boolean r2 = r0.LIZIZ()
            if (r2 == 0) goto Ld2
            boolean r2 = r0.LJI
            if (r2 == 0) goto Lb6
            X.16k1 r0 = r0.LIZ
            if (r0 == 0) goto Ld2
            X.16pm r0 = r0.LLLLLZ()
            if (r0 == 0) goto Ld2
            boolean r0 = r0.o
            if (r0 != r1) goto Ld2
        Lb6:
            r18 = 0
        Lb8:
            r10 = 0
            r20 = 1
            r19 = r10
            r3.<init>(r4, r5, r6, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r28 = 46
            r22 = r15
            r23 = r16
            r24 = r16
            r25 = r16
            r26 = r3
            r27 = r16
            r21.<init>(r22, r23, r24, r25, r26, r27, r28)
            return r21
        Ld2:
            r18 = 1
            goto Lb8
        Ld5:
            r17 = 0
            if (r0 == 0) goto Lb6
            goto L9e
        Lda:
            r6 = 0
            goto L2a
        Lde:
            r4 = 7
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20894016il.LIZ(X.16qR, X.16ki, com.bytedance.android.livesdk.link.model.IClientAttachedInfo, com.bytedance.android.livesdk.link.model.IBattleAttachedInfo, java.lang.String):X.16et");
    }

    public static C20870016et LIZJ(long j, String selfLinkerID, String str, PkAnchorLaunchType launchType, boolean z, IMultiRtcInfoBridge iMultiRtcInfoBridge, IMultiLiveCoreInfo iMultiLiveCoreInfo, IAnchorLayoutInfo iAnchorLayoutInfo, IBattleAttachedInfo iBattleAttachedInfo, String str2) {
        Map<Long, String> mapKmpMapOf;
        Map<Long, String> mapKmpMapOf2;
        Map<Long, String> mapKmpMapOf3;
        Map<Long, String> mapKmpMapOf4;
        IMultiAnchorLinkmicLiveCoreInfoBridge multiAnchorLiveCoreInfo;
        IMultiAnchorLinkMicRtcInfoBridge multiAnchorLinkMicRtcInfo;
        IMultiAnchorLinkmicLiveCoreInfoBridge multiAnchorLiveCoreInfo2;
        IMultiAnchorLinkMicRtcInfoBridge multiAnchorLinkMicRtcInfo2;
        Intrinsics.checkNotNullParameter(selfLinkerID, "selfLinkerID");
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        C20892516iW c20892516iW = new C20892516iW(j, str, launchType, null, iBattleAttachedInfo, iAnchorLayoutInfo, str2, 8);
        int iLJJI = C1621630sBy.LJJI();
        int iLJIL = C1621630sBy.LJIL();
        if (iMultiRtcInfoBridge == null || (multiAnchorLinkMicRtcInfo2 = iMultiRtcInfoBridge.getMultiAnchorLinkMicRtcInfo()) == null || (mapKmpMapOf = multiAnchorLinkMicRtcInfo2.getPushStreamModeRTCMap()) == null) {
            mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
        }
        if (iMultiLiveCoreInfo == null || (multiAnchorLiveCoreInfo2 = iMultiLiveCoreInfo.getMultiAnchorLiveCoreInfo()) == null || (mapKmpMapOf2 = multiAnchorLiveCoreInfo2.getPushStreamModeLiveCoreMap()) == null) {
            mapKmpMapOf2 = MapKt.kmpMapOf(new Pair[0]);
        }
        if (iMultiRtcInfoBridge == null || (multiAnchorLinkMicRtcInfo = iMultiRtcInfoBridge.getMultiAnchorLinkMicRtcInfo()) == null || (mapKmpMapOf3 = multiAnchorLinkMicRtcInfo.getRtcInfoMap()) == null) {
            mapKmpMapOf3 = MapKt.kmpMapOf(new Pair[0]);
        }
        if (iMultiLiveCoreInfo == null || (multiAnchorLiveCoreInfo = iMultiLiveCoreInfo.getMultiAnchorLiveCoreInfo()) == null || (mapKmpMapOf4 = multiAnchorLiveCoreInfo.getLiveCoreExtInfoMap()) == null) {
            mapKmpMapOf4 = MapKt.kmpMapOf(new Pair[0]);
        }
        return new C20870016et(null, null, c20892516iW, null, new C20870416ex(1, selfLinkerID, j, iLJJI, iLJIL, false, mapKmpMapOf, mapKmpMapOf2, mapKmpMapOf3, mapKmpMapOf4, null, c20892516iW, true, z, false, true), null, 43);
    }
}
