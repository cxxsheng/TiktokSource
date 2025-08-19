package X;

import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.13Qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20050513Qm {
    public static final Map<String, SimAudioBitrate> LIZ = Collections.synchronizedMap(new WeakHashMap());

    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate LIZIZ(X.C13OM r7, com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r8, com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r9) {
        /*
            r4 = 0
            if (r7 == 0) goto L9a
            if (r8 == 0) goto L9a
            java.util.List r2 = r9.getAudioBitrate()
            if (r2 == 0) goto L9a
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L9a
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra r0 = r8.getSimVideoExtra()
            if (r0 == 0) goto L30
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra r0 = r8.getSimVideoExtra()
            java.lang.String r1 = r0.getVideoFileId()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L30
            java.util.Map<java.lang.String, com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate> r0 = X.C20050513Qm.LIZ
            java.lang.Object r4 = r0.get(r1)
            com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate r4 = (com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate) r4
            if (r4 == 0) goto L30
            return r4
        L30:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r2)
            int r1 = r6.size()
            r0 = 1
            r5 = 0
            if (r1 != r0) goto L5d
            java.lang.Object r4 = r6.get(r5)
            com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate r4 = (com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate) r4
        L43:
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra r0 = r8.getSimVideoExtra()
            if (r0 == 0) goto L9a
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra r0 = r8.getSimVideoExtra()
            java.lang.String r1 = r0.getVideoFileId()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L9a
            java.util.Map<java.lang.String, com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate> r0 = X.C20050513Qm.LIZ
            r0.put(r1, r4)
            return r4
        L5d:
            int r0 = r6.size()
            if (r0 <= 0) goto L43
            java.lang.String r3 = r7.LIZ(r8)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L93
            java.util.Iterator r2 = r6.iterator()
        L71:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate r1 = (com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate) r1
            X.13RI r0 = r1.getAudioMeta()
            if (r0 == 0) goto L71
            X.13RI r0 = r1.getAudioMeta()
            java.lang.String r0 = r0.LJIILJJIL
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 == 0) goto L71
            r4 = r1
            goto L71
        L91:
            if (r4 != 0) goto L43
        L93:
            java.lang.Object r4 = r6.get(r5)
            com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate r4 = (com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate) r4
            goto L43
        L9a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20050513Qm.LIZIZ(X.13OM, com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate, com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel):com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[PHI: r0
      0x0051: PHI (r0v13 java.util.List) = (r0v12 java.util.List), (r0v25 java.util.List) binds: [B:11:0x0028, B:18:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZJ(long r11, java.lang.String r13, java.lang.String r14) {
        /*
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getUseCurrentPosOffset()
            r1 = 0
            if (r0 == 0) goto Lb4
            X.0IOo r0 = com.ss.android.ugc.playerkit.cache.PosOffsetInfoCache.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            if (r0 != 0) goto L87
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 != 0) goto L87
            int r0 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r0 <= 0) goto L87
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            java.util.Map r0 = com.ss.android.ugc.playerkit.cache.PosOffsetInfoCache.LIZ()
            java.lang.Object r0 = r0.get(r13)
            java.util.List r0 = (java.util.List) r0
            r7 = 0
            if (r0 != 0) goto L51
            X.0IOo r0 = com.ss.android.ugc.playerkit.cache.PosOffsetInfoCache.LIZ
            java.lang.String r0 = r0.getString(r13)
            if (r0 == 0) goto L87
            java.util.List r3 = com.ss.android.ugc.playerkit.cache.PosOffsetInfoCache.LIZIZ(r0)
            boolean r0 = r3.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L45
            java.util.Map r0 = com.ss.android.ugc.playerkit.cache.PosOffsetInfoCache.LIZ()
            r0.put(r13, r3)
        L45:
            java.util.Map r0 = com.ss.android.ugc.playerkit.cache.PosOffsetInfoCache.LIZ()
            java.lang.Object r0 = r0.get(r13)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L87
        L51:
            java.util.Iterator r10 = r0.iterator()
        L55:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r9 = r10.next()
            r8 = r9
            X.13Qo r8 = (X.C20050713Qo) r8
            java.lang.String r4 = r8.LIZIZ()
            r3 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.equals$default(r4, r14, r0, r3, r7)
            if (r0 == 0) goto L55
            long r5 = r8.LIZLLL()
            long r3 = r8.LIZ()
            int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r0 >= 0) goto L55
            int r0 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r0 > 0) goto L55
            r7 = r9
        L7f:
            X.13Qo r7 = (X.C20050713Qo) r7
            if (r7 == 0) goto L87
            long r1 = r7.LIZJ()
        L87:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getPosOffsetInfo ,sourceId = "
            r3.append(r0)
            r3.append(r13)
            java.lang.String r0 = ",fileHash = "
            r3.append(r0)
            r3.append(r14)
            java.lang.String r0 = ",startTime = "
            r3.append(r0)
            r3.append(r11)
            java.lang.String r0 = ",offset = "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r0 = "PosOffsetInfoCache"
            X.C20101313eC.LIZ(r0, r3)
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20050513Qm.LIZJ(long, java.lang.String, java.lang.String):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x026b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0IOH LIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r15, java.util.List r16, X.C13OM r17) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20050513Qm.LIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, java.util.List, X.13OM):X.0IOH");
    }
}
