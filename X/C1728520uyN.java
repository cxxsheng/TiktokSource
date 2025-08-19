package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728520uyN {
    public static final C1728520uyN LIZ = new C1728520uyN();

    public static String LIZIZ(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            return C1754620veT.LIZJ(iMContact.getUidS());
        }
        if (iMContact instanceof IMConversation) {
            String conversationId = ((IMConversation) iMContact).getConversationId();
            Intrinsics.checkNotNull(conversationId);
            return conversationId;
        }
        return "";
    }

    public static void LIZLLL(ImEditOutData imEditOutData) {
        Intrinsics.checkNotNullParameter(imEditOutData, "imEditOutData");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shootPathCopyToImPath livePhotoImagePath = ");
        sb.append(imEditOutData.getLivePhotoImagePath());
        sb.append(", localPath = ");
        sb.append(imEditOutData.getLocalPath());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (imEditOutData.isCompileOnBackGround()) {
            IMLog2.LJIIJ(iMModuleTag, "ch.kb shootPathCopyToImPath isCompileOnBackGround", null);
        } else {
            imEditOutData.setLocalPath(LIZ(imEditOutData.getLocalPath()));
            imEditOutData.setLivePhotoImagePath(LIZ(imEditOutData.getLivePhotoImagePath()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r7) {
        /*
            r6 = 0
            r5 = 0
            if (r7 == 0) goto Lc
            int r0 = r7.length()     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto Lc
            r0 = 0
            goto Ld
        Lc:
            r0 = 1
        Ld:
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA_ALBUM     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = "ch.kb shootPathCopyToImPath localPath is null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r5)     // Catch: java.lang.Exception -> L74
            return r5
        L17:
            java.io.File r4 = new java.io.File     // Catch: java.lang.Exception -> L74
            r4.<init>(r7)     // Catch: java.lang.Exception -> L74
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L74
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L74
            android.content.Context r0 = X.C1740710vI2.LIZJ()     // Catch: java.lang.Exception -> L74
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Exception -> L74
            r1.append(r0)     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = "/origin/"
            r1.append(r0)     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L74
            r2.append(r0)     // Catch: java.lang.Exception -> L74
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L74
            r2.append(r0)     // Catch: java.lang.Exception -> L74
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> L74
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L74
            r1.<init>(r3)     // Catch: java.lang.Exception -> L74
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion     // Catch: java.lang.Exception -> L74
            r0.getClass()     // Catch: java.lang.Exception -> L74
            X.C2376081Ht5.LIZ(r4, r1)     // Catch: java.lang.Exception -> L74
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA_ALBUM     // Catch: java.lang.Exception -> L74
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = "ch.kb copy suc "
            r1.append(r0)     // Catch: java.lang.Exception -> L74
            r1.append(r3)     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L74
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r5)     // Catch: java.lang.Exception -> L74
            return r3
        L73:
            return r5
        L74:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.mediaselectpage.cho1.ims23"
            java.lang.String r2 = "copyToImPath"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA_ALBUM
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ch.kb copy fail "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r5)
            r0 = 14
            X.C559630LqQ.LJI(r4, r6, r6, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1728520uyN.LIZ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0234  */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0MbS, android.app.Application$ActivityLifecycleCallbacks] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final com.ss.android.ugc.aweme.im.camera.ImEditOutData r19) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1728520uyN.LIZJ(com.ss.android.ugc.aweme.im.camera.ImEditOutData):void");
    }
}
