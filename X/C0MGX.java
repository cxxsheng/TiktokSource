package X;

import android.net.Uri;
import android.util.LruCache;
import bytedance.io.BdFileSystem;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MGX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MGX {
    public static final LruCache<String, String> LIZ = new LruCache<>(100);

    @JvmStatic
    public static final String LIZ(String str) {
        if (LJIIIIZZ(str)) {
            if (C1900090zR6.LJIILL(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        return null;
    }

    public static String LJFF(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<Attachment> attachments = msg.getAttachments();
        String localPath = "";
        if (attachments != null) {
            for (Attachment attachment : attachments) {
                if (attachment.getIndex() == 1) {
                    localPath = attachment.getLocalPath();
                }
            }
        }
        return localPath;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (new File(str).exists() || BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.net.Uri r15) {
        /*
            android.app.Application r0 = X.C440190H7u.LIZ
            r12 = 0
            if (r0 == 0) goto L78
            android.content.ContentResolver r10 = r0.getContentResolver()
            if (r10 == 0) goto L78
            r11 = r15
            r13 = r12
            r14 = r12
            r15 = r12
            android.database.Cursor r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r10, r11, r12, r13, r14, r15)
            if (r7 == 0) goto L78
            boolean r0 = r7.moveToFirst()
            if (r0 == 0) goto L75
            r3 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r2 = "_data"
            if (r0 != 0) goto L8a
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L8a
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r10.<init>(r1, r0)
            r0 = -679162763(0xffffffffd784cc75, float:-2.92027342E14)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L79
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L6f:
            if (r0 < 0) goto L75
            java.lang.String r12 = r7.getString(r0)
        L75:
            r7.close()
        L78:
            return r12
        L79:
            int r0 = r7.getColumnIndex(r2)
            java.lang.String r5 = "android/database/Cursor"
            java.lang.String r6 = "getColumnIndex"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L6f
        L8a:
            int r0 = r7.getColumnIndex(r2)
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MGX.LIZIZ(android.net.Uri):java.lang.String");
    }

    @JvmStatic
    public static final UrlModel LJ(UrlModel urlModel, String str) {
        UrlModel urlModelCopy;
        if (urlModel == null) {
            urlModelCopy = new UrlModel();
        } else {
            urlModelCopy = urlModel.copy();
        }
        if (urlModelCopy.getUrlList() == null) {
            urlModelCopy.setUrlList(new ArrayList(1));
        }
        if (LJIIIIZZ(str)) {
            if (C1900090zR6.LJIILL(str)) {
                List<String> urlList = urlModelCopy.getUrlList();
                Intrinsics.checkNotNull(urlList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(str);
                urlList.add(0, StringBuilderCache.release(sb));
            } else {
                List<String> urlList2 = urlModelCopy.getUrlList();
                Intrinsics.checkNotNull(urlList2);
                urlList2.add(0, str);
            }
        }
        List<String> urlList3 = urlModelCopy.getUrlList();
        Intrinsics.checkNotNull(urlList3);
        if (urlList3.isEmpty()) {
            List<String> urlList4 = urlModelCopy.getUrlList();
            Intrinsics.checkNotNull(urlList4);
            urlList4.add("error_picture_path");
        }
        Intrinsics.checkNotNull(urlModelCopy);
        return urlModelCopy;
    }

    public static boolean LJII(Message msg, BaseContent baseContent, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZJ = LIZJ(msg, baseContent, z);
        if (strLIZJ == null || strLIZJ.length() == 0) {
            return false;
        }
        return new File(strLIZJ).canRead();
    }

    public static String LIZJ(Message msg, BaseContent baseContent, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!msg.isSelf()) {
            return null;
        }
        if (baseContent == null) {
            Object contentObj = msg.getContentObj();
            if (!(contentObj instanceof BaseContent) || (baseContent = (BaseContent) contentObj) == null) {
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                if (iChatRoomServiceLIZIZ != null) {
                    baseContent = iChatRoomServiceLIZIZ.LJLIL(msg, true);
                } else {
                    baseContent = null;
                }
            }
        }
        return LIZLLL(baseContent, msg, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r8, com.bytedance.im.core.model.Message r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MGX.LIZLLL(com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, com.bytedance.im.core.model.Message, boolean):java.lang.String");
    }

    public static boolean LJI(Message msg, StoryVideoContent storyVideoContent, boolean z, int i) {
        if ((i & 2) != 0) {
            storyVideoContent = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(msg, "msg");
        return IMExtensionsKt.isNonNullOrEmpty(LIZJ(msg, storyVideoContent, z));
    }
}
