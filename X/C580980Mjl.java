package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImMediaLinkCheckExperiment;
import com.ss.android.ugc.aweme.im.abtest.ImMediaLinkCheckMockExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580980Mjl {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        if (((Number) ImMediaLinkCheckExperiment.LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[PHI: r3
      0x001e: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:10:0x001c, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.im.core.model.Message r6) {
        /*
            boolean r0 = LIZJ()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.String r0 = X.C1848800y6N.LIZ
            java.lang.String r5 = ""
            if (r6 == 0) goto L1b
            int r0 = r6.getMsgType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r3 = r0.toString()
            if (r3 != 0) goto L1e
        L1b:
            r3 = r5
            if (r6 == 0) goto L2d
        L1e:
            long r0 = r6.getMsgId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L2d
            r5 = r0
        L2d:
            java.lang.String r0 = ""
            java.lang.String r1 = ""
            java.lang.String r2 = ""
            java.lang.String r4 = "show"
            X.C1848800y6N.LJJLIIIJILLIZJL(r0, r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C580980Mjl.LIZLLL(com.bytedance.im.core.model.Message):void");
    }

    public static boolean LIZ(Message currentMessage, BaseContent baseContent) {
        Map<String, String> ext;
        String oid;
        String tosKey;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Object objLIZ = baseContent;
        if (!LIZJ()) {
            return true;
        }
        if (baseContent == null) {
            Object contentObj = currentMessage.getContentObj();
            objLIZ = contentObj;
            if (contentObj == null) {
                objLIZ = C576640Mcl.LIZ(currentMessage);
            }
        }
        if (currentMessage.isSelf()) {
            return true;
        }
        if (objLIZ instanceof StoryVideoContent) {
            Map<String, String> ext2 = currentMessage.getExt();
            if (ext2 == null || ext2.isEmpty()) {
                return true;
            }
            String str = ext2.get("a:upload_oid");
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkImageUpload checkMediaResourceValid extOid ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (str == null || str.length() == 0) {
                return true;
            }
            EncryptedVideoContent video = ((StoryVideoContent) objLIZ).getVideo();
            if (video != null) {
                tosKey = video.getTosKey();
            } else {
                tosKey = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkImageUpload checkMediaResourceValid contentOid ");
            sb2.append(tosKey);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            if (tosKey == null || tosKey.length() == 0) {
                return true;
            }
            return Intrinsics.areEqual(str, tosKey);
        }
        if (!(objLIZ instanceof StoryPictureContent) || (ext = currentMessage.getExt()) == null || ext.isEmpty()) {
            return true;
        }
        String str2 = ext.get("a:upload_oid");
        IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkImageUpload checkMediaResourceValid extOid ");
        sb3.append(str2);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
        if (str2 == null || str2.length() == 0) {
            return true;
        }
        EncryptUrlModel originUrl = ((StoryPictureContent) objLIZ).getOriginUrl();
        if (originUrl == null || (oid = originUrl.getOid()) == null) {
            oid = "";
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("checkImageUpload checkMediaResourceValid contentOid ");
        sb4.append(oid);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
        if (oid.length() == 0) {
            return true;
        }
        return Intrinsics.areEqual(str2, oid);
    }

    public static void LIZIZ(Message message, String str, String str2, String str3) {
        String string;
        String string2;
        String str4 = str3;
        String str5 = str;
        String str6 = "";
        if (Intrinsics.areEqual(str5, str2)) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            IMLog2.LJIIJ(iMModuleTag, "checkImageUpload md5 == fileMD5", null);
            if (((Boolean) ImMediaLinkCheckMockExperiment.LIZ.getValue()).booleanValue()) {
                IMLog2.LJIIJ(iMModuleTag, "checkImageUpload for mock", null);
                String str7 = C1848800y6N.LIZ;
                if (str5 == null) {
                    str5 = "";
                }
                if (str4 == null) {
                    str4 = "";
                }
                if (message != null && (string2 = Long.valueOf(message.getMsgId()).toString()) != null) {
                    str6 = string2;
                }
                C1848800y6N.LJJLIIIJILLIZJL(str2, str5, str4, "27", "upload", str6);
                return;
            }
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "checkImageUpload md5 != fileMD5", null);
        String str8 = C1848800y6N.LIZ;
        if (str5 == null) {
            str5 = "";
        }
        if (str4 == null) {
            str4 = "";
        }
        if (message != null && (string = Long.valueOf(message.getMsgId()).toString()) != null) {
            str6 = string;
        }
        C1848800y6N.LJJLIIIJILLIZJL(str2, str5, str4, "27", "upload", str6);
    }
}
