package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0dPV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053420dPV {
    public static final List<String> LIZ = new ArrayList();
    public static final List<String> LIZIZ = new ArrayList();
    public static final List<String> LIZJ = new ArrayList();
    public static boolean LIZLLL;

    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        ArrayList arrayList = (ArrayList) LIZ;
        if (!arrayList.contains(str)) {
            return false;
        }
        arrayList.remove(str);
        return true;
    }

    public static void LIZJ(UrlModel urlModel, String str) {
        List<String> urlList;
        String str2;
        Uri uriFromFile;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str2, "/", false, 2, null)) {
                uriFromFile = Uri.fromFile(new File(str2));
            } else {
                uriFromFile = Uri.parse(str2);
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
            imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
            imageDecodeOptionsBuilder.setDecodeAllFrames(false);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
            Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), str);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(int r7, java.util.List r8, boolean r9, boolean r10) {
        /*
            if (r7 != 0) goto L3
            return
        L3:
            if (r8 != 0) goto L6
            return
        L6:
            int r0 = r8.size()
            if (r0 >= r7) goto L10
            int r7 = r8.size()
        L10:
            r5 = 0
            X.C1053420dPV.LIZLLL = r5
            r2 = 0
        L14:
            r3 = 1
            r4 = 0
            if (r2 >= r7) goto L77
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r8, r2)
            com.ss.android.ugc.aweme.comment.model.Comment r6 = (com.ss.android.ugc.aweme.comment.model.Comment) r6
            if (r6 == 0) goto L74
            java.lang.String r1 = r6.getCid()
            java.util.List r0 = r6.getImageList()
            if (r0 == 0) goto L4f
            if (r1 == 0) goto L4f
            X.C1053420dPV.LIZLLL = r3
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r5)
            com.ss.android.ugc.aweme.comment.model.CommentImageStruct r0 = (com.ss.android.ugc.aweme.comment.model.CommentImageStruct) r0
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.base.model.UrlModel r4 = r0.getMediumUrl()
        L3a:
            java.lang.String r0 = "comment_list_image"
            LIZJ(r4, r0)
            if (r9 == 0) goto L48
            java.util.List<java.lang.String> r0 = X.C1053420dPV.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
        L48:
            java.util.List<java.lang.String> r0 = X.C1053420dPV.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
        L4f:
            java.lang.String r3 = r6.getCid()
            com.ss.android.ugc.aweme.emoji.model.Emoji r0 = r6.getEmoji()
            if (r0 == 0) goto L74
            if (r3 == 0) goto L74
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getAnimateUrl()
            java.lang.String r0 = "comment_list_gif"
            LIZJ(r1, r0)
            if (r9 == 0) goto L6d
            java.util.List<java.lang.String> r0 = X.C1053420dPV.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
        L6d:
            java.util.List<java.lang.String> r0 = X.C1053420dPV.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
        L74:
            int r2 = r2 + 1
            goto L14
        L77:
            if (r10 == 0) goto Lcc
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.comment.experiment.CommentReplyListAvatarPreloadExp.LIZ
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r3) goto L8b
            boolean r0 = X.C1053420dPV.LIZLLL
            if (r0 == 0) goto L98
        L8b:
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto Lcc
        L98:
            int r0 = r8.size()
            r3 = 3
            if (r0 >= r3) goto La5
            int r3 = r8.size()
        La3:
            if (r5 >= r3) goto Lcc
        La5:
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r8, r5)
            com.ss.android.ugc.aweme.comment.model.Comment r2 = (com.ss.android.ugc.aweme.comment.model.Comment) r2
            if (r2 == 0) goto Lc7
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getUser()
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getAvatarThumb()
        Lb7:
            java.lang.String r0 = "comment_avatar"
            LIZJ(r1, r0)
            java.util.List<java.lang.String> r1 = X.C1053420dPV.LIZIZ
            java.lang.String r0 = r2.getCid()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        Lc7:
            int r5 = r5 + 1
            goto La3
        Lca:
            r1 = r4
            goto Lb7
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1053420dPV.LIZIZ(int, java.util.List, boolean, boolean):void");
    }
}
