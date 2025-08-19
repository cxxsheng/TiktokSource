package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WebLinkCardInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoExp;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cuq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249771Cuq {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJFF(Message message) {
        if (message != null && !C577270Mdm.LJ(message) && ImUrlParseToVideoExp.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(WebLinkCardInfoResponse res) {
        boolean z;
        C968960bDH c968960bDHLIZJ;
        C968950bDG c968950bDGLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(res, "res");
        C2249781Cur c2249781CurLJJLIIIJLJLI = res.LJJLIIIJLJLI();
        if (c2249781CurLJJLIIIJLJLI != null && (c968960bDHLIZJ = c2249781CurLJJLIIIJLJLI.LIZJ()) != null && (c968950bDGLIZ = c968960bDHLIZJ.LIZ()) != null && (strLIZIZ = c968950bDGLIZ.LIZIZ()) != null && strLIZIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static C2249791Cus LJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.getExt().get("a:url_card_brief");
        if (str != null) {
            try {
                return (C2249791Cus) GsonUtil.LJ(C2249791Cus.class, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.tex7.web21.tex36", "paurcarbri1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return null;
            }
        }
        return null;
    }

    public static C2249761Cup LJII(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.getLocalExt().get("web_link_card_content_1");
        if (str != null) {
            try {
                return (C2249761Cup) GsonUtil.LJ(C2249761Cup.class, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.tex7.web21.tex36", "pawelincarcon2", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return null;
            }
        }
        return null;
    }

    public static boolean LIZLLL(Message msg, C2249761Cup c2249761Cup) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c2249761Cup != null) {
            str = c2249761Cup.LJII;
        } else {
            str = null;
        }
        if (str == null || str.length() == 0 || !C1732790v5G.LJIIIIZZ(msg)) {
            return false;
        }
        return true;
    }

    public static Integer LIZIZ(C2249761Cup c2249761Cup, C2249791Cus c2249791Cus) {
        Integer numLIZ;
        Integer numLIZ2;
        int iIntValue = 0;
        if (c2249761Cup == null) {
            if (c2249791Cus != null && (numLIZ2 = c2249791Cus.LIZ()) != null) {
                iIntValue = numLIZ2.intValue();
            }
            return Integer.valueOf(iIntValue);
        }
        Integer num = c2249761Cup.LJIIL;
        if (num != null && num.intValue() > 0) {
            return c2249761Cup.LJIIL;
        }
        if (c2249791Cus != null && (numLIZ = c2249791Cus.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0096 A[PHI: r12
      0x0096: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v7 java.lang.String) binds: [B:43:0x0093, B:29:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b A[PHI: r12 r13
      0x009b: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v6 java.lang.String) binds: [B:46:0x0098, B:32:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r13v1 com.ss.android.ugc.aweme.base.model.UrlModel) = (r13v0 com.ss.android.ugc.aweme.base.model.UrlModel), (r13v5 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:46:0x0098, B:32:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0 A[PHI: r12 r13 r14
      0x00a0: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v5 java.lang.String) binds: [B:49:0x009d, B:35:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r13v2 com.ss.android.ugc.aweme.base.model.UrlModel) = (r13v1 com.ss.android.ugc.aweme.base.model.UrlModel), (r13v4 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:49:0x009d, B:35:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:49:0x009d, B:35:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2249761Cup LIZ(com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WebLinkCardInfoResponse r16, X.C2249791Cus r17) {
        /*
            java.lang.String r1 = "res"
            r0 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            X.1Cur r1 = r0.LJJLIIIJLJLI()
            r16 = 0
            if (r1 == 0) goto Lb6
            X.0bDH r2 = r1.LIZJ()
        L13:
            X.1Cup r3 = new X.1Cup
            X.1Cur r1 = r0.LJJLIIIJLJLI()
            if (r1 == 0) goto Lb2
            java.lang.String r4 = r1.LIZ()
        L1f:
            X.1Cur r1 = r0.LJJLIIIJLJLI()
            if (r1 == 0) goto Lae
            java.lang.String r5 = r1.LJI()
        L29:
            X.1Cur r1 = r0.LJJLIIIJLJLI()
            if (r1 == 0) goto Lab
            java.lang.String r6 = r1.LJFF()
        L33:
            X.1Cur r1 = r0.LJJLIIIJLJLI()
            if (r1 == 0) goto La8
            java.lang.String r7 = r1.LJ()
        L3d:
            if (r17 == 0) goto La6
            java.lang.Integer r1 = r17.LIZJ()
            if (r1 == 0) goto La6
            int r8 = r1.intValue()
        L49:
            long r9 = java.lang.System.currentTimeMillis()
            X.1Cur r1 = r0.LJJLIIIJLJLI()
            if (r1 == 0) goto La3
            java.lang.String r11 = r1.LIZIZ()
        L57:
            if (r2 == 0) goto L91
            X.0bDG r1 = r2.LIZ()
            if (r1 == 0) goto L91
            java.lang.String r12 = r1.LIZIZ()
        L63:
            X.0bDG r1 = r2.LIZ()
            if (r1 == 0) goto L96
            com.ss.android.ugc.aweme.base.model.UrlModel r13 = r1.LIZ()
        L6d:
            X.0bDG r1 = r2.LIZ()
            if (r1 == 0) goto L9b
            java.lang.String r14 = r1.LIZLLL()
        L77:
            X.0bDG r1 = r2.LIZ()
            if (r1 == 0) goto La0
            com.ss.android.ugc.aweme.base.model.UrlModel r15 = r1.LIZJ()
        L81:
            X.1Cur r0 = r0.LJJLIIIJLJLI()
            if (r0 == 0) goto L8b
            java.lang.Integer r16 = r0.LIZLLL()
        L8b:
            r17 = 2048(0x800, float:2.87E-42)
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17)
            return r3
        L91:
            r12 = r16
            if (r2 == 0) goto L96
            goto L63
        L96:
            r13 = r16
            if (r2 == 0) goto L9b
            goto L6d
        L9b:
            r14 = r16
            if (r2 == 0) goto La0
            goto L77
        La0:
            r15 = r16
            goto L81
        La3:
            r11 = r16
            goto L57
        La6:
            r8 = 0
            goto L49
        La8:
            r7 = r16
            goto L3d
        Lab:
            r6 = r16
            goto L33
        Lae:
            r5 = r16
            goto L29
        Lb2:
            r4 = r16
            goto L1f
        Lb6:
            r2 = r16
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249771Cuq.LIZ(com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WebLinkCardInfoResponse, X.1Cus):X.1Cup");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6 A[PHI: r5
      0x00d6: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:52:0x00d3, B:46:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(X.C2249791Cus r8, X.C2249761Cup r9, com.bytedance.im.core.model.Message r10) {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "TextWebLinkCardViewHolder msgId = "
            r1.append(r0)
            long r2 = r10.getMsgId()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.append(r0)
            java.lang.String r0 = " ov "
            r1.append(r0)
            r2 = 0
            if (r9 == 0) goto L87
            int r0 = r9.LJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L22:
            r1.append(r0)
            java.lang.String r0 = " nv "
            r1.append(r0)
            if (r8 == 0) goto L85
            java.lang.Integer r0 = r8.LIZJ()
        L30:
            r1.append(r0)
            java.lang.String r0 = ", localext = "
            r1.append(r0)
            if (r9 == 0) goto L83
            java.lang.Integer r0 = r9.LJIIL
        L3c:
            r1.append(r0)
            java.lang.String r0 = " syncext = "
            r1.append(r0)
            if (r8 == 0) goto L81
            java.lang.Integer r0 = r8.LIZ()
        L4a:
            r1.append(r0)
            java.lang.String r0 = " status = "
            r1.append(r0)
            if (r8 == 0) goto L7f
            java.lang.Integer r0 = r8.LIZIZ()
        L58:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoExp.LIZ()
            r6 = 1
            r7 = 0
            if (r0 == 0) goto L89
            java.lang.Integer r0 = LIZIZ(r9, r8)
            if (r0 == 0) goto Lab
            int r0 = r0.intValue()
            r1 = 4
            r0 = r0 & 4
            if (r0 != r1) goto Lab
            java.lang.String r0 = "TextWebLinkCardViewHolder ??ylq "
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            return r7
        L7f:
            r0 = r2
            goto L58
        L81:
            r0 = r2
            goto L4a
        L83:
            r0 = r2
            goto L3c
        L85:
            r0 = r2
            goto L30
        L87:
            r0 = r2
            goto L22
        L89:
            if (r8 == 0) goto Lab
            boolean r0 = r8.LIZLLL()
            if (r0 != r6) goto Lab
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "TextWebLinkCardViewHolder ??ylq falgs = "
            r1.append(r0)
            if (r8 == 0) goto La0
            java.lang.Integer r2 = r8.LIZ()
        La0:
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            return r7
        Lab:
            if (r9 == 0) goto Ld8
            if (r8 == 0) goto Ld2
            int r1 = r9.LJ
            java.lang.Integer r0 = r8.LIZJ()
            if (r0 == 0) goto Ld2
            int r0 = r0.intValue()
            if (r1 != r0) goto Ld2
            r5 = 1
        Lbe:
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r9.LJFF
            long r3 = r3 - r0
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Ld6
            r0 = 1
        Lcd:
            if (r5 == 0) goto Ld8
            if (r0 == 0) goto Ld8
            return r7
        Ld2:
            r5 = 0
            if (r9 == 0) goto Ld6
            goto Lbe
        Ld6:
            r0 = 0
            goto Lcd
        Ld8:
            if (r8 == 0) goto Le7
            java.lang.Integer r0 = r8.LIZIZ()
            if (r0 == 0) goto Le7
            int r0 = r0.intValue()
            if (r0 != r6) goto Le7
            return r6
        Le7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249771Cuq.LIZJ(X.1Cus, X.1Cup, com.bytedance.im.core.model.Message):boolean");
    }
}
