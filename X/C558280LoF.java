package X;

import android.net.Uri;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMIsExistBgV1Exp;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperImageHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperConfigSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.Reference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0LoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558280LoF {
    public static int LIZIZ() {
        if (C1720520ulT.LIZJ) {
            return C1720520ulT.LIZLLL;
        }
        if (C1865790yXm.LJIILJJIL()) {
            return C579310Mh4.LIZIZ(R.color.__res_0x7f060ee2);
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            return ABIMExperienceOptPart1.LIZIZ();
        }
        return C579310Mh4.LIZIZ(R.color.__res_0x7f060ee7);
    }

    @JvmStatic
    public static ChatWallpaperHelper LIZ(String str) {
        Reference reference;
        if (str == null || (reference = (Reference) ((LinkedHashMap) ChatWallpaperHelper.LJIILJJIL).get(str)) == null) {
            return null;
        }
        return (ChatWallpaperHelper) reference.get();
    }

    public static boolean LJI(String str) {
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "local")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJII(String str) {
        Boolean bool;
        if (IMIsExistBgV1Exp.LIZ()) {
            ChatWallpaperHelper chatWallpaperHelperLIZ = LIZ(str);
            if (chatWallpaperHelperLIZ != null && (bool = chatWallpaperHelperLIZ.LJ) != null) {
                return bool.booleanValue();
            }
            return C1722330uoO.LIZ(Boolean.FALSE, str);
        }
        ChatWallpaperHelper chatWallpaperHelperLIZ2 = LIZ(str);
        if (chatWallpaperHelperLIZ2 != null) {
            return Intrinsics.areEqual(chatWallpaperHelperLIZ2.LJ, Boolean.TRUE);
        }
        return false;
    }

    public static void LJIIIIZZ(String str) {
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(ImageDecodeOptions.defaults());
        final ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Fresco.getImagePipeline().isInDiskCache(imageRequestBuild).subscribe(new AbstractC1606960roJ() { // from class: X.0roH
            @Override // X.AbstractC1606960roJ
            public final void LIZ(DataSource<Boolean> dataSource) {
                Fresco.getImagePipeline().prefetchToDiskCache(imageRequestBuild, null);
            }

            @Override // X.AbstractC1606960roJ
            public final void LIZIZ(boolean z) {
                if (!z) {
                    Fresco.getImagePipeline().prefetchToDiskCache(imageRequestBuild, null);
                }
            }
        }, null);
    }

    public static void LJIIIZ(String str) {
        Uri uri = Uri.parse(str);
        if (!Fresco.getImagePipeline().isInBitmapMemoryCache(uri)) {
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(ImageDecodeOptions.defaults());
            imagePipeline.prefetchToBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null);
        }
    }

    public static int LIZJ(Conversation conversation) {
        String str;
        List listSplit$default;
        String str2;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        String str3;
        ConversationSettingInfo settingInfo2;
        Map<String, String> ext2;
        String str4 = null;
        if (conversation != null && (settingInfo2 = conversation.getSettingInfo()) != null && (ext2 = settingInfo2.getExt()) != null) {
            str = ext2.get("a:background_pictures_msg_v2");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return 0;
        }
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null && (str3 = ext.get("a:background_pictures_msg_v2")) != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default != null) {
                str4 = (String) listSplit$default.get(1);
            }
        } else {
            listSplit$default = null;
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(str4) || listSplit$default == null || (str2 = (String) listSplit$default.get(1)) == null) {
            return 0;
        }
        return Integer.parseInt(str2);
    }

    public static long LIZLLL(Conversation conversation) {
        String str;
        boolean z;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        String str2;
        List listSplit$default;
        String str3;
        Long lValueOf;
        ConversationSettingInfo settingInfo2;
        Map<String, String> ext2;
        if (conversation != null && (settingInfo2 = conversation.getSettingInfo()) != null && (ext2 = settingInfo2.getExt()) != null) {
            str = ext2.get("a:background_pictures_msg_v2");
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || conversation == null || (settingInfo = conversation.getSettingInfo()) == null || (ext = settingInfo.getExt()) == null || (str2 = ext.get("a:background_pictures_msg_v2")) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) == null || (str3 = (String) listSplit$default.get(0)) == null || (lValueOf = Long.valueOf(Long.parseLong(str3))) == null) {
            return 0L;
        }
        return lValueOf.longValue();
    }

    public static String LJ(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadWallpaper2Memory, but conversation is null, id=");
            sb.append(str);
            IMLog.e("ChatWallpaperHelper", StringBuilderCache.release(sb));
            return null;
        }
        String strLJFF = C553540Lgb.LJFF(conversationLJII);
        C558160Lo3 c558160Lo3LJ = C553540Lgb.LJ(conversationLJII);
        if (LJI(strLJFF)) {
            return null;
        }
        String strLIZIZ = WallpaperImageHelper.LIZIZ(str, strLJFF);
        if (IMExtensionsKt.isNonNullOrEmpty(strLIZIZ) && c558160Lo3LJ != null && IMExtensionsKt.isNonNullOrEmpty(c558160Lo3LJ.LIZJ())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZIZ);
            sb2.append("%%secretKey=");
            sb2.append(c558160Lo3LJ.LIZJ());
            return StringBuilderCache.release(sb2);
        }
        return strLIZIZ;
    }

    @JvmStatic
    public static boolean LJFF(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && conversationLJII.isThreadChat()) {
            if (!LJI(C553540Lgb.LIZ(C1723450uqC.LIZ().LJI(Long.valueOf(conversationLJII.getRootConversationShortId()))))) {
                return true;
            }
            return false;
        }
        if (!LJI(C553540Lgb.LIZ(C1723450uqC.LIZ().LJII(str)))) {
            return true;
        }
        return false;
    }

    public static void LJIIJ(String str, boolean z) {
        if ((IMWallpaperConfigSetting.LIZ().LIZJ() & 2) == 2) {
            System.currentTimeMillis();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (conversationLJII == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadWallpaper2Memory, but conversation is null, id=");
                sb.append(str);
                IMLog.e("ChatWallpaperHelper", StringBuilderCache.release(sb));
                return;
            }
            String strLJFF = C553540Lgb.LJFF(conversationLJII);
            C558160Lo3 c558160Lo3LJ = C553540Lgb.LJ(conversationLJII);
            if (LJI(strLJFF)) {
                return;
            }
            String strLIZIZ = WallpaperImageHelper.LIZIZ(str, strLJFF);
            if (IMExtensionsKt.isNonNullOrEmpty(strLIZIZ) && c558160Lo3LJ != null && IMExtensionsKt.isNonNullOrEmpty(c558160Lo3LJ.LIZJ())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZIZ);
                sb2.append("%%secretKey=");
                sb2.append(c558160Lo3LJ.LIZJ());
                strLIZIZ = StringBuilderCache.release(sb2);
            }
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                if (z) {
                    LJIIIIZZ(strLIZIZ);
                } else {
                    LJIIIZ(strLIZIZ);
                }
            }
        }
    }
}
